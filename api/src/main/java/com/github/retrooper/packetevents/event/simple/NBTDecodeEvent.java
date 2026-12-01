package com.github.retrooper.packetevents.event.simple;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.event.ProtocolPacketEvent;
import com.github.retrooper.packetevents.exception.PacketProcessException;
import com.github.retrooper.packetevents.protocol.nbt.NBT;
import com.github.retrooper.packetevents.protocol.nbt.NBTEnd;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;

public class NBTDecodeEvent extends PacketEvent {
    private final PacketWrapper<?> wrapper;
    private final ProtocolPacketEvent event;
    private final int decodedSizeBytes;
    private NBT nbt;

    public NBTDecodeEvent(PacketWrapper<?> var1, ProtocolPacketEvent var2, NBT var3) throws PacketProcessException {
        this(var1, var2, var3, var3.getDecodedSizeBytes());
    }

    public NBTDecodeEvent(PacketWrapper<?> var1, ProtocolPacketEvent var2, NBT var3, int var4) throws PacketProcessException {
        this.wrapper = var1;
        this.event = var2;
        this.nbt = var3;
        this.decodedSizeBytes = var4;
        if (var3 != NBTEnd.INSTANCE && var3.getDecodedSizeBytes() < 0) {
            var3.setDecodedSizeBytes(var4);
        }
    }

    public PacketWrapper<?> getWrapper() {
        return this.wrapper;
    }

    public ProtocolPacketEvent getEvent() {
        return this.event;
    }

    public NBT getNbt() {
        return this.nbt;
    }

    public int getDecodedSizeBytes() {
        return this.decodedSizeBytes;
    }

    public void setNbt(NBT var1) {
        if (var1 != NBTEnd.INSTANCE && var1.getDecodedSizeBytes() < 0) {
            var1.setDecodedSizeBytes(this.decodedSizeBytes);
        }

        this.nbt = var1;
    }
}

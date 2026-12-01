package com.github.retrooper.packetevents.event.simple;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.event.ProtocolPacketEvent;
import com.github.retrooper.packetevents.exception.PacketProcessException;
import com.github.retrooper.packetevents.protocol.item.ItemStack;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;

public class ItemStackDecodeEvent extends PacketEvent {
    private final PacketWrapper<?> wrapper;
    private final ProtocolPacketEvent event;
    private final int decodedSizeBytes;
    private ItemStack itemStack;

    public ItemStackDecodeEvent(PacketWrapper<?> var1, ProtocolPacketEvent var2, ItemStack var3) throws PacketProcessException {
        this(var1, var2, var3, var3.getDecodedSizeBytes());
    }

    public ItemStackDecodeEvent(PacketWrapper<?> var1, ProtocolPacketEvent var2, ItemStack var3, int var4) throws PacketProcessException {
        this.wrapper = var1;
        this.event = var2;
        this.itemStack = var3;
        this.decodedSizeBytes = var4;
        if (var3.getDecodedSizeBytes() < 0) {
            var3.setDecodedSizeBytes(var4);
        }
    }

    public PacketWrapper<?> getWrapper() {
        return this.wrapper;
    }

    public ProtocolPacketEvent getEvent() {
        return this.event;
    }

    public ItemStack getItemStack() {
        return this.itemStack;
    }

    public int getDecodedSizeBytes() {
        return this.decodedSizeBytes;
    }

    public void setItemStack(ItemStack var1) {
        if (var1.getDecodedSizeBytes() < 0) {
            var1.setDecodedSizeBytes(this.decodedSizeBytes);
        }

        this.itemStack = var1;
    }
}
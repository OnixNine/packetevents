package com.github.retrooper.packetevents.event.simple;

import com.github.retrooper.packetevents.event.PacketEvent;
import com.github.retrooper.packetevents.event.ProtocolPacketEvent;
import com.github.retrooper.packetevents.exception.PacketProcessException;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;

public class ReadSlotsEvent extends PacketEvent {
    private final PacketWrapper<?> wrapper;
    private final ProtocolPacketEvent event;
    private int slotsCount;

    public ReadSlotsEvent(PacketWrapper<?> var1, ProtocolPacketEvent var2, int var3) throws PacketProcessException {
        this.wrapper = var1;
        this.event = var2;
        this.slotsCount = var3;
    }

    public PacketWrapper<?> getWrapper() {
        return this.wrapper;
    }

    public ProtocolPacketEvent getEvent() {
        return this.event;
    }

    public int getSlotsCount() {
        return this.slotsCount;
    }
}

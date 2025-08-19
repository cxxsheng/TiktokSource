package com.bytedance.ies.bullet.core.event;

import X.C20717815vR;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;

/* loaded from: classes38.dex */
public final class UpdateDataEvent implements IEvent {
    public static final C20717815vR Companion = new Object() { // from class: X.15vR
    };
    public final Object params;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public String getName() {
        return "__updateData";
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
    public Object getParams() {
        return this.params;
    }

    public UpdateDataEvent() {
        this(null);
    }

    public UpdateDataEvent(Object obj) {
        this.params = obj;
    }
}

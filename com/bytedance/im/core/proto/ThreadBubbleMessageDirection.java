package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum ThreadBubbleMessageDirection implements WireEnum {
    OLD(1),
    NEW(2);

    public static final ProtoAdapter<ThreadBubbleMessageDirection> ADAPTER = new EnumAdapter<ThreadBubbleMessageDirection>() { // from class: com.bytedance.im.core.proto.ThreadBubbleMessageDirection.ProtoAdapter_ThreadBubbleMessageDirection
        @Override // com.squareup.wire.EnumAdapter
        public ThreadBubbleMessageDirection fromValue(int i) {
            return ThreadBubbleMessageDirection.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ThreadBubbleMessageDirection fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return NEW;
        }
        return OLD;
    }

    ThreadBubbleMessageDirection(int i) {
        this.value = i;
    }
}

package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum MsgTraceMetrics implements WireEnum {
    GATEWAY(0),
    BEFORE_CALLBACK(1),
    AFTER_CALLBACK(2),
    BEFORE_CONVERSATION_KAFKA(3),
    AFTER_CONVERSATION_KAFKA(4),
    BEFORE_USER_KAFKA(5),
    AFTER_USER_KAFKA(6),
    PUSH(7);

    public static final ProtoAdapter<MsgTraceMetrics> ADAPTER = new EnumAdapter<MsgTraceMetrics>() { // from class: com.bytedance.im.core.proto.MsgTraceMetrics.ProtoAdapter_MsgTraceMetrics
        @Override // com.squareup.wire.EnumAdapter
        public MsgTraceMetrics fromValue(int i) {
            return MsgTraceMetrics.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MsgTraceMetrics fromValue(int i) {
        switch (i) {
            case 0:
                return GATEWAY;
            case 1:
                return BEFORE_CALLBACK;
            case 2:
                return AFTER_CALLBACK;
            case 3:
                return BEFORE_CONVERSATION_KAFKA;
            case 4:
                return AFTER_CONVERSATION_KAFKA;
            case 5:
                return BEFORE_USER_KAFKA;
            case 6:
                return AFTER_USER_KAFKA;
            case 7:
                return PUSH;
            default:
                return null;
        }
    }

    MsgTraceMetrics(int i) {
        this.value = i;
    }
}

package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes31.dex */
public enum VoipStatus implements WireEnum {
    IDLE(0),
    CALLING(1),
    RINGING(2),
    ACCEPTED(3),
    ONTHECALL(4),
    TERMINATED(101),
    OCCUPIED(102),
    REFUSED(103),
    CANCELLED(104),
    UNAVAILABLE(105),
    RTCERROR(106),
    RTC_ENGINE_MISMATCH(107);

    public static final ProtoAdapter<VoipStatus> ADAPTER = new EnumAdapter<VoipStatus>() { // from class: com.bytedance.im.core.proto.VoipStatus.ProtoAdapter_VoipStatus
        @Override // com.squareup.wire.EnumAdapter
        public VoipStatus fromValue(int i) {
            return VoipStatus.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static VoipStatus fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            switch (i) {
                                case 101:
                                    return TERMINATED;
                                case 102:
                                    return OCCUPIED;
                                case 103:
                                    return REFUSED;
                                case 104:
                                    return CANCELLED;
                                case 105:
                                    return UNAVAILABLE;
                                case 106:
                                    return RTCERROR;
                                case 107:
                                    return RTC_ENGINE_MISMATCH;
                                default:
                                    return null;
                            }
                        }
                        return ONTHECALL;
                    }
                    return ACCEPTED;
                }
                return RINGING;
            }
            return CALLING;
        }
        return IDLE;
    }

    VoipStatus(int i) {
        this.value = i;
    }
}

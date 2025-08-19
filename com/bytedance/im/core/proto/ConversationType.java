package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum ConversationType implements WireEnum {
    ONE_TO_ONE_CHAT(1),
    GROUP_CHAT(2),
    LIVE_CHAT(3),
    BROADCAST_CHAT(4),
    CONSULT_CONV_LIVE(5),
    BC_PARENT_CONVERSATION(10),
    BC_SUB_CONVERSATION(11),
    HYBRID_CONVERSATION(12),
    CONSULT_CHAT(18),
    AI_DOUBLE_CHAT(17),
    THREAD_CHAT(50),
    MASS_CHAT(100);

    public static final ProtoAdapter<ConversationType> ADAPTER = new EnumAdapter<ConversationType>() { // from class: com.bytedance.im.core.proto.ConversationType.ProtoAdapter_ConversationType
        @Override // com.squareup.wire.EnumAdapter
        public ConversationType fromValue(int i) {
            return ConversationType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ConversationType fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 17) {
                                if (i != 18) {
                                    if (i != 50) {
                                        if (i != 100) {
                                            switch (i) {
                                                case 10:
                                                    return BC_PARENT_CONVERSATION;
                                                case 11:
                                                    return BC_SUB_CONVERSATION;
                                                case 12:
                                                    return HYBRID_CONVERSATION;
                                                default:
                                                    return null;
                                            }
                                        }
                                        return MASS_CHAT;
                                    }
                                    return THREAD_CHAT;
                                }
                                return CONSULT_CHAT;
                            }
                            return AI_DOUBLE_CHAT;
                        }
                        return CONSULT_CONV_LIVE;
                    }
                    return BROADCAST_CHAT;
                }
                return LIVE_CHAT;
            }
            return GROUP_CHAT;
        }
        return ONE_TO_ONE_CHAT;
    }

    ConversationType(int i) {
        this.value = i;
    }
}

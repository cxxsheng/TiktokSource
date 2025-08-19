package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes31.dex */
public enum ConsultConversationRole implements WireEnum {
    Customer(1),
    Staff(2),
    Robot(3);

    public static final ProtoAdapter<ConsultConversationRole> ADAPTER = new EnumAdapter<ConsultConversationRole>() { // from class: com.bytedance.im.core.proto.ConsultConversationRole.ProtoAdapter_ConsultConversationRole
        @Override // com.squareup.wire.EnumAdapter
        public ConsultConversationRole fromValue(int i) {
            return ConsultConversationRole.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ConsultConversationRole fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return Robot;
            }
            return Staff;
        }
        return Customer;
    }

    ConsultConversationRole(int i) {
        this.value = i;
    }
}

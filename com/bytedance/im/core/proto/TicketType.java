package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum TicketType implements WireEnum {
    TICKET_TYPE_APP(1),
    TICKET_TYPE_PC(2),
    TICKET_TYPE_WEB(3);

    public static final ProtoAdapter<TicketType> ADAPTER = new EnumAdapter<TicketType>() { // from class: com.bytedance.im.core.proto.TicketType.ProtoAdapter_TicketType
        @Override // com.squareup.wire.EnumAdapter
        public TicketType fromValue(int i) {
            return TicketType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static TicketType fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return TICKET_TYPE_WEB;
            }
            return TICKET_TYPE_PC;
        }
        return TICKET_TYPE_APP;
    }

    TicketType(int i) {
        this.value = i;
    }
}

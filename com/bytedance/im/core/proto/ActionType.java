package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum ActionType implements WireEnum {
    UNKNOWN_ACTION(0),
    FAVORITE(1),
    PIN(2),
    UNREAD(3),
    CONV_TOP_MSG(4);

    public static final ProtoAdapter<ActionType> ADAPTER = new EnumAdapter<ActionType>() { // from class: com.bytedance.im.core.proto.ActionType.ProtoAdapter_ActionType
        @Override // com.squareup.wire.EnumAdapter
        public ActionType fromValue(int i) {
            return ActionType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ActionType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return CONV_TOP_MSG;
                    }
                    return UNREAD;
                }
                return PIN;
            }
            return FAVORITE;
        }
        return UNKNOWN_ACTION;
    }

    ActionType(int i) {
        this.value = i;
    }
}

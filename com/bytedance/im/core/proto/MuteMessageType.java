package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum MuteMessageType implements WireEnum {
    TYPE_MENTION(1),
    TYPE_SEND_BY_GROUP_OWNER(2),
    TYPE_AUTO_SEND_BY_SERVER(3),
    TYPE_MENTION_AND_SEND_BY_GROUP_OWNER(4),
    TYPE_PART_MUTE(50);

    public static final ProtoAdapter<MuteMessageType> ADAPTER = new EnumAdapter<MuteMessageType>() { // from class: com.bytedance.im.core.proto.MuteMessageType.ProtoAdapter_MuteMessageType
        @Override // com.squareup.wire.EnumAdapter
        public MuteMessageType fromValue(int i) {
            return MuteMessageType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MuteMessageType fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 50) {
                            return null;
                        }
                        return TYPE_PART_MUTE;
                    }
                    return TYPE_MENTION_AND_SEND_BY_GROUP_OWNER;
                }
                return TYPE_AUTO_SEND_BY_SERVER;
            }
            return TYPE_SEND_BY_GROUP_OWNER;
        }
        return TYPE_MENTION;
    }

    MuteMessageType(int i) {
        this.value = i;
    }
}

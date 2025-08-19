package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum ConversationMessageListType implements WireEnum {
    OWNER_MESSAGE_LIST(0);

    public static final ProtoAdapter<ConversationMessageListType> ADAPTER = new EnumAdapter<ConversationMessageListType>() { // from class: com.bytedance.im.core.proto.ConversationMessageListType.ProtoAdapter_ConversationMessageListType
        @Override // com.squareup.wire.EnumAdapter
        public ConversationMessageListType fromValue(int i) {
            return ConversationMessageListType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ConversationMessageListType fromValue(int i) {
        if (i != 0) {
            return null;
        }
        return OWNER_MESSAGE_LIST;
    }

    ConversationMessageListType(int i) {
        this.value = i;
    }
}

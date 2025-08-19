package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes49.dex */
public enum ChatAIFrontierMessageType implements WireEnum {
    PetMemory(1);

    public static final ProtoAdapter<ChatAIFrontierMessageType> ADAPTER = new EnumAdapter<ChatAIFrontierMessageType>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.ChatAIFrontierMessageType.ProtoAdapter_ChatAIFrontierMessageType
        @Override // com.squareup.wire.EnumAdapter
        public ChatAIFrontierMessageType fromValue(int i) {
            return ChatAIFrontierMessageType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ChatAIFrontierMessageType fromValue(int i) {
        if (i != 1) {
            return null;
        }
        return PetMemory;
    }

    ChatAIFrontierMessageType(int i) {
        this.value = i;
    }
}

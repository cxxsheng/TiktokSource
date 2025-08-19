package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum updateBlockConversationWhiteMemberListAction implements WireEnum {
    Add(1),
    Remove(2);

    public static final ProtoAdapter<updateBlockConversationWhiteMemberListAction> ADAPTER = new EnumAdapter<updateBlockConversationWhiteMemberListAction>() { // from class: com.bytedance.im.core.proto.updateBlockConversationWhiteMemberListAction.ProtoAdapter_updateBlockConversationWhiteMemberListAction
        @Override // com.squareup.wire.EnumAdapter
        public updateBlockConversationWhiteMemberListAction fromValue(int i) {
            return updateBlockConversationWhiteMemberListAction.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static updateBlockConversationWhiteMemberListAction fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return Remove;
        }
        return Add;
    }

    updateBlockConversationWhiteMemberListAction(int i) {
        this.value = i;
    }
}

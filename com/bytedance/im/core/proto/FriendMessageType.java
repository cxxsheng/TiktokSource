package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum FriendMessageType implements WireEnum {
    NotUsed(0),
    SendApply(1),
    DeleteFriend(2),
    AddFriend(3),
    ApplyRefuse(4),
    ApplyRead(5),
    UpdateApply(6),
    UpdateFriend(7),
    AddBlack(8),
    RemoveBlack(9),
    UpdateBlack(10),
    UpdateProfile(11);

    public static final ProtoAdapter<FriendMessageType> ADAPTER = new EnumAdapter<FriendMessageType>() { // from class: com.bytedance.im.core.proto.FriendMessageType.ProtoAdapter_FriendMessageType
        @Override // com.squareup.wire.EnumAdapter
        public FriendMessageType fromValue(int i) {
            return FriendMessageType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static FriendMessageType fromValue(int i) {
        switch (i) {
            case 0:
                return NotUsed;
            case 1:
                return SendApply;
            case 2:
                return DeleteFriend;
            case 3:
                return AddFriend;
            case 4:
                return ApplyRefuse;
            case 5:
                return ApplyRead;
            case 6:
                return UpdateApply;
            case 7:
                return UpdateFriend;
            case 8:
                return AddBlack;
            case 9:
                return RemoveBlack;
            case 10:
                return UpdateBlack;
            case 11:
                return UpdateProfile;
            default:
                return null;
        }
    }

    FriendMessageType(int i) {
        this.value = i;
    }
}

package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes31.dex */
public enum FriendErrorCode implements WireEnum {
    FRIEND_SUCCESS(0),
    FRIEND_DUPLICATE_APPLY(1),
    FRIEND_SEND_APPLY_LIMIT(2),
    FRIEND_RECEIVE_APPLY_LIMIT(3),
    FRIEND_ALREADY_FRIEND(4),
    FRIEND_INTERNAL_ERR(LivePhotoEditExperiments.DEFAULT);

    public static final ProtoAdapter<FriendErrorCode> ADAPTER = new EnumAdapter<FriendErrorCode>() { // from class: com.bytedance.im.core.proto.FriendErrorCode.ProtoAdapter_FriendErrorCode
        @Override // com.squareup.wire.EnumAdapter
        public FriendErrorCode fromValue(int i) {
            return FriendErrorCode.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static FriendErrorCode fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 500) {
                                return null;
                            }
                            return FRIEND_INTERNAL_ERR;
                        }
                        return FRIEND_ALREADY_FRIEND;
                    }
                    return FRIEND_RECEIVE_APPLY_LIMIT;
                }
                return FRIEND_SEND_APPLY_LIMIT;
            }
            return FRIEND_DUPLICATE_APPLY;
        }
        return FRIEND_SUCCESS;
    }

    FriendErrorCode(int i) {
        this.value = i;
    }
}

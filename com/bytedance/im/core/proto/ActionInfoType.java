package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes49.dex */
public enum ActionInfoType implements WireEnum {
    BulletRecommendCard(0),
    BulletMsg(1);

    public static final ProtoAdapter<ActionInfoType> ADAPTER = new EnumAdapter<ActionInfoType>() { // from class: com.bytedance.im.core.proto.ActionInfoType.ProtoAdapter_ActionInfoType
        @Override // com.squareup.wire.EnumAdapter
        public ActionInfoType fromValue(int i) {
            return ActionInfoType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ActionInfoType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return BulletMsg;
        }
        return BulletRecommendCard;
    }

    ActionInfoType(int i) {
        this.value = i;
    }
}

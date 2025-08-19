package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum SyncScene implements WireEnum {
    Default(0),
    Full(1);

    public static final ProtoAdapter<SyncScene> ADAPTER = new EnumAdapter<SyncScene>() { // from class: com.bytedance.im.core.proto.SyncScene.ProtoAdapter_SyncScene
        @Override // com.squareup.wire.EnumAdapter
        public SyncScene fromValue(int i) {
            return SyncScene.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static SyncScene fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return Full;
        }
        return Default;
    }

    SyncScene(int i) {
        this.value = i;
    }
}

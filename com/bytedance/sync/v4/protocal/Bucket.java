package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum Bucket implements WireEnum {
    Device(0),
    User(1);

    public static final ProtoAdapter<Bucket> ADAPTER = new EnumAdapter<Bucket>() { // from class: com.bytedance.sync.v4.protocal.Bucket.ProtoAdapter_Bucket
        @Override // com.squareup.wire.EnumAdapter
        public Bucket fromValue(int i) {
            return Bucket.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static Bucket fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return User;
        }
        return Device;
    }

    Bucket(int i) {
        this.value = i;
    }
}

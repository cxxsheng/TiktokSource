package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum Refer implements WireEnum {
    REFER_NOT_USED(0),
    ANDROID(1),
    IOS(2),
    PC(3),
    SERVER(4);

    public static final ProtoAdapter<Refer> ADAPTER = new EnumAdapter<Refer>() { // from class: com.bytedance.im.core.proto.Refer.ProtoAdapter_Refer
        @Override // com.squareup.wire.EnumAdapter
        public Refer fromValue(int i) {
            return Refer.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static Refer fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return SERVER;
                    }
                    return PC;
                }
                return IOS;
            }
            return ANDROID;
        }
        return REFER_NOT_USED;
    }

    Refer(int i) {
        this.value = i;
    }
}

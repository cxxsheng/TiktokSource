package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum InfoKey implements WireEnum {
    Params(0),
    CustomParams(1),
    ErrCode(100),
    ErrMsg(101);

    public static final ProtoAdapter<InfoKey> ADAPTER = new EnumAdapter<InfoKey>() { // from class: com.bytedance.sync.v4.protocal.InfoKey.ProtoAdapter_InfoKey
        @Override // com.squareup.wire.EnumAdapter
        public InfoKey fromValue(int i) {
            return InfoKey.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static InfoKey fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 100) {
                    if (i != 101) {
                        return null;
                    }
                    return ErrMsg;
                }
                return ErrCode;
            }
            return CustomParams;
        }
        return Params;
    }

    InfoKey(int i) {
        this.value = i;
    }
}

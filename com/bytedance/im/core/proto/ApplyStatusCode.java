package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes6.dex */
public enum ApplyStatusCode implements WireEnum {
    APPLYING(1),
    AGREE(2),
    DENY(3),
    INVALID(4);

    public static final ProtoAdapter<ApplyStatusCode> ADAPTER = new EnumAdapter<ApplyStatusCode>() { // from class: com.bytedance.im.core.proto.ApplyStatusCode.ProtoAdapter_ApplyStatusCode
        @Override // com.squareup.wire.EnumAdapter
        public ApplyStatusCode fromValue(int i) {
            return ApplyStatusCode.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ApplyStatusCode fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return INVALID;
                }
                return DENY;
            }
            return AGREE;
        }
        return APPLYING;
    }

    ApplyStatusCode(int i) {
        this.value = i;
    }
}

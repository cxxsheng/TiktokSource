package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum AuthType implements WireEnum {
    UNKNOWN_AUTH(0),
    SESSION_AUTH(1),
    TOKEN_AUTH(2),
    CERT_AUTH(3),
    PASSPORT_CERT_AUTH(4);

    public static final ProtoAdapter<AuthType> ADAPTER = new EnumAdapter<AuthType>() { // from class: com.bytedance.im.core.proto.AuthType.ProtoAdapter_AuthType
        @Override // com.squareup.wire.EnumAdapter
        public AuthType fromValue(int i) {
            return AuthType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static AuthType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return PASSPORT_CERT_AUTH;
                    }
                    return CERT_AUTH;
                }
                return TOKEN_AUTH;
            }
            return SESSION_AUTH;
        }
        return UNKNOWN_AUTH;
    }

    AuthType(int i) {
        this.value = i;
    }
}

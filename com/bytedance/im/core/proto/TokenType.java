package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum TokenType implements WireEnum {
    DEFAULT_TOKEN(0),
    APP_TOKEN(1),
    SERVER_TOKEN(2);

    public static final ProtoAdapter<TokenType> ADAPTER = new EnumAdapter<TokenType>() { // from class: com.bytedance.im.core.proto.TokenType.ProtoAdapter_TokenType
        @Override // com.squareup.wire.EnumAdapter
        public TokenType fromValue(int i) {
            return TokenType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static TokenType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return SERVER_TOKEN;
            }
            return APP_TOKEN;
        }
        return DEFAULT_TOKEN;
    }

    TokenType(int i) {
        this.value = i;
    }
}

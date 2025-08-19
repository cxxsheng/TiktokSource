package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum ClientMetricType implements WireEnum {
    COUNTER(0),
    TIMER(1);

    public static final ProtoAdapter<ClientMetricType> ADAPTER = new EnumAdapter<ClientMetricType>() { // from class: com.bytedance.im.core.proto.ClientMetricType.ProtoAdapter_ClientMetricType
        @Override // com.squareup.wire.EnumAdapter
        public ClientMetricType fromValue(int i) {
            return ClientMetricType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ClientMetricType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return TIMER;
        }
        return COUNTER;
    }

    ClientMetricType(int i) {
        this.value = i;
    }
}

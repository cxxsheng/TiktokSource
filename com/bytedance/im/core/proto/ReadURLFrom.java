package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum ReadURLFrom implements WireEnum {
    URL_VSDK(1),
    URL_IMAGEX(2);

    public static final ProtoAdapter<ReadURLFrom> ADAPTER = new EnumAdapter<ReadURLFrom>() { // from class: com.bytedance.im.core.proto.ReadURLFrom.ProtoAdapter_ReadURLFrom
        @Override // com.squareup.wire.EnumAdapter
        public ReadURLFrom fromValue(int i) {
            return ReadURLFrom.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ReadURLFrom fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return URL_IMAGEX;
        }
        return URL_VSDK;
    }

    ReadURLFrom(int i) {
        this.value = i;
    }
}

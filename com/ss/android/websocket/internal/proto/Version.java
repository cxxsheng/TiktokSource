package com.ss.android.websocket.internal.proto;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes21.dex */
public enum Version implements WireEnum {
    V1(1);

    public static final ProtoAdapter<Version> ADAPTER = ProtoAdapter.newEnumAdapter(Version.class);
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static Version fromValue(int i) {
        if (i != 1) {
            return null;
        }
        return V1;
    }

    Version(int i) {
        this.value = i;
    }
}

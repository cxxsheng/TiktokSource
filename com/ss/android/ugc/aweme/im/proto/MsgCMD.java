package com.ss.android.ugc.aweme.im.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum MsgCMD implements WireEnum {
    None(0);

    public static final ProtoAdapter<MsgCMD> ADAPTER = new EnumAdapter<MsgCMD>() { // from class: com.ss.android.ugc.aweme.im.proto.MsgCMD.ProtoAdapter_MsgCMD
        @Override // com.squareup.wire.EnumAdapter
        public MsgCMD fromValue(int i) {
            return MsgCMD.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MsgCMD fromValue(int i) {
        if (i != 0) {
            return null;
        }
        return None;
    }

    MsgCMD(int i) {
        this.value = i;
    }
}

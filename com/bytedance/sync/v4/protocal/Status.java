package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum Status implements WireEnum {
    InValid(0),
    Valid(1);

    public static final ProtoAdapter<Status> ADAPTER = new EnumAdapter<Status>() { // from class: com.bytedance.sync.v4.protocal.Status.ProtoAdapter_Status
        @Override // com.squareup.wire.EnumAdapter
        public Status fromValue(int i) {
            return Status.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static Status fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return Valid;
        }
        return InValid;
    }

    Status(int i) {
        this.value = i;
    }
}

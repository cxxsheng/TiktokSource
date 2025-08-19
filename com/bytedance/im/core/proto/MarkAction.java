package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum MarkAction implements WireEnum {
    ADD(1),
    DELETE(2);

    public static final ProtoAdapter<MarkAction> ADAPTER = new EnumAdapter<MarkAction>() { // from class: com.bytedance.im.core.proto.MarkAction.ProtoAdapter_MarkAction
        @Override // com.squareup.wire.EnumAdapter
        public MarkAction fromValue(int i) {
            return MarkAction.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MarkAction fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return DELETE;
        }
        return ADD;
    }

    MarkAction(int i) {
        this.value = i;
    }
}

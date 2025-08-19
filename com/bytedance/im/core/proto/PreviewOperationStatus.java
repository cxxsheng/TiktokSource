package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes31.dex */
public enum PreviewOperationStatus implements WireEnum {
    PREVIEW_OP_SUCCEED(0),
    PREVIEW_OP_PREVIEW_STATUS_NOT_OPEN(1),
    PREVIEW_OP_CALLBACK_NOT_PASS(2),
    PREVIEW_OP_CONVERSATION_NOT_FOUND(3);

    public static final ProtoAdapter<PreviewOperationStatus> ADAPTER = new EnumAdapter<PreviewOperationStatus>() { // from class: com.bytedance.im.core.proto.PreviewOperationStatus.ProtoAdapter_PreviewOperationStatus
        @Override // com.squareup.wire.EnumAdapter
        public PreviewOperationStatus fromValue(int i) {
            return PreviewOperationStatus.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static PreviewOperationStatus fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return PREVIEW_OP_CONVERSATION_NOT_FOUND;
                }
                return PREVIEW_OP_CALLBACK_NOT_PASS;
            }
            return PREVIEW_OP_PREVIEW_STATUS_NOT_OPEN;
        }
        return PREVIEW_OP_SUCCEED;
    }

    PreviewOperationStatus(int i) {
        this.value = i;
    }
}

package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes29.dex */
public enum SpeakPermissionMode implements WireEnum {
    ALL(0),
    OWNER_AND_MANAGER(1),
    OWNER_AND_OTHERS(2);

    public static final ProtoAdapter<SpeakPermissionMode> ADAPTER = new EnumAdapter<SpeakPermissionMode>() { // from class: com.bytedance.im.core.proto.SpeakPermissionMode.ProtoAdapter_SpeakPermissionMode
        @Override // com.squareup.wire.EnumAdapter
        public SpeakPermissionMode fromValue(int i) {
            return SpeakPermissionMode.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static SpeakPermissionMode fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return OWNER_AND_OTHERS;
            }
            return OWNER_AND_MANAGER;
        }
        return ALL;
    }

    SpeakPermissionMode(int i) {
        this.value = i;
    }
}

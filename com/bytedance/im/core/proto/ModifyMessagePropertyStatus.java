package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes37.dex */
public enum ModifyMessagePropertyStatus implements WireEnum {
    MODIFY_PROPERTY_SUCCESS(0),
    MODIFY_PROPERTY_REPEAT_REQUEST(1),
    MODIFY_PROPERTY_INVALID_LENGTH(2),
    MODIFY_PROPERTY_INVALID_REQUEST(3),
    MODIFY_PROPERTY_CALLBACK_ERROR(4),
    MODIFY_PROPERTY_FEATURE_DISABLED(6),
    MODIFY_PROPERTY_INTERNAL_ERROR(LivePhotoEditExperiments.DEFAULT);

    public static final ProtoAdapter<ModifyMessagePropertyStatus> ADAPTER = new EnumAdapter<ModifyMessagePropertyStatus>() { // from class: com.bytedance.im.core.proto.ModifyMessagePropertyStatus.ProtoAdapter_ModifyMessagePropertyStatus
        @Override // com.squareup.wire.EnumAdapter
        public ModifyMessagePropertyStatus fromValue(int i) {
            return ModifyMessagePropertyStatus.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static ModifyMessagePropertyStatus fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 500) {
                                    return null;
                                }
                                return MODIFY_PROPERTY_INTERNAL_ERROR;
                            }
                            return MODIFY_PROPERTY_FEATURE_DISABLED;
                        }
                        return MODIFY_PROPERTY_CALLBACK_ERROR;
                    }
                    return MODIFY_PROPERTY_INVALID_REQUEST;
                }
                return MODIFY_PROPERTY_INVALID_LENGTH;
            }
            return MODIFY_PROPERTY_REPEAT_REQUEST;
        }
        return MODIFY_PROPERTY_SUCCESS;
    }

    ModifyMessagePropertyStatus(int i) {
        this.value = i;
    }
}

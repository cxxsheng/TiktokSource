package com.bytedance.android.xr.xrsdk_api.business;

/* loaded from: classes31.dex */
public enum VoipType {
    VOIP_TYPE_NOT_USED(0),
    VOIP_TYPE_VIDEO(1),
    VOIP_TYPE_AUDIO(2);

    public final int value;

    public int getValue() {
        return this.value;
    }

    public boolean isSupportType() {
        return isSupportType(this);
    }

    public static boolean isSupportType(int i) {
        if (VOIP_TYPE_VIDEO.value != i && VOIP_TYPE_AUDIO.value != i) {
            return false;
        }
        return true;
    }

    public static VoipType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return VOIP_TYPE_AUDIO;
            }
            return VOIP_TYPE_VIDEO;
        }
        return VOIP_TYPE_NOT_USED;
    }

    public static boolean isSupportType(VoipType voipType) {
        return isSupportType(voipType.value);
    }

    VoipType(int i) {
        this.value = i;
    }
}

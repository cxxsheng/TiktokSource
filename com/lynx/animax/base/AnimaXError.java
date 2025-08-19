package com.lynx.animax.base;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum AnimaXError {
    NO_ERROR(0),
    RESOURCE_NOT_FOUND(1),
    VIDEO_PLAYER_ERROR(100),
    VIDEO_PLAYER_ERROR_HAS_OCCURRED(101),
    BLOCK_DEVICE(CameraPositionSearchWaitTime.DEFAULT);

    public final int errorCode;

    public int getErrorCode() {
        return this.errorCode;
    }

    public static Map<String, Object> createBlockErrorParam() {
        HashMap map = new HashMap();
        map.put("code", Integer.valueOf(BLOCK_DEVICE.ordinal()));
        map.put("msg", "The device is not support.");
        return map;
    }

    AnimaXError(int i) {
        this.errorCode = i;
    }
}

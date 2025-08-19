package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("upload_permission_change_fallback")
/* loaded from: classes.dex */
public final class UploadPermissionChangeFallback {
    static {
        new UploadPermissionChangeFallback();
    }

    @JvmStatic
    public static final boolean isEnable() {
        return ABManager.getInstance().getBooleanValue(true, "upload_permission_change_fallback", 31744, false);
    }
}

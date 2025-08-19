package com.ss.android.ugc.aweme.utils.permission;

import X.C1DO5;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;

/* loaded from: classes44.dex */
public class PermissionUtils {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C1DO5() { // from class: X.1DO2
        };
    }

    public static int LIZIZ(Context context) {
        return ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE");
    }

    public static int checkCameraPermission(Context context) {
        return ContextCompat.checkSelfPermission(context, "android.permission.CAMERA");
    }

    public static int LIZ(Context context) {
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            return ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES");
        }
        return ContextCompat.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE");
    }

    public static int checkExternalStoragePermission(Context context) {
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            return ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES") & ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_AUDIO") & ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VIDEO");
        }
        return ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE");
    }
}

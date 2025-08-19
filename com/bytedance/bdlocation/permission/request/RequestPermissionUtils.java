package com.bytedance.bdlocation.permission.request;

import android.app.Activity;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.bytedance.bdlocation.permission.request.Permissions;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class RequestPermissionUtils {

    public interface OnPermissionListener {
        void onPermissionDenied();

        void onPermissionGranted();
    }

    public static boolean verifyPermissions(int[] iArr) {
        for (int i : iArr) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }

    public static List<String> getDeniedPermissions(Context context, String... strArr) {
        if (context == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) == -1) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static void requestPermissionsLimited(Activity activity, String[] strArr, final OnPermissionListener onPermissionListener) {
        if (activity != null) {
            List<String> deniedPermissions = getDeniedPermissions(activity, strArr);
            if (deniedPermissions != null && !deniedPermissions.isEmpty()) {
                Permissions.requestPermissions(activity, strArr, new Permissions.Callback() { // from class: com.bytedance.bdlocation.permission.request.RequestPermissionUtils.1
                    @Override // com.bytedance.bdlocation.permission.request.Permissions.Callback
                    public void onRequestPermissionResult(String[] strArr2, int[] iArr) {
                        if (onPermissionListener != null) {
                            if (RequestPermissionUtils.verifyPermissions(iArr)) {
                                onPermissionListener.onPermissionGranted();
                            } else {
                                onPermissionListener.onPermissionDenied();
                            }
                        }
                    }
                });
            } else {
                if (onPermissionListener == null) {
                    return;
                }
                onPermissionListener.onPermissionGranted();
            }
        }
    }
}

package com.ss.android.ugc.aweme.utils.permission;

import X.C0L2B;
import X.C14QW;
import X.C14QX;
import android.app.Activity;
import android.content.Context;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.permission.Permissions;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes37.dex */
public class AwemePermissionUtils {
    public static boolean LIZ(Context context, String[] strArr) {
        List<String> listLIZIZ = LIZIZ(context, strArr);
        if (listLIZIZ != null && !((ArrayList) listLIZIZ).isEmpty()) {
            return false;
        }
        return true;
    }

    public static List<String> LIZIZ(Context context, String... strArr) {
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

    public static void LIZLLL(Activity activity, String[] strArr, final C0L2B c0l2b) {
        if (activity == null) {
            return;
        }
        List<String> listLIZIZ = LIZIZ(activity, strArr);
        if (listLIZIZ != null && !((ArrayList) listLIZIZ).isEmpty()) {
            Permissions.requestPermissions(activity, strArr, new Permissions.Callback() { // from class: X.14QV
                @Override // com.ss.android.ugc.aweme.permission.Permissions.Callback
                public final void onRequestPermissionResult(String[] strArr2, int[] iArr) {
                    if (c0l2b != null) {
                        for (int i : iArr) {
                            if (i != 0) {
                                c0l2b.onPermissionDenied();
                                return;
                            }
                        }
                        c0l2b.onPermissionGranted();
                    }
                }
            });
        } else {
            c0l2b.onPermissionGranted();
        }
    }

    public static void LIZJ(Activity activity, int i, String[] strArr, C0L2B c0l2b) {
        if (activity == null) {
            return;
        }
        C14QX c14qx = (C14QX) ViewModelProviders.of((FragmentActivity) activity).get(C14QX.class);
        C14QW c14qw = new C14QW();
        c14qw.LIZ = c0l2b;
        c14qw.LIZIZ = i;
        c14qx.a = c14qw;
        List<String> listLIZIZ = LIZIZ(activity, strArr);
        if (listLIZIZ != null) {
            ArrayList arrayList = (ArrayList) listLIZIZ;
            if (!arrayList.isEmpty()) {
                ActivityCompat.requestPermissions(activity, (String[]) arrayList.toArray(new String[arrayList.size()]), i);
                return;
            }
        }
        c0l2b.onPermissionGranted();
    }

    public static void onRequestPermissionsResult(Activity activity, int i, String[] strArr, int[] iArr) {
        int i2;
        C14QW c14qw = ((C14QX) ViewModelProviders.of((FragmentActivity) activity).get(C14QX.class)).a;
        if (c14qw != null && (i2 = c14qw.LIZIZ) != -1 && i == i2 && c14qw.LIZ != null) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    c14qw.LIZ.onPermissionDenied();
                    return;
                }
            }
            c14qw.LIZ.onPermissionGranted();
        }
    }
}

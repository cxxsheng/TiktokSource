package com.ss.android.download.api.runtime;

import X.C0KY8;
import android.app.Activity;
import android.content.Context;
import java.util.List;

/* loaded from: classes35.dex */
public interface IAdPermissionProvider {
    boolean hasPermissions(Context context, List<String> list);

    void onRequestPermissionsResult(Activity activity, int i, List<String> list, int[] iArr);

    boolean requestPermission(Activity activity, List<String> list, C0KY8 c0ky8);
}

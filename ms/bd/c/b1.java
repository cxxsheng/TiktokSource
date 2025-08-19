package ms.bd.c;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes3.dex */
public final class b1 {
    public final Context a;

    public b1(Context context) {
        this.a = context;
    }

    public static ContentProviderClient ms_bd_c_b1_297054635_android_content_ContentResolver_acquireContentProviderClient(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240016, contentResolver)) {
            return contentResolver.acquireContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240016, contentResolver, objArr)) {
            return contentResolver.acquireContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(297054635);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240016, "android/content/ContentResolver", "acquireContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(240016, "android/content/ContentResolver", "acquireContentProviderClient", contentResolver, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (ContentProviderClient) resultPreInvoke.getReturnValue();
        }
        ContentProviderClient contentProviderClientAcquireContentProviderClient = contentResolver.acquireContentProviderClient(uri);
        heliosApiHook.postInvoke(240016, "android/content/ContentResolver", "acquireContentProviderClient", contentResolver, objArr, contentProviderClientAcquireContentProviderClient, extraInfo, true);
        return contentProviderClientAcquireContentProviderClient;
    }

    public final String a() throws RemoteException {
        boolean z;
        Bundle bundleCall;
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        try {
            ContentProviderClient contentProviderClientMs_bd_c_b1_297054635_android_content_ContentResolver_acquireContentProviderClient = ms_bd_c_b1_297054635_android_content_ContentResolver_acquireContentProviderClient(this.a.getContentResolver(), Uri.parse((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "181013", new byte[]{35, 53, 76, 80, 11, 42, 38, 67, 47, 47, 35, 52, 12, 74, 27, 38, 59, 24, 46, 105, 36, 63, 76, 80, 7, 48, 43, 86, 105, 100, 37, 52, 86, 77, 26, 61})));
            bundleCall = contentProviderClientMs_bd_c_b1_297054635_android_content_ContentResolver_acquireContentProviderClient.call((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "0bb205", new byte[]{38, 101, 5, 105, 46, 11, 23}), null, null);
            if (i >= 24) {
                contentProviderClientMs_bd_c_b1_297054635_android_content_ContentResolver_acquireContentProviderClient.close();
            } else {
                contentProviderClientMs_bd_c_b1_297054635_android_content_ContentResolver_acquireContentProviderClient.release();
            }
        } catch (Exception unused) {
        }
        if (bundleCall == null) {
            return null;
        }
        if (bundleCall.getInt((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "fdb9a5", new byte[]{116, 105, 21, 72}), -1) == 0) {
            return bundleCall.getString((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "30bfca", new byte[]{43, 54}));
        }
        bundleCall.getString((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b41e43", new byte[]{126, 51, 81, 2, 10, 35, 100}));
        return null;
    }
}

package com.vivo.push;

import android.content.ComponentName;
import android.os.Bundle;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes43.dex */
public final class d {
    public Bundle a;
    public String b;
    public String c;

    public static String com_vivo_push_d_741982532_android_content_ComponentName_getPackageName(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(741982532);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public final String a() {
        return this.b;
    }

    public final Bundle b() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.vivo.push.d a(android.content.Intent r6) {
        /*
            java.lang.String r5 = "BundleWapper"
            r4 = 0
            if (r6 != 0) goto Lb
            java.lang.String r0 = "create error : intent is null"
            com.vivo.push.util.t.a(r5, r0)
            return r4
        Lb:
            android.os.Bundle r3 = r6.getExtras()
            if (r3 == 0) goto L52
            java.lang.String r0 = "client_pkgname"
            java.lang.String r2 = r3.getString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L52
        L1d:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L28
            java.lang.String r0 = "create warning: pkgName is null"
            com.vivo.push.util.t.b(r5, r0)
        L28:
            java.lang.String r1 = r6.getPackage()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L4c
            android.content.ComponentName r0 = r6.getComponent()
            if (r0 == 0) goto L40
            android.content.ComponentName r0 = r6.getComponent()
            java.lang.String r4 = com_vivo_push_d_741982532_android_content_ComponentName_getPackageName(r0)
        L40:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L4b
            java.lang.String r0 = "create warning: targetPkgName is null"
            com.vivo.push.util.t.b(r5, r0)
        L4b:
            r1 = r4
        L4c:
            com.vivo.push.d r0 = new com.vivo.push.d
            r0.<init>(r2, r1, r3)
            return r0
        L52:
            r2 = r4
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.d.a(android.content.Intent):com.vivo.push.d");
    }

    public final String a(String str) {
        Bundle bundle = this.a;
        if (bundle == null) {
            return null;
        }
        return bundle.getString(str);
    }

    public final ArrayList<String> c(String str) {
        Bundle bundle = this.a;
        if (bundle == null) {
            return null;
        }
        return bundle.getStringArrayList(str);
    }

    public final Serializable d(String str) {
        Bundle bundle = this.a;
        if (bundle == null) {
            return null;
        }
        return bundle.getSerializable(str);
    }

    public final boolean e(String str) {
        Bundle bundle = this.a;
        if (bundle == null) {
            return false;
        }
        return bundle.getBoolean(str, false);
    }

    public final byte[] b(String str) {
        Bundle bundle = this.a;
        if (bundle == null) {
            return null;
        }
        return bundle.getByteArray(str);
    }

    public final long b(String str, long j) {
        Bundle bundle = this.a;
        if (bundle == null) {
            return j;
        }
        return bundle.getLong(str, j);
    }

    public final void a(String str, boolean z) {
        if (this.a == null) {
            this.a = new Bundle();
        }
        this.a.putBoolean(str, z);
    }

    public final int b(String str, int i) {
        Bundle bundle = this.a;
        if (bundle == null) {
            return i;
        }
        return bundle.getInt(str, i);
    }

    public final void a(String str, String str2) {
        if (this.a == null) {
            this.a = new Bundle();
        }
        this.a.putString(str, str2);
    }

    public final void a(String str, byte[] bArr) {
        if (this.a == null) {
            this.a = new Bundle();
        }
        this.a.putByteArray(str, bArr);
    }

    public final void a(String str, int i) {
        if (this.a == null) {
            this.a = new Bundle();
        }
        this.a.putInt(str, i);
    }

    public final void a(String str, ArrayList<String> arrayList) {
        if (this.a == null) {
            this.a = new Bundle();
        }
        this.a.putStringArrayList(str, arrayList);
    }

    public final void a(String str, Serializable serializable) {
        if (this.a == null) {
            this.a = new Bundle();
        }
        this.a.putSerializable(str, serializable);
    }

    public final void a(String str, long j) {
        if (this.a == null) {
            this.a = new Bundle();
        }
        this.a.putLong(str, j);
    }

    public d(String str, String str2, Bundle bundle) {
        this.b = str;
        this.c = str2;
        this.a = bundle;
    }
}

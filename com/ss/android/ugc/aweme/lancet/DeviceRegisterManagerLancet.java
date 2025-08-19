package com.ss.android.ugc.aweme.lancet;

import X.C0I8S;
import X.C21658919iq;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import me.ele.lancet.base.Origin;

/* loaded from: classes41.dex */
public class DeviceRegisterManagerLancet {
    public static volatile boolean hadInit;

    public static String getIid() {
        Application application;
        if (!hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("install_id", "");
        }
        return (String) Origin.call();
    }

    public static String getInstallId() {
        Application application;
        if (!hadInit && (application = ApplicationHolder.getApplication()) != null) {
            return KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("install_id", "");
        }
        return (String) Origin.call();
    }

    public static void init(Context context, C21658919iq c21658919iq) {
        Origin.callVoid();
        hadInit = true;
    }

    public static void init(Context context, boolean z, boolean z2) {
        Origin.callVoid();
        hadInit = true;
    }
}

package com.xiaomi.push;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes3.dex */
public class dd implements Application.ActivityLifecycleCallbacks {
    public Context a;

    /* renamed from: a, reason: collision with other field name */
    public String f358a;
    public String b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    private void a(String str) {
        gm gmVar = new gm();
        gmVar.a(str);
        gmVar.a(System.currentTimeMillis());
        gmVar.a(gg.ActivityActiveTimeStamp);
        dk.a(this.a, gmVar);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (TextUtils.isEmpty(this.b)) {
            this.b = activity.getLocalClassName();
        }
        this.f358a = String.valueOf(System.currentTimeMillis() / 1000);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (!TextUtils.isEmpty(this.f358a) && !TextUtils.isEmpty(localClassName)) {
            this.b = "";
            if (!TextUtils.isEmpty("") && !TextUtils.equals(this.b, localClassName)) {
                this.f358a = "";
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a.getPackageName());
            sb.append("|");
            sb.append(localClassName);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(this.f358a);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(String.valueOf(System.currentTimeMillis() / 1000));
            a(StringBuilderCache.release(sb));
            this.f358a = "";
            this.b = "";
        }
    }

    public dd(Context context, String str) {
        this.a = context;
        this.f358a = str;
    }
}

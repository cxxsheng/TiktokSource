package com.ss.android.ugc.aweme.cloudcontrol;

import X.C0HSR;
import X.C709802j7;
import Y.ACListenerS67S1100000_3;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;

/* loaded from: classes13.dex */
public class CloudControlActivityLifeCycle implements LifecycleAutoRegisterCallback {
    public static boolean isColdStartShow = false;
    public static boolean isFirstOpen = true;
    public static boolean isToForeground;
    public int mActivityCount;

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ int getPriority() {
        return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ void onAppEnterBackGround(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterBackGround(this, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public final /* synthetic */ void onAppEnterForeground(Activity activity) {
        LifecycleAutoRegisterCallback.CC.$default$onAppEnterForeground(this, activity);
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
    public boolean isEnable() {
        return C709802j7.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = this.mActivityCount - 1;
        this.mActivityCount = i;
        if (i == 0) {
            MonitorUtils.setIsBackGround(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.mActivityCount == 0) {
            isToForeground = true;
            MonitorUtils.setIsBackGround(false);
        }
        this.mActivityCount++;
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        int i;
        if (isToForeground) {
            SharedPreferences sharedPreferences = C0HSR.LIZ;
            String string = sharedPreferences.getString("message", null);
            String string2 = sharedPreferences.getString("uri", null);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && (i = sharedPreferences.getInt("version", -1)) != -1 && i != AppContextManager.INSTANCE.getUpdateVersionCode() && System.currentTimeMillis() < sharedPreferences.getLong("time-end", 0L)) {
                if (isColdStartShow || !C0HSR.LIZIZ.booleanValue()) {
                    ACListenerS67S1100000_3 aCListenerS67S1100000_3 = new ACListenerS67S1100000_3(activity, string2, 1);
                    AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                    builder.setTitle(R.string.__res_0x7f11b52d);
                    builder.setMessage(string);
                    builder.setPositiveButton(R.string.__res_0x7f114fd2, aCListenerS67S1100000_3);
                    builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                    builder.show();
                    C0HSR.LIZIZ = Boolean.TRUE;
                }
            } else if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                sharedPreferences.edit().clear().apply();
            }
            isColdStartShow = false;
            isToForeground = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (isFirstOpen) {
            isFirstOpen = false;
            isColdStartShow = true;
        }
    }
}

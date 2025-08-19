package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C802800VUl;
import X.C802810VUm;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.impl.AppUpdateService;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode;
import com.ss.android.ugc.aweme.main.service.IAppUpdateService;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public final class ForceUpdateNode extends ChainNode implements Application.ActivityLifecycleCallbacks {
    public static volatile ForceUpdateNode instance;
    public WeakReference<Activity> mActivityRef;
    public AlertDialog mForeUpdateDialog;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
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

    private boolean canShowUpdateDialog() {
        WeakReference<Activity> weakReference = this.mActivityRef;
        if (weakReference == null) {
            return false;
        }
        Activity activity = weakReference.get();
        if (!(activity instanceof AbsActivity) || !((AbsActivity) activity).isActive()) {
            return false;
        }
        AlertDialog alertDialog = this.mForeUpdateDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onForceAppUpdate$0(AlertDialog alertDialog) {
        this.mForeUpdateDialog = alertDialog;
        return Unit.INSTANCE;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.mActivityRef = new WeakReference<>(activity);
    }

    public static ForceUpdateNode inst(ChainNode chainNode) {
        if (instance == null) {
            synchronized (ForceUpdateNode.class) {
                if (instance == null) {
                    instance = new ForceUpdateNode(chainNode);
                }
            }
        }
        return instance;
    }

    private void onForceAppUpdate(String str) {
        IAppUpdateService iAppUpdateServiceLIZ = AppUpdateService.LIZ();
        if (iAppUpdateServiceLIZ == null) {
            return;
        }
        iAppUpdateServiceLIZ.onForceAppUpdate(str, this.mActivityRef.get(), this.mForeUpdateDialog, new Function1() { // from class: X.0VUn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.a.lambda$onForceAppUpdate$0((AlertDialog) obj);
            }
        });
    }

    public ForceUpdateNode(ChainNode chainNode) {
        super(chainNode);
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() != null) {
            this.mActivityRef = new WeakReference<>(appMonitor.getCurrentActivity());
        }
    }

    @Override // com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode
    public ChainNode.Result doSelf(C802800VUl c802800VUl, Request request, SsResponse ssResponse) {
        if (canShowUpdateDialog()) {
            C802810VUm c802810VUm = c802800VUl.LIZ;
            if (c802810VUm.LIZ == 10 && !TextUtils.isEmpty(c802810VUm.LIZIZ)) {
                onForceAppUpdate(c802800VUl.LIZ.LIZIZ);
                return new ChainNode.Result(true, false);
            }
        }
        return ChainManager.IGNORE_RESULT;
    }
}

package com.ss.android.ugc.aweme.kiwi.presenter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.ViewModelStoreOwnerDelegate;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class QContext {
    public Fragment fragment;
    public QUIManager uiManager;
    public final View view;

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final <T extends FragmentActivity> T activity() {
        Context context = this.view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.kiwi.presenter.QContext.activity");
        return (T) context;
    }

    public final <T extends Activity> T activityNullable() {
        Context context = this.view.getContext();
        if (context instanceof Activity) {
            return (T) context;
        }
        return null;
    }

    public final Context appContext() {
        Context applicationContext = this.view.getContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    public final Context context() {
        Context context = this.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final QUIManager getUiManager() {
        QUIManager qUIManager = this.uiManager;
        if (qUIManager != null) {
            return qUIManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiManager");
        return null;
    }

    public final QUIManager getUiManagerSafely() {
        if (this.uiManager != null) {
            return getUiManager();
        }
        return null;
    }

    public final LifecycleOwner lifecycleOwner() {
        Fragment fragment = this.fragment;
        if (fragment == null) {
            return activity();
        }
        return fragment;
    }

    public final void setFragment(Fragment fragment) {
        this.fragment = fragment;
    }

    public final void setUiManager(QUIManager qUIManager) {
        Intrinsics.checkNotNullParameter(qUIManager, "<set-?>");
        this.uiManager = qUIManager;
    }

    public QContext(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    public final <T extends QViewModel> T vmOfActivity(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object context = this.view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
        return (T) new ViewModelProvider(activity(), ((QViewModelOwner) context).getFactory()).get(clazz);
    }

    public final <T extends QViewModel> T vmOfFragment(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ActivityResultCaller activityResultCaller = this.fragment;
        Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
        Fragment fragment = this.fragment;
        Intrinsics.checkNotNull(fragment);
        return (T) new ViewModelProvider(fragment, ((QViewModelOwner) activityResultCaller).getFactory()).get(clazz);
    }

    public final <T extends QViewModel> T vmOfManager(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            return (T) new ViewModelProvider(getUiManager().getVmStoreOwner$kiwi_release()).get(clazz);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kiw.pre.qc", "vmofman", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends QViewModel> T vmOfFragment(Class<T> clazz, Fragment fragment) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (T) new ViewModelProvider(fragment, ((QViewModelOwner) fragment).getFactory()).get(clazz);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends QViewModel> T asyncVmOfFragment(Class<T> clazz, Fragment fragment) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        try {
            return (T) new ViewModelProvider(fragment, ((QViewModelOwner) fragment).getFactory()).get(clazz);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.pre.qc", "asvmoffr", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return null;
        }
    }

    public final <T extends QViewModel> T vmOfManager(Class<T> clazz, ViewModelProvider.Factory factory) {
        ViewModelStoreOwnerDelegate vmStoreOwner$kiwi_release;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(factory, "factory");
        try {
            QUIManager uiManager = getUiManager();
            if (uiManager == null || (vmStoreOwner$kiwi_release = uiManager.getVmStoreOwner$kiwi_release()) == null) {
                return null;
            }
            return (T) new ViewModelProvider(vmStoreOwner$kiwi_release, factory).get(clazz);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.kiw.pre.qc", "vmofman", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final <T extends QViewModel> T vmOfFragment(Class<T> clazz, Fragment fragment, ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (T) new ViewModelProvider(fragment, factory).get(clazz);
    }
}

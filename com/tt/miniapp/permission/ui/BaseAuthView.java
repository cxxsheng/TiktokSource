package com.tt.miniapp.permission.ui;

import android.app.Activity;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewEventListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class BaseAuthView {
    public static final Companion Companion = new Companion();
    public final Activity activity;
    public final BdpAppContext appContext;
    public AuthViewEventListener mEventListener;
    public AppAuthResultListener mResultListener;
    public final AuthViewProperty property;

    public static final class Companion {
    }

    public abstract void setAllow();

    public abstract void setCancel();

    public final AuthViewEventListener getMEventListener() {
        return this.mEventListener;
    }

    public final AppAuthResultListener getMResultListener() {
        return this.mResultListener;
    }

    public final void setMEventListener(AuthViewEventListener authViewEventListener) {
        this.mEventListener = authViewEventListener;
    }

    public final void setMResultListener(AppAuthResultListener appAuthResultListener) {
        this.mResultListener = appAuthResultListener;
    }

    public final void setEventListener(AuthViewEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mEventListener = listener;
    }

    public final void setResultListener(AppAuthResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mResultListener = listener;
    }

    public BaseAuthView(BdpAppContext appContext, Activity activity, AuthViewProperty property) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        this.appContext = appContext;
        this.activity = activity;
        this.property = property;
    }
}

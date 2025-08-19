package com.ss.android.ugc.aweme.property.performance;

import X.C0R1H;
import X.InterfaceC690560Qw7;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BrightnessChangeObserver extends ContentObserver implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public AsyncContext _async_context;
    public final FragmentActivity a;
    public int b;
    public final C0R1H c;
    public final ShortVideoContext d;
    public boolean e;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            super.onChange(z);
            CreativeMonitorExperiment.LJII("tool_perf_brightness_change", new ALambdaS900S0100000_16(this, 346));
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (!this.e) {
            this.e = true;
            this.a.getLifecycle().removeObserver(this);
            ContentResolver contentResolver = this.a.getContentResolver();
            if (!HeliosOptimize.shouldSkip(100601, contentResolver)) {
                Object[] objArr = {this};
                if (!HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
                    extraInfo.setHashTokenValue(1421417434);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            contentResolver.unregisterContentObserver(this);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        ContentResolver contentResolver = this.a.getContentResolver();
        Uri uriFor = Settings.System.getUriFor("screen_brightness");
        CallbackContextCarrier.captureAndSet(this);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uriFor, Boolean.TRUE, this};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(852136395);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uriFor, true, this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        ContentResolver contentResolver = this.a.getContentResolver();
        if (!HeliosOptimize.shouldSkip(100601, contentResolver)) {
            Object[] objArr = {this};
            if (!HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(2075775458);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.unregisterContentObserver(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrightnessChangeObserver(FragmentActivity activity, int i, TransmitHandler handler, InterfaceC690560Qw7 cameraApi, ShortVideoContext shortVideoContext) {
        super(handler);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = activity;
        this.b = i;
        this.c = cameraApi;
        this.d = shortVideoContext;
        activity.getLifecycle().addObserver(this);
    }
}

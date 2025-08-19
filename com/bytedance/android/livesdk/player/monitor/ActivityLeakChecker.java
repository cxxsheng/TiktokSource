package com.bytedance.android.livesdk.player.monitor;

import X.C903550ZPy;
import X.C905720ZYh;
import X.C915110ZoQ;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.monitor.ActivityLeakChecker;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ActivityLeakChecker {
    public final WeakReference<LivePlayerClient> LIZ;
    public final Map<Integer, LifecycleObserver> LIZIZ;

    public ActivityLeakChecker(WeakReference<LivePlayerClient> client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = client;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZIZ(Context context) {
        String identifier;
        if (context instanceof AppCompatActivity) {
            ComponentActivity componentActivity = (ComponentActivity) context;
            if (this.LIZIZ.containsKey(Integer.valueOf(componentActivity.hashCode()))) {
                return;
            }
            C915110ZoQ c915110ZoQ = C915110ZoQ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewContextUpdate: ");
            sb.append(context);
            sb.append(' ');
            sb.append(componentActivity.hashCode());
            sb.append(' ');
            LivePlayerClient livePlayerClient = this.LIZ.get();
            if (livePlayerClient != null) {
                identifier = livePlayerClient.getIdentifier();
            } else {
                identifier = null;
            }
            sb.append(identifier);
            c915110ZoQ.i("ActivityLeakChecker", StringBuilderCache.release(sb));
            final WeakReference weakReference = new WeakReference(context);
            ByteXGenericLifecycleObserver byteXGenericLifecycleObserver = new ByteXGenericLifecycleObserver(weakReference, this) { // from class: X.0JlQ
                public final WeakReference<AppCompatActivity> a;
                public final /* synthetic */ ActivityLeakChecker b;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    AppCompatActivity appCompatActivity = this.a.get();
                    if (appCompatActivity != null) {
                        ActivityLeakChecker activityLeakChecker = this.b;
                        activityLeakChecker.LIZIZ.remove(Integer.valueOf(appCompatActivity.hashCode()));
                        activityLeakChecker.LIZ(appCompatActivity, true);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "activity");
                    this.b = this;
                    this.a = weakReference;
                }
            };
            this.LIZIZ.put(Integer.valueOf(componentActivity.hashCode()), byteXGenericLifecycleObserver);
            componentActivity.getLifecycle().addObserver(byteXGenericLifecycleObserver);
        }
    }

    public final void LIZ(Activity activity, boolean z) {
        Context context;
        String identifier;
        C905720ZYh livePlayerLogger$live_player_impl_release;
        LivePlayerExceptionLogger livePlayerExceptionLogger;
        IRenderView renderView;
        View selfView;
        C915110ZoQ c915110ZoQ = C915110ZoQ.LIZ;
        c915110ZoQ.i("ActivityLeakChecker", "checkActivityLeak:");
        LivePlayerClient livePlayerClient = this.LIZ.get();
        String identifier2 = null;
        if (livePlayerClient != null && (renderView = livePlayerClient.getRenderView()) != null && (selfView = renderView.getSelfView()) != null) {
            context = selfView.getContext();
        } else {
            context = null;
        }
        if (Intrinsics.areEqual(context, activity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkActivityLeak: ");
            sb.append(z);
            sb.append(' ');
            LivePlayerClient livePlayerClient2 = this.LIZ.get();
            if (livePlayerClient2 != null) {
                identifier = livePlayerClient2.getIdentifier();
            } else {
                identifier = null;
            }
            sb.append(identifier);
            c915110ZoQ.i("ActivityLeakChecker", StringBuilderCache.release(sb));
            if (z) {
                C903550ZPy.LJ(2000L, false, false, new ALambdaS537S0200000_12(new WeakReference(activity), (WeakReference<Activity>) this, (ActivityLeakChecker) 6), 6);
                return;
            }
            LivePlayerClient livePlayerClient3 = this.LIZ.get();
            if (livePlayerClient3 != null && (livePlayerLogger$live_player_impl_release = livePlayerClient3.getLivePlayerLogger$live_player_impl_release()) != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release.LIZLLL) != null) {
                livePlayerExceptionLogger.LIZLLL("leak_activity", "view_reference", null);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("view_reference: ");
            sb2.append(activity);
            sb2.append(' ');
            LivePlayerClient livePlayerClient4 = this.LIZ.get();
            if (livePlayerClient4 != null) {
                identifier2 = livePlayerClient4.getIdentifier();
            }
            sb2.append(identifier2);
            c915110ZoQ.i("ActivityLeakChecker", StringBuilderCache.release(sb2));
        }
    }
}

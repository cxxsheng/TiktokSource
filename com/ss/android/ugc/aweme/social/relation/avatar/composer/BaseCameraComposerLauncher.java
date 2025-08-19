package com.ss.android.ugc.aweme.social.relation.avatar.composer;

import X.C536370Ku0;
import X.C536390Ku2;
import X.C536460Ku9;
import X.C536470KuA;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.ttm.player.MediaPlayer;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public abstract class BaseCameraComposerLauncher implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final String b;
    public final String c;
    public Function1<? super C536370Ku0, Unit> d;
    public boolean e;
    public LifecycleOwner f;
    public final C536470KuA g;
    public final Lazy h;

    public abstract IFlowResultCallback LIZ();

    public abstract void LIZIZ(Activity activity, IComposerService iComposerService);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        LIZLLL("onDestroy");
    }

    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append('_');
        sb.append(((Number) this.h.getValue()).intValue());
        sb.append(", ");
        sb.append(msg);
        C536390Ku2.LIZ(StringBuilderCache.release(sb));
    }

    public void LIZLLL(String scene) {
        Lifecycle lifecycle;
        IComposerService iComposerServiceComposerService;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release ");
        sb.append(scene);
        LIZJ(StringBuilderCache.release(sb));
        this.e = false;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iComposerServiceComposerService = orNull.composerService()) != null) {
            Set<String> set = C536460Ku9.LIZ;
            C536460Ku9.LIZ(iComposerServiceComposerService, this.c);
        }
        this.a.getLifecycle().removeObserver(this);
        LifecycleOwner lifecycleOwner = this.f;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.g);
        }
        this.f = null;
    }

    public final void LJ(FragmentActivity fragmentActivity) {
        boolean z;
        Lifecycle lifecycle;
        if (!Intrinsics.areEqual(fragmentActivity, this.f)) {
            LifecycleOwner lifecycleOwner = this.f;
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this.g);
            }
            z = true;
        } else {
            z = false;
        }
        if (fragmentActivity != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("other lifecycle  ");
            sb.append(fragmentActivity.getClass().getSimpleName());
            sb.append(" addObserver, lifeChange=");
            sb.append(z);
            LIZJ(StringBuilderCache.release(sb));
            fragmentActivity.getLifecycle().addObserver(this.g);
        }
        this.f = fragmentActivity;
    }

    public final void LJFF(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraComposer start, hasObserve=");
        sb.append(this.e);
        LIZJ(StringBuilderCache.release(sb));
        if (activity == null) {
            return;
        }
        if (!this.e) {
            this.e = true;
            this.a.getLifecycle().addObserver(this);
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(activity, this, 306)).onFailure(new ALambdaS896S0100000_12(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0KuA] */
    public BaseCameraComposerLauncher(LifecycleOwner lifecycleOwner, String chooserName, String flowCallbackTag) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(chooserName, "chooserName");
        Intrinsics.checkNotNullParameter(flowCallbackTag, "flowCallbackTag");
        this.a = lifecycleOwner;
        this.b = chooserName;
        this.c = flowCallbackTag;
        this.g = new ByteXGenericLifecycleObserver() { // from class: X.0KuA
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            private final void onDestroy() {
                this.a.LIZLLL("otherPage_onDestroy");
            }
        };
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 320));
    }
}

package com.ss.android.ugc.aweme.feed.danmaku.ultra.async;

import X.RunnableC393280FNj;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class DanmakuSurfaceViewRenderAdapter$subscribeLifecycle$1 implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ DanmakuSurfaceViewRenderAdapter a;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public DanmakuSurfaceViewRenderAdapter$subscribeLifecycle$1(DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapter) {
        this.a = danmakuSurfaceViewRenderAdapter;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a.LJIIIIZZ(true);
        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapter = this.a;
        DanmakuContext danmakuContext = danmakuSurfaceViewRenderAdapter.c;
        if (danmakuContext == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuSurfaceViewRenderAdapter$subscribeLifecycle$1$onResume$$inlined$runOnDriverThread$1(null, danmakuSurfaceViewRenderAdapter), 2, null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (!this.a.g) {
            return;
        }
        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapter = this.a;
        QmiHandler.removeCallbacks2(danmakuSurfaceViewRenderAdapter.B, new RunnableC393280FNj(danmakuSurfaceViewRenderAdapter.h));
        this.a.LJIIIIZZ(false);
        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapter2 = this.a;
        DanmakuContext danmakuContext = danmakuSurfaceViewRenderAdapter2.c;
        if (danmakuContext == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuSurfaceViewRenderAdapter$subscribeLifecycle$1$onPause$$inlined$runOnDriverThread$1(null, danmakuSurfaceViewRenderAdapter2), 2, null);
    }
}

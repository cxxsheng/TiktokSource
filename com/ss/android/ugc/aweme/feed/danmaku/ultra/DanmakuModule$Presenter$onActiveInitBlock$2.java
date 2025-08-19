package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import X.C01AD;
import X.C0XAI;
import X.C171500eU;
import X.C171600eV;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent;
import com.bytedance.common.ultra.danmaku.view.DanmakuFunctorView;
import com.bytedance.common.ultra.danmaku.view.DanmakuTextureView;
import com.bytedance.common.ultra.danmaku.view.DanmakuView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.skity.adapter.SwapChainMode;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuTextureViewAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuUltraSurfaceViewAB;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuSurfaceViewCompat;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule$Presenter$onActiveInitBlock$2", f = "DanmakuModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class DanmakuModule$Presenter$onActiveInitBlock$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DanmakuModule this$0;
    public final /* synthetic */ DanmakuModule.Presenter this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuModule$Presenter$onActiveInitBlock$2(DanmakuModule danmakuModule, DanmakuModule.Presenter presenter, Continuation<? super DanmakuModule$Presenter$onActiveInitBlock$2> continuation) {
        super(2, continuation);
        this.this$0 = danmakuModule;
        this.this$1 = presenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuModule$Presenter$onActiveInitBlock$2(this.this$0, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.bytedance.common.ultra.danmaku.view.DanmakuView] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent] */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.bytedance.common.ultra.danmaku.view.DanmakuTextureView] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String eventType;
        SwapChainMode swapChainMode;
        DanmakuFunctorView danmakuFunctorView;
        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapterLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FrameLayout frameLayout = this.this$0.d;
            FrameLayout frameLayout2 = null;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                frameLayout = null;
            }
            Context context = frameLayout.getContext();
            DanmakuModule danmakuModule = this.this$0;
            Space space = new Space(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space, new ViewGroup.LayoutParams(0, 0));
            danmakuModule.c = space;
            Space space2 = this.this$0.c;
            if (space2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorView");
                space2 = null;
            }
            space2.setId(R.id.fm__res_0x7f0a28c6);
            SceneContextHookUtil.setViewInvokePoint(space2, "com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule$Presenter$onActiveInitBlock$2.invokeSuspend()");
            FrameLayout frameLayout3 = this.this$0.d;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                frameLayout3 = null;
            }
            Space space3 = this.this$0.c;
            if (space3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorView");
                space3 = null;
            }
            frameLayout3.addView(space3);
            DanmakuModule danmakuModule2 = this.this$0;
            int i = C01AD.LIZ;
            C0XAI c0xai = this.this$1.q;
            if (c0xai != null) {
                eventType = c0xai.getEventType();
            } else {
                eventType = null;
            }
            int i2 = C01AD.LIZ;
            boolean z = true;
            if (i2 == 2 || (i2 == 1 && TextUtils.equals(eventType, "homepage_hot"))) {
                try {
                    boolean z2 = C171500eU.LIZ;
                    boolean z3 = C171500eU.LIZ;
                    boolean z4 = C171600eV.LIZ;
                    if (C171600eV.LIZ) {
                        swapChainMode = SwapChainMode.Block;
                    } else {
                        swapChainMode = SwapChainMode.NoBlock;
                    }
                    Context context2 = this.this$1.getView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    if (!z3) {
                        z = false;
                    }
                    danmakuFunctorView = new DanmakuFunctorView(context2, null, z, swapChainMode);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ul.DanmakuModule$Presenter$onActiveInitBlock$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                danmakuFunctorView = null;
            }
            danmakuModule2.f = danmakuFunctorView;
            DanmakuFunctorView danmakuFunctorView2 = this.this$0.f;
            DanmakuFunctorView danmakuView = danmakuFunctorView2;
            if (danmakuFunctorView2 == null) {
                Lazy lazy = DanmakuTextureViewAB.LIZ;
                if (((Boolean) DanmakuTextureViewAB.LIZ.getValue()).booleanValue()) {
                    Intrinsics.checkNotNull(context);
                    danmakuView = new DanmakuTextureView(context);
                } else {
                    this.this$1.getClass();
                    if (DanmakuUltraSurfaceViewAB.LIZ()) {
                        Intrinsics.checkNotNull(context);
                        ?? danmakuAsyncRenderParent = new DanmakuAsyncRenderParent(context);
                        DanmakuModule.Presenter presenter = this.this$1;
                        DanmakuSurfaceViewCompat danmakuSurfaceViewCompat = presenter.v;
                        if (danmakuSurfaceViewCompat != null) {
                            danmakuSurfaceViewRenderAdapterLIZ = danmakuSurfaceViewCompat.LIZ();
                        } else {
                            danmakuSurfaceViewRenderAdapterLIZ = null;
                        }
                        danmakuAsyncRenderParent.setAsyncRenderAdapter(danmakuSurfaceViewRenderAdapterLIZ);
                        presenter.w = danmakuAsyncRenderParent;
                        danmakuView = danmakuAsyncRenderParent;
                    } else {
                        Intrinsics.checkNotNull(context);
                        danmakuView = new DanmakuView(context, null, 0);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(danmakuView, new FrameLayout.LayoutParams(-1, 0, 48));
            FrameLayout frameLayout4 = this.this$0.d;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
            } else {
                frameLayout2 = frameLayout4;
            }
            frameLayout2.addView(danmakuView);
            this.this$0.b = danmakuView;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

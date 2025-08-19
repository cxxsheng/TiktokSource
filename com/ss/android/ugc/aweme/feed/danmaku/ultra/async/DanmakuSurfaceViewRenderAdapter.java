package com.ss.android.ugc.aweme.feed.danmaku.ultra.async;

import X.C0FOI;
import X.C0XB4;
import X.C0XB8;
import X.C0XB9;
import X.C0XBA;
import X.C0XBD;
import X.C20179713qq;
import X.C848670XAw;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.render.IRender;
import com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.skity.adapter.SurfaceCanvasAdapter;
import com.bytedance.skity.graphics.BlendMode;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Paint;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSurfaceSkityOrNoAB;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter;
import com.ss.android.ugc.aweme.player.sdk.api.IJatoInterface;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import java.lang.reflect.Field;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes14.dex */
public final class DanmakuSurfaceViewRenderAdapter implements DanmakuAsyncRenderParent.AsyncRenderAdapter, SurfaceHolder.Callback {
    public volatile int A;
    public final TransmitHandler B;
    public boolean C;
    public final C0XBA D;
    public AsyncContext _async_context;
    public boolean a;
    public DanmakuContext c;
    public C0XB8 d;
    public volatile SurfaceCanvasAdapter e;
    public volatile SurfaceHolder f;
    public volatile C0FOI i;
    public volatile Region p;
    public volatile boolean q;
    public volatile boolean r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f9836t;
    public C0XB4 u;
    public Paint w;
    public Paint z;
    public final boolean b = ((Boolean) DanmakuSurfaceSkityOrNoAB.LIZ.getValue()).booleanValue();
    public volatile boolean g = true;
    public final Function0<Unit> h = new ALambdaS851S0100000_20(this, 370);
    public final Object j = new Object();
    public final Rect k = new Rect();
    public final Rect l = new Rect(0, 0, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);

    /* renamed from: m, reason: collision with root package name */
    public final Rect f9835m = new Rect();
    public volatile Rect n = new Rect(0, 0, 0, 0);
    public volatile Rect o = new Rect(0, 0, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(602));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(601));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(297));

    @Override // com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent.AsyncRenderAdapter
    public final void removeAsyncRenderView(FrameLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final android.graphics.Paint LJI() {
        return (android.graphics.Paint) this.x.getValue();
    }

    @Override // com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent.AsyncRenderAdapter
    public final KClass<?> canvasType() {
        Class cls;
        if (this.b) {
            cls = Canvas.class;
        } else {
            cls = android.graphics.Canvas.class;
        }
        return Reflection.getOrCreateKotlinClass(cls);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent.AsyncRenderAdapter
    public final void prepareRenderCanvas() {
        if (this.f == null) {
            ensureRenderView(1);
        }
    }

    public final void LJIIIZ() {
        final boolean z = false;
        if (!this.b ? this.f != null : this.e != null) {
            if (this.p == null) {
                z = true;
            }
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.B.post(new Runnable() { // from class: X.0XBB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapter = this.a;
                    danmakuSurfaceViewRenderAdapter.C = !z;
                    C0XB8 c0xb8 = danmakuSurfaceViewRenderAdapter.d;
                    if (c0xb8 != null) {
                        c0xb8.invalidate();
                    }
                }
            });
            return;
        }
        this.C = !z;
        C0XB8 c0xb8 = this.d;
        if (c0xb8 == null) {
            return;
        }
        c0xb8.invalidate();
    }

    public final void LIZ() {
        android.graphics.Canvas canvasLockCanvas;
        Canvas canvasLockCanvas2;
        synchronized (this.j) {
            IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
            if (logger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clearAndDrawBackground:useSkity=");
                sb.append(this.b);
                sb.append(",skityCanvas=");
                sb.append(this.e);
                IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_surface", StringBuilderCache.release(sb), true, null, 8, null);
            }
            if (this.b) {
                SurfaceCanvasAdapter surfaceCanvasAdapter = this.e;
                if (surfaceCanvasAdapter != null && (canvasLockCanvas2 = surfaceCanvasAdapter.lockCanvas()) != null) {
                    LJ(canvasLockCanvas2);
                    SurfaceCanvasAdapter surfaceCanvasAdapter2 = this.e;
                    if (surfaceCanvasAdapter2 != null) {
                        surfaceCanvasAdapter2.unLockAndPost(canvasLockCanvas2);
                    }
                }
            } else {
                SurfaceHolder surfaceHolder = this.f;
                if (surfaceHolder != null && (canvasLockCanvas = surfaceHolder.lockCanvas()) != null) {
                    LJFF(canvasLockCanvas);
                    surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0XBA] */
    public DanmakuSurfaceViewRenderAdapter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DanmakuSurfaceViewRenderAdapter_<init>_handler");
        this.B = transmitHandler;
        this.D = new C0XB9() { // from class: X.0XBA
            @Override // X.C0XB9
            public final void LIZ() {
                this.LIZ.LIZJ();
            }
        };
    }

    public final void LIZJ() {
        int[] iArr = C848670XAw.LIZ;
        C0XB8 c0xb8 = this.d;
        if (c0xb8 == null) {
            return;
        }
        C848670XAw.LIZIZ(c0xb8, this.f9835m, false);
        C0FOI c0foi = this.i;
        if (c0foi != null) {
            c0foi.LIZ(this.l);
        }
        Rect rect = this.n;
        Rect rect2 = this.f9835m;
        int i = rect2.bottom;
        Rect rect3 = this.l;
        int i2 = rect3.top;
        if (i <= i2) {
            Rect rect4 = new Rect(this.f9835m);
            LIZLLL(rect4, this);
            this.n = rect4;
            this.r = true;
            this.q = false;
            this.s = true;
            this.f9836t = true;
        } else if (rect2.top >= i2) {
            this.r = false;
            this.q = true;
            this.s = false;
            this.f9836t = false;
            Rect rect5 = new Rect(this.f9835m);
            LIZLLL(rect5, this);
            this.o = rect5;
        } else if (i <= rect3.bottom) {
            this.r = true;
            this.q = true;
            this.s = true;
            this.f9836t = false;
            Rect rect6 = this.f9835m;
            Rect rect7 = new Rect(rect6.left, this.l.top, rect6.right, rect6.bottom);
            LIZLLL(rect7, this);
            this.o = rect7;
            Rect rect8 = this.f9835m;
            Rect rect9 = new Rect(rect8.left, rect8.top, rect8.right, this.l.top);
            LIZLLL(rect9, this);
            this.n = rect9;
        } else {
            this.q = true;
            this.r = false;
            this.s = false;
            this.f9836t = false;
            Rect rect10 = new Rect(this.f9835m);
            LIZLLL(rect10, this);
            this.o = rect10;
            EnsureManager.ensureNotReachHere(new IllegalStateException("Video Rect is smaller than Danmaku Rect"));
        }
        if (rect.bottom < this.n.bottom && this.f != null) {
            this.p = new Region(new Rect(rect.left, rect.bottom, rect.right, this.n.bottom));
            LJIIIZ();
            IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
            if (logger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("expand region");
                sb.append(this.p);
                IDanmakuLog.DefaultImpls.v$default(logger, "danmaku_surface", StringBuilderCache.release(sb), null, 4, null);
            }
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent.AsyncRenderAdapter
    public final void setDanmakuContext(DanmakuContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
    }

    public final void LJIIIIZZ(boolean z) {
        C0XB4 c0xb4;
        if (this.g != z && (c0xb4 = this.u) != null) {
            c0xb4.LJFF = z;
            c0xb4.LIZ();
        }
        this.g = z;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter$surfaceDestroyed$1", f = "DanmakuSurfaceViewRenderAdapter.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter$surfaceDestroyed$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ SurfaceCanvasAdapter $pendingReleaseSkityAdapter;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SurfaceCanvasAdapter surfaceCanvasAdapter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pendingReleaseSkityAdapter = surfaceCanvasAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DanmakuSurfaceViewRenderAdapter.this.new AnonymousClass1(this.$pendingReleaseSkityAdapter, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter$surfaceDestroyed$1$1", f = "DanmakuSurfaceViewRenderAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.async.DanmakuSurfaceViewRenderAdapter$surfaceDestroyed$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ SurfaceCanvasAdapter $pendingReleaseSkityAdapter;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02461(SurfaceCanvasAdapter surfaceCanvasAdapter, Continuation<? super C02461> continuation) {
                super(2, continuation);
                this.$pendingReleaseSkityAdapter = surfaceCanvasAdapter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02461(this.$pendingReleaseSkityAdapter, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$pendingReleaseSkityAdapter.onSurfaceDestroyed();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope driverCoroutineScope;
            Job jobLaunch$default;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                DanmakuContext danmakuContext = DanmakuSurfaceViewRenderAdapter.this.c;
                if (danmakuContext == null || (driverCoroutineScope = danmakuContext.getDriverCoroutineScope()) == null || (jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(driverCoroutineScope, null, null, new C02461(this.$pendingReleaseSkityAdapter, null), 3, null)) == null) {
                    return null;
                }
                this.label = 1;
                if (jobLaunch$default.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void LJ(Canvas canvas) {
        if (this.q) {
            Rect rect = this.o;
            Paint paint = this.w;
            if (paint == null) {
                return;
            } else {
                canvas.drawRect(rect, paint);
            }
        }
        if (this.r) {
            Rect rect2 = this.n;
            Paint paint2 = this.z;
            if (paint2 == null) {
                return;
            }
            canvas.drawRect(rect2, paint2);
        }
    }

    public final void LJFF(android.graphics.Canvas canvas) {
        if (this.q) {
            canvas.drawRect(this.o, (android.graphics.Paint) this.v.getValue());
        }
        if (this.r) {
            canvas.drawRect(this.n, LJI());
        }
    }

    public final void LJII(int i) {
        synchronized (this.j) {
            if (this.b) {
                Paint paint = this.z;
                if (paint != null) {
                    paint.setColor(i);
                }
                this.A = i;
                LJI().setColor(i);
            } else {
                LJI().setColor(i);
            }
            C0XB8 c0xb8 = this.d;
            if (c0xb8 != null) {
                c0xb8.postInvalidate();
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        DanmakuGlobalConfig.Companion companion;
        SurfaceCanvasAdapter surfaceCanvasAdapter;
        Intrinsics.checkNotNullParameter(holder, "holder");
        synchronized (this.j) {
            this.f = null;
            companion = DanmakuGlobalConfig.Companion;
            IDanmakuLog logger = companion.getInstance().getLogger();
            if (logger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSurfaceDestroyed, done set surfaceholder null, surface=");
                sb.append(holder.getSurface());
                IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_surface", StringBuilderCache.release(sb), true, null, 8, null);
            }
            surfaceCanvasAdapter = this.e;
            if (surfaceCanvasAdapter != null) {
                this.e = null;
            } else {
                surfaceCanvasAdapter = null;
            }
        }
        LJIIIZ();
        if (surfaceCanvasAdapter != null) {
            BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(surfaceCanvasAdapter, null), 1, null);
        }
        IDanmakuLog logger2 = companion.getInstance().getLogger();
        if (logger2 != null) {
            IDanmakuLog.DefaultImpls.i$default(logger2, "danmaku_surface", "onSurfaceDestroyed:skityCanvas=" + surfaceCanvasAdapter, true, null, 8, null);
        }
    }

    public final void LIZIZ(SurfaceHolder holder) {
        int measuredWidth;
        int measuredHeight;
        Intrinsics.checkNotNullParameter(holder, "holder");
        synchronized (this.j) {
            this.f = holder;
            Rect rect = this.k;
            C0XB8 c0xb8 = this.d;
            if (c0xb8 != null) {
                measuredWidth = c0xb8.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            C0XB8 c0xb82 = this.d;
            if (c0xb82 != null) {
                measuredHeight = c0xb82.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            rect.set(0, 0, measuredWidth, measuredHeight);
        }
        LJIIIZ();
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSurfaceCreated:surface=");
            sb.append(holder.getSurface());
            sb.append(",useSkity=");
            sb.append(this.b);
            sb.append(",Canvas=");
            sb.append(this.e);
            IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_surface", StringBuilderCache.release(sb), true, null, 8, null);
        }
        DanmakuContext danmakuContext = this.c;
        if (danmakuContext == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuSurfaceViewRenderAdapter$surfaceCreated$$inlined$runOnDriverThread$1(null, this), 2, null);
    }

    @Override // com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent.AsyncRenderAdapter
    public final boolean ensureRenderView(int i) {
        Surface surface;
        Integer numValueOf;
        if (i > 0) {
            if (!this.a) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0X8x
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapter = this.a;
                        danmakuSurfaceViewRenderAdapter.a = true;
                        C0XB4 c0xb4 = danmakuSurfaceViewRenderAdapter.u;
                        if (c0xb4 != null) {
                            c0xb4.LIZLLL = true;
                            c0xb4.LIZ();
                        }
                    }
                });
            }
            if (this.e == null && this.b && this.f != null) {
                synchronized (this.j) {
                    SurfaceHolder surfaceHolder = this.f;
                    if (surfaceHolder == null || (surface = surfaceHolder.getSurface()) == null) {
                        return false;
                    }
                    IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
                    if (logger != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ensureRenderView:surface=");
                        sb.append(surface);
                        sb.append(",thread=");
                        sb.append(ThreadMethodProxy.currentThread().getName());
                        sb.append(",surface_view_visible=");
                        C0XB8 c0xb8 = this.d;
                        if (c0xb8 != null) {
                            numValueOf = Integer.valueOf(c0xb8.getVisibility());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_skity", StringBuilderCache.release(sb), false, null, 12, null);
                    }
                    SurfaceCanvasAdapter surfaceCanvasAdapter = new SurfaceCanvasAdapter();
                    surfaceCanvasAdapter.onSurfaceChanged(surface, this.k.width(), this.k.height());
                    this.e = surfaceCanvasAdapter;
                    Paint paint = this.w;
                    if (paint == null) {
                        paint = new Paint();
                        paint.setBlendMode(BlendMode.Clear);
                        paint.setColor(0);
                    }
                    this.w = paint;
                    Paint paint2 = this.z;
                    if (paint2 == null) {
                        paint2 = new Paint();
                        paint2.setBlendMode(BlendMode.Src);
                        paint2.setColor(this.A);
                    }
                    this.z = paint2;
                    LJIIIZ();
                    return true;
                }
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent.AsyncRenderAdapter
    public final void requestNextFrame(IRender iRender) {
        android.graphics.Canvas canvasLockCanvas;
        DanmakuContext danmakuContext;
        Canvas canvasLockCanvas2;
        DanmakuContext danmakuContext2;
        synchronized (this.j) {
            if (this.g) {
                if (this.b) {
                    SurfaceCanvasAdapter surfaceCanvasAdapter = this.e;
                    if (surfaceCanvasAdapter != null && (canvasLockCanvas2 = surfaceCanvasAdapter.lockCanvas()) != null) {
                        LJ(canvasLockCanvas2);
                        if (iRender != null) {
                            try {
                                iRender.render(canvasLockCanvas2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ul.asy.dan6", "renexfra", "java/lang/Exception", ProfileManager.VERSION);
                                DanmakuGlobalConfig.Companion.getInstance().getExceptionHandler().invoke("render exception", e);
                            }
                        }
                        SurfaceCanvasAdapter surfaceCanvasAdapter2 = this.e;
                        if (surfaceCanvasAdapter2 != null) {
                            surfaceCanvasAdapter2.unLockAndPost(canvasLockCanvas2);
                        }
                        if (this.p != null && (danmakuContext2 = this.c) != null) {
                            BuildersKt__Builders_commonKt.launch$default(danmakuContext2.getDriverCoroutineScope(), danmakuContext2.getDriverCoroutineContext().getImmediate(), null, new DanmakuSurfaceViewRenderAdapter$requestNextFrame$lambda$15$lambda$10$$inlined$runOnDriverThreadDelay$1(17L, null, this), 2, null);
                        }
                    }
                } else {
                    try {
                        SurfaceHolder surfaceHolder = this.f;
                        if (surfaceHolder != null && (canvasLockCanvas = surfaceHolder.lockCanvas()) != null) {
                            LJFF(canvasLockCanvas);
                            if (iRender != null) {
                                try {
                                    iRender.render(canvasLockCanvas);
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.dan.ul.asy.dan6", "renexfra", "java/lang/Exception", ProfileManager.VERSION);
                                    DanmakuGlobalConfig.Companion.getInstance().getExceptionHandler().invoke("render exception", e2);
                                }
                            }
                            surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                            if (this.p != null && (danmakuContext = this.c) != null) {
                                BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuSurfaceViewRenderAdapter$requestNextFrame$lambda$15$lambda$13$lambda$12$$inlined$runOnDriverThreadDelay$1(17L, null, this), 2, null);
                            }
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.dan.ul.asy.dan6", "renexfra", "java/lang/Exception", ProfileManager.VERSION);
                        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
                        if (logger != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("requestNextFrame, exception is thrown, e = ");
                            sb.append(e3);
                            IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_surface", StringBuilderCache.release(sb), true, null, 8, null);
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.view.DanmakuAsyncRenderParent.AsyncRenderAdapter
    public final void addAsyncRenderView(FrameLayout parent) throws IllegalAccessException, IllegalArgumentException {
        ViewParent parent2;
        ViewParent parent3;
        int i;
        IJatoInterface iJatoInterface;
        Intrinsics.checkNotNullParameter(parent, "parent");
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addAsyncRenderView:");
            sb.append(this);
            sb.append(",hasDanmaku=");
            sb.append(this.a);
            IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_surface", StringBuilderCache.release(sb), true, null, 8, null);
        }
        if (this.d == null) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C0XB8 c0xb8 = new C0XB8(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0xb8, new FrameLayout.LayoutParams(-1, -1));
            c0xb8.setZOrderMediaOverlay(true);
            SurfaceHolder holder = c0xb8.getHolder();
            CallbackContextCarrier.captureAndSet(this);
            holder.addCallback(this);
            c0xb8.getHolder().setFormat(-2);
            c0xb8.setLayoutCallback(this.D);
            this.u = new C0XB4(c0xb8);
            c0xb8.setBackgroundRenderer(new DanmakuSurfaceViewRenderAdapter$addAsyncRenderView$2$1(this));
            LJIIIZ();
            this.d = c0xb8;
            if (!Intrinsics.areEqual(C0XB8.class, SurfaceView.class)) {
                IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                if (iDanmakuServiceLIZ.h0()) {
                    if (PlayerSettingCenter.isProxyPositionChangeListenerOfSurfaceView() && Build.VERSION.SDK_INT == 29) {
                        new C20179713qq().LIZIZ(c0xb8);
                    }
                    if (PlayerSettingCenter.isFixAndroidNineCrashForSurfaceView() && (((i = Build.VERSION.SDK_INT) == 27 || i == 28) && (iJatoInterface = (IJatoInterface) InjectedConfigManager.getConfig(IJatoInterface.class)) != null && iJatoInterface.isJatoLibraryLoaded())) {
                        iJatoInterface.fixAndroid8and9CrashForSurfaceViewClass(C0XB8.class);
                    }
                }
                IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
                Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
                if (iDanmakuServiceLIZ2.t0() && Build.VERSION.SDK_INT == 30) {
                    try {
                        if (C0XBD.LIZ == null) {
                            C0XBD.LIZ = SurfaceView.class.getDeclaredField("mSurfaceLock");
                        }
                        ReentrantLock reentrantLock = new ReentrantLock(true);
                        Field field = C0XBD.LIZ;
                        if (field != null) {
                            field.set(c0xb8, reentrantLock);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ul.asy.SurfaceViewCrashFix", "adapt", "java/lang/Exception", ProfileManager.VERSION);
                        IDanmakuLog logger2 = DanmakuGlobalConfig.Companion.getInstance().getLogger();
                        if (logger2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("try to set fair lock to danmaku surface view, e = ");
                            sb2.append(e);
                            IDanmakuLog.DefaultImpls.i$default(logger2, "danmaku_surface", StringBuilderCache.release(sb2), true, null, 8, null);
                        }
                    }
                }
            } else {
                "surfaceView should be a child class of SurfaceView".toString();
                throw new IllegalArgumentException("surfaceView should be a child class of SurfaceView");
            }
        }
        C0XB8 c0xb82 = this.d;
        ViewParent viewParent = null;
        if (c0xb82 != null) {
            parent2 = c0xb82.getParent();
        } else {
            parent2 = null;
        }
        if (Intrinsics.areEqual(parent2, parent)) {
            return;
        }
        C0XB8 c0xb83 = this.d;
        if (c0xb83 != null && (parent3 = c0xb83.getParent()) != null) {
            if (parent3 instanceof ViewGroup) {
                viewParent = parent3;
            }
            ViewGroup viewGroup = (ViewGroup) viewParent;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.d);
            }
        }
        parent.addView(this.d, 0);
    }

    public static final void LIZLLL(Rect rect, DanmakuSurfaceViewRenderAdapter danmakuSurfaceViewRenderAdapter) {
        Rect rect2 = danmakuSurfaceViewRenderAdapter.f9835m;
        rect.offset(-rect2.left, -rect2.top);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.k.set(0, 0, i2, i3);
        DanmakuContext danmakuContext = this.c;
        if (danmakuContext != null) {
            BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuSurfaceViewRenderAdapter$surfaceChanged$$inlined$runOnDriverThread$1(null, this, holder, i2, i3), 2, null);
        }
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSurfaceChanged:surface=");
            sb.append(holder.getSurface());
            sb.append(",useSkity=");
            sb.append(this.b);
            sb.append(",skityCanvas=");
            sb.append(this.e);
            IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_surface", StringBuilderCache.release(sb), true, null, 8, null);
        }
    }
}

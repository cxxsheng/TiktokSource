package com.ss.android.ugc.aweme.live.view;

import X.C0XNL;
import X.C1919940zx7;
import X.C1920000zxD;
import X.C1FZO;
import X.C2178921A9f;
import X.C2236861Ca1;
import X.C2312901FYn;
import X.C2313011FYy;
import X.C2340461Gcj;
import X.C239500pS;
import X.C404820FnJ;
import X.C409840FvP;
import X.InterfaceC2313021FYz;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.model.AtmosphereShowType;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public class LiveLifeSellAtmosphereView extends FrameLayout {
    public final ViewGroup a;
    public final SmartImageView b;
    public final SmartImageView c;
    public final View d;
    public final SmartImageView e;
    public final TextView f;
    public final View g;
    public final SmartImageView h;
    public final View i;
    public final TextView j;
    public final TextView k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f11068m;
    public C2312901FYn n;
    public C2312901FYn o;
    public C2312901FYn p;
    public boolean q;
    public boolean r;
    public CoroutineScope s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f11069t;
    public String u;
    public final InterfaceC2313021FYz v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveLifeSellAtmosphereView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r = false;
        C2312901FYn c2312901FYn = this.p;
        if (c2312901FYn != null) {
            this.p = null;
            setAtmosphereUiData(c2312901FYn);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r = true;
        CoroutineScopeKt.cancel$default(getViewScope(), null, 1, null);
        this.s = null;
        this.q = false;
    }

    private final CoroutineScope getViewScope() {
        CoroutineScope coroutineScope = this.s;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        final CoroutineContext coroutineContextPlus = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate());
        CoroutineScope coroutineScope2 = new CoroutineScope(coroutineContextPlus) { // from class: X.1FZ0
            public final CoroutineContext a;

            @Override // kotlinx.coroutines.CoroutineScope
            public final CoroutineContext getCoroutineContext() {
                return this.a;
            }

            {
                Intrinsics.checkNotNullParameter(coroutineContextPlus, "coroutineContext");
                this.a = coroutineContextPlus;
            }
        };
        CoroutineScope coroutineScope3 = this.s;
        if (coroutineScope3 == null) {
            this.s = coroutineScope2;
        } else {
            coroutineScope2 = coroutineScope3;
        }
        if (this.r) {
            CoroutineScopeKt.cancel$default(coroutineScope2, null, 1, null);
            this.s = null;
        }
        return coroutineScope2;
    }

    public final void LJI() {
        this.b.setVisibility(0);
        this.b.setAlpha(1.0f);
        this.e.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        this.i.setVisibility(8);
        this.d.setVisibility(0);
        this.d.setAlpha(1.0f);
        this.c.setAlpha(0.0f);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView$setAtmosphereUiData$1", f = "LiveLifeSellAtmosphereView.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView$setAtmosphereUiData$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LiveLifeSellAtmosphereView.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                LiveLifeSellAtmosphereView liveLifeSellAtmosphereView = LiveLifeSellAtmosphereView.this;
                ViewGroup viewGroup = liveLifeSellAtmosphereView.a;
                this.label = 1;
                if (liveLifeSellAtmosphereView.LJIIIIZZ(viewGroup, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            LiveLifeSellAtmosphereView.this.setVisibility(8);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView$setAtmosphereUiData$2", f = "LiveLifeSellAtmosphereView.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView$setAtmosphereUiData$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C2312901FYn $uiData;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C2312901FYn c2312901FYn, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$uiData = c2312901FYn;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LiveLifeSellAtmosphereView.this.new AnonymousClass2(this.$uiData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                LiveLifeSellAtmosphereView liveLifeSellAtmosphereView = LiveLifeSellAtmosphereView.this;
                C2312901FYn c2312901FYn = this.$uiData;
                this.label = 1;
                if (liveLifeSellAtmosphereView.LJFF(c2312901FYn, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void LJIIL(C2312901FYn c2312901FYn) {
        this.n = c2312901FYn;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String json = GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), c2312901FYn);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        linkedHashMap.put("origin_data", json);
        linkedHashMap.put("from", this.u);
        MsgCenter.a.LJFF(new C2236861Ca1("live_life_atmosphere_view_animated", linkedHashMap, null, 4));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.v.LiveLifeSellAtmosphereView", "com_ss_android_ugc_aweme_live_view_LiveLifeSellAtmosphereView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPosition(String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.u = position;
        if (TextUtils.equals(position, "shelf")) {
            this.f.setTextSize(1, 13.0f);
            this.j.setTextSize(1, 7.5f);
            this.k.setTextSize(1, 13.0f);
        } else {
            this.f.setTextSize(1, 15.0f);
            this.j.setTextSize(1, 8.5f);
            this.k.setTextSize(1, 15.0f);
        }
    }

    public final void LJIILIIL(C1919940zx7 c1919940zx7) {
        C404820FnJ c404820FnJ;
        C1920000zxD c1920000zxD;
        String strLIZLLL;
        Object next;
        List<C404820FnJ> listLIZIZ = c1919940zx7.LIZIZ();
        if (listLIZIZ != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C404820FnJ) next).LIZLLL() == 4) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c404820FnJ = (C404820FnJ) next;
        } else {
            c404820FnJ = null;
        }
        List<C1920000zxD> listLIZ = c1919940zx7.LIZ();
        if (listLIZ != null && (c1920000zxD = (C1920000zxD) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 1)) != null && (strLIZLLL = c1920000zxD.LIZLLL()) != null && strLIZLLL.length() != 0) {
            this.d.setAlpha(0.0f);
            this.c.setAlpha(1.0f);
            if (c404820FnJ != null && c404820FnJ.LIZIZ() != null) {
                LJIILL(this.l, this.f11068m, c404820FnJ.LIZIZ());
            }
            boolean zLIZIZ = this.v.LIZIZ();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZLLL);
            lightenImageRequestBuilderLoad.callerId("LiveLifeAtmosphereTransView");
            lightenImageRequestBuilderLoad.into(this.c);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.autoPlayAnimations(zLIZIZ);
            lightenImageRequestBuilderLoad.display();
        }
    }

    public final void setAtmosphereUiData(C2312901FYn uiData) {
        boolean z;
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        if (this.r) {
            this.p = uiData;
            this.o = null;
            return;
        }
        boolean zLIZJ = C2340461Gcj.LIZJ(uiData.LIZJ());
        boolean zLIZJ2 = C2340461Gcj.LIZJ(uiData.LIZIZ());
        C2178921A9f c2178921A9f = AtmosphereShowType.Companion;
        String strLIZJ = uiData.LIZJ();
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        c2178921A9f.getClass();
        AtmosphereShowType atmosphereShowTypeLIZ = C2178921A9f.LIZ(strLIZJ);
        if ((atmosphereShowTypeLIZ != AtmosphereShowType.Show || uiData.LIZ() == null) && atmosphereShowTypeLIZ != AtmosphereShowType.Hide) {
            z = false;
        } else {
            z = true;
        }
        if (zLIZJ && zLIZJ2 && z) {
            String strLIZJ2 = uiData.LIZJ();
            if (strLIZJ2 != null) {
                str = strLIZJ2;
            }
            if (C2178921A9f.LIZ(str) == AtmosphereShowType.Hide) {
                Animator animator = this.f11069t;
                if (animator != null) {
                    animator.cancel();
                }
                LJIIL(uiData);
                this.o = null;
                BuildersKt__Builders_commonKt.launch$default(getViewScope(), null, null, new AnonymousClass1(null), 3, null);
                return;
            }
            if (this.q) {
                this.o = uiData;
            } else {
                BuildersKt__Builders_commonKt.launch$default(getViewScope(), null, null, new AnonymousClass2(uiData, null), 3, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(X.C1919960zx9 r21) {
        /*
            Method dump skipped, instructions count: 949
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView.LJIILLIIL(X.0zx9):void");
    }

    public static void LJIIZILJ(TextView textView, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(' ');
        textView.setText(StringBuilderCache.release(sb));
    }

    public static void LJIILJJIL(SmartImageView smartImageView, C409840FvP c409840FvP) {
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        layoutParams.width = (int) C1FZO.LIZIZ(c409840FvP.LIZJ());
        layoutParams.height = (int) C1FZO.LIZIZ(c409840FvP.LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) c409840FvP.LIZIZ());
        lightenImageRequestBuilderLoad.callerId("LiveLifeAtmosphereView");
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.display();
    }

    public final Object LIZJ(C1919940zx7 c1919940zx7, ContinuationImpl continuationImpl) {
        C1920000zxD c1920000zxD;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        List<C1920000zxD> listLIZ = c1919940zx7.LIZ();
        String strLIZLLL = null;
        if (listLIZ != null && (c1920000zxD = (C1920000zxD) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 1)) != null) {
            strLIZLLL = c1920000zxD.LIZLLL();
        }
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            boolean zLIZIZ = this.v.LIZIZ();
            this.c.setAlpha(1.0f);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZLLL);
            lightenImageRequestBuilderLoad.callerId("LiveLifeAtmosphereTransView");
            lightenImageRequestBuilderLoad.into(this.c);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.autoPlayAnimations(zLIZIZ);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener(this) { // from class: X.0Ljy
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    boolean z;
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    if (view != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    if (cancellableContinuation.isActive()) {
                        Result.m1866constructorimpl(boolValueOf);
                        cancellableContinuation.resumeWith(boolValueOf);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    boolean z;
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    if (view != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    if (cancellableContinuation.isActive()) {
                        Result.m1866constructorimpl(boolValueOf);
                        cancellableContinuation.resumeWith(boolValueOf);
                    }
                }
            });
        } else {
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            if (cancellableContinuationImpl.isActive()) {
                Result.m1866constructorimpl(boolBoxBoolean);
                cancellableContinuationImpl.resumeWith(boolBoxBoolean);
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return result;
    }

    public final Object LJIIIIZZ(View view, Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (!this.v.LIZ()) {
            view.setAlpha(0.0f);
            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
            if (cancellableContinuationImpl.isActive()) {
                Result.m1866constructorimpl(boolBoxBoolean);
                cancellableContinuationImpl.resumeWith(boolBoxBoolean);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, -10.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new C2313011FYy(this) { // from class: X.1FYt
                public DelegateAnimatorListener _d_p;

                @Override // X.C2313011FYy, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    Boolean bool = Boolean.FALSE;
                    if (cancellableContinuation.isActive()) {
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }

                @Override // X.C2313011FYy, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    Boolean bool = Boolean.TRUE;
                    if (cancellableContinuation.isActive()) {
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }
            });
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(280L);
            animatorSet.start();
            this.f11069t = animatorSet;
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1919980zxB r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView$doChangeAnimation$1
            if (r0 == 0) goto L7d
            r5 = r10
            com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView$doChangeAnimation$1 r5 = (com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView$doChangeAnimation$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7d
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r7 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 3
            r3 = 2
            r1 = 1
            if (r0 == 0) goto L37
            if (r0 == r1) goto L2b
            if (r0 == r3) goto L64
            if (r0 != r6) goto L83
            kotlin.ResultKt.throwOnFailure(r7)
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            java.lang.Object r9 = r5.L$1
            X.0zxB r9 = (X.C1919980zxB) r9
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView r2 = (com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4a
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            android.view.ViewGroup r0 = r8.a
            r5.L$0 = r8
            r5.L$1 = r9
            r5.label = r1
            java.lang.Object r0 = r8.LJIIIIZZ(r0, r5)
            if (r0 != r4) goto L49
            return r4
        L49:
            r2 = r8
        L4a:
            r2.LJI()
            X.1FYz r0 = r2.v
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L6f
            r5.L$0 = r2
            r5.L$1 = r9
            r5.label = r3
            r0 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r5)
            if (r0 != r4) goto L6f
            return r4
        L64:
            java.lang.Object r9 = r5.L$1
            X.0zxB r9 = (X.C1919980zxB) r9
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView r2 = (com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView) r2
            kotlin.ResultKt.throwOnFailure(r7)
        L6f:
            r0 = 0
            r5.L$0 = r0
            r5.L$1 = r0
            r5.label = r6
            java.lang.Object r0 = r2.LIZIZ(r9, r5)
            if (r0 != r4) goto L28
            return r4
        L7d:
            com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView$doChangeAnimation$1 r5 = new com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView$doChangeAnimation$1
            r5.<init>(r8, r10)
            goto L12
        L83:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView.LIZ(X.0zxB, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object LJII(View view, Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (!this.v.LIZ()) {
            view.setAlpha(1.0f);
            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
            if (cancellableContinuationImpl.isActive()) {
                Result.m1866constructorimpl(boolBoxBoolean);
                cancellableContinuationImpl.resumeWith(boolBoxBoolean);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", C1FZO.LIZIZ(15), 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new C2313011FYy(this) { // from class: X.1FYs
                public DelegateAnimatorListener _d_p;

                @Override // X.C2313011FYy, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    Boolean bool = Boolean.FALSE;
                    if (cancellableContinuation.isActive()) {
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }

                @Override // X.C2313011FYy, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    Boolean bool = Boolean.TRUE;
                    if (cancellableContinuation.isActive()) {
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }
            });
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(280L);
            animatorSet.start();
            this.f11069t = animatorSet;
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0144 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C1919980zxB r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView.LIZIZ(X.0zxB, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C1919940zx7 r16, kotlin.coroutines.Continuation<? super java.lang.Boolean> r17) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView.LIZLLL(X.0zx7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(X.C2312901FYn r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView.LJFF(X.1FYn, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void LJIIIZ(Ref.IntRef intRef, Ref.IntRef intRef2, CancellableContinuation cancellableContinuation) {
        int i = intRef.element;
        if (i == 1 && intRef2.element == 1) {
            Boolean bool = Boolean.TRUE;
            if (cancellableContinuation.isActive()) {
                Result.m1866constructorimpl(bool);
                cancellableContinuation.resumeWith(bool);
                return;
            }
            return;
        }
        if (i != -1 && intRef2.element != -1) {
            return;
        }
        Boolean bool2 = Boolean.FALSE;
        if (!cancellableContinuation.isActive()) {
            return;
        }
        Result.m1866constructorimpl(bool2);
        cancellableContinuation.resumeWith(bool2);
    }

    public final void LJIILL(SmartImageView smartImageView, View view, C409840FvP c409840FvP) {
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        layoutParams.width = (int) C1FZO.LIZIZ(c409840FvP.LIZJ());
        layoutParams.height = (int) C1FZO.LIZIZ(c409840FvP.LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        layoutParams2.width = (int) C1FZO.LIZIZ(c409840FvP.LIZJ());
        layoutParams2.height = (int) C1FZO.LIZIZ(c409840FvP.LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        boolean zLJ = this.v.LJ();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) c409840FvP.LIZIZ());
        lightenImageRequestBuilderLoad.callerId("LiveLifeAtmosphereView");
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.autoPlayAnimations(zLJ);
        lightenImageRequestBuilderLoad.display();
    }

    public final Object LJIIJ(View view, View view2, Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (!this.v.LIZLLL()) {
            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
            if (cancellableContinuationImpl.isActive()) {
                Result.m1866constructorimpl(boolBoxBoolean);
                cancellableContinuationImpl.resumeWith(boolBoxBoolean);
            }
        } else {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            view.getGlobalVisibleRect(rect);
            view2.getGlobalVisibleRect(rect2);
            int i = rect2.left - rect.left;
            int iHeight = (rect2.top - rect.top) + (rect2.height() / 2);
            if (i > 0 && iHeight > 0) {
                view.setPivotX(i);
                view.setPivotY(iHeight);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.2f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.2f);
            AnimatorSet animatorSet = new AnimatorSet();
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new C2313011FYy(this) { // from class: X.1FYu
                public DelegateAnimatorListener _d_p;

                @Override // X.C2313011FYy, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    Boolean bool = Boolean.FALSE;
                    if (cancellableContinuation.isActive()) {
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }

                @Override // X.C2313011FYy, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    Boolean bool = Boolean.TRUE;
                    if (cancellableContinuation.isActive()) {
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }
            });
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(100L);
            animatorSet.start();
            this.f11069t = animatorSet;
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object LJIIJJI(View view, View view2, Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (!this.v.LIZLLL()) {
            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
            if (cancellableContinuationImpl.isActive()) {
                Result.m1866constructorimpl(boolBoxBoolean);
                cancellableContinuationImpl.resumeWith(boolBoxBoolean);
            }
        } else {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            view.getGlobalVisibleRect(rect);
            view2.getGlobalVisibleRect(rect2);
            int i = rect2.left - rect.left;
            int iHeight = (rect2.top - rect.top) + (rect2.height() / 2);
            if (i > 0 && iHeight > 0) {
                view.setPivotX(i);
                view.setPivotY(iHeight);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.2f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.2f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new C2313011FYy(this) { // from class: X.1FYv
                public DelegateAnimatorListener _d_p;

                @Override // X.C2313011FYy, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    Boolean bool = Boolean.FALSE;
                    if (cancellableContinuation.isActive()) {
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }

                @Override // X.C2313011FYy, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                    Boolean bool = Boolean.TRUE;
                    if (cancellableContinuation.isActive()) {
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }
            });
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(100L);
            animatorSet.start();
            this.f11069t = animatorSet;
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(X.C1919980zxB r8, X.C1919980zxB r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView.LJ(X.0zxB, X.0zxB, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveLifeSellAtmosphereView(Context context, AttributeSet attributeSet, int i, int i2) {
        InterfaceC2313021FYz interfaceC2313021FYz;
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        i = (i2 & 4) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i, 0);
        this.u = "card";
        if (1 == C239500pS.LIZ()) {
            interfaceC2313021FYz = new InterfaceC2313021FYz() { // from class: X.1FZ3
                @Override // X.InterfaceC2313021FYz
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LIZLLL() {
                    return false;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LJ() {
                    return false;
                }
            };
        } else if (3 != C239500pS.LIZ() && 2 != C239500pS.LIZ()) {
            interfaceC2313021FYz = new InterfaceC2313021FYz() { // from class: X.1FZ2
                @Override // X.InterfaceC2313021FYz
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LIZJ() {
                    return true;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LIZLLL() {
                    return true;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LJ() {
                    return true;
                }
            };
        } else {
            interfaceC2313021FYz = new InterfaceC2313021FYz() { // from class: X.1FZ1
                @Override // X.InterfaceC2313021FYz
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LIZLLL() {
                    return false;
                }

                @Override // X.InterfaceC2313021FYz
                public final boolean LJ() {
                    return true;
                }
            };
        }
        this.v = interfaceC2313021FYz;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2246, this);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.a = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mk0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mk3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a5_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mk2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1pr_res_0x7f0ab43c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a6b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mkz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a6c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3lt_res_0x7f0ac038);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3ed_res_0x7f0abf09);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mk1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ooj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.f11068m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        setVisibility(8);
    }
}

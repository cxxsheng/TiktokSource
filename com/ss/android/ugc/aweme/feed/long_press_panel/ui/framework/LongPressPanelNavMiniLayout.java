package com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework;

import X.C0XNL;
import X.C1090930eO0;
import X.C299240BhP;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppNavMiniMinNumConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import defpackage.v2;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class LongPressPanelNavMiniLayout extends LinearLayout {
    public static final int d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 23, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final LongPressPanelParams.Companion.StyleMode a;
    public boolean b;
    public Job c;

    public final LongPressPanelParams.Companion.StyleMode getStyleMode() {
        return this.a;
    }

    private final int getContainerWidth() {
        return ScreenUtils.getScreenWidth2(getContext());
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout$onViewAdded$1", f = "LongPressPanelNavMiniLayout.kt", i = {1}, l = {71, 74, 75}, m = "invokeSuspend", n = {"curChildCount"}, s = {"I$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout$onViewAdded$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int I$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LongPressPanelNavMiniLayout.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout$onViewAdded$1$1", f = "LongPressPanelNavMiniLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout$onViewAdded$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ int $curChildCount;
            public int label;
            public final /* synthetic */ LongPressPanelNavMiniLayout this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02491(LongPressPanelNavMiniLayout longPressPanelNavMiniLayout, int i, Continuation<? super C02491> continuation) {
                super(2, continuation);
                this.this$0 = longPressPanelNavMiniLayout;
                this.$curChildCount = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02491(this.this$0, this.$curChildCount, continuation);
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
                    LongPressPanelNavMiniLayout longPressPanelNavMiniLayout = this.this$0;
                    if (!longPressPanelNavMiniLayout.b) {
                        longPressPanelNavMiniLayout.b = true;
                        longPressPanelNavMiniLayout.LIZ(this.$curChildCount);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0080 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r6 = 0
                r4 = 3
                r2 = 2
                r0 = 1
                if (r1 == 0) goto L18
                if (r1 == r0) goto L26
                if (r1 == r2) goto L68
                if (r1 != r4) goto L81
                kotlin.ResultKt.throwOnFailure(r9)
            L15:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L18:
                kotlin.ResultKt.throwOnFailure(r9)
                r8.label = r0
                r0 = 16
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r8)
                if (r0 != r5) goto L29
                return r5
            L26:
                kotlin.ResultKt.throwOnFailure(r9)
            L29:
                com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout r0 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout.this
                r0.getClass()
                com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout r0 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout.this
                int r3 = r0.getChildCount()
                com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout r7 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout.this
                int r1 = r7.getChildCount()
                r8.I$0 = r3
                r8.label = r2
                if (r1 == r4) goto L65
                r0 = 4
                if (r1 == r0) goto L62
                r0 = 5
                if (r1 == r0) goto L5f
                r2 = 0
            L47:
                kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
                com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout$computePadding$2 r0 = new com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout$computePadding$2
                r0.<init>(r7, r2, r6)
                java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r8)
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r1 == r0) goto L5c
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
            L5c:
                if (r1 != r5) goto L6d
                return r5
            L5f:
                int r2 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout.g
                goto L47
            L62:
                int r2 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout.h
                goto L47
            L65:
                int r2 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout.i
                goto L47
            L68:
                int r3 = r8.I$0
                kotlin.ResultKt.throwOnFailure(r9)
            L6d:
                kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
                com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout$onViewAdded$1$1 r1 = new com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout$onViewAdded$1$1
                com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout r0 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout.this
                r1.<init>(r0, r3, r6)
                r8.label = r4
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r8)
                if (r0 != r5) goto L15
                return r5
            L81:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelNavMiniLayout.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.lon1.ui.fra1.LongPressPanelNavMiniLayout", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_framework_LongPressPanelNavMiniLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        boolean z;
        Job job;
        super.onViewAdded(view);
        if (getChildCount() < ((Number) LppNavMiniMinNumConfig.LIZ.getValue()).intValue()) {
            return;
        }
        Job job2 = this.c;
        if (job2 != null && job2.isActive()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (job = this.c) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.c = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void LIZ(int i2) {
        int i3;
        int i4;
        int i5;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        for (int i6 = 0; i6 < i2; i6++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i6);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        i3 = 0;
                    } else {
                        i3 = g;
                    }
                } else {
                    i3 = h;
                }
            } else {
                i3 = i;
            }
            int i7 = d;
            int containerWidth = (getContainerWidth() - (i3 * 2)) - (e * 2);
            int i8 = i2 - 1;
            int i9 = (int) (((containerWidth - (i7 * i2)) / i8) / 2);
            if (i6 == 0) {
                i5 = i9 + i7;
                i4 = 0;
            } else if (i6 == i8) {
                i4 = i9;
                i5 = i7;
            } else {
                i4 = i9;
                i5 = i7 + i9;
            }
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.width = i5;
                marginLayoutParams.height = i7;
            } else {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(i5, i7);
            }
            marginLayoutParams.setMargins(i4, 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, marginLayoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelNavMiniLayout(Context context, LongPressPanelParams.Companion.StyleMode styleMode) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(styleMode, "styleMode");
        this.a = styleMode;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        marginLayoutParams = marginLayoutParams == null ? new ViewGroup.MarginLayoutParams(-1, -2) : marginLayoutParams;
        int i2 = e;
        marginLayoutParams.setMargins(i2, f, i2, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
        setOrientation(0);
        setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(styleMode.LIZIZ == LongPressPanelParams.Companion.StyleMode.DarkMode.DARK ? C1090930eO0.LJIIIIZZ(R.color.__res_0x7f0608d1, context) : -1), null, null, Float.valueOf(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
    }
}

package com.ss.android.ugc.aweme.dsp.playpage.widget.custom;

import X.C1062403yt;
import X.C1077350e26;
import Y.ACListenerS53S0100000_16;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.dsp.playpage.widget.custom.ViewTooltip;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ViewTooltip {
    public static final /* synthetic */ int LJ = 0;
    public final View LIZ = null;
    public final View LIZIZ;
    public final C1077350e26 LIZJ;
    public final C1062403yt LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HideReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HideReason[] $VALUES;
        public static final HideReason AUTO_CLOSE;
        public static final HideReason TOUCH_OUTSIDE;
        public static final HideReason TOUCH_TIPS;
        public static final HideReason USER_CLOSE;

        public static EnumEntries<HideReason> getEntries() {
            return $ENTRIES;
        }

        public static HideReason[] values() {
            return (HideReason[]) $VALUES.clone();
        }

        static {
            HideReason hideReason = new HideReason("USER_CLOSE", 0);
            USER_CLOSE = hideReason;
            HideReason hideReason2 = new HideReason("AUTO_CLOSE", 1);
            AUTO_CLOSE = hideReason2;
            HideReason hideReason3 = new HideReason("TOUCH_OUTSIDE", 2);
            TOUCH_OUTSIDE = hideReason3;
            HideReason hideReason4 = new HideReason("TOUCH_TIPS", 3);
            TOUCH_TIPS = hideReason4;
            HideReason[] hideReasonArr = {hideReason, hideReason2, hideReason3, hideReason4};
            $VALUES = hideReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hideReasonArr);
        }

        public static HideReason valueOf(String str) {
            return (HideReason) Enum.valueOf(HideReason.class, str);
        }

        public HideReason(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Position {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Position[] $VALUES;
        public static final Position BOTTOM;
        public static final Position TOP;

        public static EnumEntries<Position> getEntries() {
            return $ENTRIES;
        }

        public static Position[] values() {
            return (Position[]) $VALUES.clone();
        }

        static {
            Position position = new Position("TOP", 0);
            TOP = position;
            Position position2 = new Position("BOTTOM", 1);
            BOTTOM = position2;
            Position[] positionArr = {position, position2};
            $VALUES = positionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(positionArr);
        }

        public static Position valueOf(String str) {
            return (Position) Enum.valueOf(Position.class, str);
        }

        public Position(String str, int i) {
        }
    }

    public final void LIZ() {
        final ViewGroup viewGroup;
        Context context = this.LIZJ.getContext();
        if (context != null && (context instanceof Activity)) {
            View view = this.LIZ;
            if (view != null) {
                viewGroup = (ViewGroup) view;
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            }
            this.LIZJ.setWindow(((Activity) context).getWindow());
            TimonTransmit.android_view_View_postDelayed(this.LIZIZ, new Runnable() { // from class: X.0e1j
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final Rect rect = new Rect();
                    this.a.LIZIZ.getGlobalVisibleRect(rect);
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a.LIZIZ, iArr);
                    rect.left = iArr[0];
                    ViewTooltip viewTooltip = this.a;
                    viewTooltip.LIZLLL.addView(viewTooltip.LIZJ, -1, -2);
                    ViewGroup viewGroup2 = viewGroup;
                    Intrinsics.checkNotNull(viewGroup2);
                    viewGroup2.addView(this.a.LIZLLL, -1, -1);
                    ViewTreeObserver viewTreeObserver = this.a.LIZJ.getViewTreeObserver();
                    final ViewTooltip viewTooltip2 = this.a;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1i
                        @Override // android.view.ViewTreeObserver.OnPreDrawListener
                        public final boolean onPreDraw() {
                            viewTooltip2.LIZJ.setup(rect);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTooltip2.LIZJ.getViewTreeObserver(), this);
                            String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1077110e1i.class.getName());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("predraw false ");
                            sb.append(strCheckClassName);
                            Trace.beginSection(StringBuilderCache.release(sb));
                            OnPreDrawLancet.cancelCount++;
                            C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("predraw false ");
                            sb2.append(strCheckClassName);
                            ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                            if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                                OnPreDrawLancet.cancelCount = 0;
                                int i = OnPreDrawLancet.reportCount;
                                OnPreDrawLancet.reportCount = i + 1;
                                if (i % ReportExperiment.MASK_REPORT == 0) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("OnPreDrawLancet ");
                                    sb3.append(strCheckClassName);
                                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                    FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                                }
                            }
                            Trace.endSection();
                            return false;
                        }
                    });
                }
            }, 100L);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.03yt] */
    public ViewTooltip(final Context context, LottieAnimationView lottieAnimationView) {
        this.LIZIZ = lottieAnimationView;
        C1077350e26 c1077350e26 = new C1077350e26(context);
        this.LIZJ = c1077350e26;
        ?? r2 = new FrameLayout(context) { // from class: X.03yt
            public Function0<Unit> a;

            public final void setOnTouchListener(Function0<Unit> onTouchListener) {
                Intrinsics.checkNotNullParameter(onTouchListener, "onTouchListener");
                this.a = onTouchListener;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                setClipChildren(false);
                setClipToPadding(false);
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Function0<Unit> function0 = this.a;
                if (function0 != null) {
                    function0.invoke();
                }
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(event));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, event, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.w.cus2.TooltipViewContainer", "com_ss_android_ugc_aweme_dsp_playpage_widget_custom_TooltipViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.LIZLLL = r2;
        r2.setOnTouchListener(new ALambdaS855S0100000_24(this, 455));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1077350e26, new ACListenerS53S0100000_16(this, 61));
    }
}

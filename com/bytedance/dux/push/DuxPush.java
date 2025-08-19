package com.bytedance.dux.push;

import X.C0E5J;
import X.C1EI9;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.push.DuxPush;
import com.bytedance.dux.push.PushQueue;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DuxPush {
    public static final Function2<Context, BreakPointUpdate, Integer> LJIIJJI;
    public static final Function2<Context, BreakPointUpdate, Integer> LJIIL;
    public static final Lambda LJIILIIL;
    public final Context LIZ;
    public final NotificationLabel LIZIZ;
    public final FrameLayout LIZJ;
    public final PopupWindow LIZLLL;
    public final ArrayList<PopupWindow.OnDismissListener> LJ;
    public ACListenerS40S0100000_2 LJFF;
    public boolean LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final Observer<BreakPointUpdate> LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function2<android.content.Context, com.bytedance.dux.window.bean.BreakPointUpdate, java.lang.Integer>, kotlin.jvm.internal.AFLambdaS451S0000000_38] */
    static {
        AFLambdaS426S0000000_13 aFLambdaS426S0000000_13 = AFLambdaS426S0000000_13.get$arr$(3);
        LJIIJJI = aFLambdaS426S0000000_13;
        AFLambdaS451S0000000_38 aFLambdaS451S0000000_38 = AFLambdaS451S0000000_38.get$arr$(1);
        LJIIL = aFLambdaS451S0000000_38;
        boolean z = DuxConfig.LIZ;
        if (DuxConfig.LIZIZ(PadAdaptScene.PUSH)) {
            aFLambdaS426S0000000_13 = aFLambdaS451S0000000_38;
        }
        LJIILIIL = aFLambdaS426S0000000_13;
    }

    public final void LIZ() {
        if (this.LIZLLL.isShowing()) {
            PushQueue.LIZIZ.getValue().LIZ = null;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS205S0100000_20(this, 12));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0WFh
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.a.LIZLLL);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.a.LIZLLL);
            }
        });
        valueAnimatorOfInt.start();
    }

    public final void LIZIZ() {
        View frameLayout;
        Lazy<PushQueue> lazy = PushQueue.LIZIZ;
        DuxPush duxPush = lazy.getValue().LIZ;
        if (duxPush != null && duxPush.LJII != 1) {
            return;
        }
        DuxPush duxPush2 = lazy.getValue().LIZ;
        if (duxPush2 != null) {
            duxPush2.LIZ();
        }
        lazy.getValue().LIZ = this;
        Context context = this.LIZ;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            frameLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
            Intrinsics.checkNotNullExpressionValue(frameLayout, "getDecorView(...)");
        } else {
            frameLayout = new FrameLayout(this.LIZ);
        }
        if (this.LJIIIIZZ) {
            Context context2 = this.LIZ;
            if (context2 instanceof Activity) {
                try {
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    ImmersionBar.hideStatusBar(((Activity) context2).getWindow());
                    this.LJIIIZ = true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.du.pus.dux10", "histabar", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hideStatusBar:");
                    sb.append(e);
                    C1EI9.LIZIZ("DuxPush", StringBuilderCache.release(sb), null);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.LIZLLL, frameLayout, 48, 0, -200);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS205S0100000_20(this, 13));
        ViewCompat.setFitsSystemWindows(this.LIZLLL.getContentView(), false);
        valueAnimatorOfInt.start();
    }

    public DuxPush(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0c18, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        this.LIZJ = frameLayout;
        this.LJ = new ArrayList<>();
        this.LJI = true;
        this.LJII = 1;
        this.LJIIIIZZ = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.u8j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        NotificationLabel notificationLabel = (NotificationLabel) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZIZ = notificationLabel;
        notificationLabel.setParent(frameLayout);
        PopupWindow popupWindow = new PopupWindow(frameLayout, Math.min(DuxUnitExtensionKt.LIZJ(context), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 556, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 130, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.LIZLLL = popupWindow;
        notificationLabel.i.add(new C0E5J() { // from class: X.0WD7
            @Override // X.C0E5J
            public final void LIZ() {
                PushQueue.LIZIZ.getValue().LIZ = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LIZ.LIZLLL);
            }

            @Override // X.C0E5J
            public final void LIZIZ() throws Throwable {
                DuxPush duxPush = this.LIZ;
                ACListenerS40S0100000_2 aCListenerS40S0100000_2 = duxPush.LJFF;
                if (aCListenerS40S0100000_2 != null) {
                    aCListenerS40S0100000_2.onClick(duxPush.LIZIZ);
                }
                DuxPush duxPush2 = this.LIZ;
                if (duxPush2.LJI) {
                    duxPush2.LIZ();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(notificationLabel, new ACListenerS57S0100000_20(this, 40));
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0Wg4
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                Observer<BreakPointUpdate> observer = this.a.LJIIJ;
                duxWindowAdaptManager.getClass();
                DuxWindowAdaptManager.LJIJ(observer);
                DuxPush duxPush = this.a;
                if (duxPush.LJIIIIZZ) {
                    Context context2 = duxPush.LIZ;
                    if ((context2 instanceof Activity) && duxPush.LJIIIZ) {
                        try {
                            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(((Activity) context2).getWindow(), 1024);
                            duxPush.LJIIIZ = false;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.du.pus.dux10", "sstabar", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("showStatusBar:");
                            sb.append(e);
                            C1EI9.LIZIZ("DuxPush", StringBuilderCache.release(sb), null);
                        }
                    }
                }
                Iterator<PopupWindow.OnDismissListener> it = this.a.LJ.iterator();
                while (it.hasNext()) {
                    it.next().onDismiss();
                }
            }
        });
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(frameLayout);
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0Wg5
            /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate breakPointUpdate) {
                Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                DuxPush duxPush = this.a;
                duxPush.LIZLLL.update(((Number) DuxPush.LJIILIIL.invoke(duxPush.LIZ, breakPointUpdate)).intValue(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 130, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        };
        duxWindowAdaptManager.getClass();
        this.LJIIJ = DuxWindowAdaptManager.LIZIZ(breakPointConfig, true, onBreakPointChangeListener);
    }
}

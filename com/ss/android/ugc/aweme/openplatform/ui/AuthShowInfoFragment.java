package com.ss.android.ugc.aweme.openplatform.ui;

import X.C1378505Ky;
import X.C817760Vvn;
import X.InterpolatorC699100RNp;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class AuthShowInfoFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int d = 0;
    public Function1<? super Boolean, Unit> c = AFLambdaS354S0000000_2.get$arr$(162);

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/ui/AuthShowInfoFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AuthShowInfoFragment";
    }

    public final boolean uV() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("isHorizontal")) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final Animator onCreateAnimator(int i, final boolean z, int i2) {
        float fLIZ;
        int i3;
        int screenWidth = ScreenUtils.getScreenWidth(getContext());
        if (z) {
            if (!uV()) {
                i3 = 0;
            } else {
                screenWidth = (int) C1378505Ky.LIZ(375);
                fLIZ = C1378505Ky.LIZ(375);
                i3 = (int) fLIZ;
            }
        } else if (!uV()) {
            i3 = screenWidth;
            screenWidth = 0;
        } else {
            screenWidth = (int) C1378505Ky.LIZ(375);
            fLIZ = C1378505Ky.LIZ(375);
            i3 = (int) fLIZ;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getView(), "translationX", screenWidth, i3);
        objectAnimatorOfFloat.setDuration(260L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.46f, 0.0f, 0.18f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.05Kz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.c.invoke(Boolean.valueOf(z));
            }
        });
        return objectAnimatorOfFloat;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("res");
        } else {
            i = R.layout.__res_0x7f0d2726;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i2 = arguments2.getInt("type");
        } else {
            i2 = 0;
        }
        if (i2 == 1) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_m)).setText(C817760Vvn.LJFF(R.string.__res_0x7f1164fe));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_l)).setText(C817760Vvn.LJFF(R.string.__res_0x7f1164f9));
        }
        if (uV()) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            layoutParams.height = -1;
            layoutParams.width = MathKt__MathJVMKt.roundToInt(C1378505Ky.LIZ(375));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(ContextCompat.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), R.drawable.__res_0x7f084ad3));
        } else {
            Bundle arguments3 = getArguments();
            if (arguments3 != null && arguments3.getInt("type") == 1) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(C1378505Ky.LIZ(137));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: X.04hH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1208004hH.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1208004hH viewOnClickListenerC1208004hH, View view) {
                String simpleName;
                viewOnClickListenerC1208004hH.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1208004hH.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AuthShowInfoFragment$onCreateView$3", "com_ss_android_ugc_aweme_openplatform_ui_AuthShowInfoFragment$onCreateView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a_k), new ACListenerS40S0100000_2(this, 3295));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

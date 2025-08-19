package com.ss.android.ugc.aweme.pad_impl.channel.cinema.play_together;

import X.C0XNL;
import X.C1837620xoL;
import X.C2256541DDt;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.dialog.experiment.PadAdaptPanelGridExperiment;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class FriendPlayMovieBall extends ConstraintLayout {
    public Map<Integer, View> a;

    /* loaded from: classes33.dex */
    public static final class PadFriendPlayMovieDialogFragment extends DialogFragment implements SceneInterface {
        public Fragment inviteFragment;
        public View inviteFriendContainerView;

        @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
        public String getSceneFullName() {
            return "com/ss/android/ugc/aweme/pad_impl/channel/cinema/play_together/FriendPlayMovieBall$PadFriendPlayMovieDialogFragment";
        }

        @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
        public String getSceneSimpleName() {
            return "FriendPlayMovieBall$PadFriendPlayMovieDialogFragment";
        }

        public final void dismissInviteFriendDialog() {
            ALog.i("FriendPlayMovieBall", "dismissInviteFriendDialog");
            View view = this.inviteFriendContainerView;
            Intrinsics.checkNotNull(view);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.0f, 1.0f));
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.05Ol
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.dismissAllowingStateLoss();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.dismissAllowingStateLoss();
                }
            });
            objectAnimatorOfFloat.start();
        }

        public final void checkContainerSize() {
            int iDip2Px;
            float f;
            float f2;
            int iMin;
            View view = this.inviteFriendContainerView;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int i = C2256541DDt.LIZ;
                FragmentActivity activity = getActivity();
                if (C2256541DDt.LIZ()) {
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    iDip2Px = C2256541DDt.LJI(activity, DuxWindowAdaptManager.LJIIIZ());
                } else {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    int i2 = 420;
                    while (i2 >= applicationContext.getResources().getDisplayMetrics().widthPixels / applicationContext.getResources().getDisplayMetrics().density) {
                        i2 -= 100;
                    }
                    iDip2Px = (int) UIUtils.dip2Px(applicationContext, Math.max(i2, 320));
                }
                layoutParams.width = iDip2Px;
                if (C2256541DDt.LIZ()) {
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    iMin = C2256541DDt.LJII(DuxWindowAdaptManager.LJI(null));
                } else {
                    Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                    if (PadUiUtil.LIZJ(applicationContext2)) {
                        f = applicationContext2.getResources().getDisplayMetrics().heightPixels;
                        f2 = 0.7f;
                    } else {
                        f = applicationContext2.getResources().getDisplayMetrics().heightPixels;
                        f2 = 0.5f;
                    }
                    iMin = (int) Math.min(f * f2, UIUtils.dip2Px(applicationContext2, 560));
                }
                layoutParams.height = iMin;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }

        @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            super.onConfigurationChanged(newConfig);
            if (!PadAdaptPanelGridExperiment.LIZ()) {
                checkContainerSize();
            }
        }

        @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setStyle(1, getTheme());
            if (PadAdaptPanelGridExperiment.LIZ()) {
                FragmentActivity activity = getActivity();
                if ((activity instanceof LifecycleOwner) && activity != null) {
                    DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                    BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) activity);
                    breakPointConfig.setOrientation(3);
                    OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.11BE
                        @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                        public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                            Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                            this.a.checkContainerSize();
                        }
                    };
                    duxWindowAdaptManager.getClass();
                    DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
                }
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(View view, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, bundle);
            this.inviteFriendContainerView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l7g);
            checkContainerSize();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3303));
            View view2 = this.inviteFriendContainerView;
            if (view2 != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.0f, 1.0f));
                objectAnimatorOfFloat.start();
                IExternalShareService shareService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService();
                C1837620xoL c1837620xoL = new C1837620xoL();
                c1837620xoL.LJFF = "homepage_pad_cinema";
                c1837620xoL.LJIILIIL = false;
                c1837620xoL.LJII = true;
                c1837620xoL.LJIIIIZZ = "livesdk_co_play";
                c1837620xoL.LJIILJJIL = new ALambdaS263S0300000_40(this, view2, c1837620xoL, 20);
                Fragment fragmentLJLJI = shareService.LJLJI(c1837620xoL);
                this.inviteFragment = fragmentLJLJI;
                if (fragmentLJLJI != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.replace(R.id.l7g, fragmentLJLJI, "invite_friend_container_view");
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
            }
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
            Window window;
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2064, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.sw4));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sw4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id.sw4), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.play_together.FriendPlayMovieBall", "com_ss_android_ugc_aweme_pad_impl_channel_cinema_play_together_FriendPlayMovieBall_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FriendPlayMovieBall(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendPlayMovieBall(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2063, this, true);
    }
}

package com.ss.android.ugc.incentive_publish.shortvideo.videoredpack;

import X.C0WJ2;
import X.C1145640foF;
import X.C1147130fqe;
import X.C1147290fqu;
import X.C1147400fr5;
import X.C1147410fr6;
import X.C1972707hK;
import X.C2044207sr;
import X.C412550Fzm;
import X.C412560Fzn;
import X.C882420Ycn;
import Y.ACListenerS50S0100000_13;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.WeekendVideoRedPacketAfterPublishDialog;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class WeekendVideoRedPacketAfterPublishDialog extends DialogFragment {
    public static final C1147130fqe Companion = new C1147130fqe();
    public final long NUM_200;
    public final long NUM_250;
    public final long NUM_800;
    public boolean goShare;
    public DmtTextView mAwardUnit;
    public Aweme mAweme;
    public ConstraintLayout mContainer;
    public C0WJ2 mDialogInfo;
    public final Runnable mGoShareRunnable;
    public final Handler mHandler;
    public final IGoldBoosterDialog mIGoldBoosterDialog;
    public String mItemId;
    public ImageView mIvBgBottom;
    public ImageView mIvClose;
    public ImageView mIvCover;
    public ImageView mIvOpen;
    public LinearLayout mLayoutAward;
    public ConstraintLayout mLayoutCard;
    public LinearLayout mLayoutCardFold;
    public C1147290fqu mRedPacketVideoTaskData;
    public final Runnable mRunnable;
    public DmtTextView mSubButtonContent;
    public DmtTextView mTvButtonContent;
    public DmtTextView mTvFoot;
    public DmtTextView mTvMainTitle;

    private final void onEventVideoRedPacketShow() {
    }

    @JvmStatic
    public static final void showVideoRedPacketDialog(FragmentActivity fragmentActivity, C1147290fqu c1147290fqu, Aweme aweme) {
        Companion.getClass();
        C1147130fqe.LIZ(fragmentActivity, c1147290fqu, aweme);
    }

    public final void closeDialog() {
        try {
            dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.inc5.sho.vid32.wee", "clodi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacks2(this.mHandler, this.mRunnable);
        QmiHandler.removeCallbacks2(this.mHandler, this.mGoShareRunnable);
        if (!this.goShare) {
            EventBusWrapper.post(new C2044207sr(true));
        }
    }

    public final void updateViewStatusAfterAnimation() {
        ImageView imageView = this.mIvOpen;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.mIvCover;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }

    public WeekendVideoRedPacketAfterPublishDialog() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WeekendVideoRedPacketAfterPublishDialog_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mRunnable = new Runnable() { // from class: X.0fr3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.playOpenRedPacketAnimation();
            }
        };
        this.mGoShareRunnable = new Runnable() { // from class: X.0LZZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.goSharePanel();
                this.a.closeDialog();
            }
        };
        this.mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();
        this.mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.WEEKEND_VIDEO_RED_PACK_PUBLISH.getValue(), -1);
        this.NUM_200 = 200L;
        this.NUM_250 = 250L;
        this.NUM_800 = 800L;
    }

    private final void handleSpringAnimation() {
        SpringAnimation springAnimation = new SpringAnimation(this.mContainer, DynamicAnimation.SCALE_X, 1.0f);
        springAnimation.getSpring().setStiffness(405.823f);
        springAnimation.getSpring().setDampingRatio(0.494f);
        springAnimation.setStartVelocity(0.0f);
        springAnimation.start();
        SpringAnimation springAnimation2 = new SpringAnimation(this.mContainer, DynamicAnimation.SCALE_Y, 1.0f);
        springAnimation2.getSpring().setStiffness(405.823f);
        springAnimation2.getSpring().setDampingRatio(0.494f);
        springAnimation2.setStartVelocity(0.0f);
        springAnimation2.addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: X.0fr1
            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                WeekendVideoRedPacketAfterPublishDialog weekendVideoRedPacketAfterPublishDialog = this.LIZ;
                weekendVideoRedPacketAfterPublishDialog.mHandler.postDelayed(weekendVideoRedPacketAfterPublishDialog.mRunnable, 800L);
            }
        });
        springAnimation2.start();
    }

    public final void goSharePanel() {
        String requestId;
        this.goShare = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://aweme/detail/");
        sb.append(this.mItemId);
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("share_scene", "aweme_lite_video_redpacket");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C1147410fr6 c1147410fr6 = new C1147410fr6(strRelease, 1, this.mItemId, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme = this.mAweme;
        Integer numValueOf = null;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        C1147400fr5 c1147400fr5 = new C1147400fr5(this.mAweme, "homepage_hot", c882420Ycn.LIZIZ(requestId));
        C1145640foF c1145640foF = VideoRedPacketShareDialog.Companion;
        FragmentActivity activity = getActivity();
        C1147290fqu c1147290fqu = this.mRedPacketVideoTaskData;
        if (c1147290fqu != null) {
            numValueOf = Integer.valueOf(c1147290fqu.LJII());
        }
        String str = this.mItemId;
        c1145640foF.getClass();
        C1145640foF.LIZ(activity, numValueOf, str, c1147410fr6, c1147400fr5);
    }

    public final void updateViewStatusBeforeAnimation() {
        LinearLayout linearLayout = this.mLayoutCardFold;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout = this.mLayoutCard;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ImageView imageView = this.mIvClose;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        DmtTextView dmtTextView = this.mTvButtonContent;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        DmtTextView dmtTextView2 = this.mSubButtonContent;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(0);
        }
        ImageView imageView2 = this.mIvBgBottom;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        DmtTextView dmtTextView3 = this.mTvButtonContent;
        if (dmtTextView3 != null) {
            dmtTextView3.setScaleX(0.0f);
        }
        DmtTextView dmtTextView4 = this.mTvButtonContent;
        if (dmtTextView4 != null) {
            dmtTextView4.setScaleY(0.0f);
        }
        DmtTextView dmtTextView5 = this.mSubButtonContent;
        if (dmtTextView5 != null) {
            dmtTextView5.setScaleX(0.0f);
        }
        DmtTextView dmtTextView6 = this.mSubButtonContent;
        if (dmtTextView6 != null) {
            dmtTextView6.setScaleY(0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initView() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.WeekendVideoRedPacketAfterPublishDialog.initView():void");
    }

    public final void playOpenRedPacketAnimation() {
        float fDip2Px = UIUtils.dip2Px(getContext(), 100.0f);
        float fDip2Px2 = UIUtils.dip2Px(getContext(), 116.0f);
        ConstraintLayout constraintLayout = this.mLayoutCard;
        if (constraintLayout != null) {
            constraintLayout.setTranslationY(fDip2Px2);
        }
        float f = -fDip2Px;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mIvCover, "translationY", 0.0f, f);
        objectAnimatorOfFloat.setDuration(this.NUM_250);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mIvCover, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(this.NUM_250);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mIvOpen, "translationY", 0.0f, f);
        objectAnimatorOfFloat3.setDuration(this.NUM_250);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.mIvOpen, "scaleX", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(this.NUM_200);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.mIvOpen, "scaleY", 1.0f, 0.0f);
        objectAnimatorOfFloat5.setDuration(this.NUM_200);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0fqx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.updateViewStatusBeforeAnimation();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.updateViewStatusAfterAnimation();
                WeekendVideoRedPacketAfterPublishDialog weekendVideoRedPacketAfterPublishDialog = this.a;
                weekendVideoRedPacketAfterPublishDialog.mHandler.postDelayed(weekendVideoRedPacketAfterPublishDialog.mGoShareRunnable, 5000L);
            }
        });
        animatorSet.start();
        SpringAnimation springAnimation = new SpringAnimation(this.mLayoutCard, DynamicAnimation.TRANSLATION_Y, 0.0f);
        springAnimation.getSpring().setStiffness(405.823f);
        springAnimation.getSpring().setDampingRatio(0.494f);
        springAnimation.setStartVelocity(0.0f);
        springAnimation.start();
        DmtTextView dmtTextView = this.mTvButtonContent;
        DynamicAnimation.ViewProperty viewProperty = DynamicAnimation.SCALE_X;
        SpringAnimation springAnimation2 = new SpringAnimation(dmtTextView, viewProperty, 1.0f);
        springAnimation2.getSpring().setStiffness(405.823f);
        springAnimation2.getSpring().setDampingRatio(0.494f);
        springAnimation2.setStartVelocity(0.0f);
        springAnimation2.start();
        DmtTextView dmtTextView2 = this.mTvButtonContent;
        DynamicAnimation.ViewProperty viewProperty2 = DynamicAnimation.SCALE_Y;
        SpringAnimation springAnimation3 = new SpringAnimation(dmtTextView2, viewProperty2, 1.0f);
        springAnimation3.getSpring().setStiffness(405.823f);
        springAnimation3.getSpring().setDampingRatio(0.494f);
        springAnimation3.setStartVelocity(0.0f);
        springAnimation3.start();
        SpringAnimation springAnimation4 = new SpringAnimation(this.mSubButtonContent, viewProperty, 1.0f);
        springAnimation4.getSpring().setStiffness(405.823f);
        springAnimation4.getSpring().setDampingRatio(0.494f);
        springAnimation4.setStartVelocity(0.0f);
        springAnimation4.start();
        SpringAnimation springAnimation5 = new SpringAnimation(this.mSubButtonContent, viewProperty2, 1.0f);
        springAnimation5.getSpring().setStiffness(405.823f);
        springAnimation5.getSpring().setDampingRatio(0.494f);
        springAnimation5.setStartVelocity(0.0f);
        springAnimation5.start();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.Theme.Translucent.NoTitleBar);
    }

    public final void setData(C1147290fqu c1147290fqu, Aweme aweme) {
        String aid;
        this.mRedPacketVideoTaskData = c1147290fqu;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        this.mItemId = aid;
        this.mAweme = aweme;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C412560Fzn c412560FznLJIIIIZZ;
        String string;
        C412560Fzn c412560FznLJIIIIZZ2;
        C412550Fzm c412550FzmLIZIZ;
        Integer numLIZ;
        String string2;
        Resources resources;
        C412560Fzn c412560FznLJIIIIZZ3;
        C412550Fzm c412550FzmLIZIZ2;
        C412560Fzn c412560FznLJIIIIZZ4;
        String string3;
        Resources resources2;
        C412560Fzn c412560FznLJIIIIZZ5;
        C412550Fzm c412550FzmLIZ;
        String string4;
        Resources resources3;
        C412560Fzn c412560FznLJIIIIZZ6;
        C412550Fzm c412550FzmLIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        onEventVideoRedPacketShow();
        EventBusWrapper.post(new C2044207sr(false));
        this.mContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.kok);
        this.mIvOpen = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.m_s_res_0x7f0a5971);
        this.mTvButtonContent = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._1ty_res_0x7f0ab4e5);
        this.mSubButtonContent = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.zdw);
        this.mTvMainTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.xok);
        this.mLayoutAward = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.n_x_res_0x7f0a5f95);
        this.mAwardUnit = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._1q1_res_0x7f0ab46e);
        this.mTvFoot = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._2ah_res_0x7f0ab81e);
        this.mIvClose = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.iv_close);
        this.mIvCover = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.b3);
        this.mLayoutCard = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.n_s_res_0x7f0a5fb8);
        this.mLayoutCardFold = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.n_t_res_0x7f0a5fb9);
        this.mIvBgBottom = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.mnd);
        C1147290fqu c1147290fqu = this.mRedPacketVideoTaskData;
        if (c1147290fqu != null && (c412560FznLJIIIIZZ4 = c1147290fqu.LJIIIIZZ()) != null && c412560FznLJIIIIZZ4.LIZ() != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._4_5_res_0x7f0aca86);
            if (textView != null) {
                C1147290fqu c1147290fqu2 = this.mRedPacketVideoTaskData;
                if (c1147290fqu2 == null || (c412560FznLJIIIIZZ6 = c1147290fqu2.LJIIIIZZ()) == null || (c412550FzmLIZ2 = c412560FznLJIIIIZZ6.LIZ()) == null || (string4 = c412550FzmLIZ2.LIZIZ()) == null) {
                    Context context = getContext();
                    if (context != null && (resources3 = context.getResources()) != null) {
                        string4 = resources3.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11376e);
                    } else {
                        string4 = null;
                    }
                }
                textView.setText(string4);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.hqq);
            if (textView2 != null) {
                C1147290fqu c1147290fqu3 = this.mRedPacketVideoTaskData;
                if (c1147290fqu3 == null || (c412560FznLJIIIIZZ5 = c1147290fqu3.LJIIIIZZ()) == null || (c412550FzmLIZ = c412560FznLJIIIIZZ5.LIZ()) == null || (string3 = c412550FzmLIZ.LIZJ()) == null) {
                    Context context2 = getContext();
                    if (context2 != null && (resources2 = context2.getResources()) != null) {
                        string3 = resources2.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11376f);
                    } else {
                        string3 = null;
                    }
                }
                textView2.setText(string3);
            }
        }
        C1147290fqu c1147290fqu4 = this.mRedPacketVideoTaskData;
        if (c1147290fqu4 != null && (c412560FznLJIIIIZZ = c1147290fqu4.LJIIIIZZ()) != null && c412560FznLJIIIIZZ.LIZIZ() != null) {
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.j6c);
            if (textView3 != null) {
                C1147290fqu c1147290fqu5 = this.mRedPacketVideoTaskData;
                if (c1147290fqu5 == null || (c412560FznLJIIIIZZ3 = c1147290fqu5.LJIIIIZZ()) == null || (c412550FzmLIZIZ2 = c412560FznLJIIIIZZ3.LIZIZ()) == null || (string2 = c412550FzmLIZIZ2.LIZJ()) == null) {
                    Context context3 = getContext();
                    if (context3 != null && (resources = context3.getResources()) != null) {
                        string2 = resources.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f113770);
                    } else {
                        string2 = null;
                    }
                }
                textView3.setText(string2);
            }
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.j6b);
            if (textView4 != null) {
                C1147290fqu c1147290fqu6 = this.mRedPacketVideoTaskData;
                if (c1147290fqu6 == null || (c412560FznLJIIIIZZ2 = c1147290fqu6.LJIIIIZZ()) == null || (c412550FzmLIZIZ = c412560FznLJIIIIZZ2.LIZIZ()) == null || (numLIZ = c412550FzmLIZIZ.LIZ()) == null || (string = numLIZ.toString()) == null) {
                    string = "0";
                }
                textView4.setText(string);
            }
        }
        DmtTextView dmtTextView = this.mTvButtonContent;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS50S0100000_13(this, 260));
        }
        DmtTextView dmtTextView2 = this.mSubButtonContent;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS50S0100000_13(this, 261));
        }
        ImageView imageView = this.mIvClose;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 262));
        }
        initView();
        HashMap map = new HashMap();
        map.put("activity_name", "millionaire");
        map.put("pop_name", "video_redpacket");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feedpage_activity_pop_show", map, "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.WeekendRedPacketMobHelper", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.WeekendRedPacketMobHelper", "mobPopShow", "()V", "0");
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d14eb, viewGroup, false);
    }
}

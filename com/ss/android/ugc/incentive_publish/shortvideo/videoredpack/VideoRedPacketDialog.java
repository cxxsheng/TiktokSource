package com.ss.android.ugc.incentive_publish.shortvideo.videoredpack;

import X.C0WJ2;
import X.C1145640foF;
import X.C1147110fqc;
import X.C1147140fqf;
import X.C1147160fqh;
import X.C1147190fqk;
import X.C1147270fqs;
import X.C1147300fqv;
import X.C1147400fr5;
import X.C1147410fr6;
import X.C1972707hK;
import X.C318970CVo;
import X.C569390MEs;
import X.C817760Vvn;
import X.C882420Ycn;
import X.InterfaceC1147080fqZ;
import X.InterfaceC1147390fr4;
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
import android.text.TextUtils;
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
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.IShortVideoTaskService;
import com.ss.android.ugc.aweme.goldbooster_api.model.DialogCloseWay;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketDialog;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class VideoRedPacketDialog extends DialogFragment {
    public static final C1147110fqc Companion = new C1147110fqc();
    public final long NUM_200;
    public final long NUM_250;
    public final long NUM_800;
    public boolean addEmoji;
    public DmtTextView mAwardNum;
    public DmtTextView mAwardUnit;
    public Aweme mAweme;
    public boolean mClickTag;
    public ViewGroup mCommentLayout;
    public C1147300fqv mConsumeData;
    public ConstraintLayout mContainer;
    public Integer mCurrentType;
    public C0WJ2 mDialogInfo;
    public ViewGroup mEmojiLayout;
    public String mEnterFrom;
    public final Handler mHandler;
    public final IGoldBoosterDialog mIGoldBoosterDialog;
    public C1147300fqv mInitData;
    public RemoteImageView mIvAvatar1;
    public RemoteImageView mIvAvatar2;
    public ImageView mIvBg;
    public ImageView mIvBgBottom;
    public ImageView mIvClose;
    public ImageView mIvOpen;
    public LinearLayout mLayoutAward;
    public LinearLayout mLayoutCard;
    public LinearLayout mLayoutCover;
    public InterfaceC1147390fr4 mOnRedPacketDialogShow;
    public String mPublisherUid;
    public final Runnable mRunnable;
    public String mStickers;
    public DmtTextView mTvButtonContent;
    public DmtTextView mTvCoverMainTitle;
    public TextView mTvDescText;
    public DmtTextView mTvFoot;
    public DmtTextView mTvMainTips;
    public DmtTextView mTvMainTitle;
    public TextView mTvNickName1;
    public TextView mTvNickName2;
    public String mItemId = "";
    public final Lazy shortVideoTaskService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(572));
    public final Lazy jumperService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(571));

    @JvmStatic
    public static final void showVideoRedPacketDialog(FragmentActivity fragmentActivity, C1147270fqs c1147270fqs, InterfaceC1147390fr4 interfaceC1147390fr4, Boolean bool) {
        Companion.getClass();
        C1147110fqc.LIZ(fragmentActivity, c1147270fqs, interfaceC1147390fr4, bool);
    }

    @JvmStatic
    public static final void showVideoRedPacketResultDialog(FragmentActivity fragmentActivity, C1147270fqs c1147270fqs, InterfaceC1147390fr4 interfaceC1147390fr4) {
        Companion.getClass();
        C1147110fqc.LIZIZ(fragmentActivity, c1147270fqs, interfaceC1147390fr4);
    }

    public final boolean getAddEmoji() {
        return this.addEmoji;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final IAdsUriJumperService getJumperService() {
        return (IAdsUriJumperService) this.jumperService$delegate.getValue();
    }

    public final IShortVideoTaskService getShortVideoTaskService() {
        return (IShortVideoTaskService) this.shortVideoTaskService$delegate.getValue();
    }

    public final void closeDialog() {
        try {
            InterfaceC1147390fr4 interfaceC1147390fr4 = this.mOnRedPacketDialogShow;
            if (interfaceC1147390fr4 != null) {
                interfaceC1147390fr4.dismiss();
            }
            dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.inc5.sho.vid32.vid202", "clodi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        QmiHandler.removeCallbacks2(this.mHandler, this.mRunnable);
        InterfaceC1147390fr4 interfaceC1147390fr4 = this.mOnRedPacketDialogShow;
        if (interfaceC1147390fr4 != null) {
            interfaceC1147390fr4.dismiss();
        }
    }

    public final void openRedPacket() {
        getShortVideoTaskService().openRedPacket(this.mPublisherUid, this.mItemId, this.mStickers, new InterfaceC1147080fqZ<C1147300fqv>() { // from class: X.0fqt
            @Override // X.InterfaceC1147080fqZ
            public final void onFailed(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                Context context = this.LIZ.getContext();
                if (context != null) {
                    DmtToast.makeNegativeToast(context, errMsg, 0).show();
                }
                this.LIZ.closeDialog();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("type", C1147190fqk.LIZIZ(this.LIZ.isVideoAuthor()));
                eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, "");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("redpacket_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketDialog", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketDialog$openRedPacket$1", "onFailed", "(Ljava/lang/String;)V", "0");
            }

            @Override // X.InterfaceC1147080fqZ
            public final void onSuccess(C1147300fqv c1147300fqv) throws Throwable {
                C1147300fqv c1147300fqv2 = c1147300fqv;
                if (c1147300fqv2 != null) {
                    VideoRedPacketDialog videoRedPacketDialog = this.LIZ;
                    videoRedPacketDialog.mConsumeData = c1147300fqv2;
                    videoRedPacketDialog.showResultPanel(c1147300fqv2);
                    this.LIZ.playOpenRedPacketAnimation();
                    if (this.LIZ.getShortVideoTaskService().showRightTopVideoRedPacketEntrance() && C3063010o.LIZ() && !this.LIZ.isVideoAuthor()) {
                        EventBusWrapper.post(new Object(c1147300fqv2) { // from class: X.0La1
                            public final C1147300fqv LIZ;

                            public final int hashCode() {
                                return Objects.hash(this.LIZ);
                            }

                            public final String toString() {
                                return CheckNpe.toStringFormat("ChangeRedPacketStyleEvent:%s", this.LIZ);
                            }

                            {
                                Intrinsics.checkNotNullParameter(c1147300fqv2, "data");
                                this.LIZ = c1147300fqv2;
                            }

                            public final boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (!(obj instanceof C549460La1)) {
                                    return false;
                                }
                                return CheckNpe.checkEqual(new Object[]{((C549460La1) obj).LIZ}, new Object[]{this.LIZ});
                            }
                        });
                    }
                    if (c1147300fqv2.LJIILL() == 2 || c1147300fqv2.LJIILL() == 1) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("type", C1147190fqk.LIZIZ(this.LIZ.isVideoAuthor()));
                        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, ProfileManager.VERSION);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("redpacket_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketDialog", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketDialog$openRedPacket$1", "onSuccess", "(Lcom/ss/android/ugc/aweme/goldbooster_api/model/PublishRedPacketStatusData;)V", "0");
                    }
                }
            }
        });
    }

    public final void updateViewStatusAfterAnimation() {
        ImageView imageView = this.mIvOpen;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        LinearLayout linearLayout = this.mLayoutCover;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    public final boolean isVideoAuthor() {
        String uid;
        User author;
        Aweme aweme = this.mAweme;
        String uid2 = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            uid2 = curUser.getUid();
        }
        return Intrinsics.areEqual(uid, uid2);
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

    public final void updateViewStatusBeforeAnimation() {
        LinearLayout linearLayout = this.mLayoutCard;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        DmtTextView dmtTextView = this.mTvButtonContent;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        ImageView imageView = this.mIvBgBottom;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        DmtTextView dmtTextView2 = this.mTvButtonContent;
        if (dmtTextView2 != null) {
            dmtTextView2.setScaleX(0.0f);
        }
        DmtTextView dmtTextView3 = this.mTvButtonContent;
        if (dmtTextView3 != null) {
            dmtTextView3.setScaleY(0.0f);
        }
    }

    public VideoRedPacketDialog() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoRedPacketDialog_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mRunnable = new Runnable() { // from class: X.0LZd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.openRedPacket();
            }
        };
        this.mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();
        this.mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.VIDEO_RED_PACK.getValue(), -1);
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
        Integer num = this.mCurrentType;
        if (num != null && num.intValue() == 1) {
            springAnimation.addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: X.0fqy
                @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
                public final void onAnimationEnd(DynamicAnimation<? extends DynamicAnimation<?>> dynamicAnimation, boolean z, float f, float f2) {
                    ImageView imageView = this.LIZ.mIvClose;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    VideoRedPacketDialog videoRedPacketDialog = this.LIZ;
                    if (videoRedPacketDialog.mClickTag) {
                        videoRedPacketDialog.mHandler.postDelayed(videoRedPacketDialog.mRunnable, 2000L);
                    }
                }
            });
        }
        springAnimation2.start();
    }

    public final void onClickButtonContent() {
        C1147300fqv c1147300fqv;
        Integer numValueOf;
        String requestId;
        Integer numValueOf2;
        IAdsUriJumperService jumperService;
        String strLIZ;
        Integer num = this.mCurrentType;
        if (num != null && num.intValue() == 1) {
            c1147300fqv = this.mConsumeData;
        } else {
            c1147300fqv = this.mInitData;
        }
        String aid = null;
        if (c1147300fqv != null) {
            numValueOf = Integer.valueOf(c1147300fqv.LIZJ());
            if (numValueOf != null && numValueOf.intValue() == 0) {
                closeDialog();
                return;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return;
        }
        if (numValueOf.intValue() == 1) {
            Context context = getContext();
            if (context != null && (jumperService = getJumperService()) != null) {
                if (c1147300fqv != null) {
                    strLIZ = c1147300fqv.LIZ();
                } else {
                    strLIZ = null;
                }
                jumperService.startAdsAppActivity(context, strLIZ, "");
            }
            boolean zIsVideoAuthor = isVideoAuthor();
            boolean zIsVideoAuthor2 = isVideoAuthor();
            Aweme aweme = this.mAweme;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            C1147140fqf.LIZ(C569390MEs.LIZLLL(zIsVideoAuthor2, aid, c1147300fqv) ? 1 : 0, "2", "", zIsVideoAuthor);
            closeDialog();
            return;
        }
        if (numValueOf.intValue() == 2) {
            return;
        }
        if (numValueOf.intValue() == 3) {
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
            Aweme aweme2 = this.mAweme;
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            } else {
                requestId = null;
            }
            C1147400fr5 c1147400fr5 = new C1147400fr5(this.mAweme, this.mEnterFrom, c882420Ycn.LIZIZ(requestId));
            C1145640foF c1145640foF = VideoRedPacketShareDialog.Companion;
            FragmentActivity activity = getActivity();
            if (c1147300fqv != null) {
                numValueOf2 = Integer.valueOf(c1147300fqv.LJIILJJIL());
            } else {
                numValueOf2 = null;
            }
            String str = this.mItemId;
            c1145640foF.getClass();
            C1145640foF.LIZ(activity, numValueOf2, str, c1147410fr6, c1147400fr5);
            closeDialog();
            Integer num2 = this.mCurrentType;
            if (num2 == null || num2.intValue() != 1) {
                return;
            }
            boolean zIsVideoAuthor3 = isVideoAuthor();
            boolean zIsVideoAuthor4 = isVideoAuthor();
            Aweme aweme3 = this.mAweme;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            }
            C1147140fqf.LIZ(C569390MEs.LIZLLL(zIsVideoAuthor4, aid, this.mConsumeData) ? 1 : 0, "2", "", zIsVideoAuthor3);
            return;
        }
        if (numValueOf.intValue() != 4) {
            return;
        }
        Aweme aweme4 = this.mAweme;
        if (aweme4 != null) {
            EventBusWrapper.post(new C318970CVo(aweme4.getAid()));
            closeDialog();
        }
        new C1147140fqf().onEventRedPacketToastClick("share");
    }

    public final void playOpenRedPacketAnimation() {
        float fDip2Px = UIUtils.dip2Px(getContext(), 100.0f);
        float fDip2Px2 = UIUtils.dip2Px(getContext(), 116.0f);
        float f = -fDip2Px;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mLayoutCover, "translationY", 0.0f, f);
        objectAnimatorOfFloat.setDuration(this.NUM_250);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mLayoutCover, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(this.NUM_250);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.mIvOpen, "translationY", 0.0f, f);
        objectAnimatorOfFloat3.setDuration(this.NUM_250);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.mIvOpen, "scaleX", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(this.NUM_200);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.mIvOpen, "scaleY", 1.0f, 0.0f);
        objectAnimatorOfFloat5.setDuration(this.NUM_200);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0fqz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.updateViewStatusAfterAnimation();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.updateViewStatusBeforeAnimation();
            }
        });
        animatorSet.start();
        SpringAnimation springAnimation = new SpringAnimation(this.mLayoutCard, DynamicAnimation.TRANSLATION_Y, -fDip2Px2);
        springAnimation.getSpring().setStiffness(405.823f);
        springAnimation.getSpring().setDampingRatio(0.494f);
        springAnimation.setStartVelocity(0.0f);
        springAnimation.start();
        SpringAnimation springAnimation2 = new SpringAnimation(this.mTvButtonContent, DynamicAnimation.SCALE_X, 1.0f);
        springAnimation2.getSpring().setStiffness(405.823f);
        springAnimation2.getSpring().setDampingRatio(0.494f);
        springAnimation2.setStartVelocity(0.0f);
        springAnimation2.start();
        SpringAnimation springAnimation3 = new SpringAnimation(this.mTvButtonContent, DynamicAnimation.SCALE_Y, 1.0f);
        springAnimation3.getSpring().setStiffness(405.823f);
        springAnimation3.getSpring().setDampingRatio(0.494f);
        springAnimation3.setStartVelocity(0.0f);
        springAnimation3.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initView() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketDialog.initView():void");
    }

    public final void setAddEmoji(boolean z) {
        this.addEmoji = z;
    }

    public final void setClickTag(boolean z) {
        this.mClickTag = z;
    }

    public final void setOnRedPacketDialogShowListener(InterfaceC1147390fr4 interfaceC1147390fr4) {
        this.mOnRedPacketDialogShow = interfaceC1147390fr4;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.Theme.Translucent.NoTitleBar);
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onHandleEvent(C1147160fqh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, "dismiss")) {
            this.mIGoldBoosterDialog.mobCloseEvent(DialogCloseWay.DIALOG_OVERLAP, this.mDialogInfo);
            dismiss();
        }
    }

    public final void showResultPanel(C1147300fqv c1147300fqv) throws Throwable {
        String strLIZLLL = c1147300fqv.LIZLLL();
        if (strLIZLLL != null) {
            TextView textView = this.mTvDescText;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.mTvDescText;
            if (textView2 != null) {
                textView2.setText(strLIZLLL);
            }
        }
        if (c1147300fqv.LJIIL() == 1) {
            handleOpenRedPacketSuccess(c1147300fqv);
        } else {
            if (c1147300fqv.LJIIL() != 4) {
                return;
            }
            handleOpenRedPacketNoMore(c1147300fqv);
        }
    }

    private final void handleOpenRedPacketNoMore(C1147300fqv c1147300fqv) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        Resources resources;
        DmtTextView dmtTextView = this.mTvMainTitle;
        String string = null;
        if (dmtTextView != null) {
            layoutParams = dmtTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 91.0f);
        DmtTextView dmtTextView2 = this.mTvMainTitle;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams2);
        }
        DmtTextView dmtTextView3 = this.mTvMainTitle;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextSize(1, 18.0f);
        }
        DmtTextView dmtTextView4 = this.mTvMainTitle;
        if (dmtTextView4 != null) {
            dmtTextView4.setTextColor(C817760Vvn.LIZIZ(com.ss.android.ugc.aweme.R.color.__res_0x7f060d7c));
        }
        DmtTextView dmtTextView5 = this.mTvMainTitle;
        if (dmtTextView5 != null) {
            dmtTextView5.setText(c1147300fqv.LJIIJ());
        }
        DmtTextView dmtTextView6 = this.mTvButtonContent;
        if (dmtTextView6 != null) {
            if (!TextUtils.isEmpty(c1147300fqv.LIZIZ())) {
                string = c1147300fqv.LIZIZ();
            } else {
                Context context = getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    string = resources.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1136f6);
                }
            }
            dmtTextView6.setText(string);
        }
    }

    private final void onEventVideoRedPacketShow(String str) {
        String str2;
        int iLJIILL;
        C1147140fqf c1147140fqf = new C1147140fqf();
        c1147140fqf.LIZ = str;
        if (this.mClickTag) {
            str2 = "click_show";
        } else {
            str2 = "auto_show";
        }
        C1147300fqv c1147300fqv = this.mInitData;
        if (c1147300fqv != null) {
            iLJIILL = c1147300fqv.LJIILL();
        } else {
            iLJIILL = -1;
        }
        String reason = String.valueOf(C1147190fqk.LIZ(iLJIILL));
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", c1147140fqf.LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_redpacket_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketEvent", "onEventVideoRedPacketShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    private final void handleOpenRedPacketSuccess(C1147300fqv c1147300fqv) throws Throwable {
        Resources resources;
        String string;
        Resources resources2;
        DmtTextView dmtTextView = this.mTvMainTitle;
        String string2 = null;
        if (dmtTextView != null) {
            if (!TextUtils.isEmpty(c1147300fqv.LJII())) {
                string = c1147300fqv.LJII();
            } else {
                Context context = getContext();
                if (context != null && (resources2 = context.getResources()) != null) {
                    string = resources2.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1136f0);
                } else {
                    string = null;
                }
            }
            dmtTextView.setText(string);
        }
        DmtTextView dmtTextView2 = this.mAwardNum;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(c1147300fqv.LJIIIZ());
        }
        DmtTextView dmtTextView3 = this.mAwardUnit;
        if (dmtTextView3 != null) {
            dmtTextView3.setText(c1147300fqv.LJIILIIL());
        }
        DmtTextView dmtTextView4 = this.mTvButtonContent;
        if (dmtTextView4 != null) {
            if (!TextUtils.isEmpty(c1147300fqv.LIZIZ())) {
                string2 = c1147300fqv.LIZIZ();
            } else {
                Context context2 = getContext();
                if (context2 != null && (resources = context2.getResources()) != null) {
                    string2 = resources.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1136ea);
                }
            }
            dmtTextView4.setText(string2);
        }
        ImageView imageView = this.mIvClose;
        if (imageView != null) {
            imageView.setImageResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f08235d);
        }
        if (!this.addEmoji) {
            this.addEmoji = true;
            boolean zIsVideoAuthor = isVideoAuthor();
            Aweme aweme = this.mAweme;
            Intrinsics.checkNotNull(aweme);
            C569390MEs.LIZ(c1147300fqv, zIsVideoAuthor, aweme, this.mCommentLayout, this.mEmojiLayout);
        }
    }

    public final void setData(C1147270fqs c1147270fqs, int i) {
        if (c1147270fqs != null) {
            c1147270fqs.getClass();
            this.mInitData = null;
            c1147270fqs.getClass();
            this.mPublisherUid = null;
            c1147270fqs.getClass();
            this.mItemId = null;
            c1147270fqs.getClass();
            this.mStickers = null;
            c1147270fqs.getClass();
            this.mEnterFrom = null;
            c1147270fqs.getClass();
            this.mAweme = null;
        }
        this.mCurrentType = Integer.valueOf(i);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        onEventVideoRedPacketShow("video_play_redpacket");
        onEventVideoRedPacketShow(C1147190fqk.LIZIZ(isVideoAuthor()));
        this.mContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.kok);
        this.mIvOpen = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.m_s_res_0x7f0a5971);
        this.mTvButtonContent = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._1ty_res_0x7f0ab4e5);
        this.mTvMainTips = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._2no_res_0x7f0aba33);
        this.mTvMainTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.xok);
        this.mLayoutAward = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.n_x_res_0x7f0a5f95);
        this.mAwardNum = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._1qw_res_0x7f0ab469);
        this.mAwardUnit = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._1q1_res_0x7f0ab46e);
        this.mTvFoot = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._2ah_res_0x7f0ab81e);
        this.mIvClose = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.iv_close);
        this.mLayoutCard = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.n_s_res_0x7f0a5fb8);
        this.mLayoutCover = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.oak);
        this.mTvCoverMainTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._116_res_0x7f0ab62d);
        this.mIvBgBottom = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.mnd);
        this.mIvAvatar1 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.ual);
        this.mTvNickName1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.uan);
        this.mIvAvatar2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.uam);
        this.mTvNickName2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.uao);
        this.mCommentLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.oac);
        this.mEmojiLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.obv);
        this.mIvBg = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.b1);
        this.mTvDescText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id._14p_res_0x7f0ab694);
        ImageView imageView = this.mIvOpen;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 253));
        }
        DmtTextView dmtTextView = this.mTvButtonContent;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS50S0100000_13(this, 254));
        }
        ImageView imageView2 = this.mIvClose;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS50S0100000_13(this, 255));
        }
        DmtTextView dmtTextView2 = this.mTvFoot;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS50S0100000_13(this, 256));
        }
        initView();
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
        InterfaceC1147390fr4 interfaceC1147390fr4 = this.mOnRedPacketDialogShow;
        if (interfaceC1147390fr4 != null) {
            interfaceC1147390fr4.LIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d1488, viewGroup, false);
    }
}

package com.ss.android.ugc.aweme.follow.innerpush;

import X.C0XNL;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FollowInnerPushWidget extends BaseBannerView {
    public final String TAG = "FollowInnerPushWidget";
    public FollowInnerPushContent content;
    public final CircleImageView mAvatar;
    public FrameLayout mAvatarFl;
    public final CircleImageView mAvatarIcon;
    public final FrameLayout mAvatarIconFl;
    public final DmtTextView mDescription;
    public final FrameLayout mPushActionFl;
    public final AppCompatImageView mPushActionIv;
    public final DmtTextView mPushActionTv;
    public final CircleImageView mPushAvatarFirst;
    public RelativeLayout mPushAvatarFl;
    public final CircleImageView mPushAvatarSecond;
    public final View mRootView;
    public final DmtTextView mTag;
    public final DmtTextView mTitle;

    public boolean com_ss_android_ugc_aweme_follow_innerpush_FollowInnerPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_follow_innerpush_FollowInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        mobPushEvent("show");
    }

    public final void recordBtmInfo() {
        FollowInnerPushContent followInnerPushContent = this.content;
        if (followInnerPushContent != null && followInnerPushContent.getSchema() != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StartNodeInfo startNodeInfo = new StartNodeInfo();
            startNodeInfo.setType("inner_push");
            startNodeInfo.getExtraInfo().putOpt("schema", followInnerPushContent.getSchema());
            btmSDK.externalEvoke(startNodeInfo);
        }
    }

    public FollowInnerPushWidget() {
        View mRootView = View.inflate(getContext(), R.layout.__res_0x7f0d11cc, this);
        this.mRootView = mRootView;
        this.mAvatar = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.avatar_iv);
        this.mAvatarIconFl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.bev);
        this.mAvatarIcon = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.bet);
        this.mAvatarFl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.bd5);
        this.mPushAvatarFirst = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.u8c);
        this.mPushAvatarSecond = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.u8e);
        this.mPushAvatarFl = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.u8a);
        this.mTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.si5);
        this.mTag = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.rx_);
        this.mDescription = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.ehv);
        this.mPushActionFl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.u7__res_0x7f0a8ae5);
        this.mPushActionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.u7_);
        this.mPushActionIv = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.u79);
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        configClickListener(mRootView, new ALambdaS909S0100000_25(this, 85));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            mobPushEvent("slide_up");
        }
    }

    private final void bindTitle(FollowInnerPushContent followInnerPushContent) {
        String title = followInnerPushContent.getTitle();
        if (title != null) {
            this.mTitle.setText(title);
        }
    }

    private final void bindActionView(FollowInnerPushContent followInnerPushContent) {
        String actionWord = followInnerPushContent.getActionWord();
        if (actionWord != null) {
            this.mPushActionTv.setText(actionWord);
        } else {
            this.mPushActionTv.setVisibility(8);
            this.mPushActionIv.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof FollowInnerPushContent)) {
            return;
        }
        FollowInnerPushContent followInnerPushContent = (FollowInnerPushContent) content;
        this.content = followInnerPushContent;
        bindHeadImage(followInnerPushContent);
        bindTitle(followInnerPushContent);
        bindTag(followInnerPushContent);
        bindDescription(followInnerPushContent);
        bindActionView(followInnerPushContent);
    }

    private final void bindDescription(FollowInnerPushContent followInnerPushContent) {
        if (!TextUtils.isEmpty(followInnerPushContent.getDescriptionPrefix())) {
            SpannableString spannableString = new SpannableString(followInnerPushContent.getDescriptionPrefix());
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
            String descriptionPrefix = followInnerPushContent.getDescriptionPrefix();
            Intrinsics.checkNotNull(descriptionPrefix);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, descriptionPrefix.length(), 33);
            this.mDescription.append(spannableString);
        }
        CharSequence text = followInnerPushContent.getText();
        if (text != null) {
            this.mDescription.append(text);
        }
    }

    private final void bindHeadImage(FollowInnerPushContent followInnerPushContent) {
        this.mAvatarFl.setVisibility(0);
        this.mPushAvatarFl.setVisibility(8);
        FrescoHelper.bindImage((RemoteImageView) this.mAvatar, followInnerPushContent.getAvatarUrl());
        this.mAvatarIcon.setImageURI(ImageRequestBuilder.newBuilderWithResourceId(R.drawable.im_feed_awemenotice_ic_notice_publish_new).build().getSourceUri());
    }

    private final void bindTag(FollowInnerPushContent followInnerPushContent) {
        String extTag = followInnerPushContent.getExtTag();
        if (extTag != null && extTag.length() != 0) {
            this.mTag.setText(followInnerPushContent.getExtTag());
            this.mTag.setVisibility(0);
        } else {
            this.mTag.setVisibility(8);
        }
    }

    public final void openByDeepLink(String str) {
        if (str != null) {
            try {
                Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
                intent.setData(Uri.parse(str));
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    DeepLinkServiceImpl.LIZ().deeplink(currentActivity, intent, DeepLinkEnv$FromScene.INNER_PUSH);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fo.inn.fol71", "opbdeelin", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e(this.TAG, th);
            }
        }
    }

    public final void mobPushEvent(String str) {
        FollowInnerPushContent followInnerPushContent = this.content;
        if (followInnerPushContent != null) {
            Pair[] pairArr = new Pair[1];
            String chatType = followInnerPushContent.getChatType();
            if (chatType == null) {
                chatType = "";
            }
            pairArr[0] = TuplesKt.to("chat_type", chatType);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            InnerPushMobParams innerPushMobParams = new InnerPushMobParams("", new LinkedHashMap(), "");
            innerPushMobParams.setActionType(str);
            innerPushMobParams.setExtra(mapMutableMapOf);
            innerPushMobParams.setBannerRequestId(getInnerPushRequestId());
            InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(innerPushMobParams, followInnerPushContent.getPushMessage());
        }
    }

    public final void configClickListener(View view, Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, listener, 566));
    }

    public static boolean com_ss_android_ugc_aweme_follow_innerpush_FollowInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FollowInnerPushWidget followInnerPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(followInnerPushWidget.com_ss_android_ugc_aweme_follow_innerpush_FollowInnerPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, followInnerPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.inn.fol71", "com_ss_android_ugc_aweme_follow_innerpush_FollowInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}

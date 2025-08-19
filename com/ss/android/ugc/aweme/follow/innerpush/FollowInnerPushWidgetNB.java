package com.ss.android.ugc.aweme.follow.innerpush;

import X.C0XNL;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FollowInnerPushWidgetNB extends BaseBannerViewNormative {
    public final String a;
    public FollowInnerPushContent b;
    public final Function0<Unit> c;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        String chatType;
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        Map<String, String> generalParams = normativeBannerMobParams.getGeneralParams();
        FollowInnerPushContent followInnerPushContent = this.b;
        if (followInnerPushContent == null || (chatType = followInnerPushContent.getChatType()) == null) {
            chatType = "";
        }
        generalParams.put("chat_type", chatType);
        return normativeBannerMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowInnerPushWidgetNB(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = "FollowInnerPushWidget";
        this.c = new ALambdaS856S0100000_25(this, 184);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.inn.fol59", "com_ss_android_ugc_aweme_follow_innerpush_FollowInnerPushWidgetNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) {
        boolean z;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof FollowInnerPushContent)) {
            return;
        }
        FollowInnerPushContent followInnerPushContent = (FollowInnerPushContent) content;
        this.b = followInnerPushContent;
        BaseBannerViewNormative.setAvatarLeftImgRes$default(this, followInnerPushContent.getAvatarUrl(), (AvatarResType) null, (String) null, 6, (Object) null);
        BaseBannerViewNormative.setAvatarIconImgRes$default(this, R.drawable.im_feed_awemenotice_ic_notice_publish_new, 0, 2, (Object) null);
        String title = followInnerPushContent.getTitle();
        if (title != null) {
            BaseBannerViewNormative.setTitleMain$default(this, title, 0, 2, null);
        }
        String extTag = followInnerPushContent.getExtTag();
        if (extTag != null && extTag.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str = "";
        if (!z) {
            String extTag2 = followInnerPushContent.getExtTag();
            if (extTag2 == null) {
                extTag2 = "";
            }
            BaseBannerViewNormative.setTitleNameTag$default(this, extTag2, 0, 2, null);
        }
        if (!TextUtils.isEmpty(followInnerPushContent.getDescriptionPrefix())) {
            String descriptionPrefix = followInnerPushContent.getDescriptionPrefix();
            if (descriptionPrefix != null) {
                str = descriptionPrefix;
            }
            BaseBannerViewNormative.setDescriptionFirst$default(this, str, 0, 2, null);
        }
        if (!TextUtils.isEmpty(followInnerPushContent.getText())) {
            BaseBannerViewNormative.setDescriptionMain$default(this, followInnerPushContent.getText(), false, 0, 6, null);
        }
        String actionWord = followInnerPushContent.getActionWord();
        if (actionWord != null) {
            BaseBannerViewNormative.setTailText$default(this, actionWord, false, false, 6, null);
        } else {
            setTailArrow(true);
        }
    }
}

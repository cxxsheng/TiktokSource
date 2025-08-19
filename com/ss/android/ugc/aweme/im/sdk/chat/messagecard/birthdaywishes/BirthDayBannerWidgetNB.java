package com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes;

import X.C0FF8;
import X.C0XNL;
import X.C1748690vUu;
import X.C2245271Cna;
import X.C2245971Coi;
import X.C817760Vvn;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ABIMModifyBirthdayEmojiTextColor;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.service.experiment.ABImPushBannerBtnBgSettings;
import com.ss.android.ugc.aweme.im.service.experiment.ABImPushBannerUIOpt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BirthDayBannerWidgetNB extends BaseBannerViewNormative {
    public BirthDayWishPushContent a;
    public EntryLightInteractionConf b;
    public final Lazy c;
    public final Function0<Unit> d;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.d;
    }

    public final boolean getEnableBirthdayEmoji() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        String name;
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        normativeBannerMobParams.getGeneralParams().put("chat_type", "birthday_remind");
        normativeBannerMobParams.getGeneralParams().put("push_type", "birthday_remind");
        normativeBannerMobParams.getGeneralParams().put("enter_from", C2245971Coi.LIZ());
        normativeBannerMobParams.getGeneralParams().put("type_tag", "birthday_wishes");
        normativeBannerMobParams.getGeneralParams().put("im_push_type", "birthday_wishes");
        if (ABImPushBannerUIOpt.LIZ() > 0) {
            Map<String, String> generalParams = normativeBannerMobParams.getGeneralParams();
            EntryLightInteractionConf entryLightInteractionConf = this.b;
            if (entryLightInteractionConf == null || (name = entryLightInteractionConf.getName()) == null) {
                name = "";
            }
            generalParams.put("im_interaction_name", name);
        }
        return normativeBannerMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BirthDayBannerWidgetNB(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(616));
        this.d = new ALambdaS879S0100000_48(this, 219);
    }

    public final void LIZ(IMUser iMUser) {
        UrlModel avatarThumb;
        List<String> urlList = null;
        if (iMUser != null) {
            avatarThumb = iMUser.getAvatarThumb();
            if (avatarThumb != null) {
                urlList = avatarThumb.getUrlList();
            }
        } else {
            avatarThumb = null;
        }
        if (C1748690vUu.LIZIZ(urlList)) {
            setAvatarLeftImgRes(avatarThumb, "BirthDayBannerWidgetNB3");
        } else {
            ImFrescoHelper.LIZ.getClass();
            ImFrescoHelper.LJJIL("BirthDayBannerWidgetNB3", "");
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mes2.bir.BirthDayBannerWidgetNB", "com_ss_android_ugc_aweme_im_sdk_chat_messagecard_birthdaywishes_BirthDayBannerWidgetNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) {
        List<String> urlList;
        String secUid;
        boolean z;
        String strLIZIZ;
        String strLIZIZ2;
        String strLJ;
        IMUser user;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof BirthDayWishPushContent)) {
            return;
        }
        BirthDayWishPushContent birthDayWishPushContent = (BirthDayWishPushContent) content;
        BirthDayBannerWidgetNB birthDayBannerWidgetNB = this;
        birthDayBannerWidgetNB.a = birthDayWishPushContent;
        String title = birthDayWishPushContent.getTitle();
        if (title == null) {
            title = "";
        }
        int i = 0;
        Object obj = null;
        BaseBannerViewNormative.setTitleMain$default(birthDayBannerWidgetNB, title, 0, 2, null);
        BaseBannerViewNormative.setDescriptionMain$default(birthDayBannerWidgetNB, birthDayWishPushContent.getContent(), false, 0, 6, null);
        String relationTag = birthDayWishPushContent.getRelationTag();
        if (relationTag != null) {
            BaseBannerViewNormative.setTitleNameTag$default(birthDayBannerWidgetNB, relationTag, 0, 2, null);
        }
        String imageUrl = birthDayWishPushContent.getImageUrl();
        if (imageUrl != null && imageUrl.length() > 0) {
            BaseBannerViewNormative.setAvatarLeftImgRes$default(birthDayBannerWidgetNB, imageUrl, (AvatarResType) null, "BirthDayBannerWidgetNB1", 2, (Object) null);
        } else {
            IMUser user2 = birthDayWishPushContent.getUser();
            if (user2 != null) {
                UrlModel avatarThumb = user2.getAvatarThumb();
                if (avatarThumb != null) {
                    urlList = avatarThumb.getUrlList();
                } else {
                    urlList = null;
                }
                if (C1748690vUu.LIZIZ(urlList)) {
                    birthDayBannerWidgetNB.setAvatarLeftImgRes(avatarThumb, "BirthDayBannerWidgetNB2");
                } else {
                    ImFrescoHelper.LIZ.getClass();
                    ImFrescoHelper.LJJIL("BirthDayBannerWidget2", "");
                }
            } else {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = "";
                c0ff8.LIZ.LIZIZ = birthDayWishPushContent.getFromSecUid();
                FriendActivePushHandler.Companion.getClass();
                c0ff8.LIZJ(FriendActivePushHandler.tag);
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS932S0100000_48(birthDayBannerWidgetNB, 198));
            }
        }
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        BirthDayWishPushContent birthDayWishPushContent2 = birthDayBannerWidgetNB.a;
        if (birthDayWishPushContent2 != null && (user = birthDayWishPushContent2.getUser()) != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        birthDayBannerWidgetNB.b = lightInteractionService.LJIIIIZZ("birthday_wish", secUid);
        if (ABImPushBannerUIOpt.LIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114962);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            EntryLightInteractionConf entryLightInteractionConf = birthDayBannerWidgetNB.b;
            if (entryLightInteractionConf != null) {
                strLJ = entryLightInteractionConf.LJ();
            } else {
                strLJ = null;
            }
            birthDayBannerWidgetNB.setTailText(strLJFF, strLJ, 0, true);
        } else if (ABImPushBannerUIOpt.LIZ() == 2) {
            EntryLightInteractionConf entryLightInteractionConf2 = birthDayBannerWidgetNB.b;
            if (entryLightInteractionConf2 != null) {
                strLIZIZ2 = entryLightInteractionConf2.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            birthDayBannerWidgetNB = birthDayBannerWidgetNB;
            i = 0;
            obj = null;
            BaseBannerViewNormative.setTailCircleLayerImgRes$default(birthDayBannerWidgetNB, strLIZIZ2, 0, (String) ABImPushBannerBtnBgSettings.LIZ.getValue(), 2, null);
        } else if (ABImPushBannerUIOpt.LIZ() == 3) {
            EntryLightInteractionConf entryLightInteractionConf3 = birthDayBannerWidgetNB.b;
            if (entryLightInteractionConf3 != null) {
                strLIZIZ = entryLightInteractionConf3.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            String strLIZ = C2245271Cna.LIZ(birthDayBannerWidgetNB.b);
            birthDayBannerWidgetNB = birthDayBannerWidgetNB;
            i = 0;
            obj = null;
            BaseBannerViewNormative.setTailCircleLayerImgRes$default(birthDayBannerWidgetNB, strLIZIZ, 0, strLIZ, 2, null);
        } else {
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f114962);
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
            birthDayBannerWidgetNB = birthDayBannerWidgetNB;
            i = 0;
            obj = null;
            BaseBannerViewNormative.setTailText$default(birthDayBannerWidgetNB, strLJFF2, false, ((Boolean) ABIMModifyBirthdayEmojiTextColor.LIZ.getValue()).booleanValue(), 2, null);
        }
        birthDayBannerWidgetNB.setTailTextClickListener(new ALambdaS1030S0100000_48(birthDayBannerWidgetNB, 2));
        BaseBannerViewNormative.setAvatarIconImgRes$default(birthDayBannerWidgetNB, birthDayWishPushContent.getBirthdayUrl(), i, 2, obj);
    }
}

package com.ss.android.ugc.aweme.im.sdk.notification.legacy.streakremind;

import X.C0XNL;
import X.C1723450uqC;
import X.C1754620veT;
import X.C20553215Nv;
import X.C2245271Cna;
import X.C2245971Coi;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.experiment.ABImPushBannerBtnBgSettings;
import com.ss.android.ugc.aweme.im.service.experiment.ABImPushBannerUIOpt;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes44.dex */
public final class StreakRemindInnerPushWidget extends BaseBannerViewNormative {
    public StreakRemindInnerPushContent a;
    public EntryLightInteractionConf b;
    public final Function3<? super View, ? super View, ? super View, Unit> c;
    public String d;
    public String e;
    public String f;
    public Integer g;
    public final Function0<Unit> h;
    public final String i;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.h;
    }

    public final String getPushType() {
        return this.i;
    }

    private final EntryLightInteractionConf getEntryConf() {
        return LightInteractionService.LIZIZ.LJIIIIZZ("light_flame", null);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        String str = this.d;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StreakUIConfigParams streakUIConfigParamsLIZLLL = c20553215Nv.LIZLLL(context, str);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c20553215Nv.LJII(str, streakUIConfigParamsLIZLLL, context2, new ALambdaS1030S0100000_48(this, 19));
        super.onWindowShow();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        String name;
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        normativeBannerMobParams.getGeneralParams().put("chat_type", "private");
        normativeBannerMobParams.getGeneralParams().put("push_type", this.i);
        normativeBannerMobParams.getGeneralParams().put("type_tag", "streak_remind");
        normativeBannerMobParams.getGeneralParams().put("im_push_type", "streak_remind");
        normativeBannerMobParams.getGeneralParams().put("group_tag", "promote_chat");
        normativeBannerMobParams.getGeneralParams().put("enter_from", C2245971Coi.LIZ());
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

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        C20553215Nv.LIZIZ.LJJIIJ(this.d);
        super.onWindowDismiss(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreakRemindInnerPushWidget(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.g = -1;
        this.i = "streak_remind";
        this.h = new ALambdaS879S0100000_48(this, 316);
        this.c = new ALambdaS1030S0100000_48(this, 17);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.streakremind.StreakRemindInnerPushWidget", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_streakremind_StreakRemindInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) throws Resources.NotFoundException {
        Integer intOrNull;
        String queryParameter;
        String strLIZJ;
        String strLJIJ;
        boolean z;
        String strLIZIZ;
        String strLIZIZ2;
        Integer num;
        boolean z2;
        String str;
        String strLJ;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof StreakRemindInnerPushContent)) {
            return;
        }
        StreakRemindInnerPushContent streakRemindInnerPushContent = (StreakRemindInnerPushContent) content;
        this.a = streakRemindInnerPushContent;
        Uri uri = Uri.parse(streakRemindInnerPushContent.getSchema());
        if (uri != null && (queryParameter2 = uri.getQueryParameter("type")) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter2);
        } else {
            intOrNull = null;
        }
        this.g = intOrNull;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("uid");
        } else {
            queryParameter = null;
        }
        this.f = queryParameter;
        if (uri == null || (strLIZJ = uri.getQueryParameter("cid")) == null) {
            strLIZJ = C1754620veT.LIZJ(this.f);
        }
        this.d = strLIZJ;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.d);
        if (conversationLJII != null) {
            strLJIJ = ConversationExtKt.LJIJ(conversationLJII);
        } else {
            strLJIJ = null;
        }
        this.e = strLJIJ;
        IMModuleTag iMModuleTag = IMModuleTag.STREAK_REMIND_PUSH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("解析参数 conversationId");
        sb.append(this.d);
        sb.append("  secUid");
        sb.append(this.e);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.b = getEntryConf();
        BaseBannerViewNormative.setAvatarLeftImgRes$default(this, streakRemindInnerPushContent.getAvatarUrl(), (AvatarResType) null, (String) null, 6, (Object) null);
        String title = streakRemindInnerPushContent.getTitle();
        int i = 0;
        if (title != null) {
            BaseBannerViewNormative.setTitleMain$default(this, title, 0, 2, null);
        }
        String str2 = this.d;
        if (str2 != null) {
            C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            StreakUIConfigParams streakUIConfigParamsLIZLLL = c20553215Nv.LIZLLL(context, str2);
            if (this.d != null) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c20553215Nv.LJJIJIIJI(streakUIConfigParamsLIZLLL, str2, context2, new ALambdaS1030S0100000_48(this, 18));
            }
        }
        BaseBannerViewNormative.setDescriptionMain$default(this, streakRemindInnerPushContent.getText(), false, 0, 6, null);
        boolean z3 = true;
        if (ABImPushBannerUIOpt.LIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String string = getResources().getString(R.string.__res_0x7f1186b4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            EntryLightInteractionConf entryLightInteractionConf = this.b;
            if (entryLightInteractionConf != null) {
                strLJ = entryLightInteractionConf.LJ();
            } else {
                strLJ = null;
            }
            setTailText(string, strLJ, 0, true);
        } else if (ABImPushBannerUIOpt.LIZ() == 2) {
            EntryLightInteractionConf entryLightInteractionConf2 = this.b;
            if (entryLightInteractionConf2 != null) {
                strLIZIZ2 = entryLightInteractionConf2.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            i = 0;
            BaseBannerViewNormative.setTailCircleLayerImgRes$default(this, strLIZIZ2, 0, (String) ABImPushBannerBtnBgSettings.LIZ.getValue(), 2, null);
        } else if (ABImPushBannerUIOpt.LIZ() == 3) {
            EntryLightInteractionConf entryLightInteractionConf3 = this.b;
            if (entryLightInteractionConf3 != null) {
                strLIZIZ = entryLightInteractionConf3.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            i = 0;
            BaseBannerViewNormative.setTailCircleLayerImgRes$default(this, strLIZIZ, 0, C2245271Cna.LIZ(this.b), 2, null);
        } else {
            String string2 = getResources().getString(R.string.__res_0x7f1186b4);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = 0;
            BaseBannerViewNormative.setTailText$default(this, string2, false, true, 2, null);
        }
        setTailTextClickListener(this.c);
        Integer num2 = this.g;
        if ((num2 == null || num2.intValue() != 0) && ((num = this.g) == null || num.intValue() != 1)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("chatType=");
            sb2.append(this.g);
            sb2.append(" not support");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            return;
        }
        Integer num3 = this.g;
        if (num3 != null && num3.intValue() == 1) {
            z2 = true;
            str = this.d;
        } else {
            z2 = false;
            str = this.e;
            if (str == null) {
                str = "";
            }
        }
        if (1 != UserActiveStatusManager.LJIJI(str, null, z2)) {
            z3 = false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("绑定在线状态 isOnline:");
        sb3.append(z3);
        sb3.append(" secUid:");
        sb3.append(this.e);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
        if (!z3) {
            return;
        }
        BaseBannerViewNormative.setAvatarIconImgRes$default(this, R.drawable.im_ic_share_wechat_green_bg, i, 2, (Object) null);
    }
}

package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb;

import X.C0FF8;
import X.C0XNL;
import X.C15IO;
import X.C1730050v0q;
import X.C1754050vdY;
import X.C1754620veT;
import X.C20433714qi;
import X.C20553215Nv;
import X.C2245271Cna;
import X.C2245441Cnr;
import X.C2245971Coi;
import X.C568800MCl;
import X.C960620azp;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMFriendOnlinePushEmphasize;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendLaunchLadingMobSetting;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ColdLaunchFriendsOnlinePushContent;
import com.ss.android.ugc.aweme.im.service.experiment.ABImPushBannerBtnBgSettings;
import com.ss.android.ugc.aweme.im.service.experiment.ABImPushBannerUIOpt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS73S1300000_48;
import kotlin.jvm.internal.ALambdaS82S2100000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FriendOnlineColdLaunchNotificationWidgetNB extends BaseBannerViewNormative {
    public static final /* synthetic */ int g = 0;
    public ColdLaunchFriendsOnlinePushContent a;
    public TransmitHandler b;
    public EntryLightInteractionConf c;
    public String d;
    public final Function0<Unit> e;
    public final FriendOnlineColdLaunchNotificationWidgetNB$dismissRunnable$1 f;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.e;
    }

    private final String getSayHelloText() {
        String strLJFF;
        if (C2245441Cnr.LIZ()) {
            EntryLightInteractionConf entryLightInteractionConf = this.c;
            if (entryLightInteractionConf != null) {
                strLJFF = entryLightInteractionConf.LJFF();
            } else {
                strLJFF = null;
            }
            if (!TextUtils.isEmpty(strLJFF)) {
                if (strLJFF == null) {
                    return "";
                }
                return strLJFF;
            }
            return "打招呼";
        }
        return "打招呼";
    }

    public final void bindActionTv() {
        boolean z;
        InnerPushMessage innerPushMessage;
        if (ABImPushBannerUIOpt.LIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        String businessType = null;
        if (z) {
            String sayHelloText = getSayHelloText();
            EntryLightInteractionConf entryLightInteractionConf = this.c;
            if (entryLightInteractionConf != null) {
                businessType = entryLightInteractionConf.LJ();
            }
            setTailText(sayHelloText, businessType, 0, true);
            return;
        }
        if (ABImPushBannerUIOpt.LIZ() == 2) {
            EntryLightInteractionConf entryLightInteractionConf2 = this.c;
            if (entryLightInteractionConf2 != null) {
                businessType = entryLightInteractionConf2.LIZIZ();
            }
            BaseBannerViewNormative.setTailCircleLayerImgRes$default(this, businessType, 0, (String) ABImPushBannerBtnBgSettings.LIZ.getValue(), 2, null);
            return;
        }
        if (ABImPushBannerUIOpt.LIZ() == 3) {
            EntryLightInteractionConf entryLightInteractionConf3 = this.c;
            if (entryLightInteractionConf3 != null) {
                businessType = entryLightInteractionConf3.LIZIZ();
            }
            BaseBannerViewNormative.setTailCircleLayerImgRes$default(this, businessType, 0, C2245271Cna.LIZ(this.c), 2, null);
            return;
        }
        String sayHelloText2 = getSayHelloText();
        Lazy lazy = IMFriendOnlinePushEmphasize.LIZ;
        ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = this.a;
        if (coldLaunchFriendsOnlinePushContent != null && (innerPushMessage = coldLaunchFriendsOnlinePushContent.getInnerPushMessage()) != null) {
            businessType = innerPushMessage.getBusinessType();
        }
        BaseBannerViewNormative.setTailText$default(this, sayHelloText2, false, IMFriendOnlinePushEmphasize.LIZ(businessType), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        long jLongValue;
        List<IMUser> userList;
        String uid;
        List<IMUser> userList2;
        IMUser iMUser;
        ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = this.a;
        if (coldLaunchFriendsOnlinePushContent != null && (userList = coldLaunchFriendsOnlinePushContent.getUserList()) != null && userList.size() == 1) {
            ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent2 = this.a;
            if (coldLaunchFriendsOnlinePushContent2 != null && (userList2 = coldLaunchFriendsOnlinePushContent2.getUserList()) != null && (iMUser = (IMUser) CollectionsKt___CollectionsKt.getOrNull(userList2, 0)) != null) {
                uid = iMUser.getUid();
            } else {
                uid = null;
            }
            String strLIZJ = C1754620veT.LIZJ(uid);
            C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            StreakUIConfigParams streakUIConfigParamsLIZLLL = c20553215Nv.LIZLLL(context, strLIZJ);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            c20553215Nv.LJII(strLIZJ, streakUIConfigParamsLIZLLL, context2, new ALambdaS1030S0100000_48(this, 11));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        C1754050vdY.LJ().LJLJJL(jCurrentTimeMillis + jLongValue);
        super.onWindowShow();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() throws NumberFormatException {
        ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent;
        InnerPushMessage innerPushMessage;
        String extraStr;
        JSONObject jSONObject;
        String str;
        String name;
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent2 = this.a;
        if (coldLaunchFriendsOnlinePushContent2 != null) {
            List<IMUser> userList = coldLaunchFriendsOnlinePushContent2.getUserList();
            if (userList != null && userList.size() >= 2) {
                str = "group";
            } else {
                str = "single";
            }
            if (!TextUtils.isEmpty("online_friend")) {
                normativeBannerMobParams.getGeneralParams().put("push_type", "online_friend");
                normativeBannerMobParams.getGeneralParams().put("user_type", str);
                normativeBannerMobParams.getGeneralParams().put("enter_from", C2245971Coi.LIZ());
            }
            if (FriendLaunchLadingMobSetting.LIZ()) {
                normativeBannerMobParams.getGeneralParams().put("im_push_type", "online_friend");
            }
            if (ABImPushBannerUIOpt.LIZ() > 0) {
                Map<String, String> generalParams = normativeBannerMobParams.getGeneralParams();
                EntryLightInteractionConf entryLightInteractionConf = this.c;
                if (entryLightInteractionConf == null || (name = entryLightInteractionConf.getName()) == null) {
                    name = "";
                }
                generalParams.put("im_interaction_name", name);
            }
        }
        if (FriendLaunchLadingMobSetting.LIZ() && (coldLaunchFriendsOnlinePushContent = this.a) != null && (innerPushMessage = coldLaunchFriendsOnlinePushContent.getInnerPushMessage()) != null && (extraStr = innerPushMessage.getExtraStr()) != null) {
            try {
                jSONObject = new JSONObject(extraStr);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.nb.FriendOnlineColdLaunchNotificationWidgetNB", "pro8mp", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("author_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            long j = Long.parseLong(strOptString);
            normativeBannerMobParams.getGeneralParams().put("conversation_id", C960620azp.LIZ(C568800MCl.LIZLLL(), j));
            normativeBannerMobParams.getGeneralParams().put("to_user_id", String.valueOf(j));
        }
        return normativeBannerMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendOnlineColdLaunchNotificationWidgetNB$dismissRunnable$1] */
    public FriendOnlineColdLaunchNotificationWidgetNB(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.e = new ALambdaS879S0100000_48(this, 296);
        this.f = new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendOnlineColdLaunchNotificationWidgetNB$dismissRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseBannerView.dismiss$default(this.a, false, false, AFLambdaS346S0000000_48.get$arr$(318), 3, null);
            }
        };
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.nb.FriendOnlineColdLaunchNotificationWidgetNB", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_nb_FriendOnlineColdLaunchNotificationWidgetNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        String uid;
        List<IMUser> userList;
        IMUser iMUser;
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = this.a;
        if (coldLaunchFriendsOnlinePushContent != null && (userList = coldLaunchFriendsOnlinePushContent.getUserList()) != null && (iMUser = (IMUser) CollectionsKt___CollectionsKt.getOrNull(userList, 0)) != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        c20553215Nv.LJJIIJ(C1754620veT.LIZJ(uid));
        super.onWindowDismiss(z);
        if (z) {
            C1754050vdY.LJ().LIZ();
        } else {
            C1754050vdY.LJ().LIZ.storeInt("key_last_scenario_push_online_time", 0);
            C1754050vdY.LJ().LIZ.storeLong("key_online_push_can_show_time", 0L);
        }
        TransmitHandler transmitHandler = this.b;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo r17) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendOnlineColdLaunchNotificationWidgetNB.bindBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo):void");
    }

    public final void LIZ(View view, View view2, boolean z) {
        List<IMUser> userList;
        int size;
        IMUser iMUser;
        String secUid;
        C15IO.LIZIZ(true);
        ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = this.a;
        if (coldLaunchFriendsOnlinePushContent != null) {
            userList = coldLaunchFriendsOnlinePushContent.getUserList();
        } else {
            userList = null;
        }
        if (userList != null) {
            size = userList.size();
        } else {
            size = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick user size ");
        sb.append(size);
        IMLog.i(StringBuilderCache.release(sb));
        if (size > 1) {
            BaseBannerView.dismiss$default(this, false, false, new ALambdaS879S0100000_48(this, 297), 3, null);
            return;
        }
        if (size != 1) {
            return;
        }
        if (z) {
            if (userList == null || (iMUser = userList.get(0)) == null || (secUid = iMUser.getSecUid()) == null) {
                return;
            }
            if (C2245441Cnr.LIZ() && this.c != null) {
                C0FF8 c0ff8 = new C0FF8();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZ = "";
                userRequestParam.LIZIZ = secUid;
                c0ff8.LIZ.LJ = "notify_online_friends";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS73S1300000_48(this, view, view2, secUid, 5));
                return;
            }
            BaseBannerView.dismiss$default(this, false, false, new ALambdaS82S2100000_48(this, secUid, C2245971Coi.LIZ(), 5), 3, null);
            return;
        }
        BaseBannerView.dismiss$default(this, false, false, new ALambdaS573S0200000_48(this, (FriendOnlineColdLaunchNotificationWidgetNB) userList, (List<IMUser>) 41), 3, null);
    }
}

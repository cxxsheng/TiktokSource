package com.ss.android.ugc.aweme.rewarded_ad.router;

import X.C1554270qRK;
import X.C1554520qRj;
import X.C1564850qiO;
import X.C21457918rW;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.settings.MigrateSifConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.ugc.aweme.commercialize.ab.AdRouteOutCertExp;
import com.ss.android.ugc.aweme.commercialize.depend.AdRouterHandlerDependImpl;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RewardedAdRouterUtils {
    public static final RewardedAdRouterUtils LIZ = new RewardedAdRouterUtils();

    @JvmStatic
    public static final boolean openCommonPage(Activity activity, AdInfo adInfo) {
        String webUrl;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        if (!Intrinsics.areEqual(adInfo.isAdRouting(), Boolean.FALSE) || (webUrl = adInfo.getWebUrl()) == null || webUrl.length() <= 0) {
            return false;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//webview");
        smartRouteBuildRoute.withParam(Uri.parse(adInfo.getWebUrl()));
        smartRouteBuildRoute.withParam("show_load_dialog", false);
        smartRouteBuildRoute.withParam("hide_nav_bar", true);
        smartRouteBuildRoute.withParam("ad_id", adInfo.getCreativeId());
        smartRouteBuildRoute.withParam("aweme_creative_id", adInfo.getCreativeId());
        smartRouteBuildRoute.withParam("bundle_download_app_log_extra", adInfo.getLogExtra());
        smartRouteBuildRoute.open();
        return true;
    }

    @JvmStatic
    public static final boolean open(Context context, final AdInfo adInfo) {
        String strOptString;
        boolean enableSifH5;
        MigrateSifConfig migrateSifCong;
        MigrateSifConfig migrateSifCong2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
        boolean zLIZ = false;
        if (activityByContext == null) {
            return false;
        }
        if (openCommonPage(activityByContext, adInfo)) {
            return true;
        }
        RewardedAdRouterUtils rewardedAdRouterUtils = LIZ;
        String trackParams = adInfo.getTrackParams();
        rewardedAdRouterUtils.getClass();
        if (StringUtilsKt.isNonNullOrEmpty(trackParams)) {
            try {
                strOptString = new JSONObject(trackParams).optString("refer");
                Intrinsics.checkNotNull(strOptString);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.ro.rew2", "gtraref4", "org/json/JSONException", ProfileManager.VERSION);
            }
        } else {
            strOptString = "";
        }
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LIZIZ(adInfo.getType());
        c1554270qRK.LJIJ(adInfo.getOpenUrl());
        c1554270qRK.LJIILLIIL(adInfo.getMpUrl());
        c1554270qRK.LJJIFFI(adInfo.getWebUrl());
        c1554270qRK.LJJI(adInfo.getWebTitle());
        c1554270qRK.LJFF(-1);
        c1554270qRK.LJIIJ(adInfo.getDownloadUrl());
        c1554270qRK.LJIIIZ(adInfo.getOpenUrl());
        c1554270qRK.LJIIJJI(adInfo.getWebTitle());
        c1554270qRK.LJIIL(adInfo.getWebUrl());
        c1554270qRK.LJIJI(adInfo.getPackageName());
        c1554270qRK.LIZLLL(adInfo.getAppName());
        c1554270qRK.LJIIIIZZ(adInfo.getDownloadMode());
        c1554270qRK.LJIILJJIL(adInfo.getLinkMode());
        c1554270qRK.LIZJ(7);
        c1554270qRK.LIZ.LJFF.LJ = true;
        c1554270qRK.LJIL("landing_ad");
        c1554270qRK.LIZ.LIZJ.LJ = StringUtilsKt.isNonNullOrEmpty(strOptString);
        c1554270qRK.LJIJJLI(strOptString);
        c1554270qRK.LJI(adInfo.getCreativeId());
        c1554270qRK.LJIILL(adInfo.getLogExtra());
        BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
        BDARSettingsModel settings = bDARSettingsManager.getSettings();
        if (settings != null && (migrateSifCong2 = settings.getMigrateSifCong()) != null) {
            enableSifH5 = migrateSifCong2.getEnableSifH5();
        } else {
            enableSifH5 = false;
        }
        c1554270qRK.LIZ.LIZIZ.LJIJJ = enableSifH5;
        BDARSettingsModel settings2 = bDARSettingsManager.getSettings();
        if (settings2 != null && (migrateSifCong = settings2.getMigrateSifCong()) != null) {
            zLIZ = migrateSifCong.LIZ();
        }
        C1554520qRj c1554520qRj = c1554270qRK.LIZ;
        c1554520qRj.LJIIIIZZ.LIZJ = zLIZ;
        C1564850qiO c1564850qiO = new C1564850qiO();
        c1564850qiO.LIZJ(c1554520qRj);
        c1564850qiO.LIZIZ(activityByContext);
        c1564850qiO.LIZ(new C21457918rW(adInfo));
        c1564850qiO.LIZ(new AbsAdRouterHandler(adInfo) { // from class: X.0qkj
            public final AdInfo LJJLIIIJJI;

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJIJIL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return C118E.LIZ(this.LJJLIIIJJI.getOpenUrl());
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                String queryParameter;
                String openUrl = this.LJJLIIIJJI.getOpenUrl();
                if (!C118E.LIZ(openUrl)) {
                    queryParameter = null;
                } else {
                    queryParameter = Uri.parse(openUrl).getQueryParameter("uid");
                }
                final IMAdLog iMAdLog = new IMAdLog(this.LJJLIIIJJI.getLogExtra(), String.valueOf(this.LJJLIIIJJI.getCreativeId()));
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.0LKQ
                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            LJI(message);
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    public final void LJI(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.handleMessage(msg);
                        Object obj = msg.obj;
                        if (obj instanceof User) {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                            IExternalConversationService conversationService = IMProxy.get().getConversationService();
                            Context contextLJFF = LJFF();
                            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                            c0lkr.LIZIZ = ((User) obj).getUid();
                            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                            businessExtra.setImAdLog(iMAdLog);
                            c0lkr.LJIIIIZZ = businessExtra;
                            conversationService.LJIILL(contextLJFF, c0lkr.LIZ(), null);
                        }
                    }
                };
                QmiHandler.setName2(transmitHandler, "RewardedAdImRouterHandler_doHandle_handler");
                C19512111Fk.LIZIZ.queryProfileWithId(transmitHandler, queryParameter, 0);
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(adInfo, "adInfo");
                this.LJJLIIIJJI = adInfo;
            }
        });
        c1564850qiO.LIZ(AdRouterHandlerDependImpl.LJJJI().LIZLLL());
        c1564850qiO.LIZ(AdRouterHandlerDependImpl.LJJJI().LIZJ());
        c1564850qiO.LIZ(AdRouterHandlerDependImpl.LJJJI().LIZIZ());
        c1564850qiO.LIZ(new AbsAdRouterHandler(adInfo) { // from class: X.0qrX
            public final AdInfo LJJLIIIJJI;

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJIIZILJ;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return C1558640qYN.LIZIZ(this.LJJLIIIJJI);
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() throws JSONException {
                boolean zLIZ2 = C1558640qYN.LIZ(LJFF(), this.LJJLIIIJJI);
                if (AdRouteOutCertExp.LIZ() && zLIZ2) {
                    RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("41027586", new HashMap(), (Activity) null, (Map<String, ? extends Object>) null);
                }
                return zLIZ2;
            }

            {
                Intrinsics.checkNotNullParameter(adInfo, "adInfo");
                this.LJJLIIIJJI = adInfo;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final void LJIIJ(boolean z, C1554520qRj params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (z) {
                    AdLog.Log log = AdLog.get();
                    log.tag(params.LJ.LIZ);
                    log.label("open_url_h5");
                    log.creativeId(params.LIZ.LIZIZ);
                    log.logExtra(params.LIZ.LIZJ);
                    log.groupId(params.LIZ.LIZLLL);
                    log.refer(params.LJ.LIZIZ);
                    log.adExtraData("render_type", "lynx");
                    log.sendV1(LJFF(), true);
                }
            }
        });
        c1564850qiO.LIZ(AdRouterHandlerDependImpl.LJJJI().LJIIIZ(new ALambdaS504S0200000_31(c1554520qRj, context, 68)));
        return c1564850qiO.LIZ.execute();
    }
}

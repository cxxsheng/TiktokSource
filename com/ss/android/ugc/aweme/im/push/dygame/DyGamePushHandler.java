package com.ss.android.ugc.aweme.im.push.dygame;

import X.C1EWD;
import X.C2247061CqT;
import android.content.Context;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class DyGamePushHandler extends IMCBaseInnerPushHandler {
    public static final C2247061CqT Companion = new Object() { // from class: X.1CqT
    };
    public final Context context;

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "live_game";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void receiveInnerPush(InnerPushMessage message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final Context getContext() {
        return this.context;
    }

    private final void addPushRequestToPushQueue(InnerPushRequest innerPushRequest) {
        addInnerPushRequest(innerPushRequest);
    }

    public DyGamePushHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new CheckResult(true, "");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new CheckResult(true, "");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        InnerPushMessage innerPushMessage = (InnerPushMessage) CollectionsKt___CollectionsKt.lastOrNull((List) messages);
        if (innerPushMessage != null) {
            showInnerPush(innerPushMessage);
        }
    }

    private final DownloadGamePushContent convertToPushContent(InnerPushMessage innerPushMessage) {
        String title = innerPushMessage.getTitle();
        String str = "";
        if (title == null) {
            title = "";
        }
        String imageUrl = innerPushMessage.getImageUrl();
        if (imageUrl == null) {
            imageUrl = "";
        }
        String text = innerPushMessage.getText();
        if (text == null) {
            text = "";
        }
        String openUrl = innerPushMessage.getOpenUrl();
        if (openUrl != null) {
            str = openUrl;
        }
        return new DownloadGamePushContent(title, imageUrl, text, str, innerPushMessage);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        boolean z;
        String strOptString;
        IGameCPTrackService iGameCPTrackServiceLLLILZ;
        Intrinsics.checkNotNullParameter(message, "message");
        C1EWD.LIZJ(4, "DyGamePushHandler", "初始化 handle " + message);
        String extraStr = message.getExtraStr();
        boolean z2 = true;
        if (extraStr != null && !StringsKt__StringsKt.isBlank(extraStr)) {
            z = false;
        } else {
            z = true;
        }
        String str = ProfileManager.VERSION;
        String strOptString2 = "";
        if (!z) {
            try {
                String extraStr2 = message.getExtraStr();
                if (extraStr2 == null) {
                    extraStr2 = "";
                }
                JSONObject jSONObject = new JSONObject(extraStr2);
                if (Intrinsics.areEqual(jSONObject.optString("event_type"), "game_release")) {
                    addPushRequestToPushQueue(createPushRequest(message, createPushWindowConfig(message, convertToPushContent(message), new DownloadGamePushWidget())));
                } else if (Intrinsics.areEqual(jSONObject.optString("gamecp_event_type"), "install_fail_push")) {
                    strOptString2 = jSONObject.optString("game_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    strOptString = jSONObject.optString("game_install_push_type");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    C1EWD.LIZJ(4, "DyGamePushHandler", "receive instal_fail_push gameid:" + strOptString2);
                    addPush(message, jSONObject);
                }
                z2 = false;
                strOptString = "";
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pus.dyg3.dyg4", "sinnpus", "java/lang/Exception", ProfileManager.VERSION);
                C1EWD.LIZJ(4, "DyGamePushHandler", "json解析失败 " + e.getMessage());
                return;
            }
        } else {
            z2 = false;
            strOptString = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!z2) {
            str = "0";
        }
        linkedHashMap.put("install_fail_push", str);
        linkedHashMap.put("game_id", strOptString2);
        linkedHashMap.put("push_type", strOptString);
        linkedHashMap.put(MiPushMessage.KEY_EXTRA, message.getExtraStr());
        Lazy lazy = ServiceCache.LIZ;
        IHostGameCP iHostGameCP = (IHostGameCP) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IHostGameCP.class);
        if (iHostGameCP != null && (iGameCPTrackServiceLLLILZ = iHostGameCP.LLLILZ()) != null) {
            iGameCPTrackServiceLLLILZ.sendLog("gamecp_receive_push", linkedHashMap);
        }
    }

    private final InnerPushRequest createPushRequest(InnerPushMessage innerPushMessage, BannerWindowConfig bannerWindowConfig) {
        return new InnerPushRequest(businessType(), InnerPushPriority.Priority70, bannerWindowConfig, KickInnerPushPolicy.KickLowPriorityPush, innerPushMessage, AFLambdaS346S0000000_48.get$arr$(235));
    }

    private final void addPush(InnerPushMessage innerPushMessage, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("game_id");
        String strOptString2 = jSONObject.optString("game_name");
        String strOptString3 = jSONObject.optString("copy_writing");
        String strOptString4 = jSONObject.optString("claim_status");
        InstallFailPushContent installFailPushContent = new InstallFailPushContent(innerPushMessage.getTitle(), innerPushMessage.getImageUrl(), innerPushMessage.getText(), jSONObject.optString("ext_button_text"), strOptString, strOptString2, strOptString3, strOptString4, innerPushMessage, jSONObject.optInt("game_install_push_type", 0));
        InstallFailPushWidget installFailPushWidget = new InstallFailPushWidget(this);
        String businessType = innerPushMessage.getBusinessType();
        if (businessType == null) {
            businessType = businessType();
        }
        addPushRequestToPushQueue(createPushRequest(innerPushMessage, new BannerWindowConfig(installFailPushWidget, installFailPushContent, businessType)));
    }

    private final BannerWindowConfig createPushWindowConfig(InnerPushMessage innerPushMessage, DownloadGamePushContent downloadGamePushContent, DownloadGamePushWidget downloadGamePushWidget) {
        String businessType = innerPushMessage.getBusinessType();
        if (businessType == null) {
            businessType = businessType();
        }
        return new BannerWindowConfig(downloadGamePushWidget, downloadGamePushContent, businessType);
    }
}

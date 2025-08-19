package com.bytedance.android.livesdk.service;

import X.C04YG;
import X.C1428380nAH;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import android.os.Bundle;
import com.bytedance.android.live.commonui.LIVE_ANCHOR_SHARE_MINI_APP_RELEASE_SENSITIVE_PERMISSION;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveAnchorShareService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveAnchorShareService implements ILiveAnchorShareService {
    public static final LiveAnchorShareService INSTANCE = new LiveAnchorShareService();

    /* renamed from: com_bytedance_android_livesdk_service_LiveAnchorShareService_-1788692709_com_bytedance_android_live_pushstream_ILiveStream_resume, reason: not valid java name */
    public static void m320xd12ba851(InterfaceC639450Ovs interfaceC639450Ovs, String str) {
        if (HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
            interfaceC639450Ovs.resume(str);
            return;
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.resume(str);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(-1788692709);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.resume(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveAnchorShareService
    public void onMiniAppResume(String str) {
        LiveMode streamType;
        RoomContext roomContextLIZLLL;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        if (LIVE_ANCHOR_SHARE_MINI_APP_RELEASE_SENSITIVE_PERMISSION.INSTANCE.getValue().booleanValue()) {
            ILiveMiniAppService iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
            if (iLiveMiniAppService != null) {
                iLiveMiniAppService.setMiniAppActivityStatue(true);
            }
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value2 = room.getValue()) != null) {
                streamType = value2.getStreamType();
            } else {
                streamType = null;
            }
            if (streamType != LiveMode.SCREEN_RECORD && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
                m320xd12ba851(value, "mini app event");
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveAnchorShareService
    public void onMiniAppStop(String str) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtWn1;
        RoomContext roomContextLIZLLL;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        if (LIVE_ANCHOR_SHARE_MINI_APP_RELEASE_SENSITIVE_PERMISSION.INSTANCE.getValue().booleanValue()) {
            ILiveMiniAppService iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
            if (iLiveMiniAppService != null) {
                iLiveMiniAppService.setMiniAppActivityStatue(false);
            }
            C04YG c04yg = RoomContext.R9;
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (interfaceC1162204ZtWn1 = roomContextLIZLLL2.wn1()) != null && interfaceC1162204ZtWn1.getValue().booleanValue() && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
                value.pause("mini app event");
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveAnchorShareService
    public Bundle onShareMiniApp(Bundle bundle) {
        String string;
        Unit unit = null;
        if (bundle == null) {
            return null;
        }
        try {
            string = bundle.getString("mount_params");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.se.liv566", "oshmiapp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (string == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(string);
        String strOptString = jSONObject.optString("item_type", "micro_app");
        String strOptString2 = jSONObject.optString("item_id", "");
        String strOptString3 = jSONObject.optString("schema", "");
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("mp_id", strOptString2));
        Intrinsics.checkNotNull(strOptString2);
        Intrinsics.checkNotNull(strOptString);
        C1428380nAH c1428380nAH = new C1428380nAH(strOptString2, strOptString, null, strOptString3, mapHashMapOf, 4);
        ICommentService iCommentService = (ICommentService) ServiceManager.getService(ICommentService.class);
        if (iCommentService != null) {
            iCommentService.startInteractivityShare(c1428380nAH, null);
            unit = Unit.INSTANCE;
        }
        Result.m1866constructorimpl(unit);
        return new Bundle();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveAnchorShareService
    public void reportEvent(String eventName, String str, Map<String, String> map) {
        Map<String, String> liveAnchorChooseButtonReportParam;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ICommentService iCommentService = (ICommentService) ServiceManager.getService(ICommentService.class);
        if (iCommentService != null) {
            liveAnchorChooseButtonReportParam = iCommentService.getLiveAnchorChooseButtonReportParam(str);
        } else {
            liveAnchorChooseButtonReportParam = null;
        }
        if (map != null && liveAnchorChooseButtonReportParam != null) {
            liveAnchorChooseButtonReportParam.putAll(map);
        }
        C2359291HGy.LIZLLL().sendLogNoPrefix(eventName, liveAnchorChooseButtonReportParam, Room.class);
    }
}

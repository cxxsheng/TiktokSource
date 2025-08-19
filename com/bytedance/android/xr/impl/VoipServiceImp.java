package com.bytedance.android.xr.impl;

import X.AbstractC1814990xDq;
import X.AbstractC1816510xGI;
import X.AbstractC1816710xGc;
import X.AbstractC1817840xIR;
import X.C02RQ;
import X.C1774790wB0;
import X.C1814360xCp;
import X.C1814420xCv;
import X.C1814570xDA;
import X.C1816560xGN;
import X.C1816600xGR;
import X.C1817110xHG;
import X.C1817510xHu;
import X.C1817750xII;
import X.C1818860xK5;
import X.C1819700xLR;
import X.C1822560xQ3;
import X.C1823620xRl;
import X.C1824700xTV;
import X.C1824720xTX;
import X.C810710VkQ;
import X.InterfaceC1814370xCq;
import X.InterfaceC1818620xJh;
import X.InterfaceC1819490xL6;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.bd.im.model.xr.StartCallPointer;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.RoomDataConvertUtils;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.common.phone.TelephonyStatusMonitor;
import com.bytedance.android.xr.floating.XrCallingFloatWindowController;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.IVoipService;
import com.bytedance.android.xr.group.VoipStartFailedReason;
import com.bytedance.android.xr.group.api.model.SimpleInfoUserItem;
import com.bytedance.android.xr.group.api.model.SimpleRoomInfo;
import com.bytedance.android.xr.group.room.VoipRoomCore;
import com.bytedance.android.xr.group.room.VoipRoomInfoManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.utils.XrLiveHelper;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.CheckAliveRequset;
import com.bytedance.android.xr.xrsdk_api.model.CheckAliveResponse;
import com.bytedance.android.xr.xrsdk_api.model.ObserveRequest;
import com.bytedance.android.xr.xrsdk_api.model.Participant;
import com.bytedance.android.xr.xrsdk_api.model.ParticipantExt;
import com.bytedance.android.xr.xrsdk_api.model.ParticipantType;
import com.bytedance.android.xr.xrsdk_api.model.PatchVoipRequestV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.XrFromPage;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class VoipServiceImp implements IVoipService {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes45.dex */
    public static final class CallScenes {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CallScenes[] $VALUES;
        public static final CallScenes AUDIO_CALL;
        public static final CallScenes EFFECT_GAME_CALL;
        public static final CallScenes FEED_SHARE_CALL;
        public static final CallScenes VIDEO_CALL;
        public final int value;

        public static EnumEntries<CallScenes> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CallScenes[] values() {
            return (CallScenes[]) $VALUES.clone();
        }

        static {
            CallScenes callScenes = new CallScenes("VIDEO_CALL", 0, 0);
            VIDEO_CALL = callScenes;
            CallScenes callScenes2 = new CallScenes("AUDIO_CALL", 1, 1);
            AUDIO_CALL = callScenes2;
            CallScenes callScenes3 = new CallScenes("FEED_SHARE_CALL", 2, 2);
            FEED_SHARE_CALL = callScenes3;
            CallScenes callScenes4 = new CallScenes("EFFECT_GAME_CALL", 3, 3);
            EFFECT_GAME_CALL = callScenes4;
            CallScenes[] callScenesArr = {callScenes, callScenes2, callScenes3, callScenes4};
            $VALUES = callScenesArr;
            $ENTRIES = EnumEntriesKt.enumEntries(callScenesArr);
        }

        public static CallScenes valueOf(String str) {
            return (CallScenes) Enum.valueOf(CallScenes.class, str);
        }

        public CallScenes(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJ() {
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareSceneManager.s = null;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJJI()) {
            xrRoomInfoLIZJ.LJI.setInvitePanelOpen(false);
        }
    }

    public static boolean LIZ() {
        IExternalExperimentService experimentService;
        IInnerLiveFloatWindowService iInnerLiveFloatWindowService;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin == null || (experimentService = iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService()) == null || !experimentService.LJJJJZI() || (iInnerLiveFloatWindowService = (IInnerLiveFloatWindowService) ServiceManager.get().getService(IInnerLiveFloatWindowService.class)) == null || !iInnerLiveFloatWindowService.floatWindowIsShowing()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJJI() {
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJJI()) {
            C1814420xCv c1814420xCv = new C1814420xCv(false, null, null, "307", "user_logout", 7);
            AbstractC1814990xDq abstractC1814990xDq = xrRoomInfoLIZJ.LJJIIZ;
            if (abstractC1814990xDq != null) {
                abstractC1814990xDq.LIZIZ(c1814420xCv);
            }
        }
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJIILLIIL(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareSceneManager.s = callback;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJJI()) {
            xrRoomInfoLIZJ.LJI.setInvitePanelOpen(true);
        }
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJIIZILJ(long j) {
        VoipRoomInfoManager voipRoomInfoManager = C1817110xHG.LIZIZ;
        voipRoomInfoManager.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unObserveSimpleRoomInfo, roomId = ");
        sb.append(j);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomInfoManager", StringBuilderCache.release(sb), 1);
        C1816560xGN.LIZ(new ObserveRequest(0, j), new AbstractC1816510xGI<ResultData<SimpleRoomInfo>>() { // from class: X.0xGL
        });
        voipRoomInfoManager.LIZIZ = null;
        voipRoomInfoManager.LIZJ = null;
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJJIIJ(long j, final C1819700xLR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        final VoipRoomInfoManager voipRoomInfoManager = C1817110xHG.LIZIZ;
        voipRoomInfoManager.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeSimpleRoomInfo, roomId = ");
        sb.append(j);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomInfoManager", StringBuilderCache.release(sb), 1);
        voipRoomInfoManager.LIZIZ = callback;
        C1816560xGN.LIZ(new ObserveRequest(1, j), new AbstractC1816510xGI<ResultData<SimpleRoomInfo>>() { // from class: X.0xHH
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(false);
            }

            @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onSuccess(Object obj, List list) {
                SimpleRoomInfo simpleRoomInfo;
                ResultData resultData = (ResultData) obj;
                if (resultData != null && (simpleRoomInfo = (SimpleRoomInfo) resultData.getData()) != null) {
                    VoipRoomInfoManager voipRoomInfoManager2 = voipRoomInfoManager;
                    InterfaceC1817180xHN interfaceC1817180xHN = callback;
                    voipRoomInfoManager2.LIZJ = simpleRoomInfo;
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("observeSimpleRoomInfo roomId: ");
                    sb2.append(simpleRoomInfo.getRoom_id());
                    sb2.append(", items: ");
                    sb2.append(simpleRoomInfo.getItems().size());
                    sb2.append(' ');
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "VoipRoomInfoManager", StringBuilderCache.release(sb2), 1);
                    interfaceC1817180xHN.LIZ(simpleRoomInfo);
                }
            }
        });
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJFF(Activity activity, Uri uri) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("url");
        String queryParameter2 = uri.getQueryParameter("roomId");
        if (queryParameter2 != null && (lValueOf = Long.valueOf(C810710VkQ.LIZ(queryParameter2))) != null) {
            final long jLongValue = lValueOf.longValue();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C1816600xGR.LIZIZ(new PatchVoipRequestV2(Long.valueOf(jLongValue), XrUserManager.LIZJ(), VoipType.VOIP_TYPE_VIDEO.getValue(), Integer.valueOf(VoipStatus.REFUSED.getValue()), Integer.valueOf(CallType.Call_TYPE_1V1.getValue())), false, new AbstractC1816710xGc<ResultData<VoipInfoV2>>() { // from class: X.0xGe
                @Override // X.AbstractC1816710xGc
                public final C1816720xGd LIZ() {
                    return new C1816720xGd("patch", Long.valueOf(jLongValue), jCurrentTimeMillis, "callee", "new_audio", "personal", "push", null, 128);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(false, false, 6);
                }
            });
        }
        C1774790wB0.LIZ(activity, queryParameter);
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJII(final long j, final Function1<? super Boolean, Unit> successCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        if (!XQContextImpl.LJIIIIZZ().isNetworkAvailable()) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11ba2c, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            return;
        }
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        C1817510xHu.LIZLLL.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        CheckAliveRequset checkAliveRequset = new CheckAliveRequset(j);
        AbstractC1816710xGc<ResultData<CheckAliveResponse>> abstractC1816710xGc = new AbstractC1816710xGc<ResultData<CheckAliveResponse>>() { // from class: X.0xEn
            @Override // X.AbstractC1816710xGc
            public final C1816720xGd LIZ() {
                XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                return new C1816720xGd("check_alive", Long.valueOf(j), jCurrentTimeMillis, "join", null, "group", "join", null, 128);
            }

            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                super.onError(errorData, list);
                successCallback.invoke(Boolean.FALSE);
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.lang.Object r4, java.util.List r5) throws org.json.JSONException {
                /*
                    r3 = this;
                    com.bytedance.android.xferrari.network.ResultData r4 = (com.bytedance.android.xferrari.network.ResultData) r4
                    super.onSuccess(r4, r5)
                    kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r2 = r8
                    if (r4 == 0) goto L20
                    java.lang.Object r0 = r4.getData()
                    com.bytedance.android.xr.xrsdk_api.model.CheckAliveResponse r0 = (com.bytedance.android.xr.xrsdk_api.model.CheckAliveResponse) r0
                    if (r0 == 0) goto L20
                    boolean r1 = r0.getAlive()
                    r0 = 1
                    if (r1 != r0) goto L20
                L18:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r2.invoke(r0)
                    return
                L20:
                    r0 = 0
                    goto L18
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1815580xEn.onSuccess(java.lang.Object, java.util.List):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true, false, 6);
            }
        };
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrApiManager", "checkVoipRoomAlive", null, 4);
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "im/voip/call/check_alive/", CollectionsKt__CollectionsKt.mutableListOf(new XQNameValuePair("x-jet-request-id", UUID.randomUUID().toString())), checkAliveRequset, abstractC1816710xGc, new TypeToken<ResultData<CheckAliveResponse>>() { // from class: X.0xEo
        }.getType(), false, 192);
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJIJJ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        VoipRoomCore voipRoomCore = C1817510xHu.LIZLLL;
        voipRoomCore.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("endAvCall, uri=");
        sb.append(uri);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomCore", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfoLJI = voipRoomCore.LJI();
        if (xrRoomInfoLJI != null) {
            C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.TERMINATED.getValue()), "384", "flower", 3);
            AbstractC1814990xDq abstractC1814990xDq = xrRoomInfoLJI.LJJIIZ;
            if (abstractC1814990xDq != null) {
                abstractC1814990xDq.LIZIZ(c1814420xCv);
            }
        }
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final List LJJ(Long l, String str) throws NumberFormatException {
        XrRoomInfo xrRoomInfoLIZIZ;
        boolean z;
        List<ServerRoomParticipant> participantList;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String json;
        long jLongValue;
        String string;
        int i;
        int i2;
        String str9;
        String str10;
        String str11;
        ServerRoom serverRoom;
        if (str != null) {
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            xrRoomInfoLIZIZ = C1817110xHG.LIZJ(str);
        } else {
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap2 = C1817110xHG.LIZ;
            xrRoomInfoLIZIZ = C1817110xHG.LIZIZ(l);
        }
        if (xrRoomInfoLIZIZ != null && xrRoomInfoLIZIZ.LJJI()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Lazy lazy = RoomDataConvertUtils.LIZ;
            if (xrRoomInfoLIZIZ != null && (serverRoom = xrRoomInfoLIZIZ.LIZJ) != null) {
                participantList = serverRoom.getParticipantList();
            } else {
                participantList = null;
            }
            ArrayList arrayList = new ArrayList();
            if (participantList != null) {
                for (ServerRoomParticipant serverRoomParticipant : participantList) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cold_pull, participant, user_id=");
                    sb.append(serverRoomParticipant.getUserId());
                    sb.append(", features=");
                    Map<String, String> extras = serverRoomParticipant.getExtras();
                    if (extras != null) {
                        str2 = extras.get("voip:participant_features");
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    C1814570xDA.LIZJ("XQ_U18_DOWNGRADE", StringBuilderCache.release(sb));
                    Map<String, String> extras2 = serverRoomParticipant.getExtras();
                    if (extras2 != null) {
                        str3 = extras2.get("e:p_stage");
                    } else {
                        str3 = null;
                    }
                    Map<String, String> extras3 = serverRoomParticipant.getExtras();
                    String str12 = "";
                    if (extras3 == null || (str4 = extras3.get("e:p_event_type")) == null) {
                        str4 = "";
                    }
                    Map<String, String> extras4 = serverRoomParticipant.getExtras();
                    if (extras4 != null) {
                        str5 = extras4.get("e:p_avatar");
                    } else {
                        str5 = null;
                    }
                    Map<String, String> extras5 = serverRoomParticipant.getExtras();
                    if (extras5 != null) {
                        str6 = extras5.get("e:p_nickname");
                    } else {
                        str6 = null;
                    }
                    Map<String, String> extras6 = serverRoomParticipant.getExtras();
                    if (extras6 != null) {
                        str7 = extras6.get("voip.ringtone_info");
                    } else {
                        str7 = null;
                    }
                    Map<String, String> extras7 = serverRoomParticipant.getExtras();
                    if (extras7 != null) {
                        str8 = extras7.get("p:share_small_window");
                    } else {
                        str8 = null;
                    }
                    if (str3 != null && str3.length() != 0 && str5 != null && str5.length() != 0 && str6 != null && str6.length() != 0 && str8 != null && str8.length() != 0) {
                        json = GsonProtectorUtils.toJson(new Gson(), new ParticipantExt(str5, str6, str3, str4, str8, str7, null, null));
                    } else {
                        json = null;
                    }
                    Long userId = serverRoomParticipant.getUserId();
                    if (userId != null) {
                        jLongValue = userId.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    int status = serverRoomParticipant.getStatus();
                    Integer role = serverRoomParticipant.getRole();
                    if (role == null || (string = role.toString()) == null) {
                        string = "";
                    }
                    Map<String, String> extras8 = serverRoomParticipant.getExtras();
                    if (extras8 != null && (str11 = extras8.get("voip:is_recording")) != null) {
                        i = Integer.parseInt(str11);
                    } else {
                        i = 0;
                    }
                    Map<String, String> extras9 = serverRoomParticipant.getExtras();
                    if (extras9 != null && (str10 = extras9.get("camera_off")) != null) {
                        i2 = Integer.parseInt(str10);
                    } else {
                        i2 = 0;
                    }
                    String secUid = serverRoomParticipant.getSecUid();
                    if (secUid != null) {
                        str12 = secUid;
                    }
                    Map<String, String> extras10 = serverRoomParticipant.getExtras();
                    if (extras10 != null) {
                        str9 = extras10.get("voip:participant_features");
                    } else {
                        str9 = null;
                    }
                    arrayList.add(new Participant(jLongValue, status, i, string, i2, str12, str9, json, ParticipantType.USER.getValue()));
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJI(Context context, Uri uri, boolean z) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (XrConfigFetchImpl.LJJJJI().LJJIFFI().LIZJ() || !z) {
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            C1817510xHu.LJ(context, uri, z);
        }
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJJII(Long l, List<Pair<Long, String>> uidList, Object obj, Function0<Unit> function0) throws PendingIntent.CanceledException {
        Integer cameraOffStatus;
        XrMediaType xrMediaType;
        VoipStartFailedReason voipStartFailedReason;
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        String conversationId = null;
        if (obj instanceof AwemeCallExtraParam) {
            cameraOffStatus = ((AwemeCallExtraParam) obj).getCameraOffStatus();
        } else {
            cameraOffStatus = null;
        }
        if (cameraOffStatus != null && cameraOffStatus.intValue() == 1) {
            xrMediaType = XrMediaType.VIDEO;
        } else {
            xrMediaType = XrMediaType.AUDIO;
        }
        C1818860xK5 c1818860xK5 = C1818860xK5.LIZJ;
        if (c1818860xK5.LIZ.LIZ()) {
            String strValueOf = String.valueOf(l);
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && (xrEvnModel = xrRoomInfoLIZJ.LJI) != null) {
                conversationId = xrEvnModel.getConversationId();
            }
            if (Intrinsics.areEqual(strValueOf, conversationId)) {
                XrCallingFloatWindowController.LIZ();
                C1817750xII.LIZIZ("/im/voip/call/create/", xrMediaType, XrFromPage.GROUP.getValue(), VoipStartFailedReason.IN_CALL_FLOATING_WINDOW);
                return;
            }
        }
        if (c1818860xK5.LIZ.isInAvCall()) {
            if (c1818860xK5.LIZ.LIZIZ()) {
                voipStartFailedReason = VoipStartFailedReason.IN_CALL_FEED_SHARE;
                XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bab4, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            } else {
                voipStartFailedReason = VoipStartFailedReason.IN_CALL;
                XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb46, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            }
            C1817750xII.LIZIZ("/im/voip/call/create/", xrMediaType, XrFromPage.GROUP.getValue(), voipStartFailedReason);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        TelephonyStatusMonitor.LJII.getClass();
        if (C1823620xRl.LIZ()) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb46, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            C1817750xII.LIZIZ("/im/voip/call/create/", xrMediaType, XrFromPage.GROUP.getValue(), VoipStartFailedReason.IN_SYSTEM_PHONE_CALL);
            return;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && liveService.isLiveTalkRoomFloatWindowShowing()) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb47, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            C1817750xII.LIZIZ("/im/voip/call/create/", xrMediaType, XrFromPage.GROUP.getValue(), VoipStartFailedReason.IN_LIVE_TALKING);
        } else if (!XQContextImpl.LJIIIIZZ().isNetworkAvailable()) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11ba2c, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            C1817750xII.LIZIZ("/im/voip/call/create/", xrMediaType, XrFromPage.GROUP.getValue(), VoipStartFailedReason.NETWORK_UNAVAILABLE);
        } else if (LIZ()) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb49, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            C1817750xII.LIZIZ("/im/voip/call/create/", xrMediaType, XrFromPage.GROUP.getValue(), VoipStartFailedReason.IN_LIVE_WATCHING);
        } else {
            XrLiveHelper.LIZ.LJ(new ALambdaS155S0400000_36(l, (Long) uidList, (List<Pair<Long, String>>) obj, (Object) function0, (Function0<Unit>) 8));
        }
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJJIII(long j, Long l, Object obj, Function1 callback) throws PendingIntent.CanceledException {
        Long roomId;
        SimpleRoomInfo simpleRoomInfo;
        Integer numValueOf;
        String str;
        Long roomId2;
        SimpleRoomInfo simpleRoomInfo2;
        Map<String, String> extra;
        Long roomId3;
        SimpleRoomInfo simpleRoomInfo3;
        Map<String, String> extra2;
        String str2;
        List<SimpleInfoUserItem> simpleUserList;
        String conversationId;
        XrEvnModel xrEvnModel;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Integer numValueOf2 = null;
        if (C1818860xK5.LIZJ.LIZ.LIZ()) {
            String strValueOf = String.valueOf(j);
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && (xrEvnModel = xrRoomInfoLIZJ.LJI) != null) {
                conversationId = xrEvnModel.getConversationId();
            } else {
                conversationId = null;
            }
            if (Intrinsics.areEqual(strValueOf, conversationId)) {
                XrCallingFloatWindowController.LIZ();
                return;
            }
        }
        if (l != null) {
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            long jLongValue = l.longValue();
            VoipRoomInfoManager voipRoomInfoManager = C1817110xHG.LIZIZ;
            SimpleRoomInfo simpleRoomInfo4 = voipRoomInfoManager.LIZJ;
            if (simpleRoomInfo4 != null && (roomId = simpleRoomInfo4.getRoomId()) != null && roomId.longValue() == jLongValue && ((simpleRoomInfo = voipRoomInfoManager.LIZJ) == null || (simpleUserList = simpleRoomInfo.getSimpleUserList()) == null || simpleUserList.size() != 0)) {
                long jLongValue2 = l.longValue();
                SimpleRoomInfo simpleRoomInfo5 = voipRoomInfoManager.LIZJ;
                if (simpleRoomInfo5 != null && (roomId3 = simpleRoomInfo5.getRoomId()) != null && roomId3.longValue() == jLongValue2 && (simpleRoomInfo3 = voipRoomInfoManager.LIZJ) != null && (extra2 = simpleRoomInfo3.getExtra()) != null && (str2 = extra2.get("voip.default_off_camera")) != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(str2));
                } else {
                    numValueOf = null;
                }
                long jLongValue3 = l.longValue();
                SimpleRoomInfo simpleRoomInfo6 = voipRoomInfoManager.LIZJ;
                if (simpleRoomInfo6 != null && (roomId2 = simpleRoomInfo6.getRoomId()) != null && roomId2.longValue() == jLongValue3 && (simpleRoomInfo2 = voipRoomInfoManager.LIZJ) != null && (extra = simpleRoomInfo2.getExtra()) != null) {
                    str = extra.get("biz_type");
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    numValueOf2 = Integer.valueOf(CallScenes.FEED_SHARE_CALL.getValue());
                } else if (Intrinsics.areEqual(str, "2")) {
                    numValueOf2 = Integer.valueOf(CallScenes.EFFECT_GAME_CALL.getValue());
                } else {
                    CallScenes callScenes = CallScenes.VIDEO_CALL;
                    int value = callScenes.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value) {
                        numValueOf2 = Integer.valueOf(callScenes.getValue());
                    } else {
                        CallScenes callScenes2 = CallScenes.AUDIO_CALL;
                        int value2 = callScenes2.getValue();
                        if (numValueOf != null && numValueOf.intValue() == value2) {
                            numValueOf2 = Integer.valueOf(callScenes2.getValue());
                        }
                    }
                }
                callback.invoke(numValueOf2);
                return;
            }
        }
        if (obj != null) {
            LJJIFFI(Long.valueOf(j), new ArrayList(), obj, "", null);
        } else {
            callback.invoke(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0104, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, r6) != false) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    @Override // com.bytedance.android.xr.group.IVoipService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(java.lang.Long r16, java.util.List<kotlin.Pair<java.lang.Long, java.lang.String>> r17, java.lang.Object r18, java.lang.String r19, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r20) throws android.app.PendingIntent.CanceledException {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.VoipServiceImp.LJJIFFI(java.lang.Long, java.util.List, java.lang.Object, java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03ea  */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v75, types: [java.util.ArrayList] */
    @Override // com.bytedance.android.xr.group.IVoipService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(final long r40, final java.util.List<kotlin.Pair<java.lang.Long, java.lang.String>> r42, java.util.List<java.lang.String> r43, java.lang.String r44, java.lang.String r45, final kotlin.jvm.functions.Function0<kotlin.Unit> r46) throws org.json.JSONException, android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1007
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.VoipServiceImp.LJIL(long, java.util.List, java.util.List, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.bytedance.android.xr.impl.VoipServiceImp$startAvCall1v1$2] */
    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJJIIJZLJL(final int i, final VoipType voipType, Long l, final Object obj, final String str, final Function0 function0) throws PendingIntent.CanceledException {
        XrMediaType xrMediaType;
        final StartCallPointer startCallPointer;
        AwemeCallExtraParam awemeCallExtraParam;
        String conversationId;
        XrEvnModel xrEvnModel;
        String conversationId2;
        XrEvnModel xrEvnModel2;
        Intrinsics.checkNotNullParameter(voipType, "voipType");
        if (i == 1) {
            xrMediaType = XrMediaType.AUDIO;
        } else {
            xrMediaType = XrMediaType.VIDEO;
        }
        if (l != 0) {
            l.longValue();
            String strLIZ = C02RQ.LIZ(XrUserManager.LIZJ(), l.longValue());
            if (C1818860xK5.LIZJ.LIZ.LIZ()) {
                C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ != null && (xrEvnModel2 = xrRoomInfoLIZJ.LJI) != null) {
                    conversationId2 = xrEvnModel2.getConversationId();
                } else {
                    conversationId2 = null;
                }
                if (Intrinsics.areEqual(strLIZ, conversationId2)) {
                    XrCallingFloatWindowController.LIZ();
                    C1817750xII.LIZIZ("/im/voip/put/v2/", xrMediaType, XrFromPage.PERSONAL.getValue(), VoipStartFailedReason.IN_CALL_FLOATING_WINDOW);
                    return;
                }
            }
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJJI()) {
                C1817510xHu c1817510xHu2 = C1817510xHu.LIZ;
                XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
                if (xrRoomInfoLIZJ2 != null && (xrEvnModel = xrRoomInfoLIZJ2.LJI) != null) {
                    conversationId = xrEvnModel.getConversationId();
                } else {
                    conversationId = null;
                }
                if (Intrinsics.areEqual(strLIZ, conversationId)) {
                    RoomInfoUtils.LJI(false, false, false, 14);
                    C1817750xII.LIZIZ("/im/voip/put/v2/", xrMediaType, XrFromPage.PERSONAL.getValue(), VoipStartFailedReason.IN_CALL_FEED_SHARE);
                    return;
                }
            }
        }
        C1818860xK5 c1818860xK5 = C1818860xK5.LIZJ;
        if (c1818860xK5.LIZ.LIZIZ()) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bab4, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            C1817750xII.LIZIZ("/im/voip/put/v2/", xrMediaType, XrFromPage.PERSONAL.getValue(), VoipStartFailedReason.IN_CALL_FEED_SHARE);
            return;
        }
        if (c1818860xK5.LIZ.isInAvCall()) {
            C1824720xTX<InterfaceC1814370xCq> c1824720xTX = C1814360xCp.LIZ;
            C1817510xHu c1817510xHu3 = C1817510xHu.LIZ;
            C1814360xCp.LJ(C1817510xHu.LIZIZ());
            C1817750xII.LIZIZ("/im/voip/put/v2/", xrMediaType, XrFromPage.PERSONAL.getValue(), VoipStartFailedReason.IN_CALL);
            return;
        }
        TelephonyStatusMonitor.LJII.getClass();
        if (C1823620xRl.LIZ()) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb46, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            C1817750xII.LIZIZ("/im/voip/put/v2/", xrMediaType, XrFromPage.PERSONAL.getValue(), VoipStartFailedReason.IN_SYSTEM_PHONE_CALL);
            return;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && liveService.isLiveTalkRoomFloatWindowShowing()) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb47, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            C1817750xII.LIZIZ("/im/voip/put/v2/", xrMediaType, XrFromPage.PERSONAL.getValue(), VoipStartFailedReason.IN_LIVE_TALKING);
            return;
        }
        if (LIZ()) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11bb49, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            C1817750xII.LIZIZ("/im/voip/put/v2/", xrMediaType, XrFromPage.PERSONAL.getValue(), VoipStartFailedReason.IN_LIVE_WATCHING);
            return;
        }
        if (!XQContextImpl.LJIIIIZZ().isNetworkAvailable()) {
            XrToast.LIZLLL(XrToast.a, null, R.string.__res_0x7f11ba2c, ToastType.TYPE_SHOW_GLOBAL, null, 9);
            C1817750xII.LIZIZ("/im/voip/put/v2/", xrMediaType, XrFromPage.PERSONAL.getValue(), VoipStartFailedReason.NETWORK_UNAVAILABLE);
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = l;
        boolean z = obj instanceof AwemeCallExtraParam;
        if (!z || (awemeCallExtraParam = (AwemeCallExtraParam) obj) == null || (startCallPointer = awemeCallExtraParam.getCallPointer()) == null) {
            startCallPointer = new StartCallPointer();
        }
        final long jCalCulateRecordTime = startCallPointer.calCulateRecordTime();
        T t2 = objectRef.element;
        if (t2 == 0) {
            if (str != null && str.length() != 0) {
                final StartCallPointer startCallPointer2 = startCallPointer;
                final ?? r2 = new InterfaceC1818620xJh() { // from class: com.bytedance.android.xr.impl.VoipServiceImp$startAvCall1v1$2
                    @Override // X.InterfaceC1818620xJh
                    public final void onFail(String str2) {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
                    @Override // X.InterfaceC1818620xJh
                    public final void LIZ(C1824700xTV user) {
                        T tValueOf;
                        Intrinsics.checkNotNullParameter(user, "user");
                        Ref.ObjectRef<Long> objectRef2 = objectRef;
                        String strLJI = user.LJI();
                        if (strLJI != null) {
                            tValueOf = Long.valueOf(Long.parseLong(strLJI));
                        } else {
                            tValueOf = 0;
                        }
                        objectRef2.element = tValueOf;
                        Long l2 = objectRef.element;
                        if (l2 != null) {
                            final StartCallPointer startCallPointer3 = startCallPointer2;
                            final long j = jCalCulateRecordTime;
                            final int i2 = i;
                            final VoipType voipType2 = voipType;
                            final Object obj2 = obj;
                            final Function0<Unit> function02 = function0;
                            final long jLongValue = l2.longValue();
                            final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                            objectRef3.element = C02RQ.LIZ(XrUserManager.LIZJ(), jLongValue);
                            XrLiveHelper.LIZ.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.impl.VoipServiceImp$startAvCall1v1$2$onSuccess$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                                    StartCallPointer startCallPointer4 = startCallPointer3;
                                    startCallPointer4.setDurationUserQuery(startCallPointer4.calCulateRecordTime() - j);
                                    C1817510xHu c1817510xHu4 = C1817510xHu.LIZ;
                                    String str2 = objectRef3.element;
                                    C1817510xHu.LJIIIIZZ(i2, voipType2, Long.valueOf(jLongValue), obj2, str2, function02);
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    }
                };
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryXrUserBySecodUid, secId = ");
                sb.append(str);
                C1822560xQ3.LIZLLL(xrRtcLogger, "XrUserManager", StringBuilderCache.release(sb), null, 4);
                if (str == null) {
                    XrUserManager.LJ(null, str);
                    return;
                }
                if (XrConfigFetchImpl.LJJJJI().LJJIL()) {
                    XrRtcMonitorHelper.LJJIIJ(2, null, null, str);
                    InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
                    XrHostUtils.LJIIIZ(null, str, new AbstractC1817840xIR(r2, str) { // from class: X.0xI6
                        public final /* synthetic */ InterfaceC1818620xJh LIZIZ;
                        public final /* synthetic */ String LIZJ;

                        @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback
                        public final void LIZ(Throwable t3) {
                            Intrinsics.checkNotNullParameter(t3, "t");
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("queryXrUserBySecIdOpt onQueryError error = ");
                            sb2.append(t3.getMessage());
                            C1822560xQ3.LIZLLL(xrRtcLogger2, "XrUserManager", StringBuilderCache.release(sb2), null, 4);
                            InterfaceC1818620xJh interfaceC1818620xJh = this.LIZ.get();
                            if (interfaceC1818620xJh != null) {
                                XrUserManager.LJII(null, this.LIZJ, 8, 4, interfaceC1818620xJh);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
                        @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZIZ(X.C1824700xTV r6) {
                            /*
                                r5 = this;
                                r4 = 0
                                if (r6 == 0) goto L41
                                java.lang.String r0 = r6.LIZJ()
                                if (r0 == 0) goto L3f
                                X.082t r0 = r6.LIZ()
                                if (r0 == 0) goto L4b
                                java.lang.ref.WeakReference<X.0xJh> r0 = r5.LIZ
                                java.lang.Object r0 = r0.get()
                                X.0xJh r0 = (X.InterfaceC1818620xJh) r0
                                if (r0 == 0) goto L1c
                                r0.LIZ(r6)
                            L1c:
                                java.lang.String r0 = r6.LJI()     // Catch: java.lang.Exception -> L32
                                if (r0 == 0) goto L4a
                                java.lang.String r2 = r5.LIZJ     // Catch: java.lang.Exception -> L32
                                long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L32
                                java.lang.Long r1 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L32
                                java.util.Map<java.lang.Long, java.lang.String> r0 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ     // Catch: java.lang.Exception -> L32
                                r0.put(r1, r2)     // Catch: java.lang.Exception -> L32
                                return
                            L32:
                                r4 = move-exception
                                java.lang.String r3 = "c.b.a.x.bu.us.XrUserManager$queryXrUserBySecIdOpt$1"
                                java.lang.String r2 = "onQueryResult"
                                java.lang.String r1 = "java/lang/Exception"
                                java.lang.String r0 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                                return
                            L3f:
                                if (r6 != 0) goto L4b
                            L41:
                                r3 = 1
                            L42:
                                java.lang.String r2 = r5.LIZJ
                                r1 = 4
                                X.0xJh r0 = r5.LIZIZ
                                com.bytedance.android.xr.business.user.XrUserManager.LJII(r4, r2, r1, r3, r0)
                            L4a:
                                return
                            L4b:
                                X.082t r0 = r6.LIZ()
                                if (r0 == 0) goto L59
                                java.lang.String r0 = r0.LIZ()
                                if (r0 == 0) goto L59
                                r3 = 2
                                goto L42
                            L59:
                                r3 = 3
                                goto L42
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1817630xI6.LIZIZ(X.0xTV):void");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(r2);
                            this.LIZIZ = r2;
                            this.LIZJ = str;
                        }
                    });
                    return;
                } else {
                    InterfaceC1819490xL6 interfaceC1819490xL62 = XrHostUtils.LIZ;
                    XrHostUtils.LJIIIZ(null, str, new AbstractC1817840xIR(r2) { // from class: X.0xI7
                        @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback
                        public final void LIZ(Throwable t3) {
                            Intrinsics.checkNotNullParameter(t3, "t");
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("queryXrUser onQueryError error = ");
                            sb2.append(t3.getMessage());
                            C1822560xQ3.LIZLLL(xrRtcLogger2, "XrUserManager", StringBuilderCache.release(sb2), null, 4);
                            InterfaceC1818620xJh interfaceC1818620xJh = this.LIZ.get();
                            if (interfaceC1818620xJh != null) {
                                interfaceC1818620xJh.onFail(t3.getMessage());
                            }
                        }

                        @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback
                        public final void LIZIZ(C1824700xTV c1824700xTV) {
                            if (c1824700xTV == null) {
                                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrUserManager", "queryXrUserBySecodUid user == null", null, 4);
                                InterfaceC1818620xJh interfaceC1818620xJh = this.LIZ.get();
                                if (interfaceC1818620xJh != null) {
                                    interfaceC1818620xJh.onFail("未查询到该用户信息");
                                    return;
                                }
                                return;
                            }
                            InterfaceC1818620xJh interfaceC1818620xJh2 = this.LIZ.get();
                            if (interfaceC1818620xJh2 != null) {
                                interfaceC1818620xJh2.LIZ(c1824700xTV);
                            }
                            try {
                                String strLJI = c1824700xTV.LJI();
                                if (strLJI == null) {
                                    return;
                                }
                                String str2 = str;
                                XrUserManager.LIZJ.put(Long.valueOf(Long.parseLong(strLJI)), str2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.us.XrUserManager$queryXrUserBySecUid$1", "onQueryResult", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    return;
                }
            }
            if (z && ((AwemeCallExtraParam) obj).getCustomerCallParams() != null) {
                final StartCallPointer startCallPointer3 = startCallPointer;
                XrLiveHelper.LIZ.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.impl.VoipServiceImp$startAvCall1v1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                        StartCallPointer startCallPointer4 = startCallPointer3;
                        startCallPointer4.setDurationUserQuery(startCallPointer4.calCulateRecordTime() - jCalCulateRecordTime);
                        C1817510xHu c1817510xHu4 = C1817510xHu.LIZ;
                        C1817510xHu.LJIIIIZZ(i, voipType, null, obj, null, function0);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        if (str != null) {
            Map<Long, String> map = XrUserManager.LIZJ;
            Intrinsics.checkNotNull(t2);
            map.put(t2, str);
        }
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        long jLIZJ = XrUserManager.LIZJ();
        T t3 = objectRef.element;
        Intrinsics.checkNotNull(t3);
        objectRef2.element = C02RQ.LIZ(jLIZJ, ((Number) t3).longValue());
        XrLiveHelper.LIZ.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.impl.VoipServiceImp$startAvCall1v1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                StartCallPointer startCallPointer4 = startCallPointer;
                startCallPointer4.setDurationUserQuery(startCallPointer4.calCulateRecordTime() - jCalCulateRecordTime);
                C1817510xHu c1817510xHu4 = C1817510xHu.LIZ;
                String str2 = objectRef2.element;
                Long l2 = objectRef.element;
                Intrinsics.checkNotNull(l2);
                C1817510xHu.LJIIIIZZ(i, voipType, l2, obj, str2, function0);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.android.xr.group.IVoipService
    public final void LJIJ(final long j, final String enterFrom, final String clickFrom, final boolean z, final boolean z2, final String str, final Function2<? super Boolean, ? super String, Unit> function2, final XrMobParams xrMobParams) throws PendingIntent.CanceledException {
        ServerRoom serverRoom;
        String callId;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        if (C1818860xK5.LIZJ.LIZ.LIZ()) {
            C1817510xHu c1817510xHu = C1817510xHu.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
            if (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null && (callId = serverRoom.getCallId()) != null && j == Long.parseLong(callId)) {
                XrCallingFloatWindowController.LIZ();
                return;
            } else {
                C1824720xTX<InterfaceC1814370xCq> c1824720xTX = C1814360xCp.LIZ;
                C1814360xCp.LJ(C1817510xHu.LIZIZ());
                return;
            }
        }
        XrLiveHelper.LIZ.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.impl.VoipServiceImp$joinCall$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws Resources.NotFoundException {
                C1817510xHu c1817510xHu2 = C1817510xHu.LIZ;
                C1817510xHu.LIZLLL(j, enterFrom, clickFrom, z, z2, str, function2, xrMobParams);
                return Unit.INSTANCE;
            }
        });
    }
}

package com.bytedance.android.xr.impl.sdk;

import X.AbstractC1814990xDq;
import X.C1302200jsl;
import X.C1814420xCv;
import X.C1814480xD1;
import X.C1815170xE8;
import X.C1816900xGv;
import X.C1816950xH0;
import X.C1817110xHG;
import X.C1817500xHt;
import X.C1817510xHu;
import X.C1820270xMM;
import X.C1822760xQN;
import X.C1824620xTN;
import X.InterfaceC1813140xAr;
import X.InterfaceC1817180xHN;
import X.InterfaceC1820290xMO;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xr.ab.XrAbnormalTerminalCardOptExp;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.manager.XrNotificationUtils;
import com.bytedance.android.xr.business.manager.XrVoipCallConfigManager;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareRoomABExpr;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.IVoipService;
import com.bytedance.android.xr.group.api.model.SimpleInfoUserItem;
import com.bytedance.android.xr.group.api.model.SimpleRoomInfo;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.ws.XrWsMsgDispatcherImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneInfo;
import com.bytedance.android.xr.utils.XrLiveHelper;
import com.bytedance.android.xr.xrsdk_api.base.ws.IXrWsMsgDispatcher;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrsdk.api.model.XrFromPage;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.android.xrsdk.api.sdk.EndCallReason;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS15S0400100_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS62S0500000_36;
import kotlin.jvm.internal.ALambdaS6S1301000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS86S0100100_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrtcSdkServiceImpl implements IXrtcSdkService {
    public static volatile XrtcSdkServiceImpl LIZJ;
    public final String LIZ = "XrtcSdkServiceImpl";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(165));

    public static XrtcSdkServiceImpl LIZ() {
        if (LIZJ == null) {
            synchronized (XrtcSdkServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new XrtcSdkServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIIIZ() {
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJIIL() {
        return XrFeedShareRoomABExpr.LJFF;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean isInit() {
        return C1820270xMM.LIZIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LIZIZ() {
        return C1815170xE8.LIZ(null);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJ() {
        LIZJ().LJ();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJI() {
        LIZJ().LJJI();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJIL() {
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        XrRtcMonitorHelper.LJJJJIZL();
    }

    public final IVoipService LIZJ() {
        return (IVoipService) this.LIZIZ.getValue();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJIIIIZZ() {
        Lazy lazy = XrAbnormalTerminalCardOptExp.LIZ;
        return ((Boolean) XrAbnormalTerminalCardOptExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJJIIJZLJL() {
        Lazy lazy = RoomInfoUtils.LIZ;
        XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
        if (xrRoomInfoLIZ == null) {
            return false;
        }
        return xrRoomInfoLIZ.LJJIIJ();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJJIJ() {
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ == null) {
            return false;
        }
        return xrRoomInfoLIZJ.LJJJJ();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJJJJI() {
        XrFeedShareSceneManager.a.getClass();
        return XrFeedShareSceneManager.LJIL();
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIJIIJIL() throws JSONException {
        boolean z;
        RingToneInfoData ringToneInfoDataLIZIZ;
        String str;
        XrRingToneInfo xrRingToneInfo;
        int i = AVNoticeManager.LIZ;
        XRLiveCoreController.a.getClass();
        if (XRLiveCoreController.d == null) {
            z = true;
        } else {
            z = false;
        }
        XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
        if (xrRoomInfo != null && (xrRingToneInfo = xrRoomInfo.LJII) != null) {
            ringToneInfoDataLIZIZ = xrRingToneInfo.LIZIZ();
        } else {
            ringToneInfoDataLIZIZ = null;
        }
        AVNoticeManager.LJI("backgroundNotificationHandleRingAndVibrate", true, z, ringToneInfoDataLIZIZ);
        String str2 = C1817500xHt.LIZ;
        JSONObject jSONObject = new JSONObject();
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        if (xrRoomInfoLIZJ != null) {
            jSONObject.put("room_id", xrRoomInfoLIZJ.LJIIZILJ());
            if (xrRoomInfoLIZJ.LJJIII()) {
                str = "co_play_game";
            } else if (xrRoomInfoLIZJ.LJJIIJ()) {
                str = "co_play_watch";
            } else if (xrRoomInfoLIZJ.LJJIJL()) {
                str = UGCMonitor.TYPE_VIDEO;
            } else {
                str = "audio";
            }
            jSONObject.put("media_type", str);
            String lowerCase = xrRoomInfoLIZJ.LIZ.name().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            jSONObject.put("role", lowerCase);
        }
        C1817500xHt.LJJIIZI("background_push_show_rd", jSONObject);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final Pair<List<String>, List<String>> LJJIFFI() {
        ServerRoom serverRoom;
        List<ServerRoomParticipant> participantList;
        Object obj;
        ArrayList arrayList;
        String string;
        String string2;
        Lazy lazy = RoomInfoUtils.LIZ;
        XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
        ArrayList arrayList2 = null;
        if (xrRoomInfoLIZ != null && (serverRoom = xrRoomInfoLIZ.LIZJ) != null && (participantList = serverRoom.getParticipantList()) != null && !participantList.isEmpty()) {
            XrRoomInfo xrRoomInfoLIZ2 = RoomInfoUtils.LIZ();
            if (xrRoomInfoLIZ2 == null || (obj = xrRoomInfoLIZ2.LJIILL) == null) {
                obj = "";
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : participantList) {
                if (!Intrinsics.areEqual(((ServerRoomParticipant) obj2).getUserId(), obj)) {
                    arrayList3.add(obj2);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = arrayList3.iterator();
            while (true) {
                String str = "invited";
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ServerRoomParticipant) next).getStatus() == VoipStatus.ONTHECALL.getValue()) {
                    str = "accepted";
                }
                Object arrayList4 = linkedHashMap.get(str);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap.put(str, arrayList4);
                }
                ((List) arrayList4).add(next);
            }
            List list = (List) linkedHashMap.get("accepted");
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Long userId = ((ServerRoomParticipant) it2.next()).getUserId();
                    if (userId == null || (string2 = userId.toString()) == null) {
                        string2 = "";
                    }
                    arrayList.add(string2);
                }
            } else {
                arrayList = null;
            }
            List list2 = (List) linkedHashMap.get("invited");
            if (list2 != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    Long userId2 = ((ServerRoomParticipant) it3.next()).getUserId();
                    if (userId2 == null || (string = userId2.toString()) == null) {
                        string = "";
                    }
                    arrayList2.add(string);
                }
            }
            return new Pair<>(arrayList, arrayList2);
        }
        return new Pair<>(null, null);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIIZILJ(long j) {
        LIZJ().LJIIZILJ(j);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIILLIIL(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZJ().LJIILLIIL(callback);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final boolean LJJIJIIJI(PushBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        XrNotificationUtils.LIZ.getClass();
        return XrNotificationUtils.LJ(body);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void inject(InterfaceC1813140xAr mainProxy) {
        Intrinsics.checkNotNullParameter(mainProxy, "mainProxy");
        C1820270xMM.LIZ.inject(mainProxy);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final Integer LJJII(String str) {
        ServerRoom serverRoom;
        C1816900xGv roomMetaData;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(str);
        if (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null && (roomMetaData = serverRoom.getRoomMetaData()) != null) {
            return roomMetaData.LIZLLL();
        }
        return null;
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIJIL(C1822760xQN message) {
        IXrWsMsgDispatcher iXrWsMsgDispatcherLIZLLL;
        Intrinsics.checkNotNullParameter(message, "message");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrWsMsgDispatcher.class, false);
        if (serviceFromMap != null) {
            iXrWsMsgDispatcherLIZLLL = (IXrWsMsgDispatcher) serviceFromMap;
        } else {
            iXrWsMsgDispatcherLIZLLL = XrWsMsgDispatcherImpl.LIZLLL();
        }
        iXrWsMsgDispatcherLIZLLL.LIZIZ(message);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJJIII(java.lang.String r6) {
        /*
            r5 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.android.xr.group.room.XrRoomInfo> r0 = X.C1817110xHG.LIZ
            com.bytedance.android.xr.group.room.XrRoomInfo r4 = X.C1817110xHG.LIZJ(r6)
            if (r4 == 0) goto L69
            com.bytedance.android.xr.business.model.XrEvnModel r0 = r4.LJI
            java.lang.String r0 = r0.getEnterFromForFeed()
            if (r0 == 0) goto L43
            com.bytedance.android.xr.business.model.XrEvnModel r0 = r4.LJI
            java.lang.String r1 = r0.getEnterFromForFeed()
        L16:
            r0 = 2
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            java.lang.String r2 = ""
            if (r1 != 0) goto L1e
            r1 = r2
        L1e:
            java.lang.String r0 = "co_play_enter_from"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 0
            r3[r0] = r1
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r4.LIZJ
            if (r0 == 0) goto L35
            X.0xGv r0 = r0.getRoomMetaData()
            if (r0 == 0) goto L35
            java.lang.String r2 = r0.LIZIZ()
        L35:
            java.lang.String r0 = "chat_type"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r2)
            r0 = 1
            r3[r0] = r1
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r3)
            return r0
        L43:
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r4.LIZJ
            if (r0 == 0) goto L59
            java.lang.Integer r0 = r0.getServerRoomType()
            if (r0 == 0) goto L59
            com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.a
            r0.getClass()
            boolean r0 = com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager.l
            if (r0 == 0) goto L59
            java.lang.String r1 = "call_mini"
            goto L16
        L59:
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r4.LIZJ
            if (r0 == 0) goto L66
            java.lang.Integer r0 = r0.getServerRoomType()
            if (r0 == 0) goto L66
            java.lang.String r1 = "call"
            goto L16
        L66:
            java.lang.String r1 = "chat_room"
            goto L16
        L69:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.sdk.XrtcSdkServiceImpl.LJJIII(java.lang.String):java.util.Map");
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJII(long j, Function1<? super Boolean, Unit> successCallback) {
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        LIZJ().LJII(j, successCallback);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final List LJJ(Long l, String str) {
        return LIZJ().LJJ(l, str);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJJJ(String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1814480xD1.LIZ.LIZIZ(str, enterFrom);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJFF(Activity activity, Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        LIZJ().LJFF(activity, uri);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0xLR] */
    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIJI(long j, Function6<? super Long, ? super Integer, ? super String, ? super List<Long>, ? super List<String>, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZJ().LJJIIJ(j, new InterfaceC1817180xHN(callback, j) { // from class: X.0xLR
            public final /* synthetic */ Function6<Long, Integer, String, List<Long>, List<String>, Integer, Unit> LIZIZ;

            @Override // X.InterfaceC1817180xHN
            public final void LIZ(SimpleRoomInfo simpleRoomInfo) {
                Integer numValueOf;
                Integer numValueOf2;
                String str;
                String str2 = this.LIZ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSimpleInfoChanged simpleVoipInfo: ");
                sb.append(Long.valueOf(simpleRoomInfo.getRoom_id()));
                sb.append(" items: ");
                List<SimpleInfoUserItem> items = simpleRoomInfo.getItems();
                String str3 = null;
                if (items != null) {
                    numValueOf = Integer.valueOf(items.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" extra:");
                sb.append(simpleRoomInfo.getExtra());
                Logger.d(str2, StringBuilderCache.release(sb));
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                List<SimpleInfoUserItem> items2 = simpleRoomInfo.getItems();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items2, 10));
                Iterator<T> it = items2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Long.valueOf(((SimpleInfoUserItem) it.next()).getIm_uid()));
                }
                arrayList.addAll(arrayList3);
                List<SimpleInfoUserItem> items3 = simpleRoomInfo.getItems();
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items3, 10));
                Iterator<T> it2 = items3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((SimpleInfoUserItem) it2.next()).getSec_uid());
                }
                arrayList2.addAll(arrayList4);
                Function6<Long, Integer, String, List<Long>, List<String>, Integer, Unit> function6 = this.LIZIZ;
                Long lValueOf = Long.valueOf(simpleRoomInfo.getRoom_id());
                Map<String, String> extra = simpleRoomInfo.getExtra();
                if (extra != null && (str = extra.get("voip.default_off_camera")) != null) {
                    numValueOf2 = Integer.valueOf(Integer.parseInt(str));
                } else {
                    numValueOf2 = null;
                }
                Map<String, String> extra2 = simpleRoomInfo.getExtra();
                if (extra2 != null) {
                    str3 = extra2.get("biz_type");
                }
                function6.invoke(lValueOf, numValueOf2, str3, arrayList, arrayList2, Integer.valueOf(simpleRoomInfo.getRoomCapacity()));
            }
        });
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIJJ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        LIZJ().LJIJJ(context, uri);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIJL(Function0 onFail, Function1 onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        XrLiveHelper xrLiveHelper = XrLiveHelper.LIZ;
        Lazy lazy = RoomInfoUtils.LIZ;
        if (RoomInfoUtils.LJ()) {
            XrLiveHelper.LIZ(XrLiveHelper.ExitLiveScene.CLICK_BACKGROUND_NOTIFICATION, false, onSuccess, onFail);
        } else {
            onSuccess.invoke(null);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIZ(InitScene initScene, final C1302200jsl listener) {
        Intrinsics.checkNotNullParameter(initScene, "initScene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1820270xMM.LIZ.initXRtcIfNeed(initScene, new InterfaceC1820290xMO() { // from class: X.0jt1
            @Override // X.InterfaceC1820290xMO
            public final void onSuccess() {
                listener.onSuccess();
            }
        });
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJJJL(int i, String filePath) {
        IXrAudioPlayerAbility audioPlayerAbility;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null && (audioPlayerAbility = iXRLiveCore.getAudioPlayerAbility()) != null) {
            audioPlayerAbility.playEffect(i, filePath, true, 1, 60);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIIJ(HashMap<String, String> dict, Function1<Object, Unit> onResult) {
        Intrinsics.checkNotNullParameter(dict, "dict");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity != null) {
            PlatformAbility.LIZIZ.getCert().LIZIZ(currentActivity, dict, new ALambdaS920S0100000_36(onResult, (Function1<? super Boolean, Unit>) 54));
        }
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJI(String str, boolean z) {
        Lazy lazy = XrVoipCallConfigManager.LIZ;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("voipCallConfig 请求参数异常 toSecUid = ");
        sb.append(str);
        sb.append(" isSingleChat = ");
        sb.append(z);
        XrRtcLogger.LIZ.LJFF("XrVoipCallConfigManager", StringBuilderCache.release(sb), null);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJJIZL(int i, String str) {
        AbstractC1814990xDq abstractC1814990xDq;
        if (i == EndCallReason.REASON_SECURITY_CALL_PICKUP.getValue()) {
            C1814420xCv c1814420xCv = new C1814420xCv(false, null, Integer.valueOf(VoipStatus.REFUSED.getValue()), "382", "security_call_pick_up", 3);
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(str);
            if (xrRoomInfoLIZJ != null && (abstractC1814990xDq = xrRoomInfoLIZJ.LJJIIZ) != null) {
                abstractC1814990xDq.LIZIZ(c1814420xCv);
            }
        }
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIIJJI(Long l, String str, Boolean bool) {
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareSceneManager.LJJJJJ(bool, l, str);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJI(Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        LIZJ().LJI(context, uri, z);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIJJLI(String callId, Function0<Unit> onContinue, Function0<Unit> onCancel) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        C1824620xTN.LIZ(callId, onContinue, onCancel);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIL(long j, Long l, AwemeCallExtraParam awemeCallExtraParam, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (awemeCallExtraParam == null) {
            LIZJ().LJJIII(j, l, awemeCallExtraParam, callback);
            return;
        }
        C1824620xTN.LIZJ(String.valueOf(j), null, XrFromPage.GROUP.getValue(), XrMediaType.CO_PLAY_WATCH, new ALambdaS15S0400100_36(this, (XrtcSdkServiceImpl) j, (long) l, (Long) awemeCallExtraParam, (Object) callback, (Function1<? super Integer, Unit>) 1), new ALambdaS86S0100100_36(this, j, 3), 2);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJ(Long l, List uidList, AwemeCallExtraParam awemeCallExtraParam, Function0 function0) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        C1824620xTN.LIZJ(String.valueOf(l), null, XrFromPage.GROUP.getValue(), C1816950xH0.LIZJ(null, awemeCallExtraParam), new ALambdaS62S0500000_36(this, (XrtcSdkServiceImpl) l, (Long) uidList, (List<Pair<Long, String>>) awemeCallExtraParam, (Object) function0, (Function0<Unit>) 1), new ALambdaS561S0200000_36(this, l, 74), 2);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJIJLIJ(final Long l, final List uidList, final AwemeCallExtraParam awemeCallExtraParam, final String editText, final Function1 function1) {
        String value;
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(editText, "editText");
        XrMediaType xrMediaType = XrMediaType.CO_PLAY_WATCH;
        XrFromPage xrFromPage = awemeCallExtraParam.getXrFromPage();
        if (xrFromPage == null || (value = xrFromPage.getValue()) == null) {
            value = "";
        }
        C1824620xTN.LIZJ(null, null, value, xrMediaType, new Function0<Unit>() { // from class: com.bytedance.android.xr.impl.sdk.XrtcSdkServiceImpl$startCallFeedShare$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LIZJ().LJJIFFI(l, uidList, awemeCallExtraParam, editText, function1);
                return Unit.INSTANCE;
            }
        }, new ALambdaS867S0100000_36(this, 206), 3);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIL(long j, List<Pair<Long, String>> imUidList, List<String> list, String str, String str2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(imUidList, "imUidList");
        LIZJ().LJIL(j, imUidList, list, str, str2, function0);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJJJJ(final Long l, final String str, int i, final int i2, final Object obj, final Function0<Unit> function0) {
        String string;
        final VoipType voipTypeFromValue = VoipType.fromValue(i);
        XrMediaType xrMediaTypeLIZJ = null;
        if (voipTypeFromValue == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown VoipType for ");
            sb.append(i);
            Logger.throwException(new RuntimeException(StringBuilderCache.release(sb)));
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            String str2 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startAvCall1v1, unknown VoipType=");
            sb2.append(i);
            sb2.append(", return ");
            XrRtcLogger.LIZ.LJFF(str2, StringBuilderCache.release(sb2), null);
            return;
        }
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        List listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull(string);
        if (obj != null) {
            xrMediaTypeLIZJ = C1816950xH0.LIZJ(Integer.valueOf(i2), obj);
        }
        C1824620xTN.LIZJ(null, listListOfNotNull, XrFromPage.PERSONAL.getValue(), xrMediaTypeLIZJ, new Function0<Unit>() { // from class: com.bytedance.android.xr.impl.sdk.XrtcSdkServiceImpl$startAvCall1v1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                String str3 = this.this$0.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("startAvCall1v1 toUid=");
                sb3.append(l);
                sb3.append(", toSecUid=");
                sb3.append(str);
                sb3.append(", realType=");
                sb3.append(voipTypeFromValue);
                sb3.append(", cameraOffStatus=");
                sb3.append(i2);
                xrRtcLogger2.LJI(str3, StringBuilderCache.release(sb3));
                IVoipService iVoipServiceLIZJ = this.this$0.LIZJ();
                Long l2 = l;
                String str4 = str;
                iVoipServiceLIZJ.LJJIIJZLJL(i2, voipTypeFromValue, l2, obj, str4, function0);
                return Unit.INSTANCE;
            }
        }, new ALambdaS6S1301000_36(this, l, str, voipTypeFromValue, i2, 1), 1);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void LJIJ(long j, String enterFrom, String clickFrom, boolean z, boolean z2, String str, Function2<? super Boolean, ? super String, Unit> function2, XrMobParams xrMobParams) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        LIZJ().LJIJ(j, enterFrom, clickFrom, z, z2, str, function2, xrMobParams);
    }

    @Override // com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService
    public final void handleVoipCmd(long j, long j2, long j3, long j4, int i, boolean z, long j5, JsonElement traceInfo, JsonElement callInfo, JsonElement individual) {
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        Intrinsics.checkNotNullParameter(callInfo, "callInfo");
        Intrinsics.checkNotNullParameter(individual, "individual");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        C1817110xHG.LIZLLL(j, j2, j3, j4, i, z, j5, traceInfo, callInfo, individual);
    }
}

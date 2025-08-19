package com.bytedance.android.xr.group.room;

import X.AbstractC1814990xDq;
import X.AbstractC1816710xGc;
import X.C1812620xA1;
import X.C1814420xCv;
import X.C1816930xGy;
import X.C1817100xHF;
import X.C1817110xHG;
import X.C1817130xHI;
import X.C1817200xHP;
import X.C1817500xHt;
import X.C1822560xQ3;
import X.C965690b80;
import X.C965700b81;
import X.InterfaceC1817150xHK;
import X.InterfaceC1817160xHL;
import X.InterfaceC1817170xHM;
import X.InterfaceC1817180xHN;
import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.RoomDataConvertUtils;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.exp.DurationOfTheCheckEnableSkipped;
import com.bytedance.android.xr.exp.XrCallingPushPullOpt;
import com.bytedance.android.xr.group.api.model.RoomType;
import com.bytedance.android.xr.group.api.model.SimpleRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneInfo;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.CanShowResponse;
import com.bytedance.android.xr.xrsdk_api.model.Context;
import com.bytedance.android.xr.xrsdk_api.model.EBizInfo;
import com.bytedance.android.xr.xrsdk_api.model.EventType;
import com.bytedance.android.xr.xrsdk_api.model.Individual;
import com.bytedance.android.xr.xrsdk_api.model.InviteParam;
import com.bytedance.android.xr.xrsdk_api.model.Participant;
import com.bytedance.android.xr.xrsdk_api.model.PushData;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.android.xr.xrsdk_api.model.TraceInfo;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrReviceCallDisabled;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1021S0100000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.ALambdaS367S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class VoipRoomInfoManager {
    public final InterfaceC1817150xHK LIZ;
    public InterfaceC1817180xHN LIZIZ;
    public SimpleRoomInfo LIZJ;
    public final CopyOnWriteArrayList<InterfaceC1817170xHM> LIZLLL;
    public final Set<String> LJ;
    public final List<C1817100xHF> LJFF;
    public Disposable LJI;
    public final VoipRoomInfoManager$cmdListener$1 LJII;

    /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.android.xr.group.room.VoipRoomInfoManager$cmdListener$1] */
    public VoipRoomInfoManager(C1817130xHI roomCallback) {
        Intrinsics.checkNotNullParameter(roomCallback, "roomCallback");
        this.LIZ = roomCallback;
        this.LIZLLL = new CopyOnWriteArrayList<>();
        this.LJ = Collections.synchronizedSet(new LinkedHashSet());
        this.LJFF = Collections.synchronizedList(new ArrayList());
        this.LJII = new InterfaceC1817160xHL() { // from class: com.bytedance.android.xr.group.room.VoipRoomInfoManager$cmdListener$1
            @Override // X.InterfaceC1817160xHL
            public final void LIZ(long j) {
            }

            @Override // X.InterfaceC1817160xHL
            public final void LIZJ(int i, long j) {
            }

            @Override // X.InterfaceC1817160xHL
            public final void LIZLLL(long j, String text) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // X.InterfaceC1817160xHL
            public final void LIZIZ(long j) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRoomUpdate callId = ");
                sb.append(j);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomInfoManager", StringBuilderCache.release(sb), 1);
                ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
                C1817110xHG.LIZIZ.LJIIL(Long.valueOf(j), null, "room_update", new ALambdaS1021S0100000_36(this.LIZ, 2));
            }
        };
    }

    public static boolean LJFF(Context context) {
        PushData data;
        InviteParam invite;
        List<Long> im_user_ids;
        if (context == null || context.getEvent_type() != EventType.Invite.getValue() || (data = context.getData()) == null || (invite = data.getInvite()) == null || (im_user_ids = invite.getIm_user_ids()) == null || !im_user_ids.contains(Long.valueOf(XrUserManager.LIZJ()))) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() != VoipStatus.CALLING.getValue()) {
                if (num.intValue() != VoipStatus.RINGING.getValue()) {
                    if (num.intValue() != VoipStatus.ONTHECALL.getValue()) {
                        if (num.intValue() == VoipStatus.ACCEPTED.getValue()) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public static RoomRole LJIIJ(VoipInfoV2 voipInfoV2) {
        List<Participant> participants;
        Object next;
        Call call_info = voipInfoV2.getCall_info();
        Boolean boolValueOf = null;
        if (call_info != null && (participants = call_info.getParticipants()) != null) {
            Iterator<T> it = participants.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (XrUserManager.LIZLLL(Long.valueOf(((Participant) next).getIm_user_id()))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Participant participant = (Participant) next;
            if (participant != null) {
                boolValueOf = Boolean.valueOf(participant.isHost());
            }
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return RoomRole.CALLER;
        }
        return RoomRole.CALLEE;
    }

    public static long LJ(TraceInfo traceInfo, String str) {
        Long create_time;
        if (traceInfo != null && (create_time = traceInfo.getCreate_time()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - create_time.longValue();
            Map<String, Long> durations = traceInfo.getDurations();
            if (durations != null) {
                durations.put(str, Long.valueOf(jCurrentTimeMillis));
            }
            return jCurrentTimeMillis;
        }
        return -1L;
    }

    public final void LIZLLL(VoipRoomInfo voipRoomInfo, RoomUpdateReason roomUpdateReason) {
        String roomId;
        ServerRoom serverRoom = voipRoomInfo.LIZJ;
        if (serverRoom != null && (roomId = serverRoom.getRoomId()) != null) {
            this.LIZ.LIZ(voipRoomInfo, roomId);
        }
        Iterator<InterfaceC1817170xHM> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZ(voipRoomInfo, roomUpdateReason);
        }
    }

    public final boolean LJI(String str, RoomUpdateReason roomUpdateReason) {
        boolean z = !this.LJ.contains(str);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkNeedProcessInviteId, inviteId=");
        sb.append(str);
        sb.append(", reason=");
        sb.append(roomUpdateReason);
        sb.append(", res =");
        sb.append(z);
        xrRtcLogger.LJI("XRTC_IM_CMD", StringBuilderCache.release(sb));
        return z;
    }

    public static void LJII(Long l, final Function3 onChecked) {
        Intrinsics.checkNotNullParameter(onChecked, "onChecked");
        if (((Boolean) XrReviceCallDisabled.LIZ.getValue()).booleanValue()) {
            return;
        }
        C965690b80 c965690b80 = new C965690b80(l, XrUserManager.LIZJ(), Integer.valueOf(CallType.Call_TYPE_ALL.getValue()), Integer.valueOf(RoomType.ROOM_TYPE_CALL.getVALUE()));
        INetworkCallBack<ResultData<CanShowResponse>> iNetworkCallBack = new INetworkCallBack<ResultData<CanShowResponse>>() { // from class: X.0xGF
            @Override // com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                Function3<Boolean, Boolean, Integer, Unit> function3 = onChecked;
                Boolean bool = Boolean.FALSE;
                function3.invoke(bool, bool, Integer.valueOf(errorData.LIZ));
            }

            @Override // com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onSuccess(ResultData<CanShowResponse> resultData, List list) {
                boolean zBooleanValue;
                CanShowResponse data;
                Boolean can_show;
                ResultData<CanShowResponse> resultData2 = resultData;
                Function3<Boolean, Boolean, Integer, Unit> function3 = onChecked;
                if (resultData2 != null && (data = resultData2.getData()) != null && (can_show = data.getCan_show()) != null) {
                    zBooleanValue = can_show.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                function3.invoke(Boolean.valueOf(zBooleanValue), Boolean.TRUE, null);
            }
        };
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkXrApi ");
        sb.append(c965690b80);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb), null, 4);
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "/im/voip/online_push/can_show/", new ArrayList(), c965690b80, iNetworkCallBack, new TypeToken<ResultData<CanShowResponse>>() { // from class: X.0xGG
        }.getType(), false, 192);
    }

    public final void LJIIJJI(List<C1817100xHF> list, boolean z) {
        Long lValueOf;
        Map<String, Long> durations;
        Long l;
        Individual individual;
        Disposable disposable;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        list.clear();
        Disposable disposable2 = this.LJI;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJI) != null) {
            disposable.dispose();
        }
        final ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C1817100xHF c1817100xHF = (C1817100xHF) next;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1817100xHF.LIZ);
            sb.append(c1817100xHF.LIZIZ);
            if (LJI(StringBuilderCache.release(sb), RoomUpdateReason.IM_CMD)) {
                arrayList2.add(next);
            }
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addOrUpdateRoomInfoByImCmd, roomIdList=");
        sb2.append(arrayList2);
        sb2.append(", isInstant=");
        sb2.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XRTC_IM_CMD", StringBuilderCache.release(sb2), 1);
        final RoomUpdateReason roomUpdateReason = RoomUpdateReason.IM_CMD;
        final ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            XrRoomInfo xrRoomInfoLIZJ = this.LIZ.LIZJ(String.valueOf(((C1817100xHF) next2).LIZ));
            if (xrRoomInfoLIZJ == null || xrRoomInfoLIZJ.LIZJ == null) {
                arrayList3.add(next2);
            }
        }
        if (!arrayList3.isEmpty()) {
            if (XrCallingPushPullOpt.LIZ()) {
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    C1817100xHF c1817100xHF2 = (C1817100xHF) next3;
                    Individual individual2 = c1817100xHF2.LJ;
                    if ((individual2 != null && individual2.getStatus() == VoipStatus.CALLING.getValue()) || ((individual = c1817100xHF2.LJ) != null && individual.getStatus() == VoipStatus.RINGING.getValue())) {
                        arrayList4.add(next3);
                    }
                }
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    C1817100xHF c1817100xHF3 = (C1817100xHF) it4.next();
                    TraceInfo traceInfo = c1817100xHF3.LIZJ;
                    if (traceInfo != null && (durations = traceInfo.getDurations()) != null && (l = durations.get("duration_inner_push_cmd_receive")) != null) {
                        long jLongValue = l.longValue();
                        if (jLongValue >= 0 && jLongValue <= ((Number) DurationOfTheCheckEnableSkipped.LIZ.getValue()).intValue()) {
                            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS310S0300000_36(this, c1817100xHF3, roomUpdateReason, 17));
                        }
                    }
                    Call call = c1817100xHF3.LIZLLL;
                    if (call != null) {
                        lValueOf = Long.valueOf(call.getCall_id());
                    } else {
                        lValueOf = null;
                    }
                    String.valueOf(c1817100xHF3.LIZIZ);
                    LJII(lValueOf, new ALambdaS367S0300000_36(this, c1817100xHF3, roomUpdateReason, 0));
                }
            }
            if (!XrCallingPushPullOpt.LIZ()) {
                final ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    C1817100xHF c1817100xHF4 = (C1817100xHF) it5.next();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(c1817100xHF4.LIZ);
                    sb3.append(c1817100xHF4.LIZIZ);
                    arrayList5.add(StringBuilderCache.release(sb3));
                }
                this.LJ.addAll(arrayList5);
                LJIIL(null, null, "im_cmd", new Function3<List<? extends VoipInfoV2>, Boolean, Integer, Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomInfoManager$addOrUpdateRoomInfoByImCmd$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends VoipInfoV2> list2, Boolean bool, Integer num) throws JSONException {
                        String string;
                        Object next4;
                        TraceInfo traceInfo2;
                        long call_id;
                        XrRingToneInfo xrRingToneInfo;
                        String room_id;
                        String room_id2;
                        Integer numValueOf;
                        String str;
                        boolean z2;
                        Integer numValueOf2;
                        AbstractC1814990xDq abstractC1814990xDq;
                        List<? extends VoipInfoV2> list3 = list2;
                        boolean zBooleanValue = bool.booleanValue();
                        Integer num2 = num;
                        if (XrCallingPushPullOpt.LIZ()) {
                            List<C1817100xHF> list4 = arrayList3;
                            VoipRoomInfoManager voipRoomInfoManager = this;
                            for (C1817100xHF c1817100xHF5 : list4) {
                                XrRoomInfo xrRoomInfoLIZJ2 = voipRoomInfoManager.LIZ.LIZJ(String.valueOf(c1817100xHF5.LIZ));
                                if (xrRoomInfoLIZJ2 != null && xrRoomInfoLIZJ2.LJJIJIIJI()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (list3 != null) {
                                    ArrayList arrayList6 = new ArrayList();
                                    for (Object obj : list3) {
                                        VoipInfoV2 voipInfoV2 = (VoipInfoV2) obj;
                                        if (Intrinsics.areEqual(String.valueOf(c1817100xHF5.LIZ), voipInfoV2.getRoomId())) {
                                            Individual individual3 = voipInfoV2.getIndividual();
                                            if (individual3 != null) {
                                                numValueOf2 = Integer.valueOf(individual3.getStatus());
                                            } else {
                                                numValueOf2 = null;
                                            }
                                            if (VoipRoomInfoManager.LJIIIIZZ(numValueOf2)) {
                                                arrayList6.add(obj);
                                            }
                                        }
                                    }
                                    String str2 = C1817500xHt.LIZ;
                                    C1817500xHt.LIZJ(c1817100xHF5.LIZ, c1817100xHF5.LIZIZ, "im_cmd", z2, false);
                                } else {
                                    C1814420xCv c1814420xCv = new C1814420xCv(false, null, null, "210", "pull_result_null", 7);
                                    XrRoomInfo xrRoomInfoLIZJ3 = voipRoomInfoManager.LIZ.LIZJ(String.valueOf(c1817100xHF5.LIZ));
                                    if (xrRoomInfoLIZJ3 != null && (abstractC1814990xDq = xrRoomInfoLIZJ3.LJJIIZ) != null) {
                                        abstractC1814990xDq.LIZIZ(c1814420xCv);
                                    }
                                    String str3 = C1817500xHt.LIZ;
                                    C1817500xHt.LIZJ(c1817100xHF5.LIZ, c1817100xHF5.LIZIZ, "im_cmd", z2, true);
                                }
                            }
                        }
                        if (!zBooleanValue && num2 != null && num2.intValue() >= 9900) {
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("addOrUpdateRoomInfoByImCmd pullPreciseRoomInfo, errorCode=");
                            sb4.append(num2);
                            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "VoipRoomInfoManager", StringBuilderCache.release(sb4), 1);
                            this.LJ.removeAll(CollectionsKt___CollectionsKt.toSet(arrayList5));
                            for (C1817100xHF c1817100xHF6 : arrayList2) {
                                XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                                String strValueOf = String.valueOf(c1817100xHF6.LIZ);
                                boolean zIsAppForeground = XQContextImpl.LJIIIIZZ().isAppForeground();
                                String str4 = ProfileManager.VERSION;
                                if (zIsAppForeground) {
                                    str = "0";
                                } else {
                                    str = ProfileManager.VERSION;
                                }
                                Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
                                C1812620xA1.LIZ().getClass();
                                if (!SystemInteractManager.LJ()) {
                                    str4 = "0";
                                }
                                XrRtcMonitorHelper.LJJIIZ(strValueOf, "im_cmd", str, str4, XrRtcMonitorHelper.AbandonShowOccupyReason.PULL_SERVER_ERROR.getValue(), null, "callee", null, 928);
                            }
                        } else if (list3 != null && !list3.isEmpty()) {
                            VoipRoomInfoManager voipRoomInfoManager2 = this;
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj2 : list3) {
                                Individual individual4 = ((VoipInfoV2) obj2).getIndividual();
                                if (individual4 != null) {
                                    numValueOf = Integer.valueOf(individual4.getStatus());
                                } else {
                                    numValueOf = null;
                                }
                                int value = VoipStatus.CALLING.getValue();
                                if (numValueOf == null || numValueOf.intValue() != value) {
                                    int value2 = VoipStatus.RINGING.getValue();
                                    if (numValueOf == null || numValueOf.intValue() != value2) {
                                        if (XrCallingPushPullOpt.LIZ()) {
                                            voipRoomInfoManager2.getClass();
                                            if (VoipRoomInfoManager.LJIIIIZZ(numValueOf)) {
                                            }
                                        }
                                    }
                                }
                                arrayList7.add(obj2);
                            }
                            VoipRoomInfoManager voipRoomInfoManager3 = this;
                            List<C1817100xHF> list5 = arrayList2;
                            RoomUpdateReason roomUpdateReason2 = roomUpdateReason;
                            Iterator it6 = arrayList7.iterator();
                            int i = 0;
                            while (it6.hasNext()) {
                                Object next5 = it6.next();
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                VoipInfoV2 voipInfoV22 = (VoipInfoV2) next5;
                                InterfaceC1817150xHK interfaceC1817150xHK = voipRoomInfoManager3.LIZ;
                                Call call_info = voipInfoV22.getCall_info();
                                if (call_info != null) {
                                    string = Long.valueOf(call_info.getCall_id()).toString();
                                } else {
                                    string = null;
                                }
                                XrRoomInfo xrRoomInfoLIZJ4 = interfaceC1817150xHK.LIZJ(string);
                                Iterator<T> it7 = list5.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        next4 = it7.next();
                                        String strValueOf2 = String.valueOf(((C1817100xHF) next4).LIZ);
                                        Call call_info2 = voipInfoV22.getCall_info();
                                        if (call_info2 != null) {
                                            room_id2 = call_info2.getRoom_id();
                                        } else {
                                            room_id2 = null;
                                        }
                                        if (Intrinsics.areEqual(strValueOf2, room_id2)) {
                                            break;
                                        }
                                    } else {
                                        next4 = null;
                                        break;
                                    }
                                }
                                C1817100xHF c1817100xHF7 = (C1817100xHF) next4;
                                if (c1817100xHF7 != null) {
                                    traceInfo2 = c1817100xHF7.LIZJ;
                                } else {
                                    traceInfo2 = null;
                                }
                                if (xrRoomInfoLIZJ4 == null) {
                                    XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("addOrUpdateRoomInfoByImCmd pullPreciseRoomInfo, index=");
                                    sb5.append(i);
                                    sb5.append(", roomId=");
                                    Call call_info3 = voipInfoV22.getCall_info();
                                    if (call_info3 != null) {
                                        room_id = call_info3.getRoom_id();
                                    } else {
                                        room_id = null;
                                    }
                                    sb5.append(room_id);
                                    sb5.append(", createRoom");
                                    C1822560xQ3.LIZLLL(xrRtcLogger3, null, "VoipRoomInfoManager", StringBuilderCache.release(sb5), 1);
                                    VoipRoomInfo voipRoomInfoLJIIIZ = VoipRoomInfoManager.LJIIIZ(voipInfoV22, VoipRoomInfoManager.LJIIJ(voipInfoV22), traceInfo2, roomUpdateReason2, false);
                                    VoipRoomInfoManager.LJ(traceInfo2, "duration_inner_push_real_receive");
                                    C1817200xHP.LIZIZ(voipInfoV22.getCall_info(), voipInfoV22.getIndividual(), voipInfoV22.getBiz_info(), traceInfo2, roomUpdateReason2);
                                    voipRoomInfoManager3.LIZLLL(voipRoomInfoLJIIIZ, roomUpdateReason2);
                                } else if (xrRoomInfoLIZJ4.LIZJ == null) {
                                    xrRoomInfoLIZJ4.LIZJ = RoomDataConvertUtils.LIZLLL(voipInfoV22);
                                    C1816930xGy c1816930xGyLIZIZ = RoomDataConvertUtils.LIZIZ(voipInfoV22.getIndividual());
                                    if (c1816930xGyLIZIZ != null && c1816930xGyLIZIZ.LIZJ() && !Intrinsics.areEqual(c1816930xGyLIZIZ, xrRoomInfoLIZJ4.LIZIZ)) {
                                        xrRoomInfoLIZJ4.LIZIZ = c1816930xGyLIZIZ;
                                    }
                                    xrRoomInfoLIZJ4.LJI.setFromPush(false);
                                    RoomRole roomRoleLJIIJ = VoipRoomInfoManager.LJIIJ(voipInfoV22);
                                    Intrinsics.checkNotNullParameter(roomRoleLJIIJ, "<set-?>");
                                    xrRoomInfoLIZJ4.LIZ = roomRoleLJIIJ;
                                    RingToneInfoData ringtone_info = voipInfoV22.getRingtone_info();
                                    if (ringtone_info != null && (xrRingToneInfo = xrRoomInfoLIZJ4.LJII) != null) {
                                        xrRingToneInfo.LJIIIIZZ(ringtone_info);
                                    }
                                    Call call_info4 = voipInfoV22.getCall_info();
                                    if (call_info4 != null) {
                                        call_id = call_info4.getCall_id();
                                    } else {
                                        call_id = -1;
                                    }
                                    xrRoomInfoLIZJ4.LJIL(call_id);
                                    VoipRoomInfoManager.LJ(traceInfo2, "duration_inner_push_real_receive");
                                    C1817200xHP.LIZIZ(voipInfoV22.getCall_info(), voipInfoV22.getIndividual(), voipInfoV22.getBiz_info(), traceInfo2, roomUpdateReason2);
                                    Iterator<InterfaceC1817170xHM> it8 = voipRoomInfoManager3.LIZLLL.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it8, "iterator(...)");
                                    while (it8.hasNext()) {
                                        it8.next().LIZ(xrRoomInfoLIZJ4, roomUpdateReason2);
                                    }
                                } else if (XrCallingPushPullOpt.LIZ()) {
                                    xrRoomInfoLIZJ4.LJJJJLI(RoomDataConvertUtils.LIZLLL(voipInfoV22), RoomUpdateReason.PULL, RoomDataConvertUtils.LIZIZ(voipInfoV22.getIndividual()));
                                }
                                i = i2;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    public final void LJIIL(final Long l, final String str, final String str2, final Function3<? super List<VoipInfoV2>, ? super Boolean, ? super Integer, Unit> onRoomInfoPulled) {
        Intrinsics.checkNotNullParameter(onRoomInfoPulled, "onRoomInfoPulled");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pullPreciseRoomInfo callId = ");
        sb.append(l);
        sb.append(", sequenceId=");
        sb.append(str);
        sb.append(", source=");
        sb.append(str2);
        final String strRelease = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomInfoManager", StringBuilderCache.release(sb), 1);
        if (((Boolean) XrReviceCallDisabled.LIZ.getValue()).booleanValue()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (l != null && str != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(l);
            sb2.append(str);
            strRelease = StringBuilderCache.release(sb2);
        }
        C965700b81 c965700b81 = new C965700b81(l, XrUserManager.LIZJ(), Integer.valueOf(CallType.Call_TYPE_ALL.getValue()), Integer.valueOf(RoomType.ROOM_TYPE_CALL.getVALUE()));
        AbstractC1816710xGc<ResultData<List<? extends VoipInfoV2>>> abstractC1816710xGc = new AbstractC1816710xGc<ResultData<List<? extends VoipInfoV2>>>() { // from class: X.0xGH
            @Override // X.AbstractC1816710xGc
            public final C1816720xGd LIZ() {
                String str3;
                Long l2 = l;
                if (l2 == null) {
                    str3 = "pull_all";
                } else {
                    str3 = "pull";
                }
                return new C1816720xGd(str3, l2, jCurrentTimeMillis, null, null, null, str2, null, 184);
            }

            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("pullPreciseRoomInfo, callId = ");
                sb3.append(l);
                sb3.append(", sequenceId=");
                sb3.append(str);
                sb3.append(", source=");
                sb3.append(str2);
                sb3.append(", errorData ");
                sb3.append(errorData);
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "VoipRoomInfoManager", StringBuilderCache.release(sb3), 1);
                super.onError(errorData, list);
                onRoomInfoPulled.invoke(null, Boolean.FALSE, Integer.valueOf(errorData.LIZ));
                String str3 = strRelease;
                if (str3 != null) {
                    this.LJ.remove(str3);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onSuccess(Object obj, List list) throws JSONException {
                Object data;
                ResultData resultData = (ResultData) obj;
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("pullPreciseRoomInfo, callId = ");
                sb3.append(l);
                sb3.append(", sequenceId=");
                sb3.append(str);
                sb3.append(", source=");
                sb3.append(str2);
                sb3.append(",  onSuccess ");
                sb3.append(resultData);
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "VoipRoomInfoManager", StringBuilderCache.release(sb3), 1);
                super.onSuccess(resultData, list);
                Function3<List<VoipInfoV2>, Boolean, Integer, Unit> function3 = onRoomInfoPulled;
                if (resultData != null) {
                    data = resultData.getData();
                } else {
                    data = null;
                }
                function3.invoke(data, Boolean.TRUE, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(false, false, 6);
            }
        };
        if (strRelease != null) {
            this.LJ.add(strRelease);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("pullXrApiV3 ");
        sb3.append(c965700b81);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb3), null, 4);
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "/im/voip/pull/v3/", new ArrayList(), c965700b81, abstractC1816710xGc, new TypeToken<ResultData<List<? extends VoipInfoV2>>>() { // from class: X.0xHE
        }.getType(), false, 192);
    }

    public final XrRoomInfo LIZ(VoipInfoV2 voipInfo, RoomUpdateReason reason, RoomRole roomRole, boolean z) {
        Long lValueOf;
        Integer numValueOf;
        Participant memberInfo;
        String roomId;
        long call_id;
        XrRingToneInfo xrRingToneInfo;
        ServerRoom serverRoom;
        Intrinsics.checkNotNullParameter(voipInfo, "voipInfo");
        Intrinsics.checkNotNullParameter(reason, "reason");
        XrRoomInfo xrRoomInfoLIZJ = this.LIZ.LIZJ(voipInfo.getCallId());
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addOrUpdateRoomInfo voipInfo = ");
        sb.append(voipInfo);
        sb.append(", reason = ");
        sb.append(reason);
        sb.append(", role = ");
        sb.append(roomRole);
        sb.append(", version: ");
        sb.append(voipInfo.getVersion());
        sb.append(", oldVersion: ");
        if (xrRoomInfoLIZJ != null && (serverRoom = xrRoomInfoLIZJ.LIZJ) != null) {
            lValueOf = Long.valueOf(serverRoom.getVersion());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        String strRelease = StringBuilderCache.release(sb);
        boolean z2 = true;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomInfoManager", strRelease, 1);
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LIZJ != null) {
            if (roomRole != null) {
                xrRoomInfoLIZJ.LIZ = roomRole;
            }
            xrRoomInfoLIZJ.LJJJJLI(RoomDataConvertUtils.LIZLLL(voipInfo), reason, RoomDataConvertUtils.LIZIZ(voipInfo.getIndividual()));
            Iterator<InterfaceC1817170xHM> it = this.LIZLLL.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(xrRoomInfoLIZJ, reason);
            }
            return xrRoomInfoLIZJ;
        }
        Individual individual = voipInfo.getIndividual();
        if (individual != null) {
            numValueOf = Integer.valueOf(individual.getStatus());
        } else {
            numValueOf = null;
        }
        if (!LJIIIIZZ(numValueOf)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addOrUpdateRoomInfo, abandon voipInfo.individual?.status ");
            sb2.append(numValueOf);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomInfoManager", StringBuilderCache.release(sb2), 1);
            return xrRoomInfoLIZJ;
        }
        Call call_info = voipInfo.getCall_info();
        if (call_info != null && (memberInfo = call_info.getMemberInfo(XrUserManager.LIZJ())) != null && memberInfo.getStatus() <= VoipStatus.ONTHECALL.getValue()) {
            if (xrRoomInfoLIZJ != null) {
                xrRoomInfoLIZJ.LIZJ = RoomDataConvertUtils.LIZLLL(voipInfo);
                C1816930xGy c1816930xGyLIZIZ = RoomDataConvertUtils.LIZIZ(voipInfo.getIndividual());
                if (c1816930xGyLIZIZ != null && c1816930xGyLIZIZ.LIZJ() && !Intrinsics.areEqual(c1816930xGyLIZIZ, xrRoomInfoLIZJ.LIZIZ)) {
                    xrRoomInfoLIZJ.LIZIZ = c1816930xGyLIZIZ;
                }
                if (roomRole == null) {
                    roomRole = LJIIJ(voipInfo);
                }
                Intrinsics.checkNotNullParameter(roomRole, "<set-?>");
                xrRoomInfoLIZJ.LIZ = roomRole;
                XrEvnModel xrEvnModel = xrRoomInfoLIZJ.LJI;
                if (reason != RoomUpdateReason.PUSH) {
                    z2 = false;
                }
                xrEvnModel.setFromPush(z2);
                RingToneInfoData ringtone_info = voipInfo.getRingtone_info();
                if (ringtone_info != null && (xrRingToneInfo = xrRoomInfoLIZJ.LJII) != null) {
                    xrRingToneInfo.LJIIIIZZ(ringtone_info);
                }
                Call call_info2 = voipInfo.getCall_info();
                if (call_info2 != null) {
                    call_id = call_info2.getCall_id();
                } else {
                    call_id = -1;
                }
                xrRoomInfoLIZJ.LJIL(call_id);
                Iterator<InterfaceC1817170xHM> it2 = this.LIZLLL.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZ(xrRoomInfoLIZJ, reason);
                }
                return xrRoomInfoLIZJ;
            }
            VoipRoomInfo voipRoomInfoLJIIIZ = LJIIIZ(voipInfo, roomRole, null, reason, z);
            ServerRoom serverRoom2 = voipRoomInfoLJIIIZ.LIZJ;
            if (serverRoom2 != null && (roomId = serverRoom2.getRoomId()) != null) {
                this.LIZ.LIZ(voipRoomInfoLJIIIZ, roomId);
            }
            Iterator<InterfaceC1817170xHM> it3 = this.LIZLLL.iterator();
            while (it3.hasNext()) {
                it3.next().LIZ(voipRoomInfoLJIIIZ, reason);
            }
            return voipRoomInfoLJIIIZ;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("addOrUpdateRoomInfo, abandon voipInfo ");
        sb3.append(voipInfo);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomInfoManager", StringBuilderCache.release(sb3), 1);
        return xrRoomInfoLIZJ;
    }

    public static VoipRoomInfo LJIIIZ(VoipInfoV2 voipInfoV2, RoomRole roomRole, TraceInfo traceInfo, RoomUpdateReason roomUpdateReason, boolean z) {
        Long lValueOf;
        String from_sec_user_id;
        String voipSessionId;
        long call_id;
        XrRingToneInfo xrRingToneInfo;
        ServerRoom serverRoomLIZLLL = RoomDataConvertUtils.LIZLLL(voipInfoV2);
        Individual individual = voipInfoV2.getIndividual();
        C1816930xGy c1816930xGyLIZIZ = RoomDataConvertUtils.LIZIZ(individual);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createRoomInfo uid=");
        if (individual != null) {
            lValueOf = Long.valueOf(individual.getFrom_im_user_id());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" secId=");
        if (individual != null) {
            from_sec_user_id = individual.getFrom_sec_user_id();
        } else {
            from_sec_user_id = null;
        }
        sb.append(from_sec_user_id);
        String strRelease = StringBuilderCache.release(sb);
        boolean z2 = true;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomInfoManager", strRelease, 1);
        VoipRoomInfo voipRoomInfo = new VoipRoomInfo(serverRoomLIZLLL, null, traceInfo, c1816930xGyLIZIZ, 2);
        if (roomRole == null) {
            roomRole = LJIIJ(voipInfoV2);
        }
        Intrinsics.checkNotNullParameter(roomRole, "<set-?>");
        voipRoomInfo.LIZ = roomRole;
        XrEvnModel xrEvnModel = voipRoomInfo.LJI;
        if (roomUpdateReason != RoomUpdateReason.PUSH) {
            z2 = false;
        }
        xrEvnModel.setFromPush(z2);
        voipRoomInfo.LJI.setKefuCallV2(z);
        XrEvnModel xrEvnModel2 = voipRoomInfo.LJI;
        ServerRoomParticipant serverRoomParticipantLJIIJ = voipRoomInfo.LJIIJ();
        if (serverRoomParticipantLJIIJ == null || (voipSessionId = serverRoomParticipantLJIIJ.getVoipSessionId()) == null) {
            voipSessionId = "";
        }
        xrEvnModel2.setVoipSessionId(voipSessionId);
        RingToneInfoData ringtone_info = voipInfoV2.getRingtone_info();
        if (ringtone_info != null && (xrRingToneInfo = voipRoomInfo.LJII) != null) {
            xrRingToneInfo.LJIIIIZZ(ringtone_info);
        }
        Call call_info = voipInfoV2.getCall_info();
        if (call_info != null) {
            call_id = call_info.getCall_id();
        } else {
            call_id = -1;
        }
        voipRoomInfo.LJIL(call_id);
        return voipRoomInfo;
    }

    public final void LIZJ(final Call call, final Individual individual, final BizInfo bizInfo, final EBizInfo eBizInfo, final TraceInfo traceInfo, Context context, final long j) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addOrUpdateRoomInfoByWs call, room_id=");
        sb.append(call.getRoom_id());
        sb.append(", sequenceId=");
        sb.append(j);
        sb.append(", ebizInfo = ");
        sb.append(eBizInfo);
        sb.append(", bizInfo = ");
        sb.append(bizInfo);
        sb.append(", individual = ");
        sb.append(individual);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomInfoManager", StringBuilderCache.release(sb), 1);
        final RoomUpdateReason roomUpdateReason = RoomUpdateReason.NOTIFY;
        XrRoomInfo xrRoomInfoLIZJ = this.LIZ.LIZJ(String.valueOf(call.getCall_id()));
        if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LIZJ != null) {
            xrRoomInfoLIZJ.LJJJJLI(RoomDataConvertUtils.LIZJ(call, individual, bizInfo, eBizInfo, null), roomUpdateReason, RoomDataConvertUtils.LIZIZ(individual));
            Iterator<InterfaceC1817170xHM> it = this.LIZLLL.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(xrRoomInfoLIZJ, roomUpdateReason);
            }
            return;
        }
        int status = individual.getStatus();
        VoipStatus voipStatus = VoipStatus.CALLING;
        if ((status != voipStatus.getValue() && status != VoipStatus.RINGING.getValue() && status != VoipStatus.ACCEPTED.getValue()) || !LJFF(context)) {
            return;
        }
        long jLJ = LJ(traceInfo, "duration_inner_push_ws_receive");
        C1817200xHP.LIZIZ(call, individual, bizInfo, traceInfo, roomUpdateReason);
        final long call_id = call.getCall_id();
        String strValueOf = String.valueOf(j);
        if (XrCallingPushPullOpt.LIZ() && (individual.getStatus() == voipStatus.getValue() || individual.getStatus() == VoipStatus.RINGING.getValue())) {
            if (jLJ >= 0 && jLJ <= ((Number) DurationOfTheCheckEnableSkipped.LIZ.getValue()).intValue()) {
                if (this.LIZ.LIZJ(String.valueOf(call_id)) == null) {
                    VoipInfoV2 voipInfoV2 = new VoipInfoV2(call, individual, bizInfo, eBizInfo, null, null, null, null);
                    VoipRoomInfo voipRoomInfoLJIIIZ = LJIIIZ(voipInfoV2, LJIIJ(voipInfoV2), traceInfo, roomUpdateReason, false);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("createRoomRunnable without pull result, roomInfo=");
                    sb2.append(voipRoomInfoLJIIIZ);
                    sb2.append(", reason=");
                    sb2.append(roomUpdateReason);
                    xrRtcLogger.LJI("VoipRoomInfoManager", StringBuilderCache.release(sb2));
                    LIZLLL(voipRoomInfoLJIIIZ, roomUpdateReason);
                }
            } else {
                LJII(Long.valueOf(call_id), new Function3<Boolean, Boolean, Integer, Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomInfoManager$addOrUpdateRoomInfoByWs$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, Integer num) {
                        boolean zBooleanValue = bool.booleanValue();
                        boolean zBooleanValue2 = bool2.booleanValue();
                        XrRoomInfo xrRoomInfoLIZJ2 = this.this$0.LIZ.LIZJ(String.valueOf(call_id));
                        if (zBooleanValue2 && zBooleanValue && xrRoomInfoLIZJ2 == null) {
                            VoipInfoV2 voipInfoV22 = new VoipInfoV2(call, individual, bizInfo, eBizInfo, null, null, null, null);
                            this.this$0.getClass();
                            VoipRoomInfo voipRoomInfoLJIIIZ2 = VoipRoomInfoManager.LJIIIZ(voipInfoV22, VoipRoomInfoManager.LJIIJ(voipInfoV22), traceInfo, roomUpdateReason, false);
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("createRoomRunnable without pull result, roomInfo=");
                            sb3.append(voipRoomInfoLJIIIZ2);
                            sb3.append(", reason=");
                            sb3.append(roomUpdateReason);
                            xrRtcLogger2.LJI("VoipRoomInfoManager", StringBuilderCache.release(sb3));
                            VoipRoomInfoManager voipRoomInfoManager = this.this$0;
                            TraceInfo traceInfo2 = traceInfo;
                            voipRoomInfoManager.getClass();
                            VoipRoomInfoManager.LJ(traceInfo2, "duration_inner_push_can_show_receive");
                            C1817200xHP.LIZIZ(call, individual, bizInfo, traceInfo, roomUpdateReason);
                            this.this$0.LIZLLL(voipRoomInfoLJIIIZ2, roomUpdateReason);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        if (!XrCallingPushPullOpt.LIZ()) {
            LJIIL(Long.valueOf(call_id), strValueOf, "ws", new Function3<List<? extends VoipInfoV2>, Boolean, Integer, Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomInfoManager$addOrUpdateRoomInfoByWs$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends VoipInfoV2> list, Boolean bool, Integer num) throws JSONException {
                    boolean z;
                    VoipInfoV2 voipInfoV22;
                    Integer numValueOf;
                    long call_id2;
                    XrRingToneInfo xrRingToneInfo;
                    AbstractC1814990xDq abstractC1814990xDq;
                    AbstractC1814990xDq abstractC1814990xDq2;
                    String str;
                    List<? extends VoipInfoV2> list2 = list;
                    boolean zBooleanValue = bool.booleanValue();
                    Integer num2 = num;
                    XrRoomInfo xrRoomInfoLIZJ2 = this.this$0.LIZ.LIZJ(String.valueOf(call_id));
                    boolean z2 = true;
                    if (xrRoomInfoLIZJ2 != null && xrRoomInfoLIZJ2.LJJIJIIJI()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str2 = null;
                    if (!zBooleanValue && num2 != null && num2.intValue() >= 9900) {
                        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "VoipRoomInfoManager", "addOrUpdateRoomInfoByWs pullPreciseRoomInfo VOIP_NOT_FOUND_CALL_ERROR_CODE", 1);
                        Call call2 = call;
                        Individual individual2 = individual;
                        String value = XrRtcMonitorHelper.AbandonShowOccupyReason.PULL_SERVER_ERROR.getValue();
                        if (call2 != null && individual2 != null) {
                            long call_id3 = call2.getCall_id();
                            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                            String strLJI = XrRtcMonitorHelper.LJI(Integer.valueOf(call2.getCall_type()));
                            int voip_type = call2.getVoip_type();
                            if (voip_type == VoipType.VOIP_TYPE_VIDEO.getValue()) {
                                if (call2.getCamera_off_new() == 0) {
                                    str2 = UGCMonitor.TYPE_VIDEO;
                                } else {
                                    str2 = "new_audio";
                                }
                            } else if (voip_type == VoipType.VOIP_TYPE_AUDIO.getValue()) {
                                str2 = "audio";
                            }
                            boolean zIsAppForeground = XQContextImpl.LJIIIIZZ().isAppForeground();
                            String str3 = ProfileManager.VERSION;
                            if (zIsAppForeground) {
                                str = "0";
                            } else {
                                str = ProfileManager.VERSION;
                            }
                            if (individual2.getFrom_im_user_id() != XrUserManager.LIZJ()) {
                                z2 = false;
                            }
                            String strLJIIIIZZ = XrRtcMonitorHelper.LJIIIIZZ(z2);
                            Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
                            C1812620xA1.LIZ().getClass();
                            if (!SystemInteractManager.LJ()) {
                                str3 = "0";
                            }
                            XrRtcMonitorHelper.LJJIIZ(String.valueOf(call_id3), "ws", str, str3, value, strLJI, strLJIIIIZZ, str2, CameraPositionConfigMaxFrameSize.DEFAULT);
                        }
                        if (XrCallingPushPullOpt.LIZ() && z) {
                            C1814420xCv c1814420xCv = new C1814420xCv(false, null, null, "210", "room_unavailable_2", 7);
                            if (xrRoomInfoLIZJ2 != null && (abstractC1814990xDq2 = xrRoomInfoLIZJ2.LJJIIZ) != null) {
                                abstractC1814990xDq2.LIZIZ(c1814420xCv);
                            }
                            String str4 = C1817500xHt.LIZ;
                            C1817500xHt.LIZJ(call_id, j, "ws", true, true);
                        }
                    } else {
                        if (list2 == null || (voipInfoV22 = (VoipInfoV2) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null) {
                            voipInfoV22 = new VoipInfoV2(call, individual, null, null, null, null, null, null);
                        }
                        VoipRoomInfoManager voipRoomInfoManager = this.this$0;
                        Individual individual3 = voipInfoV22.getIndividual();
                        if (individual3 != null) {
                            numValueOf = Integer.valueOf(individual3.getStatus());
                        } else {
                            numValueOf = null;
                        }
                        voipRoomInfoManager.getClass();
                        if (!VoipRoomInfoManager.LJIIIIZZ(numValueOf)) {
                            if (XrCallingPushPullOpt.LIZ() && z) {
                                C1814420xCv c1814420xCv2 = new C1814420xCv(false, null, null, "210", "room_unavailable_3", 7);
                                if (xrRoomInfoLIZJ2 != null && (abstractC1814990xDq = xrRoomInfoLIZJ2.LJJIIZ) != null) {
                                    abstractC1814990xDq.LIZIZ(c1814420xCv2);
                                }
                                String str5 = C1817500xHt.LIZ;
                                C1817500xHt.LIZJ(call_id, j, "ws", true, true);
                            }
                        } else {
                            if (XrCallingPushPullOpt.LIZ()) {
                                String str6 = C1817500xHt.LIZ;
                                C1817500xHt.LIZJ(call_id, j, "ws", z, false);
                            }
                            if (xrRoomInfoLIZJ2 == null) {
                                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("addOrUpdateRoomInfoByWs pullPreciseRoomInfo voipInfo=");
                                sb3.append(voipInfoV22);
                                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "VoipRoomInfoManager", StringBuilderCache.release(sb3), 1);
                                VoipRoomInfoManager voipRoomInfoManager2 = this.this$0;
                                TraceInfo traceInfo2 = traceInfo;
                                voipRoomInfoManager2.getClass();
                                VoipRoomInfoManager.LJ(traceInfo2, "duration_inner_push_real_receive");
                                C1817200xHP.LIZIZ(call, individual, bizInfo, traceInfo, roomUpdateReason);
                                this.this$0.getClass();
                                this.this$0.LIZLLL(VoipRoomInfoManager.LJIIIZ(voipInfoV22, VoipRoomInfoManager.LJIIJ(voipInfoV22), traceInfo, roomUpdateReason, false), roomUpdateReason);
                            } else if (xrRoomInfoLIZJ2.LIZJ == null) {
                                xrRoomInfoLIZJ2.LIZJ = RoomDataConvertUtils.LIZLLL(voipInfoV22);
                                C1816930xGy c1816930xGyLIZIZ = RoomDataConvertUtils.LIZIZ(voipInfoV22.getIndividual());
                                if (c1816930xGyLIZIZ != null && c1816930xGyLIZIZ.LIZJ() && !Intrinsics.areEqual(c1816930xGyLIZIZ, xrRoomInfoLIZJ2.LIZIZ)) {
                                    xrRoomInfoLIZJ2.LIZIZ = c1816930xGyLIZIZ;
                                }
                                xrRoomInfoLIZJ2.LJI.setFromPush(false);
                                this.this$0.getClass();
                                RoomRole roomRoleLJIIJ = VoipRoomInfoManager.LJIIJ(voipInfoV22);
                                Intrinsics.checkNotNullParameter(roomRoleLJIIJ, "<set-?>");
                                xrRoomInfoLIZJ2.LIZ = roomRoleLJIIJ;
                                RingToneInfoData ringtone_info = voipInfoV22.getRingtone_info();
                                if (ringtone_info != null && (xrRingToneInfo = xrRoomInfoLIZJ2.LJII) != null) {
                                    xrRingToneInfo.LJIIIIZZ(ringtone_info);
                                }
                                Call call_info = voipInfoV22.getCall_info();
                                if (call_info != null) {
                                    call_id2 = call_info.getCall_id();
                                } else {
                                    call_id2 = -1;
                                }
                                xrRoomInfoLIZJ2.LJIL(call_id2);
                                VoipRoomInfoManager voipRoomInfoManager3 = this.this$0;
                                TraceInfo traceInfo3 = traceInfo;
                                voipRoomInfoManager3.getClass();
                                VoipRoomInfoManager.LJ(traceInfo3, "duration_inner_push_real_receive");
                                C1817200xHP.LIZIZ(call, individual, bizInfo, traceInfo, roomUpdateReason);
                                Iterator<InterfaceC1817170xHM> it2 = this.this$0.LIZLLL.iterator();
                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                while (it2.hasNext()) {
                                    it2.next().LIZ(xrRoomInfoLIZJ2, roomUpdateReason);
                                }
                            } else {
                                xrRoomInfoLIZJ2.LJJJJLI(RoomDataConvertUtils.LIZLLL(voipInfoV22), RoomUpdateReason.PULL, RoomDataConvertUtils.LIZIZ(voipInfoV22.getIndividual()));
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}

package kotlin.jvm.internal;

import X.C1724880usV;
import X.C1816900xGv;
import X.C1817110xHG;
import X.C1853550yE2;
import X.C1854370yFM;
import X.C539460Kyz;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xr.business.model.FlowerTaskModel;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.FlowerTaskHandler;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.VoipRoomCore;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.bytedance.android.xr.xrsdk_api.model.Individual;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusRepository;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.ActiveResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.UserActiveInfo;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS0S0600100_36 extends Lambda implements Function1 {
    public final int $t;
    public long j6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0600100_36 aLambdaS0S0600100_36, Object obj) {
        String toast_message;
        Call call;
        Call call2;
        Individual individual;
        String room_id;
        XrEvnModel xrEvnModel;
        FlowerTaskModel flowerTaskModel;
        C1816900xGv roomMetaData;
        String callId;
        ((Boolean) obj).booleanValue();
        ResultData resultData = (ResultData) aLambdaS0S0600100_36.l2;
        BizInfo bizInfoLIZJ = null;
        if (resultData != null) {
            toast_message = resultData.getToast_message();
        } else {
            toast_message = null;
        }
        if (toast_message != null && toast_message.length() != 0) {
            XrToast xrToast = XrToast.a;
            ServerRoom serverRoom = ((XrRoomInfo) aLambdaS0S0600100_36.l1).LIZJ;
            if (serverRoom != null) {
                callId = serverRoom.getCallId();
            } else {
                callId = null;
            }
            ToastType toastType = ToastType.TYPE_NORMAL;
            xrToast.getClass();
            XrToast.LIZJ(callId, toast_message, toastType, null);
        } else {
            VoipRoomCore voipRoomCore = (VoipRoomCore) aLambdaS0S0600100_36.l5;
            Long lValueOf = Long.valueOf(aLambdaS0S0600100_36.j6);
            List list = (List) aLambdaS0S0600100_36.l4;
            ResultData resultData2 = (ResultData) aLambdaS0S0600100_36.l2;
            if (resultData2 != null) {
                call = (Call) resultData2.getData();
            } else {
                call = null;
            }
            voipRoomCore.getClass();
            VoipRoomCore.LIZIZ(lValueOf, list, call, null);
        }
        ResultData resultData3 = (ResultData) aLambdaS0S0600100_36.l2;
        if (resultData3 != null && (call2 = (Call) resultData3.getData()) != null) {
            XrRoomInfo xrRoomInfo = (XrRoomInfo) aLambdaS0S0600100_36.l1;
            XrRoomInfo xrRoomInfo2 = (XrRoomInfo) aLambdaS0S0600100_36.l0;
            Function0 function0 = (Function0) aLambdaS0S0600100_36.l3;
            ServerRoom serverRoom2 = xrRoomInfo.LIZJ;
            if (serverRoom2 != null) {
                individual = serverRoom2.getIndividual();
            } else {
                individual = null;
            }
            ServerRoom serverRoom3 = xrRoomInfo.LIZJ;
            if (serverRoom3 != null && (roomMetaData = serverRoom3.getRoomMetaData()) != null) {
                bizInfoLIZJ = roomMetaData.LIZJ();
            }
            VoipInfoV2 voipInfoV2 = new VoipInfoV2(call2, individual, bizInfoLIZJ, null, null, null, null, null);
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inviteAvCall onSuccess,  roomId = ");
            Call call_info = voipInfoV2.getCall_info();
            if (call_info != null) {
                room_id = call_info.getRoom_id();
            } else {
                room_id = null;
            }
            sb.append(room_id);
            xrRtcLogger.LJI("VoipRoomCore", StringBuilderCache.release(sb));
            ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
            C1817110xHG.LIZ(voipInfoV2, RoomUpdateReason.HTTP, RoomRole.CALLER, false, 24);
            if (xrRoomInfo2 != null && (xrEvnModel = xrRoomInfo2.LJI) != null && (flowerTaskModel = xrEvnModel.getFlowerTaskModel()) != null && flowerTaskModel.LIZIZ() && !xrRoomInfo2.LJI.getFlowerTaskModel().LIZLLL) {
                FlowerTaskHandler.LIZ(XQContext.INSTANCE.getContextSecurity());
                xrRoomInfo2.LJI.getFlowerTaskModel().LIZLLL = true;
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0600100_36 aLambdaS0S0600100_36, Object obj) {
        String str;
        String convId;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        ActiveResponse activeResponse = (ActiveResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchUserActiveStatusInternal onNext:active-logid=");
        Integer numValueOf = null;
        if (activeResponse != null && (serverTimeExtra = activeResponse.extra) != null) {
            str = serverTimeExtra.logid;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", local=");
        ((UserActiveStatusRepository) aLambdaS0S0600100_36.l5).getClass();
        sb.append(C539460Kyz.LIZ());
        sb.append(',');
        List<UserActiveInfo> listLJJLIIIJLJLI = activeResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            numValueOf = Integer.valueOf(listLJJLIIIJLJLI.size());
        }
        sb.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        ((UserActiveStatusRepository) aLambdaS0S0600100_36.l5).getClass();
        long jLIZ = C539460Kyz.LIZ();
        List<UserActiveInfo> listLJJLIIIJLJLI2 = activeResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI2 != null) {
            UserActiveStatusRepository userActiveStatusRepository = (UserActiveStatusRepository) aLambdaS0S0600100_36.l5;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aLambdaS0S0600100_36.l1;
            Set set = (Set) aLambdaS0S0600100_36.l3;
            for (UserActiveInfo userActiveInfo : listLJJLIIIJLJLI2) {
                String secUid = userActiveInfo.getSecUid();
                if (secUid != null && secUid.length() != 0) {
                    C1853550yE2 c1853550yE2 = userActiveStatusRepository.LIZJ().get(secUid);
                    long lastActiveTime = userActiveInfo.getLastActiveTime() * 1000;
                    userActiveStatusRepository.LIZJ().put(secUid, new C1853550yE2(lastActiveTime, jLIZ));
                    concurrentHashMap.put(secUid, Long.valueOf(lastActiveTime));
                    if (c1853550yE2 == null || c1853550yE2.LIZ != lastActiveTime) {
                        set.add(secUid);
                    }
                }
            }
        }
        List<GroupActiveInfo> listLJJLIIIJLLLLLLLZ = activeResponse.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ != null) {
            UserActiveStatusRepository userActiveStatusRepository2 = (UserActiveStatusRepository) aLambdaS0S0600100_36.l5;
            UserActiveFetchScene userActiveFetchScene = (UserActiveFetchScene) aLambdaS0S0600100_36.l2;
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) aLambdaS0S0600100_36.l0;
            Set set2 = (Set) aLambdaS0S0600100_36.l3;
            for (GroupActiveInfo groupActiveInfo : listLJJLIIIJLLLLLLLZ) {
                groupActiveInfo.setFetchTime(jLIZ);
                ConcurrentHashMap<String, GroupActiveInfo> concurrentHashMapLIZ = userActiveStatusRepository2.LIZ();
                String convId2 = groupActiveInfo.getConvId();
                if (convId2 == null) {
                    convId2 = "";
                }
                GroupActiveInfo groupActiveInfo2 = concurrentHashMapLIZ.get(C1724880usV.LIZ(userActiveFetchScene, convId2));
                ConcurrentHashMap<String, GroupActiveInfo> concurrentHashMapLIZ2 = userActiveStatusRepository2.LIZ();
                String convId3 = groupActiveInfo.getConvId();
                Intrinsics.checkNotNull(convId3);
                concurrentHashMapLIZ2.put(C1724880usV.LIZ(userActiveFetchScene, convId3), groupActiveInfo);
                String convId4 = groupActiveInfo.getConvId();
                Intrinsics.checkNotNull(convId4);
                concurrentHashMap2.put(convId4, groupActiveInfo);
                if (!Intrinsics.areEqual(groupActiveInfo2, groupActiveInfo) && (convId = groupActiveInfo.getConvId()) != null) {
                    set2.add(C1724880usV.LIZ(userActiveFetchScene, convId));
                }
            }
        }
        List<UserActiveInfo> listLJJLIIJ = activeResponse.LJJLIIJ();
        if (listLJJLIIJ != null) {
            UserActiveStatusRepository userActiveStatusRepository3 = (UserActiveStatusRepository) aLambdaS0S0600100_36.l5;
            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) aLambdaS0S0600100_36.l4;
            for (UserActiveInfo userActiveInfo2 : listLJJLIIJ) {
                String secUid2 = userActiveInfo2.getSecUid();
                if (secUid2 != null && secUid2.length() != 0) {
                    long lastActiveTime2 = userActiveInfo2.getLastActiveTime() * 1000;
                    ((ConcurrentHashMap) userActiveStatusRepository3.LIZLLL.getValue()).put(secUid2, new C1853550yE2(lastActiveTime2, jLIZ));
                    concurrentHashMap3.put(secUid2, Long.valueOf(lastActiveTime2));
                }
            }
        }
        C1854370yFM.LIZ(aLambdaS0S0600100_36.j6, "active_status", ((UserActiveFetchScene) aLambdaS0S0600100_36.l2).getValue(), 1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0600100_36) (LINE:134414343) kotlin.jvm.internal.ALambdaS0S0600100_36.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0600100_36(UserActiveStatusRepository userActiveStatusRepository, UserActiveStatusRepository userActiveStatusRepository2, long j, UserActiveFetchScene userActiveFetchScene, ConcurrentHashMap<String, Long> concurrentHashMap, Set<String> set, ConcurrentHashMap<String, GroupActiveInfo> concurrentHashMap2, ConcurrentHashMap<String, Long> concurrentHashMap3) {
        Object obj;
        super(1);
        this.$t = concurrentHashMap3;
        this.l5 = userActiveStatusRepository;
        this.j6 = userActiveStatusRepository2;
        this.l2 = obj;
        this.l1 = userActiveFetchScene;
        this.l3 = concurrentHashMap;
        this.l0 = set;
        this.l4 = concurrentHashMap2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0600100_36) (LINE:134479883) kotlin.jvm.internal.ALambdaS0S0600100_36.l4 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0600100_36(ResultData resultData, ResultData<Call> resultData2, XrRoomInfo xrRoomInfo, VoipRoomCore voipRoomCore, long j, List<Pair<Long, String>> list, XrRoomInfo xrRoomInfo2, Function0<Unit> function0) {
        Object obj;
        super(1);
        this.$t = function0;
        this.l2 = resultData;
        this.l1 = resultData2;
        this.l5 = xrRoomInfo;
        this.j6 = voipRoomCore;
        this.l4 = obj;
        this.l0 = list;
        this.l3 = xrRoomInfo2;
    }
}

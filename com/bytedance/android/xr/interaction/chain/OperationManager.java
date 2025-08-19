package com.bytedance.android.xr.interaction.chain;

import X.AbstractC1816510xGI;
import X.C1821040xNb;
import X.C1822560xQ3;
import X.C1822970xQi;
import X.C1824690xTU;
import X.InterfaceC1822700xQH;
import X.InterfaceC1822720xQJ;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.interaction.XROpService;
import com.bytedance.android.xr.interaction.chain.OperationManager;
import com.bytedance.android.xr.interaction.constants.XROpPullReason;
import com.bytedance.android.xr.interaction.model.Operation;
import com.bytedance.android.xr.interaction.model.OperationPullRequest;
import com.bytedance.android.xr.interaction.model.OperationPullResult;
import com.bytedance.android.xr.interaction.model.Reply;
import com.bytedance.android.xr.interaction.model.RoomMessage;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class OperationManager {
    public static final OperationManager LIZ = new OperationManager();
    public static final Map<Integer, Map<Long, Long>> LIZIZ = new LinkedHashMap();
    public static final Map<Long, Map<Long, Long>> LIZJ = new LinkedHashMap();
    public static final Map<Integer, InterfaceC1822700xQH> LIZLLL = new LinkedHashMap();

    static {
        XROpService.LIZ.add(new InterfaceC1822720xQJ() { // from class: X.0xQE
            @Override // X.InterfaceC1822720xQJ
            public final void LIZIZ(Operation operationNotify) {
                InterfaceC1822700xQH interfaceC1822700xQHLIZJ;
                Intrinsics.checkNotNullParameter(operationNotify, "operationNotify");
                OperationManager operationManager = OperationManager.LIZ;
                if (OperationManager.LIZIZ(operationNotify, null) && (interfaceC1822700xQHLIZJ = OperationManager.LIZJ(operationNotify.getBusinessId())) != null) {
                    interfaceC1822700xQHLIZJ.LJI(operationNotify);
                }
            }

            @Override // X.InterfaceC1822720xQJ
            public final void LIZ(Reply replyNotify) {
                Intrinsics.checkNotNullParameter(replyNotify, "replyNotify");
                Iterator it = ((LinkedHashMap) OperationManager.LIZLLL).keySet().iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    OperationManager operationManager = OperationManager.LIZ;
                    InterfaceC1822700xQH interfaceC1822700xQHLIZJ = OperationManager.LIZJ(iIntValue);
                    if (interfaceC1822700xQHLIZJ != null) {
                        interfaceC1822700xQHLIZJ.LIZJ(replyNotify);
                    }
                }
            }
        });
    }

    public static InterfaceC1822700xQH LIZJ(int i) {
        return (InterfaceC1822700xQH) ((LinkedHashMap) LIZLLL).get(Integer.valueOf(i));
    }

    public static void LIZLLL(C1822970xQi operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        InterfaceC1822700xQH interfaceC1822700xQH = (InterfaceC1822700xQH) ((LinkedHashMap) LIZLLL).get(Integer.valueOf(operation.LIZ));
        if (interfaceC1822700xQH != null) {
            interfaceC1822700xQH.LIZIZ(operation);
        }
    }

    public final synchronized void LIZ(int i, InterfaceC1822700xQH interfaceC1822700xQH) {
        Map<Integer, InterfaceC1822700xQH> map = LIZLLL;
        if (map.containsKey(Integer.valueOf(i))) {
            InterfaceC1822700xQH interfaceC1822700xQH2 = (InterfaceC1822700xQH) ((LinkedHashMap) map).get(Integer.valueOf(i));
            if (interfaceC1822700xQH2 != null) {
                interfaceC1822700xQH2.LJFF();
            }
            map.remove(Integer.valueOf(i));
        }
        map.put(Integer.valueOf(i), interfaceC1822700xQH);
    }

    public static void LJ(List roomIds, final XROpPullReason pullReason) {
        Intrinsics.checkNotNullParameter(roomIds, "roomIds");
        Intrinsics.checkNotNullParameter(pullReason, "pullReason");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkAvailable and try to pull roomMessages, reason is ");
        sb.append(pullReason.getVALUE());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_op] OperationManager", StringBuilderCache.release(sb), 1);
        ArrayList<InterfaceC1822720xQJ> arrayList = XROpService.LIZ;
        final Function3<Boolean, OperationPullResult, C1824690xTU, Unit> function3 = new Function3<Boolean, OperationPullResult, C1824690xTU, Unit>() { // from class: com.bytedance.android.xr.interaction.chain.OperationManager$pullOperationMessage$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, OperationPullResult operationPullResult, C1824690xTU c1824690xTU) {
                List<RoomMessage> roomMessages;
                RoomMessage roomMessage;
                Reply reply;
                InterfaceC1822700xQH interfaceC1822700xQHLIZJ;
                OperationPullResult operationPullResult2 = operationPullResult;
                C1824690xTU c1824690xTU2 = c1824690xTU;
                if (bool.booleanValue()) {
                    if (operationPullResult2 != null && (roomMessages = operationPullResult2.getRoomMessages()) != null && (roomMessage = (RoomMessage) CollectionsKt___CollectionsKt.first((List) roomMessages)) != null) {
                        XROpPullReason xROpPullReason = pullReason;
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("pullRoomMessages onSuccess: resultData: ");
                        sb2.append(operationPullResult2);
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_op] OperationManager", StringBuilderCache.release(sb2), 1);
                        List<Operation> operations = roomMessage.getOperations();
                        if (operations != null) {
                            for (Operation operation : operations) {
                                OperationManager operationManager = OperationManager.LIZ;
                                if (OperationManager.LIZIZ(operation, xROpPullReason) && (interfaceC1822700xQHLIZJ = OperationManager.LIZJ(operation.getBusinessId())) != null) {
                                    interfaceC1822700xQHLIZJ.LJI(operation);
                                }
                            }
                        }
                        List<Reply> replys = roomMessage.getReplys();
                        if (replys != null && (reply = (Reply) CollectionsKt___CollectionsKt.firstOrNull((List) replys)) != null) {
                            Iterator it = ((LinkedHashMap) OperationManager.LIZLLL).keySet().iterator();
                            while (it.hasNext()) {
                                int iIntValue = ((Number) it.next()).intValue();
                                OperationManager operationManager2 = OperationManager.LIZ;
                                InterfaceC1822700xQH interfaceC1822700xQHLIZJ2 = OperationManager.LIZJ(iIntValue);
                                if (interfaceC1822700xQHLIZJ2 != null) {
                                    interfaceC1822700xQHLIZJ2.LIZJ(reply);
                                }
                            }
                        }
                    }
                } else {
                    XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("pullRoomMessages onError: errorData: ");
                    sb3.append(c1824690xTU2);
                    C1822560xQ3.LIZLLL(xrRtcLogger3, null, "[xr_op] OperationManager", StringBuilderCache.release(sb3), 1);
                }
                return Unit.INSTANCE;
            }
        };
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final OperationPullRequest operationPullRequest = new OperationPullRequest(roomIds);
        AbstractC1816510xGI<ResultData<OperationPullResult>> abstractC1816510xGI = new AbstractC1816510xGI<ResultData<OperationPullResult>>() { // from class: X.0xQF
            @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                super.onError(errorData, list);
                Function3<Boolean, OperationPullResult, C1824690xTU, Unit> function32 = function3;
                if (function32 != null) {
                    function32.invoke(Boolean.FALSE, null, errorData);
                }
                C1822740xQL.LIZJ(operationPullRequest, jCurrentTimeMillis);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
            public final void onSuccess(Object obj, List list) {
                Object data;
                ResultData resultData = (ResultData) obj;
                Function3<Boolean, OperationPullResult, C1824690xTU, Unit> function32 = function3;
                if (function32 != 0) {
                    Boolean bool = Boolean.TRUE;
                    if (resultData != null) {
                        data = resultData.getData();
                    } else {
                        data = null;
                    }
                    function32.invoke(bool, data, null);
                }
                C1822740xQL.LIZJ(operationPullRequest, jCurrentTimeMillis);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(true);
            }
        };
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pull ");
        sb2.append(operationPullRequest);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrApiManager", StringBuilderCache.release(sb2), null, 4);
        Lazy lazy = XQNetworkUtils.LIZ;
        XQNetworkUtils.LJFF(RtcConfig.LJIILIIL, "/maya/interaction/pull/v1/", new ArrayList(), operationPullRequest, abstractC1816510xGI, new TypeToken<ResultData<OperationPullResult>>() { // from class: X.0xQI
        }.getType(), false, 192);
    }

    public static boolean LIZIZ(Operation operation, XROpPullReason xROpPullReason) throws JSONException {
        InterfaceC1822700xQH interfaceC1822700xQHLIZJ = LIZJ(operation.getBusinessId());
        if (interfaceC1822700xQHLIZJ != null && interfaceC1822700xQHLIZJ.LIZ(xROpPullReason)) {
            return false;
        }
        Map<Integer, Map<Long, Long>> map = LIZIZ;
        Map<Long, Long> linkedHashMap = (Map) ((LinkedHashMap) map).get(Integer.valueOf(operation.getBusinessMethod()));
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        Long l = linkedHashMap.get(Long.valueOf(operation.getRoomId()));
        Map<Long, Map<Long, Long>> map2 = LIZJ;
        Map<Long, Long> linkedHashMap2 = (Map) ((LinkedHashMap) map2).get(Long.valueOf(operation.getRoomId()));
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap<>();
        }
        Long l2 = linkedHashMap2.get(Long.valueOf(operation.getFromUserId()));
        if (l != null && operation.getServerVersion() <= l.longValue() && l2 != null && operation.getServerVersion() <= l2.longValue()) {
            C1821040xNb c1821040xNb = C1821040xNb.LIZ;
            Long lValueOf = Long.valueOf(operation.getFromSequenceId());
            String strValueOf = String.valueOf(operation.getBusinessId());
            Integer numValueOf = Integer.valueOf(operation.getBusinessMethod());
            String strValueOf2 = String.valueOf(operation.getRoomId());
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            c1821040xNb.getClass();
            if (lValueOf != null) {
                try {
                    jSONObject.put("operation_id", lValueOf.longValue());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.int21", "lint8dev1rejope1", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            if (strValueOf != null) {
                jSONObject.put("business_id", strValueOf);
            }
            if (numValueOf != null) {
                jSONObject.put("business_method", numValueOf.intValue());
            }
            if (strValueOf2 != null) {
                jSONObject.put("room_id", strValueOf2);
            }
            C1821040xNb.LIZIZ(c1821040xNb, "interaction_dev_reject_operation", jSONObject, jSONObject2);
            return false;
        }
        linkedHashMap.put(Long.valueOf(operation.getRoomId()), Long.valueOf(operation.getServerVersion()));
        linkedHashMap2.put(Long.valueOf(operation.getFromUserId()), Long.valueOf(operation.getServerVersion()));
        map.put(Integer.valueOf(operation.getBusinessMethod()), linkedHashMap);
        map2.put(Long.valueOf(operation.getRoomId()), linkedHashMap2);
        return true;
    }
}

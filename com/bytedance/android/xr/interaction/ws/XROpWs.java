package com.bytedance.android.xr.interaction.ws;

import X.C1816570xGO;
import X.C1821040xNb;
import X.C1822560xQ3;
import X.C1822740xQL;
import X.InterfaceC1822720xQJ;
import android.util.LongSparseArray;
import com.bytedance.android.xr.interaction.XROpService;
import com.bytedance.android.xr.interaction.model.Operation;
import com.bytedance.android.xr.interaction.model.Reply;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XROpWs {
    public static final Lazy<XROpWs> LIZ = LazyKt__LazyJVMKt.lazy((XROpWs$Companion$INSTANCE$2) new Function0<XROpWs>() { // from class: com.bytedance.android.xr.interaction.ws.XROpWs$Companion$INSTANCE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ XROpWs invoke() {
            return new XROpWs();
        }
    });

    public static void LIZ(String receiveContentStr, String sequenceId) {
        Intrinsics.checkNotNullParameter(receiveContentStr, "receiveContentStr");
        Intrinsics.checkNotNullParameter(sequenceId, "sequenceId");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receiveOperationNotify: [");
        sb.append(sequenceId);
        sb.append("] ");
        sb.append(receiveContentStr);
        C1822560xQ3.LIZLLL(xrRtcLogger, "[xr_sticker] XROpWs", StringBuilderCache.release(sb), null, 4);
        Operation operation = (Operation) GsonProtectorUtils.fromJson(new Gson(), receiveContentStr, Operation.class);
        LongSparseArray<HashMap<String, Integer>> longSparseArray = C1816570xGO.LIZ;
        if (!C1816570xGO.LIZ(operation.getRoomId(), sequenceId)) {
            return;
        }
        ArrayList<InterfaceC1822720xQJ> arrayList = XROpService.LIZ;
        Intrinsics.checkNotNull(operation);
        Iterator<InterfaceC1822720xQJ> it = XROpService.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1822720xQJ next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZIZ(operation);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.int21", "lint8dev1rec1ope1", "org/json/JSONException", ProfileManager.VERSION);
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
        C1821040xNb.LIZIZ(c1821040xNb, "interaction_dev_receive_operation", jSONObject, jSONObject2);
    }

    public static void LIZIZ(String receiveContentStr, String sequenceId) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(receiveContentStr, "receiveContentStr");
        Intrinsics.checkNotNullParameter(sequenceId, "sequenceId");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receiveReplyNotify: [");
        sb.append(sequenceId);
        sb.append("] ");
        sb.append(receiveContentStr);
        C1822560xQ3.LIZLLL(xrRtcLogger, "[xr_sticker] XROpWs", StringBuilderCache.release(sb), null, 4);
        Reply reply = (Reply) GsonProtectorUtils.fromJson(new Gson(), receiveContentStr, Reply.class);
        LongSparseArray<HashMap<String, Integer>> longSparseArray = C1816570xGO.LIZ;
        if (!C1816570xGO.LIZ(reply.getRoomId(), sequenceId)) {
            return;
        }
        ArrayList<InterfaceC1822720xQJ> arrayList = XROpService.LIZ;
        Intrinsics.checkNotNull(reply);
        Iterator<InterfaceC1822720xQJ> it = XROpService.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1822720xQJ next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZ(reply);
        }
        Long l = (Long) ((LinkedHashMap) C1822740xQL.LIZ).get(Long.valueOf(reply.getReplySequenceId()));
        C1821040xNb c1821040xNb = C1821040xNb.LIZ;
        String strValueOf = String.valueOf(reply.getRoomId());
        Long lValueOf = Long.valueOf(reply.getReplySequenceId());
        if (l != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        } else {
            jCurrentTimeMillis = -1;
        }
        Long lValueOf2 = Long.valueOf(jCurrentTimeMillis);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        c1821040xNb.getClass();
        if (strValueOf != null) {
            try {
                jSONObject.put("room_id", strValueOf);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.int21", "lint8dev1rec1rep2", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (lValueOf != null) {
            jSONObject.put("reply_operation_id", lValueOf.longValue());
        }
        if (lValueOf2 != null) {
            jSONObject.put("duration", lValueOf2.longValue());
        }
        C1821040xNb.LIZIZ(c1821040xNb, "interaction_dev_receive_reply", jSONObject, jSONObject2);
    }
}

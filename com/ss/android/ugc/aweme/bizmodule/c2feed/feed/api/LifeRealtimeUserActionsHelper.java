package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api;

import X.C13DW;
import X.C13DY;
import X.C997300bwz;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.bizmodule.common.ai.NearbyClientAiManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "已废弃")
/* loaded from: classes17.dex */
public final class LifeRealtimeUserActionsHelper {
    public static void LIZJ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, jSONObject2.opt(next));
        }
    }

    public static Object LIZIZ(NearbyPageType nearbyPageType, String str, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        NearbyClientAiManager nearbyClientAiManager = NearbyClientAiManager.LIZ;
        C13DW c13dw = (C13DW) NearbyClientAiManager.LJI.getValue();
        C13DY c13dy = new C13DY() { // from class: X.0Jid
            @Override // X.C13DY
            public final void onResult(JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl;
                if (jSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                Result.m1866constructorimpl(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                cancellableContinuation.resumeWith(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        };
        Integer numBoxInt = Boxing.boxInt(1);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(nearbyPageType));
        c13dw.LIZ(c13dy, str, str, numBoxInt, linkedHashMap);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0169  */
    /* JADX WARN: Type inference failed for: r0v49, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r8v8, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r8v9 */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r16, int r17, java.lang.String r18, kotlin.coroutines.Continuation<? super java.lang.String> r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.LifeRealtimeUserActionsHelper.LIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

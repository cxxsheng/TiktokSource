package com.ss.android.ugc.aweme.watchlater.utils;

import android.content.Context;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* loaded from: classes6.dex */
public final class DataOperator {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Integer] */
    public static void LIZ(Context context, String str) {
        if (str == null) {
            return;
        }
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 1;
        }
        DuxToastV2.makeShowSystemToast$default(duxToastV2, context, str, null, null, ((Number) callScope.getCallResult().value).intValue(), false, null, false, 236, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013c A[PHI: r4
      0x013c: PHI (r4v7 int) = (r4v4 int), (r4v12 int) binds: [B:14:0x0055, B:40:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0232 A[PHI: r4
      0x0232: PHI (r4v5 int) = (r4v4 int), (r4v7 int), (r4v12 int) binds: [B:12:0x004f, B:42:0x0140, B:40:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r3v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v37, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(android.content.Context r24, com.ss.android.ugc.aweme.feed.model.Aweme r25, boolean r26, boolean r27, java.util.Map<java.lang.String, ? extends java.lang.Object> r28, kotlin.coroutines.Continuation<? super java.lang.Boolean> r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.utils.DataOperator.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, boolean, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

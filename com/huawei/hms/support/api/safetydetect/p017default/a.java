package com.huawei.hms.support.api.safetydetect.p017default;

import O.O;
import android.content.Context;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.hms.common.internal.TaskApiCall;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.hianalytics.HiAnalyticsClient;
import com.huawei.hms.support.log.HMSLog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a<T> extends TaskApiCall<t, T> {
    public Context a;
    public boolean b;

    public a(Context context, String str, String str2, boolean z) {
        super(str, str2, z ? HiAnalyticsClient.reportEntry(context, str, 60700304) : null);
        this.a = context;
        this.b = z;
    }

    private int a(String str, int i) {
        try {
            i = new JSONObject(str).optInt("statusCode", 1);
            return i;
        } catch (JSONException e) {
            new StringBuilder();
            HMSLog.e("AbstractTaskApiCall", O.C(getUri(), "Get Status Code Error : ", e.getMessage()));
            return i;
        }
    }

    private Status a(int i, String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return new Status(i, str);
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            return new Status(JSONObjectProtectorUtils.getInt(jSONObject, "statusCode"), JSONObjectProtectorUtils.getString(jSONObject, "statusMsg"));
        } catch (JSONException unused) {
            return new Status(i, str);
        }
    }

    public abstract T a(String str, int i, String str2);

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    @Override // com.huawei.hms.common.internal.TaskApiCall
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void doExecute(com.huawei.hms.support.api.safetydetect.p017default.t r15, com.huawei.hms.common.internal.ResponseErrorCode r16, java.lang.String r17, com.huawei.hmf.tasks.TaskCompletionSource<T> r18) throws java.lang.Throwable {
        /*
            r14 = this;
            r11 = 1
            r6 = 0
            r4 = r18
            if (r16 == 0) goto L4c
            int r0 = r16.getErrorCode()     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            r2 = r17
            if (r0 != 0) goto L2d
            int r0 = r16.getStatusCode()     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            if (r0 != 0) goto L2d
            int r1 = r16.getErrorCode()     // Catch: java.lang.Throwable -> L25 com.huawei.hms.support.api.safetydetect.p017default.s -> L2a
            java.lang.String r0 = r16.getErrorReason()     // Catch: java.lang.Throwable -> L25 com.huawei.hms.support.api.safetydetect.p017default.s -> L2a
            java.lang.Object r0 = r14.a(r2, r1, r0)     // Catch: java.lang.Throwable -> L25 com.huawei.hms.support.api.safetydetect.p017default.s -> L2a
            r4.setResult(r0)     // Catch: java.lang.Throwable -> L25 com.huawei.hms.support.api.safetydetect.p017default.s -> L2a
            r7 = 0
            goto L97
        L25:
            r1 = move-exception
            r11 = 0
            r7 = 0
            goto Lb1
        L2a:
            r5 = move-exception
            r7 = 0
            goto L65
        L2d:
            int r6 = r16.getErrorCode()     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            if (r0 != 0) goto L3b
            int r11 = r14.a(r2, r11)     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
        L3b:
            com.huawei.hms.common.ApiException r1 = new com.huawei.hms.common.ApiException     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            java.lang.String r0 = r16.getErrorReason()     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            com.huawei.hms.support.api.client.Status r0 = r14.a(r6, r0, r2)     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            r1.<init>(r0)     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            r4.setException(r1)     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            goto L95
        L4c:
            com.huawei.hms.support.api.safetydetect.default.s r2 = new com.huawei.hms.support.api.safetydetect.default.s     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            r0.<init>()     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            java.lang.String r1 = r14.getUri()     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            java.lang.String r0 = "response is null"
            java.lang.String r0 = O.O.C(r1, r0)     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            r2.<init>(r0)     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
            throw r2     // Catch: com.huawei.hms.support.api.safetydetect.p017default.s -> L62 java.lang.Throwable -> Laf
        L62:
            r5 = move-exception
            r7 = r6
            r6 = r11
        L65:
            java.lang.String r3 = "AbstractTaskApiCall"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lac
            r0.<init>()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r2 = r14.getUri()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r1 = "doExecute exception:"
            java.lang.String r0 = r5.getMessage()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = O.O.C(r2, r1, r0)     // Catch: java.lang.Throwable -> Lac
            com.huawei.hms.support.log.HMSLog.e(r3, r0)     // Catch: java.lang.Throwable -> Lac
            com.huawei.hms.common.ApiException r3 = new com.huawei.hms.common.ApiException     // Catch: java.lang.Throwable -> Lac
            com.huawei.hms.support.api.client.Status r2 = new com.huawei.hms.support.api.client.Status     // Catch: java.lang.Throwable -> Lac
            r1 = 19001(0x4a39, float:2.6626E-41)
            java.lang.String r0 = com.huawei.hms.support.api.safetydetect.SafetyDetectStatusCodes.getStatusCodeString(r1)     // Catch: java.lang.Throwable -> Lac
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> Lac
            r3.<init>(r2)     // Catch: java.lang.Throwable -> Lac
            r4.setException(r3)     // Catch: java.lang.Throwable -> Lac
            boolean r0 = r14.b
            if (r0 == 0) goto Lab
            goto L9b
        L95:
            r7 = r6
            r6 = r11
        L97:
            boolean r0 = r14.b
            if (r0 == 0) goto Lab
        L9b:
            android.content.Context r3 = r14.a
            java.lang.String r4 = r14.getUri()
            java.lang.String r5 = r14.getTransactionId()
            r8 = 60700304(0x39e3690, float:9.298932E-37)
            com.huawei.hms.support.hianalytics.HiAnalyticsClient.reportExit(r3, r4, r5, r6, r7, r8)
        Lab:
            return
        Lac:
            r1 = move-exception
            r11 = r6
            goto Lb1
        Laf:
            r1 = move-exception
            r7 = r6
        Lb1:
            boolean r0 = r14.b
            if (r0 == 0) goto Lc6
            android.content.Context r8 = r14.a
            java.lang.String r9 = r14.getUri()
            java.lang.String r10 = r14.getTransactionId()
            r13 = 60700304(0x39e3690, float:9.298932E-37)
            r12 = r7
            com.huawei.hms.support.hianalytics.HiAnalyticsClient.reportExit(r8, r9, r10, r11, r12, r13)
        Lc6:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.support.api.safetydetect.p017default.a.doExecute(com.huawei.hms.support.api.safetydetect.default.t, com.huawei.hms.common.internal.ResponseErrorCode, java.lang.String, com.huawei.hmf.tasks.TaskCompletionSource):void");
    }

    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getApiLevel() {
        return 60100004;
    }
}

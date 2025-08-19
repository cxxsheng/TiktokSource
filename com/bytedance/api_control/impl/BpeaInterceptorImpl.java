package com.bytedance.api_control.impl;

import X.C1237540iCT;
import X.C1243840iMd;
import X.C1244590iNq;
import X.C1246840iRT;
import X.InterfaceC1243850iMe;
import com.bytedance.api_control.event.ExceptionReporter;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.impl.util.AppLogReportUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class BpeaInterceptorImpl implements InterfaceC1243850iMe {
    public long LIZ;

    @Override // X.InterfaceC1243850iMe
    public final void LIZIZ(CertContext certContext) {
        this.LIZ = System.nanoTime();
    }

    @Override // X.InterfaceC1243850iMe
    public final C1243840iMd LIZJ(CertContext certContext) {
        Object objCreateFailure;
        long jNanoTime;
        long jNanoTime2;
        BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1 bpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1;
        boolean zContains;
        boolean z;
        Boolean boolValueOf;
        boolean zContains2;
        Object obj;
        try {
            C1244590iNq.LIZIZ(certContext);
            jNanoTime = System.nanoTime() - this.LIZ;
            jNanoTime2 = System.nanoTime();
            bpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1 = new BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1(jNanoTime2, jNanoTime, this, certContext);
            String[] entryDataTypes = certContext.getEntryDataTypes();
            if (entryDataTypes != null) {
                zContains = ArraysKt___ArraysKt.contains(entryDataTypes, "appjump");
            } else {
                zContains = false;
            }
            HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
            int apiId = certContext.getApiId();
            heliosEnvImpl.getClass();
            C1246840iRT.LJ.getClass();
            if (C1246840iRT.LIZ(apiId) != null) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
            String[] entryDataTypes2 = certContext.getEntryDataTypes();
            if (entryDataTypes2 != null) {
                zContains2 = ArraysKt___ArraysKt.contains(entryDataTypes2, "clipboard_suite");
            } else {
                zContains2 = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.api8.im.bpe1", "oapicalst", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!zContains && !boolValueOf.booleanValue() && !zContains2) {
            return (C1243840iMd) bpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1.invoke();
        }
        long jNanoTime3 = System.nanoTime() - jNanoTime2;
        JSONObject jSONObject = new JSONObject();
        String str = "bpea&appjump";
        if (zContains) {
            obj = "bpea&appjump";
        } else {
            obj = "bpea&helios";
        }
        JSONObject jSONObjectPut = jSONObject.put("cover_status", obj);
        JSONObject jSONObject2 = new JSONObject();
        float f = jNanoTime / 1000000.0f;
        jSONObject2.put("bpea_checker_duration", Float.valueOf(f));
        float f2 = jNanoTime3 / 1000000.0f;
        C1237540iCT.LIZIZ(certContext, jSONObjectPut, jSONObject2.put("bpea_entry_start_duration", Float.valueOf(f2)), this.LIZ);
        ThreadLocal<JSONObject> threadLocal = AppLogReportUtil.LIZ;
        if (!zContains) {
            str = "bpea&helios";
        }
        AppLogReportUtil.LIZJ(false, str, f2, f);
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ExceptionReporter.LIZ("bpea_api_start_exception", thM1869exceptionOrNullimpl, certContext);
        }
        return new C1243840iMd(0, "ignore");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01ba A[Catch: all -> 0x01d0, TryCatch #0 {all -> 0x01d0, blocks: (B:78:0x0140, B:80:0x014c, B:82:0x0162, B:83:0x0166, B:88:0x0188, B:90:0x018c, B:91:0x0190, B:94:0x019f, B:96:0x01a3, B:98:0x01a7, B:100:0x01af, B:101:0x01b2, B:103:0x01ba, B:105:0x01be, B:106:0x01c1, B:110:0x01ca), top: B:120:0x0140 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086 A[Catch: all -> 0x01d2, TryCatch #1 {all -> 0x01d2, blocks: (B:3:0x0003, B:8:0x001c, B:9:0x002c, B:11:0x0034, B:15:0x0040, B:17:0x0048, B:19:0x004c, B:20:0x0060, B:22:0x0066, B:23:0x0068, B:25:0x006c, B:27:0x0070, B:29:0x007e, B:30:0x0082, B:32:0x0086, B:54:0x00ba, B:56:0x00be, B:58:0x00c5, B:60:0x00c9, B:64:0x00e2, B:66:0x00f3, B:67:0x00f7, B:68:0x00fe, B:71:0x010f, B:72:0x011a, B:77:0x013c, B:51:0x00b1, B:52:0x00b8, B:36:0x008f, B:38:0x0093, B:40:0x0097, B:42:0x009d), top: B:121:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b9 A[PHI: r16
      0x00b9: PHI (r16v2 boolean) = (r16v1 boolean), (r16v4 boolean) binds: [B:44:0x00a4, B:31:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00be A[Catch: all -> 0x01d2, TryCatch #1 {all -> 0x01d2, blocks: (B:3:0x0003, B:8:0x001c, B:9:0x002c, B:11:0x0034, B:15:0x0040, B:17:0x0048, B:19:0x004c, B:20:0x0060, B:22:0x0066, B:23:0x0068, B:25:0x006c, B:27:0x0070, B:29:0x007e, B:30:0x0082, B:32:0x0086, B:54:0x00ba, B:56:0x00be, B:58:0x00c5, B:60:0x00c9, B:64:0x00e2, B:66:0x00f3, B:67:0x00f7, B:68:0x00fe, B:71:0x010f, B:72:0x011a, B:77:0x013c, B:51:0x00b1, B:52:0x00b8, B:36:0x008f, B:38:0x0093, B:40:0x0097, B:42:0x009d), top: B:121:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010f A[Catch: all -> 0x01d2, TryCatch #1 {all -> 0x01d2, blocks: (B:3:0x0003, B:8:0x001c, B:9:0x002c, B:11:0x0034, B:15:0x0040, B:17:0x0048, B:19:0x004c, B:20:0x0060, B:22:0x0066, B:23:0x0068, B:25:0x006c, B:27:0x0070, B:29:0x007e, B:30:0x0082, B:32:0x0086, B:54:0x00ba, B:56:0x00be, B:58:0x00c5, B:60:0x00c9, B:64:0x00e2, B:66:0x00f3, B:67:0x00f7, B:68:0x00fe, B:71:0x010f, B:72:0x011a, B:77:0x013c, B:51:0x00b1, B:52:0x00b8, B:36:0x008f, B:38:0x0093, B:40:0x0097, B:42:0x009d), top: B:121:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014c A[Catch: all -> 0x01d0, TryCatch #0 {all -> 0x01d0, blocks: (B:78:0x0140, B:80:0x014c, B:82:0x0162, B:83:0x0166, B:88:0x0188, B:90:0x018c, B:91:0x0190, B:94:0x019f, B:96:0x01a3, B:98:0x01a7, B:100:0x01af, B:101:0x01b2, B:103:0x01ba, B:105:0x01be, B:106:0x01c1, B:110:0x01ca), top: B:120:0x0140 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x019d  */
    @Override // X.InterfaceC1243850iMe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1243840iMd LIZ(com.bytedance.bpea.basics.CertContext r26) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.api_control.impl.BpeaInterceptorImpl.LIZ(com.bytedance.bpea.basics.CertContext):X.0iMd");
    }
}

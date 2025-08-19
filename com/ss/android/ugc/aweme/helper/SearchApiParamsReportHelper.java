package com.ss.android.ugc.aweme.helper;

import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.settings.SearchVideoAbSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class SearchApiParamsReportHelper {
    public static final boolean LIZ = ((Boolean) SearchVideoAbSettings.LIZ.getValue()).booleanValue();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(377));

    public static Interceptor LIZ() {
        if (LIZ) {
            return (SearchApiParamsReportInterceptor) LIZIZ.getValue();
        }
        return null;
    }

    public static final class SearchApiParamsReportInterceptor implements Interceptor {
        /* JADX WARN: Can't wrap try/catch for region: R(7:138|(3:140|(4:143|(1:278)(3:273|151|279)|274|141)|270)(2:154|(0)(8:170|204|171|(1:177)(1:175)|176|180|(1:183)|184))|156|(2:158|(4:161|(1:267)(3:262|169|268)|263|159))(0)|204|171|(6:173|177|176|180|(1:183)|184)(0)) */
        /* JADX WARN: Code restructure failed: missing block: B:178:0x0301, code lost:
        
            r12 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:179:0x0302, code lost:
        
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, "c.s.a.u.aw.h.sea14", "rnet1afres1", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
            r9 = kotlin.ResultKt.createFailure(r12);
            kotlin.Result.m1866constructorimpl(r9);
            r9 = r9;
         */
        /* JADX WARN: Removed duplicated region for block: B:124:0x0240  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x0284 A[PHI: r3 r15
          0x0284: PHI (r3v8 int) = (r3v13 int), (r3v14 int) binds: [B:137:0x0282, B:135:0x027f] A[DONT_GENERATE, DONT_INLINE]
          0x0284: PHI (r15v5 java.lang.Object) = (r15v10 java.lang.Object), (r15v11 java.lang.Object) binds: [B:137:0x0282, B:135:0x027f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:154:0x02b5 A[PHI: r3 r15
          0x02b5: PHI (r3v12 int) = (r3v8 int), (r3v13 int) binds: [B:139:0x0288, B:137:0x0282] A[DONT_GENERATE, DONT_INLINE]
          0x02b5: PHI (r15v9 java.lang.Object) = (r15v5 java.lang.Object), (r15v10 java.lang.Object) binds: [B:139:0x0288, B:137:0x0282] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:170:0x02e8 A[PHI: r3 r11 r15
          0x02e8: PHI (r3v9 int) = (r3v11 int), (r3v12 int) binds: [B:157:0x02bc, B:155:0x02b6] A[DONT_GENERATE, DONT_INLINE]
          0x02e8: PHI (r11v11 int) = (r11v13 int), (r11v14 int) binds: [B:157:0x02bc, B:155:0x02b6] A[DONT_GENERATE, DONT_INLINE]
          0x02e8: PHI (r15v6 java.lang.Object) = (r15v8 java.lang.Object), (r15v9 java.lang.Object) binds: [B:157:0x02bc, B:155:0x02b6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:177:0x02ff  */
        /* JADX WARN: Removed duplicated region for block: B:211:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:221:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:242:0x01f5 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0095  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x012a  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0169 A[PHI: r3 r12
          0x0169: PHI (r3v19 int) = (r3v25 int), (r3v26 int) binds: [B:69:0x0167, B:67:0x0164] A[DONT_GENERATE, DONT_INLINE]
          0x0169: PHI (r12v8 java.lang.Object) = (r12v14 java.lang.Object), (r12v15 java.lang.Object) binds: [B:69:0x0167, B:67:0x0164] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0176 A[PHI: r3 r12
          0x0176: PHI (r3v24 int) = (r3v19 int), (r3v25 int) binds: [B:73:0x0174, B:69:0x0167] A[DONT_GENERATE, DONT_INLINE]
          0x0176: PHI (r12v13 java.lang.Object) = (r12v8 java.lang.Object), (r12v14 java.lang.Object) binds: [B:73:0x0174, B:69:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0186 A[PHI: r3 r11 r12
          0x0186: PHI (r3v20 int) = (r3v23 int), (r3v24 int) binds: [B:79:0x0184, B:75:0x0177] A[DONT_GENERATE, DONT_INLINE]
          0x0186: PHI (r11v23 int) = (r11v26 int), (r11v27 int) binds: [B:79:0x0184, B:75:0x0177] A[DONT_GENERATE, DONT_INLINE]
          0x0186: PHI (r12v9 java.lang.Object) = (r12v12 java.lang.Object), (r12v13 java.lang.Object) binds: [B:79:0x0184, B:75:0x0177] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0193  */
        @Override // com.bytedance.retrofit2.intercept.Interceptor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r27) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 841
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.SearchApiParamsReportHelper.SearchApiParamsReportInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0106 A[Catch: Exception -> 0x0156, LOOP:0: B:66:0x0100->B:68:0x0106, LOOP_END, TryCatch #3 {Exception -> 0x0156, blocks: (B:3:0x000c, B:9:0x002b, B:11:0x0033, B:14:0x003a, B:16:0x0040, B:18:0x0046, B:21:0x004d, B:23:0x0056, B:25:0x005e, B:65:0x00e2, B:66:0x0100, B:68:0x0106, B:69:0x012a, B:62:0x00d5, B:8:0x0023), top: B:82:0x000c }] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [X.0gbT] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZIZ(java.lang.String r14, java.lang.String r15, java.util.Map r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.SearchApiParamsReportHelper.LIZIZ(java.lang.String, java.lang.String, java.util.Map):org.json.JSONObject");
    }
}

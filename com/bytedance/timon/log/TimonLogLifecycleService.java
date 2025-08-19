package com.bytedance.timon.log;

import X.C833450Wg0;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes21.dex */
public final class TimonLogLifecycleService implements ITMLifecycleService {
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(295));
    public static volatile TimonLogLifecycleService LIZLLL;
    public TMLogCollector LIZ;
    public Lambda LIZIZ = AFLambdaS325S0000000_27.get$arr$(292);

    public static TimonLogLifecycleService LIZIZ() {
        if (LIZLLL == null) {
            synchronized (TimonLogLifecycleService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new TimonLogLifecycleService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "timon_log";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIJIIJIL() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void onConfigUpdate() {
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$WorkType LJJ() {
        return EnumUtils$WorkType.BACKGROUND;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final EnumUtils$Priority priority() {
        return EnumUtils$Priority.HIGH;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final boolean enable() {
        return C833450Wg0.LIZ(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
        this.LIZIZ.invoke();
        TMLogCollector tMLogCollector = this.LIZ;
        if (tMLogCollector != null) {
            tMLogCollector.LJIILJJIL.LIZ(new ALambdaS858S0100000_27(tMLogCollector, 89));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02fc A[PHI: r9
      0x02fc: PHI (r9v1 java.util.List<java.lang.String>) = (r9v37 java.util.List<java.lang.String>), (r9v38 java.util.List<java.lang.String>) binds: [B:55:0x00cd, B:57:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0302 A[PHI: r7 r9
      0x0302: PHI (r7v1 int) = (r7v0 int), (r7v12 int) binds: [B:132:0x02fe, B:60:0x00e1] A[DONT_GENERATE, DONT_INLINE]
      0x0302: PHI (r9v2 java.util.List<java.lang.String>) = (r9v35 java.util.List<java.lang.String>), (r9v36 java.util.List<java.lang.String>) binds: [B:132:0x02fe, B:60:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0308 A[PHI: r6 r7 r9
      0x0308: PHI (r6v1 int) = (r6v0 int), (r6v11 int) binds: [B:135:0x0304, B:63:0x00ed] A[DONT_GENERATE, DONT_INLINE]
      0x0308: PHI (r7v2 int) = (r7v1 int), (r7v11 int) binds: [B:135:0x0304, B:63:0x00ed] A[DONT_GENERATE, DONT_INLINE]
      0x0308: PHI (r9v3 java.util.List<java.lang.String>) = (r9v33 java.util.List<java.lang.String>), (r9v34 java.util.List<java.lang.String>) binds: [B:135:0x0304, B:63:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x030e A[PHI: r6 r7 r9 r20
      0x030e: PHI (r6v2 int) = (r6v1 int), (r6v10 int) binds: [B:138:0x030a, B:66:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x030e: PHI (r7v3 int) = (r7v2 int), (r7v10 int) binds: [B:138:0x030a, B:66:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x030e: PHI (r9v4 java.util.List<java.lang.String>) = (r9v31 java.util.List<java.lang.String>), (r9v32 java.util.List<java.lang.String>) binds: [B:138:0x030a, B:66:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x030e: PHI (r20v1 boolean) = (r20v0 boolean), (r20v9 boolean) binds: [B:138:0x030a, B:66:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0314 A[PHI: r6 r7 r9 r20 r22
      0x0314: PHI (r6v3 int) = (r6v2 int), (r6v9 int) binds: [B:141:0x0310, B:69:0x0105] A[DONT_GENERATE, DONT_INLINE]
      0x0314: PHI (r7v4 int) = (r7v3 int), (r7v9 int) binds: [B:141:0x0310, B:69:0x0105] A[DONT_GENERATE, DONT_INLINE]
      0x0314: PHI (r9v5 java.util.List<java.lang.String>) = (r9v29 java.util.List<java.lang.String>), (r9v30 java.util.List<java.lang.String>) binds: [B:141:0x0310, B:69:0x0105] A[DONT_GENERATE, DONT_INLINE]
      0x0314: PHI (r20v2 boolean) = (r20v1 boolean), (r20v8 boolean) binds: [B:141:0x0310, B:69:0x0105] A[DONT_GENERATE, DONT_INLINE]
      0x0314: PHI (r22v1 boolean) = (r22v0 boolean), (r22v5 boolean) binds: [B:141:0x0310, B:69:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0319 A[PHI: r5 r6 r7 r9 r20 r22
      0x0319: PHI (r5v1 byte) = (r5v0 byte), (r5v4 byte) binds: [B:144:0x0315, B:72:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0319: PHI (r6v4 int) = (r6v3 int), (r6v8 int) binds: [B:144:0x0315, B:72:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0319: PHI (r7v5 int) = (r7v4 int), (r7v8 int) binds: [B:144:0x0315, B:72:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0319: PHI (r9v6 java.util.List<java.lang.String>) = (r9v27 java.util.List<java.lang.String>), (r9v28 java.util.List<java.lang.String>) binds: [B:144:0x0315, B:72:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0319: PHI (r20v3 boolean) = (r20v2 boolean), (r20v7 boolean) binds: [B:144:0x0315, B:72:0x0111] A[DONT_GENERATE, DONT_INLINE]
      0x0319: PHI (r22v2 boolean) = (r22v1 boolean), (r22v4 boolean) binds: [B:144:0x0315, B:72:0x0111] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ac A[PHI: r19
      0x00ac: PHI (r19v2 boolean) = (r19v5 boolean), (r19v6 boolean), (r19v0 boolean) binds: [B:34:0x006e, B:32:0x0066, B:27:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b7 A[PHI: r14
      0x00b7: PHI (r14v1 int) = (r14v0 int), (r14v3 int), (r14v3 int) binds: [B:49:0x00b4, B:22:0x004a, B:24:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0161  */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.bytedance.timon.log.TimonLogLifecycleService$init$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v47, types: [T, X.0iLQ, X.0iPJ] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.util.ArrayList] */
    @Override // com.bytedance.timonbase.ITMLifecycleService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(int r42, java.lang.String r43, kotlin.jvm.functions.Function0<java.lang.String> r44, final android.app.Application r45, final X.C1243510iM6 r46) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.log.TimonLogLifecycleService.LJIIJJI(int, java.lang.String, kotlin.jvm.functions.Function0, android.app.Application, X.0iM6):void");
    }
}

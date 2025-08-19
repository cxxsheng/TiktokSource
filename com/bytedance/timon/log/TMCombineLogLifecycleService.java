package com.bytedance.timon.log;

import X.C833450Wg0;
import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;

/* loaded from: classes21.dex */
public final class TMCombineLogLifecycleService implements ITMLifecycleService {
    public static volatile TMCombineLogLifecycleService LIZIZ;
    public volatile boolean LIZ;

    public static TMCombineLogLifecycleService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (TMCombineLogLifecycleService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TMCombineLogLifecycleService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final String LIZ() {
        return "timon_combine";
    }

    @Override // com.bytedance.timonbase.ITMLifecycleService
    public final void LJJIFFI() {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075 A[Catch: all -> 0x007a, PHI: r8
      0x0075: PHI (r8v3 boolean) = (r8v1 boolean), (r8v4 boolean) binds: [B:20:0x004b, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x007a, blocks: (B:19:0x0045, B:21:0x004d, B:22:0x005c, B:24:0x0062, B:25:0x0075), top: B:61:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    @Override // com.bytedance.timonbase.ITMLifecycleService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(int r15, java.lang.String r16, kotlin.jvm.functions.Function0<java.lang.String> r17, android.app.Application r18, X.C1243510iM6 r19) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.log.TMCombineLogLifecycleService.LJIIJJI(int, java.lang.String, kotlin.jvm.functions.Function0, android.app.Application, X.0iM6):void");
    }
}

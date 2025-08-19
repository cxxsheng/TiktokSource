package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.mask;

import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.IAntiAddictionMaskService;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.ab.UserMaskStyleOptExperiment;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsKt;

/* loaded from: classes22.dex */
public final class AntiAddictionMaskServiceImpl implements IAntiAddictionMaskService {
    public static volatile AntiAddictionMaskServiceImpl LIZ;

    public static AntiAddictionMaskServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AntiAddictionMaskServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AntiAddictionMaskServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.IAntiAddictionMaskService
    public final boolean isUserMaskV2Style(int i) {
        boolean z;
        Lazy lazy = UserMaskStyleOptExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((z || ((Number) lazy.getValue()).intValue() == 2) && SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 4, 5, 16}).contains(Integer.valueOf(i))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0061 A[PHI: r4
      0x0061: PHI (r4v6 java.lang.String) = (r4v0 java.lang.String), (r4v7 java.lang.String) binds: [B:30:0x005f, B:28:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[PHI: r4
      0x0069: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String), (r4v6 java.lang.String) binds: [B:30:0x005f, B:32:0x0063, B:34:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.IAntiAddictionMaskService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1321880kOV LIZ(com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.user.UserMaskScene r23, android.content.Context r24, androidx.lifecycle.LifecycleOwner r25, X.C2160908Rw r26, java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.mask.AntiAddictionMaskServiceImpl.LIZ(com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.user.UserMaskScene, android.content.Context, androidx.lifecycle.LifecycleOwner, X.08Rw, java.lang.Object):X.0kOV");
    }
}

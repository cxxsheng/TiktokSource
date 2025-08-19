package com.ss.aweme.paas;

/* loaded from: classes12.dex */
public final class APDouyinTarget implements IAwemePaasTarget {
    public static volatile APDouyinTarget LIZ;

    public static APDouyinTarget LIZIZ() {
        if (LIZ == null) {
            synchronized (APDouyinTarget.class) {
                if (LIZ == null) {
                    LIZ = new APDouyinTarget();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.aweme.paas.IAwemePaasTarget
    public final void LIZ() {
    }
}

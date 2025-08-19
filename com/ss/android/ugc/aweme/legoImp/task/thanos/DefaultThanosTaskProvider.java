package com.ss.android.ugc.aweme.legoImp.task.thanos;

/* loaded from: classes12.dex */
public final class DefaultThanosTaskProvider implements ThanosTaskProvider {
    public static volatile DefaultThanosTaskProvider LIZ;

    public static DefaultThanosTaskProvider LIZJ() {
        if (LIZ == null) {
            synchronized (DefaultThanosTaskProvider.class) {
                if (LIZ == null) {
                    LIZ = new DefaultThanosTaskProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.thanos.ThanosTaskProvider
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.legoImp.task.thanos.ThanosTaskProvider
    public final void LIZIZ() {
    }
}

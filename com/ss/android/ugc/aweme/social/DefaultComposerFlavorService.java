package com.ss.android.ugc.aweme.social;

/* loaded from: classes12.dex */
public final class DefaultComposerFlavorService implements IComposerFlavorService {
    public static volatile DefaultComposerFlavorService LIZ;

    public static DefaultComposerFlavorService LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultComposerFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultComposerFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.IComposerFlavorService
    public final void LIZ() {
    }
}

package com.ss.android.ugc.aweme.platform.collect.imp.music;

import X.C1341010ktM;

/* loaded from: classes22.dex */
public final class MusicCardClientBuilderServiceImpl implements IMusicCardCollectService {
    public static volatile MusicCardClientBuilderServiceImpl LIZ;

    public static MusicCardClientBuilderServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MusicCardClientBuilderServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MusicCardClientBuilderServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.imp.music.IMusicCardCollectService
    public final C1341010ktM LIZ() {
        return new C1341010ktM();
    }
}

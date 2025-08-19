package com.ss.android.ugc.aweme.music.service;

import X.C2259911DQs;
import com.ss.android.ugc.aweme.music.expect.IMusicProviderConfig;
import com.ss.android.ugc.music_legacy.MusicProviderConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MusicProviderConfigImpl implements IMusicProviderConfig {
    public static volatile MusicProviderConfigImpl LIZ;

    public static MusicProviderConfigImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (MusicProviderConfigImpl.class) {
                if (LIZ == null) {
                    LIZ = new MusicProviderConfigImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.expect.IMusicProviderConfig
    public final String LIZ() {
        MusicProviderConfig.LIZ.getClass();
        return MusicProviderConfig.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.music.expect.IMusicProviderConfig
    public final String LIZJ(String str) {
        MusicProviderConfig.LIZ.getClass();
        return MusicProviderConfig.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.music.expect.IMusicProviderConfig
    public final boolean LIZIZ(String key, String str, String str2) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C2259911DQs.LIZIZ(key, str, str2, "play");
    }
}

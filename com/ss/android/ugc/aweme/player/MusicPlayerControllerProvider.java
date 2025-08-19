package com.ss.android.ugc.aweme.player;

import X.C2194391Ani;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.miniluna.util.lunaactivitytracker.MiniLunaSceneTracker;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlayerControllerProvider implements IMusicPlayerControllerProvider {
    public static MusicPlayerControllerProvider LIZJ() {
        return new MusicPlayerControllerProvider();
    }

    public static IMusicPlayerControllerProvider LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicPlayerControllerProvider.class, false);
        if (serviceFromMap != null) {
            return (IMusicPlayerControllerProvider) serviceFromMap;
        }
        return new MusicPlayerControllerProvider();
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerControllerProvider
    public final void removeMiniLunaPlayerTracker(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        MiniLunaSceneTracker.LIZIZ.getValue().LIZ(any.hashCode());
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerControllerProvider
    public final void addMiniLunaPlayerTracker(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        MiniLunaSceneTracker value = MiniLunaSceneTracker.LIZIZ.getValue();
        int iHashCode = any.hashCode();
        synchronized (value) {
            ((Set) value.LIZ.getValue()).add(Integer.valueOf(iHashCode));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.IMusicPlayerControllerProvider
    public final C2194391Ani LIZ(String namespace, boolean z, DspParam dspParam) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        return new C2194391Ani(namespace, z, dspParam);
    }
}

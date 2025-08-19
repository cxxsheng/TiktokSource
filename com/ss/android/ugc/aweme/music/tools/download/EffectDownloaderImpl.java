package com.ss.android.ugc.aweme.music.tools.download;

import X.C1343630kxa;
import android.content.Context;
import com.ss.android.ugc.aweme.bridge.IMusicDownloaderService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class EffectDownloaderImpl implements IMusicDownloaderService {
    public static volatile EffectDownloaderImpl LIZ;

    public static EffectDownloaderImpl LIZJ() {
        if (LIZ == null) {
            synchronized (EffectDownloaderImpl.class) {
                if (LIZ == null) {
                    LIZ = new EffectDownloaderImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.bridge.IMusicDownloaderService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.bridge.IMusicDownloaderService
    public final C1343630kxa LIZ(Context context, String str, MusicModel musicModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1343630kxa(context, str, musicModel);
    }
}

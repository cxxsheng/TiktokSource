package com.ss.android.ugc.pendant_base.playlet_video.service;

import android.content.Context;
import com.ss.android.ugc.pendant.new_pendant_frame.playlet_video.IPlayletVideoPendantService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayletVideoPendantServiceDefaultImpl implements IPlayletVideoPendantService {
    public static volatile PlayletVideoPendantServiceDefaultImpl LIZ;

    public static PlayletVideoPendantServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (PlayletVideoPendantServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new PlayletVideoPendantServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.playlet_video.IPlayletVideoPendantService
    public final void registerPlayletVideoPendant(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

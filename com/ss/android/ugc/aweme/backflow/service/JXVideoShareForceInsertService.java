package com.ss.android.ugc.aweme.backflow.service;

import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLLocalForceInsertExp;

/* loaded from: classes20.dex */
public final class JXVideoShareForceInsertService implements IVideoShareForceInsertService {
    @Override // com.ss.android.ugc.aweme.backflow.service.IVideoShareForceInsertService
    public boolean needForceInsertAfterPlay(String str) {
        MLLocalForceInsertExp.LIZ.getClass();
        if (MLLocalForceInsertExp.LIZ() && MLLocalForceInsertExp.LIZIZ(str, null)) {
            return true;
        }
        return false;
    }
}

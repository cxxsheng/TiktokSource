package com.ss.android.ugc.aweme.shortvideo.model;

import X.C0G80;
import X.C1008460cEz;
import com.ss.android.ugc.aweme.shortvideo.api.MusicChoicesApi;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public class MusicListModel extends C0G80<MusicList> {
    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        return true;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.shortvideo.model.MusicListModel.1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return MusicChoicesApi.LIZ();
            }
        }, 0);
        return true;
    }
}

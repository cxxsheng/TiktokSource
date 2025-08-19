package com.ss.android.ugc.aweme.horizon.music;

import X.C0LW9;
import X.C114S;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* loaded from: classes33.dex */
public interface MusicBeatsApi {
    public static final C114S LIZ = C114S.LIZ;

    @GET
    Observable<C0LW9> getMusicBeats(@Url String str);
}

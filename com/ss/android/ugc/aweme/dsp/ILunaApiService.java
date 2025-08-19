package com.ss.android.ugc.aweme.dsp;

import com.ss.android.ugc.aweme.miniluna.idl.artist.ArtistTrackResponse;
import com.ss.android.ugc.aweme.miniluna.idl.listenlater.AddSongToListenLaterResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes36.dex */
public interface ILunaApiService {
    Observable<AddSongToListenLaterResponse> LIZ(List<String> list);

    Observable<Boolean> LIZIZ(boolean z, NetMedia netMedia, String str);

    ArtistTrackResponse LIZJ(Integer num, Integer num2, String str, String str2);
}

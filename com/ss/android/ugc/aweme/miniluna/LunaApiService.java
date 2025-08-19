package com.ss.android.ugc.aweme.miniluna;

import X.C2198121Atj;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.dsp.ILunaApiService;
import com.ss.android.ugc.aweme.miniluna.api.IMusicLunaApi;
import com.ss.android.ugc.aweme.miniluna.idl.artist.ArtistTrackResponse;
import com.ss.android.ugc.aweme.miniluna.idl.listenlater.AddSongToListenLaterResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS96S1000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LunaApiService implements ILunaApiService {
    public static LunaApiService LJ() {
        return new LunaApiService();
    }

    public static ILunaApiService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILunaApiService.class, false);
        if (serviceFromMap != null) {
            return (ILunaApiService) serviceFromMap;
        }
        return new LunaApiService();
    }

    @Override // com.ss.android.ugc.aweme.dsp.ILunaApiService
    public final Observable<AddSongToListenLaterResponse> LIZ(List<String> trackIdList) {
        Intrinsics.checkNotNullParameter(trackIdList, "trackIdList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(trackIdList, 10));
        Iterator<T> it = trackIdList.iterator();
        while (it.hasNext()) {
            arrayList.add(new NetMedia((String) it.next(), NetMediaType.TRACK));
        }
        IMusicLunaApi.MediaParam mediaParam = new IMusicLunaApi.MediaParam(arrayList);
        IMusicLunaApi iMusicLunaApi = C2198121Atj.LIZ;
        return C2198121Atj.LIZ.appendListenLater(mediaParam);
    }

    @Override // com.ss.android.ugc.aweme.dsp.ILunaApiService
    public final Observable<Boolean> LIZIZ(boolean z, NetMedia media, String str) {
        Intrinsics.checkNotNullParameter(media, "media");
        IMusicLunaApi.MediaParam mediaParam = new IMusicLunaApi.MediaParam(CollectionsKt__CollectionsJVMKt.listOf(media));
        if (z) {
            Observable map = C2198121Atj.LIZ.collectMedia(mediaParam).doOnNext(new AConsumerS133S0100000_46((Function1) new ALambdaS96S1000000_46(str, 15), 79)).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(189), 21));
            Intrinsics.checkNotNull(map);
            return map;
        }
        Observable map2 = C2198121Atj.LIZ.deleteCollectedMedia(mediaParam).doOnNext(new AConsumerS133S0100000_46((Function1) new ALambdaS96S1000000_46(str, 16), 79)).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(BuildConfig.VERSION_CODE), 21));
        Intrinsics.checkNotNull(map2);
        return map2;
    }

    @Override // com.ss.android.ugc.aweme.dsp.ILunaApiService
    public final ArtistTrackResponse LIZJ(Integer num, Integer num2, String artistId, String str) {
        Intrinsics.checkNotNullParameter(artistId, "artistId");
        IMusicLunaApi iMusicLunaApi = C2198121Atj.LIZ;
        return C2198121Atj.LIZ.getArtistTracks(artistId, str, num, num2).get();
    }
}

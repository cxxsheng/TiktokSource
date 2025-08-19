package com.ss.android.ugc.aweme.longervideo.landscape.utils;

import X.AnonymousClass0944;
import Y.AConsumerS92S0100000_4;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.ml.video.api.LongVideoApi;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoMetaContainer {
    public static final /* synthetic */ int LIZ = 0;

    public static Disposable LIZ(LandscapeFeedItem landscapeFeedItem, int i, Function1 onSuccess, final Function1 onFailed) {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        String aid;
        String str2;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.albumId) != null) {
            LongVideoApi longVideoApi = LongVideoApi.LIZ;
            LongVideoApi.Api apiLIZ = LongVideoApi.LIZ();
            Aweme aweme2 = landscapeFeedItem.getAweme();
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            Aweme aweme3 = landscapeFeedItem.getAweme();
            if (aweme3 == null || (lVideoBriefStruct2 = aweme3.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) == null || (str2 = episodeInfoStructNew.episodeId) == null) {
                str2 = "";
            }
            return apiLIZ.queryLVideoMeta(str, aid, str2, 0, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS477S0200000_4(onSuccess, (Function1<? super AnonymousClass0944, Unit>) landscapeFeedItem, (LandscapeFeedItem) 83), 24), new AConsumerS92S0100000_4((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.utils.LongVideoMetaContainer$requestEpisodeData$disposable$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    Function1<Throwable, Unit> function1 = onFailed;
                    Intrinsics.checkNotNull(th2);
                    function1.invoke(th2);
                    return Unit.INSTANCE;
                }
            }, 24));
        }
        return null;
    }
}

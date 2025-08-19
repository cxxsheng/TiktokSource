package com.ss.android.ugc.aweme.ml.video.utils;

import X.C092P;
import X.C1695730u7U;
import Y.AConsumerS92S0100000_4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.api.LongVideoApi;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoEpisodePreloadUtil {
    @JvmStatic
    public static final void LIZ(Aweme aweme, List<EpisodeInfoStructNew> list, LVideoBriefStruct lVideoBriefStruct) {
        Object next;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str;
        String str2;
        AlbumInfoStruct albumInfoStruct;
        String str3;
        String strRelease;
        String strRelease2;
        if (list == null || lVideoBriefStruct == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(C1695730u7U.LJIJJLI(aweme), ((EpisodeInfoStructNew) next).episodeId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) list, next);
        if (iIndexOf >= 0 && iIndexOf < list.size() - 1 && (str = (episodeInfoStructNew = list.get(iIndexOf + 1)).episodeId) != null && C092P.LIZLLL(str) == null && (str2 = episodeInfoStructNew.episodeId) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str3 = albumInfoStruct.albumId) != null) {
            int i = episodeInfoStructNew.rank;
            LongVideoApi longVideoApi = LongVideoApi.LIZ;
            LongVideoApi.Api apiLIZ = LongVideoApi.LIZ();
            int i2 = i - 1;
            if (iIndexOf >= list.size() - 1) {
                strRelease = "";
            } else {
                strRelease = "";
                int i3 = 0;
                for (Object obj : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    EpisodeInfoStructNew episodeInfoStructNew2 = (EpisodeInfoStructNew) obj;
                    if (i3 > iIndexOf && i3 <= iIndexOf + 5) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        if (strRelease.length() > 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(',');
                            String str4 = episodeInfoStructNew2.awemeId;
                            if (str4 == null) {
                                str4 = "";
                            }
                            sb2.append(str4);
                            strRelease2 = StringBuilderCache.release(sb2);
                        } else {
                            strRelease2 = episodeInfoStructNew2.awemeId;
                            if (strRelease2 == null) {
                                strRelease2 = "";
                            }
                        }
                        sb.append(strRelease2);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    i3 = i4;
                }
            }
            apiLIZ.queryLVideo(str3, str2, i2, 5, 1, "", "", strRelease, false, "", "", "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(447), 29), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(448), 29));
        }
    }
}

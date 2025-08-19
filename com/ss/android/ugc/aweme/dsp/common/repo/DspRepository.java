package com.ss.android.ugc.aweme.dsp.common.repo;

import X.C19883912kE;
import X.C2186041AaF;
import X.C2190651Ahg;
import X.C2190801Ahv;
import X.C2198121Atj;
import X.C559401zx;
import Y.AFunctionS477S0100000_46;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.dsp.common.api.IMusicDspApi;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.playlist.action.PlayListMusicActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.miniluna.api.IMusicLunaApi;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspRepository {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LJFF(String str) {
        return C19883912kE.LIZ.getMixedSongList(str, 10, 0L, 10, 0L, 4);
    }

    public static Observable LJ(String playlistId, boolean z) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        C2190801Ahv.LIZ("删除歌单", z);
        if (z) {
            return C2198121Atj.LIZ.deletePlaylist(CollectionsKt__CollectionsJVMKt.listOf(playlistId));
        }
        IMusicDspApi iMusicDspApi = C19883912kE.LIZ;
        String json = GsonProtectorUtils.toJson(new Gson(), CollectionsKt__CollectionsJVMKt.listOf(playlistId));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return iMusicDspApi.delPlaylist(json);
    }

    public static Observable LIZJ(int i, String word, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(word, "word");
        C2190801Ahv.LIZ("敏感词检查", z);
        if (z) {
            IMusicLunaApi iMusicLunaApi = C2198121Atj.LIZ;
            if (i == 0) {
                str = "name";
            } else {
                str = "desc";
            }
            Observable<R> map = iMusicLunaApi.checkSensitiveWord(word, str).map(new AFunctionS477S0100000_46(AFLambdaS365S0000000_12.get$arr$(239), 5));
            Intrinsics.checkNotNull(map);
            return map;
        }
        return C19883912kE.LIZ.checkDirtyWord(word);
    }

    public static Observable LIZLLL(int i, String playlistId, boolean z) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        if (z) {
            IMusicLunaApi.PlaylistsParam playlistsParam = new IMusicLunaApi.PlaylistsParam(CollectionsKt__CollectionsJVMKt.listOf(playlistId));
            if (i == CollectStatus.COLLECTED.getStatusValue()) {
                C2190801Ahv.LIZ("歌单收藏", z);
                return C2198121Atj.LIZ.collectPlaylists(playlistsParam);
            }
            C2190801Ahv.LIZ("歌单取消收藏", z);
            return C2198121Atj.LIZ.deleteCollectPlaylists(playlistsParam);
        }
        C2190801Ahv.LIZ("歌单收藏 or 取消收藏", z);
        return C19883912kE.LIZ.collectPlaylist(playlistId, i);
    }

    public static Observable LJIIL(String playlistId, List dataList, boolean z) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        C2190801Ahv.LIZ("歌单歌曲排序", z);
        if (z) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
            Iterator it = dataList.iterator();
            while (it.hasNext()) {
                C2190651Ahg c2190651Ahg = (C2190651Ahg) it.next();
                arrayList.add(new NetMedia(c2190651Ahg.LIZJ, c2190651Ahg.LJFF));
            }
            Observable<R> map = C2198121Atj.LIZ.updatePlaylistSort(new IMusicLunaApi.UpdatePlaylistSortRequest(playlistId, arrayList)).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(117), 5));
            Intrinsics.checkNotNull(map);
            return map;
        }
        IMusicDspApi iMusicDspApi = C19883912kE.LIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
        Iterator it2 = dataList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C2190651Ahg) it2.next()).LIZJ);
        }
        return iMusicDspApi.sortMusic(playlistId, C559401zx.LIZIZ(arrayList2));
    }

    public static Observable LJIIJJI(String query, String searchId, long j, boolean z, String str) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        C2190801Ahv.LIZ("搜索歌曲拉取", z);
        if (z) {
            Observable<R> map = C2198121Atj.LIZ.getSearchResponse(query, String.valueOf(j), searchId, "input", "", "").map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(116), 5));
            Intrinsics.checkNotNull(map);
            return map;
        }
        return C19883912kE.LIZ.searchPlaylist(query, (int) j, 1, searchId, "input", str);
    }

    public static Observable LIZIZ(String playlistId, PlayListMusicActionEnum action, List dataList, int i, boolean z) {
        Observable map;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        if (z) {
            if (action == PlayListMusicActionEnum.Add) {
                C2190801Ahv.LIZ("添加歌曲", z);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
                Iterator it = dataList.iterator();
                while (it.hasNext()) {
                    DspMusicItemStruct dspMusicItemStruct = (DspMusicItemStruct) it.next();
                    String musicId = dspMusicItemStruct.getMusicId();
                    if (musicId == null) {
                        musicId = "";
                    }
                    arrayList.add(new NetMedia(musicId, dspMusicItemStruct.getMediaType()));
                }
                map = C2198121Atj.LIZ.addMediaToPlaylist(new IMusicLunaApi.AppMediaToPlaylistRequest(playlistId, arrayList)).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(arrayList, (List<C2186041AaF>) 237), 5));
            } else {
                C2190801Ahv.LIZ("移除歌曲", z);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
                Iterator it2 = dataList.iterator();
                while (it2.hasNext()) {
                    DspMusicItemStruct dspMusicItemStruct2 = (DspMusicItemStruct) it2.next();
                    String musicId2 = dspMusicItemStruct2.getMusicId();
                    if (musicId2 == null) {
                        musicId2 = "";
                    }
                    arrayList2.add(new NetMedia(musicId2, dspMusicItemStruct2.getMediaType()));
                }
                map = C2198121Atj.LIZ.deleteMediaFromPlaylist(new IMusicLunaApi.DeleteMediaFromPlaylistRequest(playlistId, arrayList2)).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(113), 5));
            }
            Intrinsics.checkNotNull(map);
            return map;
        }
        C2190801Ahv.LIZ("添加 or 删除歌曲", z);
        IMusicDspApi iMusicDspApi = C19883912kE.LIZ;
        int value = action.getValue();
        String json = GsonProtectorUtils.toJson(new Gson(), dataList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return iMusicDspApi.aodMusic(playlistId, value, json, i);
    }

    public static Observable LJIIIIZZ(int i, int i2, String str, boolean z, int i3, int i4) {
        int i5 = i3;
        String str2 = str;
        int i6 = i2;
        int i7 = i;
        boolean z2 = false;
        if ((i4 & 1) != 0) {
            i7 = 0;
        }
        if ((i4 & 2) != 0) {
            i6 = 50;
        }
        if ((i4 & 4) != 0) {
            str2 = "";
        }
        if ((i4 & 8) == 0) {
            z2 = z;
        }
        if ((i4 & 16) != 0) {
            i5 = 10;
        }
        return C19883912kE.LIZ.collectRecommend(i7, i6, str2, z2, i5);
    }

    public static Observable LJI(int i, long j, boolean z, int i2, String str, String str2) {
        C2190801Ahv.LIZ("收藏歌曲列表", z);
        if (z) {
            Observable<R> map = C2198121Atj.LIZ.getPlaylistDetail(new IMusicLunaApi.GetPlaylistDetailRequest(null, String.valueOf(j), Integer.valueOf(i), true, str, 1, false, null, 0, null)).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(114), 5));
            Intrinsics.checkNotNull(map);
            return map;
        }
        return C19883912kE.LIZ.getMusicCollectList((int) j, i, i2, str, str2);
    }

    public static Observable LJIIIZ(boolean z, long j, String playlistId, boolean z2, int i, int i2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        C2190801Ahv.LIZ("歌单详情", z2);
        if (z2) {
            IMusicLunaApi iMusicLunaApi = C2198121Atj.LIZ;
            String strValueOf = String.valueOf(j);
            Integer numValueOf = Integer.valueOf(i);
            if (!z) {
                z3 = true;
            } else {
                z3 = false;
            }
            Observable<R> map = iMusicLunaApi.getPlaylistDetail(new IMusicLunaApi.GetPlaylistDetailRequest(playlistId, strValueOf, numValueOf, z3, null, null, false, null, 0, null)).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(115), 5));
            Intrinsics.checkNotNull(map);
            return map;
        }
        return C19883912kE.LIZ.getPlaylistDetail(playlistId, j, i, z, i2);
    }

    public static Observable LJIILIIL(String playlistId, String str, String str2, String str3, Integer num, boolean z) {
        Boolean boolValueOf;
        boolean z2;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        C2190801Ahv.LIZ("歌单信息更新", z);
        if (z) {
            if (num != null) {
                if (num.intValue() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf = Boolean.valueOf(z2);
            } else {
                boolValueOf = null;
            }
            Observable<R> map = C2198121Atj.LIZ.updatePlaylistInfo(playlistId, str, str2, boolValueOf, str3).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(118), 5));
            Intrinsics.checkNotNull(map);
            return map;
        }
        return C19883912kE.LIZ.updatePlaylist(playlistId, str, str2, str3, num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.miniluna.api.IMusicLunaApi] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    public static Observable LIZ(String title, int i, List list, String str, String str2, boolean z, int i2) {
        ?? EmptyList;
        String str3 = str2;
        String str4 = str;
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        if ((i2 & 32) != 0) {
            str3 = null;
        }
        boolean z2 = false;
        if ((i2 & 64) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(title, "title");
        C2190801Ahv.LIZ("创建歌单", z);
        if (z) {
            if (list != null) {
                EmptyList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String musicId = ((DspMusicItemStruct) it.next()).getMusicId();
                    if (musicId != null) {
                        EmptyList.add(musicId);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ?? r0 = C2198121Atj.LIZ;
            if (i == 0) {
                z2 = true;
            }
            Observable map = r0.createPlaylist(title, z2, EmptyList).map(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(112), 5));
            Intrinsics.checkNotNull(map);
            return map;
        }
        IMusicDspApi iMusicDspApi = C19883912kE.LIZ;
        String json = GsonProtectorUtils.toJson(new Gson(), list);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return iMusicDspApi.addPlaylist(title, i, null, json, str4, str3);
    }
}

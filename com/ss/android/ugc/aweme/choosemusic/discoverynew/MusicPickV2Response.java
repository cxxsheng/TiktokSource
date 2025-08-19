package com.ss.android.ugc.aweme.choosemusic.discoverynew;

import X.C2259151DNu;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.Banner;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MusicPickV2Response extends BaseResponse {

    @SerializedName("banner_list")
    public final List<Banner> a;

    @SerializedName("collection_list")
    public final List<C2259151DNu> b;

    @SerializedName("collection_cursor")
    public final String c;

    @SerializedName("collection_has_more")
    public final Integer d;

    @SerializedName("luna_playlist_music_list")
    public final List<Music> e;

    @SerializedName("luna_playlist_has_more")
    public final Integer f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicPickV2Response)) {
            return false;
        }
        MusicPickV2Response musicPickV2Response = (MusicPickV2Response) obj;
        return Intrinsics.areEqual(this.a, musicPickV2Response.a) && Intrinsics.areEqual(this.b, musicPickV2Response.b) && Intrinsics.areEqual(this.c, musicPickV2Response.c) && Intrinsics.areEqual(this.d, musicPickV2Response.d) && Intrinsics.areEqual(this.e, musicPickV2Response.e) && Intrinsics.areEqual(this.f, musicPickV2Response.f);
    }

    public final int hashCode() {
        List<Banner> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C2259151DNu> list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        List<Music> list3 = this.e;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num2 = this.f;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicPickV2Response(bannerList=");
        sb.append(this.a);
        sb.append(", collectionList=");
        sb.append(this.b);
        sb.append(", collectionCursor=");
        sb.append(this.c);
        sb.append(", collectionHasMore=");
        sb.append(this.d);
        sb.append(", lunaPlaylistMusicList=");
        sb.append(this.e);
        sb.append(", lunaPlaylistHasMore=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.c;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final List<C2259151DNu> LJJLIIJ() {
        return this.b;
    }

    public final Integer LJJLJ() {
        return this.f;
    }

    public final List<Music> LJJLJLI() {
        return this.e;
    }

    public final List<Banner> getBannerList() {
        return this.a;
    }

    public MusicPickV2Response() {
        this(null, null, null, null, null, null);
    }

    public MusicPickV2Response(List<? extends Banner> list) {
        this(list, null, null, null, null, null);
    }

    public MusicPickV2Response(List<? extends Banner> list, List<? extends C2259151DNu> list2) {
        this(list, list2, null, null, null, null);
    }

    public MusicPickV2Response(List<? extends Banner> list, List<? extends C2259151DNu> list2, String str) {
        this(list, list2, str, null, null, null);
    }

    public MusicPickV2Response(List<? extends Banner> list, List<? extends C2259151DNu> list2, String str, Integer num) {
        this(list, list2, str, num, null, null);
    }

    public MusicPickV2Response(List<? extends Banner> list, List<? extends C2259151DNu> list2, String str, Integer num, List<? extends Music> list3) {
        this(list, list2, str, num, list3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MusicPickV2Response(List<? extends Banner> list, List<? extends C2259151DNu> list2, String str, Integer num, List<? extends Music> list3, Integer num2) {
        this.a = list;
        this.b = list2;
        this.c = str;
        this.d = num;
        this.e = list3;
        this.f = num2;
    }
}

package com.bytedance.android.livesdk.message.model;

import android.graphics.Rect;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MusicPanel {
    public final KtvMusic LIZ;
    public int LIZIZ;
    public final boolean LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public final MusicPanelSource LJFF;
    public String LJI;
    public boolean LJII;
    public final Map<Integer, Integer> LJIIIIZZ;
    public final Map<String, Object> LJIIIZ;
    public int LJIIJ;
    public String LJIIJJI;
    public final String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public int LJIIZILJ;
    public final boolean LJIJ;
    public boolean LJIJI;
    public Rect LJIJJ;
    public long LJIJJLI;
    public Integer LJIL;
    public String LJJ;
    public String LJJI;
    public Boolean LJJIFFI;
    public HashMap<String, IImageModel> LJJII;
    public RealTimeChorusInfo LJJIII;
    public boolean LJJIIJ;

    public enum MusicPanelSource {
        KSONG,
        INTERACTIVE_SONG,
        KTV
    }

    /* loaded from: classes8.dex */
    public enum Track {
        ALL_SUPPORT,
        ORIGIN_ONLY,
        ACCOMPANIMENT_ONLY,
        NONE
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public MusicPanel() {
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        this(null, 0, objArr, 0 == true ? 1 : 0, objArr2, objArr3, objArr4, 536870911);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicPanel)) {
            return false;
        }
        MusicPanel musicPanel = (MusicPanel) obj;
        return Intrinsics.areEqual(this.LIZ, musicPanel.LIZ) && this.LIZIZ == musicPanel.LIZIZ && this.LIZJ == musicPanel.LIZJ && Intrinsics.areEqual(this.LIZLLL, musicPanel.LIZLLL) && this.LJ == musicPanel.LJ && this.LJFF == musicPanel.LJFF && Intrinsics.areEqual(this.LJI, musicPanel.LJI) && this.LJII == musicPanel.LJII && Intrinsics.areEqual(this.LJIIIIZZ, musicPanel.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, musicPanel.LJIIIZ) && this.LJIIJ == musicPanel.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, musicPanel.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, musicPanel.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, musicPanel.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, musicPanel.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, musicPanel.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, musicPanel.LJIILLIIL) && this.LJIIZILJ == musicPanel.LJIIZILJ && this.LJIJ == musicPanel.LJIJ && this.LJIJI == musicPanel.LJIJI && Intrinsics.areEqual(this.LJIJJ, musicPanel.LJIJJ) && this.LJIJJLI == musicPanel.LJIJJLI && Intrinsics.areEqual(this.LJIL, musicPanel.LJIL) && Intrinsics.areEqual(this.LJJ, musicPanel.LJJ) && Intrinsics.areEqual(this.LJJI, musicPanel.LJJI) && Intrinsics.areEqual(this.LJJIFFI, musicPanel.LJJIFFI) && Intrinsics.areEqual(this.LJJII, musicPanel.LJJII) && Intrinsics.areEqual(this.LJJIII, musicPanel.LJJIII) && this.LJJIIJ == musicPanel.LJJIIJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        Map<String, Object> map = this.LJIIIZ;
        int iHashCode3 = (((((((((((((((((((((((iHashCode2 + (map == null ? 0 : map.hashCode())) * 31) + this.LJIIJ) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL.hashCode()) * 31) + this.LJIIZILJ) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + this.LJIJJ.hashCode()) * 31;
        long j = this.LJIJJLI;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LJIL;
        int iHashCode4 = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJJI;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJJIFFI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        HashMap<String, IImageModel> map2 = this.LJJII;
        int iHashCode8 = (iHashCode7 + (map2 == null ? 0 : map2.hashCode())) * 31;
        RealTimeChorusInfo realTimeChorusInfo = this.LJJIII;
        return ((iHashCode8 + (realTimeChorusInfo != null ? realTimeChorusInfo.hashCode() : 0)) * 31) + (this.LJJIIJ ? 1231 : 1237);
    }

    public final String getAccompanimentTrackLocalPath() {
        return this.LJIILJJIL;
    }

    public final boolean getDummyFooter() {
        return this.LJIJI;
    }

    public final Map<String, Object> getExtra() {
        return this.LJIIIZ;
    }

    public final String getFromRequestType() {
        return this.LIZLLL;
    }

    public final String getFullTrackLocalPath() {
        return this.LJIILIIL;
    }

    public final String getLrcLocalPath() {
        return this.LJIIJJI;
    }

    public final String getMidiLocalPath() {
        return this.LJIILL;
    }

    public final HashMap<String, IImageModel> getMultiChorusInfo() {
        return this.LJJII;
    }

    public final boolean getMultiChorusJoined() {
        return this.LJJIIJ;
    }

    public final KtvMusic getMusic() {
        return this.LIZ;
    }

    public final String getOrderFrom() {
        return this.LJI;
    }

    public final int getProgress() {
        return this.LJIIZILJ;
    }

    public final Map<Integer, Integer> getProgressRecorder() {
        return this.LJIIIIZZ;
    }

    public final RealTimeChorusInfo getRealTimeChorusInfo() {
        return this.LJJIII;
    }

    public final Rect getRectForVisible() {
        return this.LJIJJ;
    }

    public final String getSearchId() {
        return this.LJJ;
    }

    public final Integer getSearchIndex() {
        return this.LJIL;
    }

    public final String getSearchRequestId() {
        return this.LJJI;
    }

    public final MusicPanelSource getSource() {
        return this.LJFF;
    }

    public final int getState() {
        return this.LIZIZ;
    }

    public final String getVideoLocalPath() {
        return this.LJIILLIIL;
    }

    public final Boolean isFromPlayAll() {
        return this.LJJIFFI;
    }

    public final boolean isInChorus() {
        return this.LJII;
    }

    public final boolean isKtvModeDuringSinging() {
        return this.LJIJ;
    }

    public final boolean isSelfSeeing() {
        return this.LJ;
    }

    public final long getMusicId() {
        return this.LIZ.LJIILIIL();
    }

    public final OrderInfo getOrderInfo() {
        KtvMusic ktvMusic = this.LIZ;
        if (ktvMusic != null) {
            return ktvMusic.LJJI();
        }
        return null;
    }

    public final String getTitle() {
        KtvMusic ktvMusic = this.LIZ;
        if (ktvMusic != null) {
            return ktvMusic.LJIJJ();
        }
        return null;
    }

    public final InteractiveSongUserInfo getTopUser() {
        OrderInfo orderInfoLJJI;
        KtvMusic ktvMusic = this.LIZ;
        if (ktvMusic != null && (orderInfoLJJI = ktvMusic.LJJI()) != null) {
            return orderInfoLJJI.topUser;
        }
        return null;
    }

    public final IImageModel getAvatarImageModel() {
        InteractiveSongUserInfo interactiveSongUserInfo;
        OrderInfo orderInfoLJJI = this.LIZ.LJJI();
        if (orderInfoLJJI != null && (interactiveSongUserInfo = orderInfoLJJI.topUser) != null) {
            return interactiveSongUserInfo.getAvatarThumbFlex();
        }
        return null;
    }

    public final String getTopUserIdString() {
        OrderInfo orderInfoLJJI;
        InteractiveSongUserInfo interactiveSongUserInfo;
        KtvMusic ktvMusic = this.LIZ;
        if (ktvMusic != null && (orderInfoLJJI = ktvMusic.LJJI()) != null && (interactiveSongUserInfo = orderInfoLJJI.topUser) != null) {
            return interactiveSongUserInfo.getIdString();
        }
        return null;
    }

    public final Track getTrack() {
        if (this.LJIILIIL.length() > 0 && this.LJIILJJIL.length() > 0) {
            return Track.ALL_SUPPORT;
        }
        if (this.LJIILIIL.length() > 0) {
            return Track.ORIGIN_ONLY;
        }
        if (this.LJIILJJIL.length() > 0) {
            return Track.ACCOMPANIMENT_ONLY;
        }
        return Track.NONE;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicPanel(id = ");
        sb.append(this.LIZ.LJIILIIL());
        sb.append(" , title = ");
        sb.append(this.LIZ.LJIJJ());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getArtistIdsString() {
        int size;
        StringBuilder sb = new StringBuilder("");
        List<Long> listLIZJ = this.LIZ.LIZJ();
        int i = 0;
        if (listLIZJ != null) {
            size = listLIZJ.size();
        } else {
            size = 0;
        }
        int i2 = size - 1;
        List<Long> listLIZJ2 = this.LIZ.LIZJ();
        if (listLIZJ2 != null) {
            for (Object obj : listLIZJ2) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                sb.append(((Number) obj).longValue());
                if (i < i2) {
                    sb.append("");
                }
                i = i3;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
        return string;
    }

    public final void setDummyFooter(boolean z) {
        this.LJIJI = z;
    }

    public final void setFromPlayAll(Boolean bool) {
        this.LJJIFFI = bool;
    }

    public final void setInChorus(boolean z) {
        this.LJII = z;
    }

    public final void setLastStateModifyTime(long j) {
        this.LJIJJLI = j;
    }

    public final void setMultiChorusJoined(boolean z) {
        this.LJJIIJ = z;
    }

    public final void setOrderFrom(String str) {
        this.LJI = str;
    }

    public final void setProgress(int i) {
        this.LJIIZILJ = i;
    }

    public final void setRealTimeChorusInfo(RealTimeChorusInfo realTimeChorusInfo) {
        this.LJJIII = realTimeChorusInfo;
    }

    public final void setSearchId(String str) {
        this.LJJ = str;
    }

    public final void setSearchIndex(Integer num) {
        this.LJIL = num;
    }

    public final void setSearchRequestId(String str) {
        this.LJJI = str;
    }

    public final void setSelfSeeing(boolean z) {
        this.LJ = z;
    }

    public final void setState(int i) {
        this.LIZIZ = i;
    }

    public final void setAccompanimentTrackLocalPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILJJIL = str;
    }

    public final void setFromRequestType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void setFullTrackLocalPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILIIL = str;
    }

    public final void setLrcLocalPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIJJI = str;
    }

    public final void setMidiLocalPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILL = str;
    }

    public final void setRectForVisible(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.LJIJJ = rect;
    }

    public final void setVideoLocalPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILLIIL = str;
    }

    public static MusicPanel LIZ(MusicPanel musicPanel) {
        KtvMusic music = musicPanel.LIZ;
        int i = musicPanel.LIZIZ;
        boolean z = musicPanel.LIZJ;
        String fromRequestType = musicPanel.LIZLLL;
        boolean z2 = musicPanel.LJ;
        MusicPanelSource source = musicPanel.LJFF;
        String str = musicPanel.LJI;
        boolean z3 = musicPanel.LJII;
        Map<Integer, Integer> progressRecorder = musicPanel.LJIIIIZZ;
        Map<String, Object> map = musicPanel.LJIIIZ;
        int i2 = musicPanel.LJIIJ;
        String lrcLocalPath = musicPanel.LJIIJJI;
        String songLocalPath = musicPanel.LJIIL;
        String fullTrackLocalPath = musicPanel.LJIILIIL;
        String accompanimentTrackLocalPath = musicPanel.LJIILJJIL;
        String midiLocalPath = musicPanel.LJIILL;
        String videoLocalPath = musicPanel.LJIILLIIL;
        int i3 = musicPanel.LJIIZILJ;
        boolean z4 = musicPanel.LJIJ;
        boolean z5 = musicPanel.LJIJI;
        Rect rectForVisible = musicPanel.LJIJJ;
        long j = musicPanel.LJIJJLI;
        Integer num = musicPanel.LJIL;
        String str2 = musicPanel.LJJ;
        String str3 = musicPanel.LJJI;
        Boolean bool = musicPanel.LJJIFFI;
        HashMap<String, IImageModel> map2 = musicPanel.LJJII;
        RealTimeChorusInfo realTimeChorusInfo = musicPanel.LJJIII;
        boolean z6 = musicPanel.LJJIIJ;
        musicPanel.getClass();
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(progressRecorder, "progressRecorder");
        Intrinsics.checkNotNullParameter(lrcLocalPath, "lrcLocalPath");
        Intrinsics.checkNotNullParameter(songLocalPath, "songLocalPath");
        Intrinsics.checkNotNullParameter(fullTrackLocalPath, "fullTrackLocalPath");
        Intrinsics.checkNotNullParameter(accompanimentTrackLocalPath, "accompanimentTrackLocalPath");
        Intrinsics.checkNotNullParameter(midiLocalPath, "midiLocalPath");
        Intrinsics.checkNotNullParameter(videoLocalPath, "videoLocalPath");
        Intrinsics.checkNotNullParameter(rectForVisible, "rectForVisible");
        return new MusicPanel(music, i, z, fromRequestType, z2, source, str, z3, progressRecorder, map, i2, lrcLocalPath, songLocalPath, fullTrackLocalPath, accompanimentTrackLocalPath, midiLocalPath, videoLocalPath, i3, z4, z5, rectForVisible, j, num, str2, str3, bool, map2, realTimeChorusInfo, z6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setMultiCHorusInfo(String tag, HashMap<String, ? extends IImageModel> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LJJII = map;
    }

    public /* synthetic */ MusicPanel(KtvMusic ktvMusic, int i, String str, boolean z, MusicPanelSource musicPanelSource, String str2, Map map, int i2) {
        Map mapMutableMapOf;
        int i3;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Rect rect;
        long j;
        Map map2 = map;
        String str8 = str2;
        boolean z2 = z;
        MusicPanelSource musicPanelSource2 = musicPanelSource;
        String str9 = str;
        int i4 = i;
        KtvMusic ktvMusic2 = (i2 & 1) != 0 ? new KtvMusic(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null) : ktvMusic;
        i4 = (i2 & 2) != 0 ? 1 : i4;
        str9 = (i2 & 8) != 0 ? "推荐" : str9;
        z2 = (i2 & 16) != 0 ? false : z2;
        musicPanelSource2 = (i2 & 32) != 0 ? MusicPanelSource.KSONG : musicPanelSource2;
        str8 = (i2 & 64) != 0 ? null : str8;
        if ((i2 & 256) != 0) {
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, 0), TuplesKt.to(1, 0), TuplesKt.to(2, 0), TuplesKt.to(3, 0));
        } else {
            mapMutableMapOf = null;
        }
        map2 = (i2 & 512) != 0 ? null : map2;
        if ((i2 & 1024) != 0) {
            i3 = 100;
        } else {
            i3 = 0;
        }
        if ((i2 & 2048) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        if ((i2 & 4096) != 0) {
            str4 = "";
        } else {
            str4 = null;
        }
        if ((i2 & 8192) != 0) {
            str5 = "";
        } else {
            str5 = null;
        }
        if ((i2 & 16384) != 0) {
            str6 = "";
        } else {
            str6 = null;
        }
        if ((32768 & i2) != 0) {
            str7 = "";
        } else {
            str7 = null;
        }
        String str10 = (65536 & i2) == 0 ? null : "";
        if ((1048576 & i2) != 0) {
            rect = new Rect(-1, -1, -1, -1);
        } else {
            rect = null;
        }
        if ((i2 & 2097152) != 0) {
            j = -1;
        } else {
            j = 0;
        }
        this(ktvMusic2, i4, false, str9, z2, musicPanelSource2, str8, false, mapMutableMapOf, map2, i3, str3, str4, str5, str6, str7, str10, 0, false, false, rect, j, null, null, null, null, null, null, false);
    }

    public MusicPanel(KtvMusic music, int i, boolean z, String fromRequestType, boolean z2, MusicPanelSource source, String str, boolean z3, Map<Integer, Integer> progressRecorder, Map<String, ? extends Object> map, int i2, String lrcLocalPath, String songLocalPath, String fullTrackLocalPath, String accompanimentTrackLocalPath, String midiLocalPath, String videoLocalPath, int i3, boolean z4, boolean z5, Rect rectForVisible, long j, Integer num, String str2, String str3, Boolean bool, HashMap<String, IImageModel> map2, RealTimeChorusInfo realTimeChorusInfo, boolean z6) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(progressRecorder, "progressRecorder");
        Intrinsics.checkNotNullParameter(lrcLocalPath, "lrcLocalPath");
        Intrinsics.checkNotNullParameter(songLocalPath, "songLocalPath");
        Intrinsics.checkNotNullParameter(fullTrackLocalPath, "fullTrackLocalPath");
        Intrinsics.checkNotNullParameter(accompanimentTrackLocalPath, "accompanimentTrackLocalPath");
        Intrinsics.checkNotNullParameter(midiLocalPath, "midiLocalPath");
        Intrinsics.checkNotNullParameter(videoLocalPath, "videoLocalPath");
        Intrinsics.checkNotNullParameter(rectForVisible, "rectForVisible");
        this.LIZ = music;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = fromRequestType;
        this.LJ = z2;
        this.LJFF = source;
        this.LJI = str;
        this.LJII = z3;
        this.LJIIIIZZ = progressRecorder;
        this.LJIIIZ = map;
        this.LJIIJ = i2;
        this.LJIIJJI = lrcLocalPath;
        this.LJIIL = songLocalPath;
        this.LJIILIIL = fullTrackLocalPath;
        this.LJIILJJIL = accompanimentTrackLocalPath;
        this.LJIILL = midiLocalPath;
        this.LJIILLIIL = videoLocalPath;
        this.LJIIZILJ = i3;
        this.LJIJ = z4;
        this.LJIJI = z5;
        this.LJIJJ = rectForVisible;
        this.LJIJJLI = j;
        this.LJIL = num;
        this.LJJ = str2;
        this.LJJI = str3;
        this.LJJIFFI = bool;
        this.LJJII = map2;
        this.LJJIII = realTimeChorusInfo;
        this.LJJIIJ = z6;
    }
}

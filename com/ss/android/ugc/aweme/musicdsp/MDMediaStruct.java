package com.ss.android.ugc.aweme.musicdsp;

import X.C2195801Apz;
import com.google.gson.JsonDeserializer;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes42.dex */
public final class MDMediaStruct {
    public static final C2195801Apz Companion = new Object() { // from class: X.1Apz
    };

    @SerializedName("original_music_id")
    public Long OriginalMusicId;

    @SerializedName("aweme")
    public MDAweme aweme;
    public FoldMusicInfo foldMusicInfo;

    @SerializedName("id_str")
    public String id;

    @SerializedName("is_in_playlist")
    public boolean isInPlaylist;

    @SerializedName("media_source")
    public int mediaSource;

    @SerializedName("media_type")
    @JsonAdapter(NumberToStringWithoutSuffixPointZero.class)
    public String mediaType;

    @SerializedName("music")
    public MDMusic music;

    @SerializedName("music_media")
    public MDMusicMedia musicMedia;

    @SerializedName("song_info")
    public SongInfo songInfo;

    @SerializedName("source_queue")
    public String sourceQueue;

    public final MDMediaStruct copy(String str, String str2, MDMusic mDMusic, MDAweme mDAweme, MDMusicMedia mDMusicMedia, SongInfo songInfo, int i, String str3, Long l, boolean z, FoldMusicInfo foldMusicInfo) {
        return new MDMediaStruct(str, str2, mDMusic, mDAweme, mDMusicMedia, songInfo, i, str3, l, z, foldMusicInfo);
    }

    public String toString() {
        return "MDMediaStruct(mediaType=" + this.mediaType + ", id=" + this.id + ", music=" + this.music + ", aweme=" + this.aweme + ", musicMedia=" + this.musicMedia + ", songInfo=" + this.songInfo + ", mediaSource=" + this.mediaSource + ", sourceQueue=" + this.sourceQueue + ", OriginalMusicId=" + this.OriginalMusicId + ", isInPlaylist=" + this.isInPlaylist + ", foldMusicInfo=" + this.foldMusicInfo + ')';
    }

    public final MDAweme getAweme() {
        return this.aweme;
    }

    public final FoldMusicInfo getFoldMusicInfo() {
        return this.foldMusicInfo;
    }

    public final String getId() {
        return this.id;
    }

    public final int getMediaSource() {
        return this.mediaSource;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final MDMusic getMusic() {
        return this.music;
    }

    public final MDMusicMedia getMusicMedia() {
        return this.musicMedia;
    }

    public final Long getOriginalMusicId() {
        return this.OriginalMusicId;
    }

    public final SongInfo getSongInfo() {
        return this.songInfo;
    }

    public final String getSourceQueue() {
        return this.sourceQueue;
    }

    public final boolean isInPlaylist() {
        return this.isInPlaylist;
    }

    public MDMediaStruct() {
        this(null, null, null, null, null, null, 1, "", null, false, null);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String aid;
        String mid;
        String str = this.mediaType;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.id;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        MDMusic mDMusic = this.music;
        if (mDMusic != null && (mid = mDMusic.getMid()) != null) {
            iHashCode3 = mid.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        MDAweme mDAweme = this.aweme;
        if (mDAweme != null && (aid = mDAweme.getAid()) != null) {
            iHashCode4 = aid.hashCode();
        }
        return i3 + iHashCode4;
    }

    public final void setAweme(MDAweme mDAweme) {
        this.aweme = mDAweme;
    }

    public final void setFoldMusicInfo(FoldMusicInfo foldMusicInfo) {
        this.foldMusicInfo = foldMusicInfo;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setInPlaylist(boolean z) {
        this.isInPlaylist = z;
    }

    public final void setMediaSource(int i) {
        this.mediaSource = i;
    }

    public final void setMediaType(String str) {
        this.mediaType = str;
    }

    public final void setMusic(MDMusic mDMusic) {
        this.music = mDMusic;
    }

    public final void setMusicMedia(MDMusicMedia mDMusicMedia) {
        this.musicMedia = mDMusicMedia;
    }

    public final void setOriginalMusicId(Long l) {
        this.OriginalMusicId = l;
    }

    public final void setSongInfo(SongInfo songInfo) {
        this.songInfo = songInfo;
    }

    public final void setSourceQueue(String str) {
        this.sourceQueue = str;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        String mid;
        String mid2;
        String aid;
        if (this == obj) {
            return true;
        }
        String aid2 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(MDMediaStruct.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.musicdsp.MDMediaStruct");
        MDMediaStruct mDMediaStruct = (MDMediaStruct) obj;
        if (!Intrinsics.areEqual(this.mediaType, mDMediaStruct.mediaType) || !Intrinsics.areEqual(this.id, mDMediaStruct.id)) {
            return false;
        }
        MDMusic mDMusic = this.music;
        if (mDMusic != null) {
            mid = mDMusic.getMid();
        } else {
            mid = null;
        }
        MDMusic mDMusic2 = mDMediaStruct.music;
        if (mDMusic2 != null) {
            mid2 = mDMusic2.getMid();
        } else {
            mid2 = null;
        }
        if (!Intrinsics.areEqual(mid, mid2)) {
            return false;
        }
        MDAweme mDAweme = this.aweme;
        if (mDAweme != null) {
            aid = mDAweme.getAid();
        } else {
            aid = null;
        }
        MDAweme mDAweme2 = mDMediaStruct.aweme;
        if (mDAweme2 != null) {
            aid2 = mDAweme2.getAid();
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            return true;
        }
        return false;
    }

    /* loaded from: classes.dex */
    public static final class NumberToStringWithoutSuffixPointZero implements JsonDeserializer<String> {
        public static final Regex LIZ = new Regex("\\.0+$");

        /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
        @Override // com.google.gson.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String deserialize(com.google.gson.JsonElement r4, java.lang.reflect.Type r5, com.google.gson.JsonDeserializationContext r6) {
            /*
                r3 = this;
                boolean r0 = r4 instanceof com.google.gson.JsonPrimitive
                java.lang.String r2 = ""
                if (r0 == 0) goto L20
                r1 = r4
                com.google.gson.JsonPrimitive r1 = (com.google.gson.JsonPrimitive) r1
                boolean r0 = r1.isNumber()
                if (r0 == 0) goto L20
                java.lang.Number r0 = r1.getAsNumber()
                java.lang.String r1 = r0.toString()
                kotlin.text.Regex r0 = com.ss.android.ugc.aweme.musicdsp.MDMediaStruct.NumberToStringWithoutSuffixPointZero.LIZ
                java.lang.String r0 = r0.replace(r1, r2)
            L1d:
                if (r0 == 0) goto L27
                return r0
            L20:
                if (r4 == 0) goto L27
                java.lang.String r0 = r4.getAsString()
                goto L1d
            L27:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.musicdsp.MDMediaStruct.NumberToStringWithoutSuffixPointZero.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
        }
    }

    public MDMediaStruct(String str, String str2, MDMusic mDMusic, MDAweme mDAweme, MDMusicMedia mDMusicMedia, SongInfo songInfo, int i, String str3, Long l, boolean z, FoldMusicInfo foldMusicInfo) {
        this.mediaType = str;
        this.id = str2;
        this.music = mDMusic;
        this.aweme = mDAweme;
        this.musicMedia = mDMusicMedia;
        this.songInfo = songInfo;
        this.mediaSource = i;
        this.sourceQueue = str3;
        this.OriginalMusicId = l;
        this.isInPlaylist = z;
        this.foldMusicInfo = foldMusicInfo;
    }
}

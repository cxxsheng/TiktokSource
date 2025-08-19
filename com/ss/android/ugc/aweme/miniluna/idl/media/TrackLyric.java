package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2198301Au1;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TrackLyric {
    public static final C2198301Au1 Companion = new Object() { // from class: X.1Au1
    };
    public static final TrackLyric EMPTY = new TrackLyric();
    public String id;
    public Map<NetLyricsLanguage, TrackLyric> langTranslations;
    public String lyric;
    public NetLyricContributor lyricContributor;
    public NetLyricsLanguage originalLyricLang;
    public long time;
    public String trackId = "";
    public NetLyricContributor translationContributor;
    public NetLyricType type;

    public final String getId() {
        return this.id;
    }

    public final Map<NetLyricsLanguage, TrackLyric> getLangTranslations() {
        return this.langTranslations;
    }

    public final String getLyric() {
        return this.lyric;
    }

    public final NetLyricContributor getLyricContributor() {
        return this.lyricContributor;
    }

    public final NetLyricsLanguage getOriginalLyricLang() {
        return this.originalLyricLang;
    }

    public final long getTime() {
        return this.time;
    }

    public final String getTrackId() {
        return this.trackId;
    }

    public final NetLyricContributor getTranslationContributor() {
        return this.translationContributor;
    }

    public final NetLyricType getType() {
        return this.type;
    }

    public final boolean isExpire() {
        if (Math.abs(System.currentTimeMillis() - this.time) > 7200000) {
            return true;
        }
        return false;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLangTranslations(Map<NetLyricsLanguage, TrackLyric> map) {
        this.langTranslations = map;
    }

    public final void setLyric(String str) {
        this.lyric = str;
    }

    public final void setLyricContributor(NetLyricContributor netLyricContributor) {
        this.lyricContributor = netLyricContributor;
    }

    public final void setOriginalLyricLang(NetLyricsLanguage netLyricsLanguage) {
        this.originalLyricLang = netLyricsLanguage;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    public final void setTranslationContributor(NetLyricContributor netLyricContributor) {
        this.translationContributor = netLyricContributor;
    }

    public final void setType(NetLyricType netLyricType) {
        this.type = netLyricType;
    }

    public final void setTrackId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.trackId = str;
    }
}

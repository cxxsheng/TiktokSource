package com.ss.android.ugc.aweme.miniluna.idl.media;

import java.util.Map;

/* loaded from: classes42.dex */
public final class NetTrackLyric {
    public String content;
    public String id;
    public NetLyricsLanguage lang;
    public Map<String, NetTrackLyric> langTranslations;
    public NetLyricContributor lyricContributor;
    public NetLyricContributor translationContributor;
    public NetLyricType type;

    public final String getContent() {
        return this.content;
    }

    public final String getId() {
        return this.id;
    }

    public final NetLyricsLanguage getLang() {
        return this.lang;
    }

    public final Map<String, NetTrackLyric> getLangTranslations() {
        return this.langTranslations;
    }

    public final NetLyricContributor getLyricContributor() {
        return this.lyricContributor;
    }

    public final NetLyricContributor getTranslationContributor() {
        return this.translationContributor;
    }

    public final NetLyricType getType() {
        return this.type;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLang(NetLyricsLanguage netLyricsLanguage) {
        this.lang = netLyricsLanguage;
    }

    public final void setLangTranslations(Map<String, NetTrackLyric> map) {
        this.langTranslations = map;
    }

    public final void setLyricContributor(NetLyricContributor netLyricContributor) {
        this.lyricContributor = netLyricContributor;
    }

    public final void setTranslationContributor(NetLyricContributor netLyricContributor) {
        this.translationContributor = netLyricContributor;
    }

    public final void setType(NetLyricType netLyricType) {
        this.type = netLyricType;
    }
}

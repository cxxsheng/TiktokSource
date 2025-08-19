package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics;

import com.ss.android.ugc.aweme.miniluna.base.BaseLunaError;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LyricsParseError extends BaseLunaError {
    public final NetLyricsLanguage language;
    public final String lyricLine;
    public final int lyricLineIndex;
    public final NetLyricType lyricType;

    public final NetLyricsLanguage getLanguage() {
        return this.language;
    }

    public final String getLyricLine() {
        return this.lyricLine;
    }

    public final int getLyricLineIndex() {
        return this.lyricLineIndex;
    }

    public final NetLyricType getLyricType() {
        return this.lyricType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricsParseError(NetLyricType lyricType, String lyricLine, int i, NetLyricsLanguage netLyricsLanguage, int i2, String str, Throwable th) {
        super(i2, str, th);
        Intrinsics.checkNotNullParameter(lyricType, "lyricType");
        Intrinsics.checkNotNullParameter(lyricLine, "lyricLine");
        this.lyricType = lyricType;
        this.lyricLine = lyricLine;
        this.lyricLineIndex = i;
        this.language = netLyricsLanguage;
    }
}

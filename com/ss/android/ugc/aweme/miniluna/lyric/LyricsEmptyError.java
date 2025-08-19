package com.ss.android.ugc.aweme.miniluna.lyric;

import com.ss.android.ugc.aweme.miniluna.base.BaseLunaError;

/* loaded from: classes24.dex */
public final class LyricsEmptyError extends BaseLunaError {
    public LyricsEmptyError() {
        this(null, null);
    }

    public LyricsEmptyError(String str, Throwable th) {
        super(2101106, str, th);
    }
}

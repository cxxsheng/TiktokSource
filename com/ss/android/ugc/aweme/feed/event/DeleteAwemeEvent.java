package com.ss.android.ugc.aweme.feed.event;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes45.dex */
public class DeleteAwemeEvent {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public DeleteAwemeEvent(Aweme aweme, String str) {
        this(aweme, "homepage_hot", str);
    }

    public DeleteAwemeEvent(Aweme aweme, String str, String str2) {
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}

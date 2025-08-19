package com.ss.android.ugc.aweme.feed.model.poi;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes38.dex */
public final class LifeAnchorExceptionInfoStruct {
    public final Aweme aweme;
    public final int errorCode;
    public final String scene;
    public final String stackContext;

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final int LIZIZ() {
        return this.errorCode;
    }

    public final String LIZJ() {
        return this.scene;
    }

    public final String LIZLLL() {
        return this.stackContext;
    }

    public LifeAnchorExceptionInfoStruct(String str, int i, Aweme aweme, String str2) {
        this.aweme = aweme;
        this.scene = str;
        this.errorCode = i;
        this.stackContext = str2;
    }
}

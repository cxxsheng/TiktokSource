package com.ss.android.ugc.aweme.shortvideo.publish;

import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes44.dex */
public final class PublishAweme extends Aweme {
    public boolean compileDone;
    public String publishId;

    public final boolean getCompileDone() {
        return this.compileDone;
    }

    public final String getPublishId() {
        return this.publishId;
    }

    public final void setCompileDone(boolean z) {
        this.compileDone = z;
    }

    public final void setPublishId(String str) {
        this.publishId = str;
    }
}

package com.ss.android.ugc.aweme.music.pagedata;

import X.C1337640knv;
import android.net.Uri;
import com.bytedance.android.page_params.base.BasePageData;

/* loaded from: classes22.dex */
public final class TrackParams extends BasePageData {
    public static final C1337640knv Companion = new Object() { // from class: X.0knv
    };
    public Uri extraUriData;
    public String trackParams;

    public final Uri getExtraUriData() {
        return this.extraUriData;
    }

    public final String getTrackParams() {
        return this.trackParams;
    }

    public final void setExtraUriData(Uri uri) {
        this.extraUriData = uri;
    }

    public final void setTrackParams(String str) {
        this.trackParams = str;
    }
}

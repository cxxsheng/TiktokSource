package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.aweme.shortvideo.model.OpenPlatformStruct;

/* loaded from: classes49.dex */
public final class OpenPlatformStructBuilder {
    public String link;
    public String name = "";
    public String icon = "";

    public final OpenPlatformStruct LIZ() {
        return new OpenPlatformStruct(this.name, this.icon, this.link);
    }

    public final void LIZIZ(String str) {
        this.icon = str;
    }

    public final void LIZJ(String str) {
        this.link = str;
    }

    public final void LIZLLL(String str) {
        this.name = str;
    }
}

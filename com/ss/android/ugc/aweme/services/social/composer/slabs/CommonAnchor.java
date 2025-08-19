package com.ss.android.ugc.aweme.services.social.composer.slabs;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CommonAnchor extends Anchor {
    public String icon;
    public int type = -1;
    public String content = "";

    public final String getContent() {
        return this.content;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final int getType() {
        return this.type;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }
}

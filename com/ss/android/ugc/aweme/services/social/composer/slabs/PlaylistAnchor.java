package com.ss.android.ugc.aweme.services.social.composer.slabs;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PlaylistAnchor extends Anchor {
    public String icon;
    public Map<String, String> publishParams = new LinkedHashMap();
    public String tag;

    public final String getIcon() {
        return this.icon;
    }

    public final Map<String, String> getPublishParams() {
        return this.publishParams;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setPublishParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.publishParams = map;
    }
}

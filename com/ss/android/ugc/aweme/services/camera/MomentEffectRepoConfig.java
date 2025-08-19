package com.ss.android.ugc.aweme.services.camera;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentEffectRepoConfig {
    public String filterPanel = "";

    public final String getFilterPanel() {
        return this.filterPanel;
    }

    public final void setFilterPanel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filterPanel = str;
    }
}

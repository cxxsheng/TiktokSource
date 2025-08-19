package com.ss.android.ugc.aweme.friends.mate;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MateSimpleListConfig implements Serializable {
    public String enterFrom = "";
    public boolean showAddMateBanner;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final boolean getShowAddMateBanner() {
        return this.showAddMateBanner;
    }

    public final void setShowAddMateBanner(boolean z) {
        this.showAddMateBanner = z;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }
}

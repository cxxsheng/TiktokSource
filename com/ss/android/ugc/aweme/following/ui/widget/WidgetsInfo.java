package com.ss.android.ugc.aweme.following.ui.widget;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* loaded from: classes19.dex */
public final class WidgetsInfo implements Serializable {

    @SerializedName("widgets_installed")
    public Set<Integer> widgetsInstalled = SetsKt__SetsKt.emptySet();

    public final Set<Integer> getWidgetsInstalled() {
        return this.widgetsInstalled;
    }

    public final void setWidgetsInstalled(Set<Integer> set) {
        this.widgetsInstalled = set;
    }
}

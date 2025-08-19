package com.ss.android.ugc.aweme.discover.model;

import java.io.Serializable;

/* loaded from: classes20.dex */
public class GsTypeData implements Serializable {
    public static final Companion Companion = new Companion();
    public final int viewType;

    public static final class Companion {
    }

    public final int getViewType() {
        return this.viewType;
    }

    public GsTypeData(int i) {
        this.viewType = i;
    }
}

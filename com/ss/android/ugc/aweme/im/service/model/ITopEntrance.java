package com.ss.android.ugc.aweme.im.service.model;

import X.InterfaceC1838970xqW;
import android.content.Context;
import android.view.View;
import java.io.Serializable;

/* loaded from: classes31.dex */
public abstract class ITopEntrance implements Serializable {
    public final boolean showCreatePublicGroupEntrance;
    public final boolean showF2fEntrance;

    public abstract View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW);

    public final boolean getShowCreatePublicGroupEntrance() {
        return this.showCreatePublicGroupEntrance;
    }

    public final boolean getShowF2fEntrance() {
        return this.showF2fEntrance;
    }

    public ITopEntrance() {
        this(false, false);
    }

    public ITopEntrance(boolean z, boolean z2) {
        this.showCreatePublicGroupEntrance = z;
        this.showF2fEntrance = z2;
    }
}

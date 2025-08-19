package com.ss.android.ugc.aweme.im.service.model;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RelationPanelData {
    public Bundle extra = new Bundle();
    public int shareStatus;

    public final Bundle getExtra() {
        return this.extra;
    }

    public final int getShareStatus() {
        return this.shareStatus;
    }

    public final void setShareStatus(int i) {
        this.shareStatus = i;
    }

    public final void setExtra(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<set-?>");
        this.extra = bundle;
    }
}

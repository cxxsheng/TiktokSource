package com.bytedance.bdp.serviceapi.defaults.ui.model;

import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BdpBottomMenuConfig {
    public ArrayList<BdpBottomMenuItem> bottomMenuItems = new ArrayList<>();
    public boolean hasCancel = true;
    public View.OnClickListener onCancelClickListener;

    public final ArrayList<BdpBottomMenuItem> getBottomMenuItems() {
        return this.bottomMenuItems;
    }

    public final boolean getHasCancel() {
        return this.hasCancel;
    }

    public final View.OnClickListener getOnCancelClickListener() {
        return this.onCancelClickListener;
    }

    public final void setHasCancel(boolean z) {
        this.hasCancel = z;
    }

    public final void setOnCancelClickListener(View.OnClickListener onClickListener) {
        this.onCancelClickListener = onClickListener;
    }

    public final void setBottomMenuItems(ArrayList<BdpBottomMenuItem> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.bottomMenuItems = arrayList;
    }

    public final void addItem(BdpBottomMenuItem bottomMenuItem) {
        Intrinsics.checkNotNullParameter(bottomMenuItem, "bottomMenuItem");
        this.bottomMenuItems.add(bottomMenuItem);
    }
}

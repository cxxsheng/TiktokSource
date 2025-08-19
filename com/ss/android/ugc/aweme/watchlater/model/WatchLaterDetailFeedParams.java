package com.ss.android.ugc.aweme.watchlater.model;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;

/* loaded from: classes6.dex */
public final class WatchLaterDetailFeedParams extends DetailFeedParam {
    public String ancestorEnterMethod;
    public Integer isFinish;
    public boolean autoShowDialog = true;
    public int itemPosition = -1;

    public final String getAncestorEnterMethod() {
        return this.ancestorEnterMethod;
    }

    public final boolean getAutoShowDialog() {
        return this.autoShowDialog;
    }

    public final int getItemPosition() {
        return this.itemPosition;
    }

    public final Integer isFinish() {
        return this.isFinish;
    }

    public final void setAncestorEnterMethod(String str) {
        this.ancestorEnterMethod = str;
    }

    public final void setAutoShowDialog(boolean z) {
        this.autoShowDialog = z;
    }

    public final void setFinish(Integer num) {
        this.isFinish = num;
    }

    public final void setItemPosition(int i) {
        this.itemPosition = i;
    }
}

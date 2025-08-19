package com.bytedance.minigame.merge.app.miniapp.business.net.impl;

import android.util.SparseBooleanArray;

/* loaded from: classes52.dex */
public final class AbortRequestHolder {
    public final SparseBooleanArray mAbortRequests = new SparseBooleanArray();

    public final void cancelRequest(int i) {
        synchronized (this) {
            this.mAbortRequests.put(i, true);
        }
    }

    public final boolean isRequestCancel(int i, boolean z) {
        boolean z2 = this.mAbortRequests.get(i);
        if (z) {
            synchronized (this) {
                this.mAbortRequests.delete(i);
            }
        }
        return z2;
    }
}

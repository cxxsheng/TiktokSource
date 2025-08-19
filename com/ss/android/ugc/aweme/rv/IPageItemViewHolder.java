package com.ss.android.ugc.aweme.rv;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public interface IPageItemViewHolder {
    void clearShownCards();

    RecyclerView getRecyclerView();

    void onScreenWidthChanged(int i);

    void triggerMob();

    void tryStartCoverAnimation();

    void tryStopCoverAnimation();
}

package com.ss.android.ugc.aweme.teen.albumfeed.api;

/* loaded from: classes22.dex */
public interface IAlbumPanelBehavior {
    boolean isEpisodePanelShowing();

    boolean isFlashMobPanelShowing();

    boolean isTailAlbumShowing();

    void onEpisodePanelClose();

    void onEpisodePanelShow();

    void setFlashMobPanelShowing(boolean z);
}

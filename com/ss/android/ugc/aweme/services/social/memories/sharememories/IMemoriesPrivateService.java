package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.RemoteFlashbackEntranceInfo;

/* loaded from: classes24.dex */
public interface IMemoriesPrivateService {
    int getEntranceClickCount(int i);

    String getPastMemoryTitle();

    RemoteFlashbackEntranceInfo getRemotePrivateFlashEntrance();

    boolean needHidePromotePrivateFlashbackEntrance();

    void recordDenyPermission();

    void recordEntranceClick(int i);

    void recordLandingPrivateTab();

    void recordPrivateFlashEntranceShow();
}

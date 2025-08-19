package com.bytedance.android.livesdkapi.service.gamecp.business;

import com.bytedance.android.live.base.IService;

/* loaded from: classes.dex */
public interface ILiveIntroduceCardService extends IService {
    boolean isCardVisible();

    void setAutoIntroGameId(String str);

    void setAutoIntroGameName(String str);

    void setGameDetailDismissed(boolean z);

    void showInstallIntroCard(String str, String str2, boolean z);
}

package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;

/* loaded from: classes.dex */
public interface IGuideManagerService extends IService {
    boolean isShowingAuthDialog();

    boolean isShowingBottomGuide();

    boolean isShowingCleanGuide();

    boolean isShowingGuide();

    boolean isShowingSlideUpGuide();
}

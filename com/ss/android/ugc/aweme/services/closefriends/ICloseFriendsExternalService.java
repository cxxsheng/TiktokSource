package com.ss.android.ugc.aweme.services.closefriends;

import X.InterfaceC1404360mXX;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowAbService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService;

/* loaded from: classes5.dex */
public interface ICloseFriendsExternalService {
    ICloseFriendsConvertor getCloseFriendsConvertor();

    InterfaceC1404360mXX getMomentComponentService();

    IMomentPublishStateService getMomentPublishStateService();

    String getMomentStoryDisplayName(String str);

    IMomentDraftService getNewMomentDraftService();

    INowAbService getNowAbService();

    INowCameraMobService getNowCameraMobService();

    INowCameraComponentService getNowComponentService();

    INowPerformanceService getNowPerformanceService();
}

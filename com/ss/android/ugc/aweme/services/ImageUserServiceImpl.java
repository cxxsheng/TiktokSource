package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ImageUserService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ImageUserServiceImpl implements ImageUserService {
    public static ImageUserServiceImpl createNewServiceImplInstanceForSPI() {
        return new ImageUserServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.base.ImageUserService
    public String getCurrentUserId() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return curUserId;
    }

    public static ImageUserService createImageUserServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ImageUserService.class, z);
        if (serviceFromMap != null) {
            return (ImageUserService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}

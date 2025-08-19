package com.ss.android.ugc.aweme.homepage_lite;

import X.InterfaceC1140790fgQ;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class HomePageDLiteTabServiceDummy implements IHomePageDLiteTabService {
    public static volatile HomePageDLiteTabServiceDummy LIZ;

    public static HomePageDLiteTabServiceDummy LIZIZ() {
        if (LIZ == null) {
            synchronized (HomePageDLiteTabServiceDummy.class) {
                if (LIZ == null) {
                    LIZ = new HomePageDLiteTabServiceDummy();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public final String getCurrentPageName() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public final boolean hasShowLuckyEntranceGuide() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public final void initUGTaskCardPitayaTollCallBack(InterfaceC1140790fgQ ugTaskCardPitayaTollCallBack) {
        Intrinsics.checkNotNullParameter(ugTaskCardPitayaTollCallBack, "ugTaskCardPitayaTollCallBack");
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public final void invokeOnTaskDismiss() {
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public final boolean isCameraBottomEntrance() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public final boolean isCameraRightFirstEntrance() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public final boolean isLuckyBagBottomEntrance() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public final boolean isLuckyBagRightFirstEntrance() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public final boolean isTopRightLuckyBagBubbleShowing() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService
    public final void showPopViewCallBack(Function0<Unit> onShow, Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
    }

    public static IHomePageDLiteTabService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageDLiteTabService.class, false);
        if (serviceFromMap != null) {
            return (IHomePageDLiteTabService) serviceFromMap;
        }
        return LIZIZ();
    }
}

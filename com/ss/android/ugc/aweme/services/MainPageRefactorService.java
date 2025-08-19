package com.ss.android.ugc.aweme.services;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MainPageRefactorService implements IMainPageRefactorService {
    public static MainPageRefactorService createNewServiceImplInstanceForSPI() {
        return new MainPageRefactorService();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainPageRefactorService
    public void bdpNotifyPermissionsChange(FragmentActivity activity, int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
    }

    @Override // com.ss.android.ugc.aweme.services.IMainPageRefactorService
    public void setStorySunRoofViewModel(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.services.IMainPageRefactorService
    public Class<? extends Activity> deepLinkActivityClass() {
        Class clsDeepLinkHandlerActivity_class = DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class();
        Intrinsics.checkNotNull(clsDeepLinkHandlerActivity_class, "null cannot be cast to non-null type java.lang.Class<out android.app.Activity>");
        return clsDeepLinkHandlerActivity_class;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainPageRefactorService
    public boolean isAwesomeSplashAd(Aweme aweme) {
        return CommonAdDataBaseUtils.LJJJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.services.IMainPageRefactorService
    public void setCurrentVideoPulicState(boolean z) {
        UserMaterialAuthManager.LIZ.getClass();
        UserMaterialAuthManager.LJFF = z;
    }

    public static IMainPageRefactorService createIMainPageRefactorServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMainPageRefactorService.class, z);
        if (serviceFromMap != null) {
            return (IMainPageRefactorService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.services.IMainPageRefactorService
    public void setStartWithoutSplash(boolean z) {
        SplashAdServices.LJFF().setStartWithoutSplash(true);
    }
}

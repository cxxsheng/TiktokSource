package com.ss.android.ugc.aweme.setting;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.services.ICommonThemeService;

/* loaded from: classes16.dex */
public final class CommonThemeServiceImpl implements ICommonThemeService {
    public static volatile CommonThemeServiceImpl singletonServiceImplInstanceOfSPI;

    public static CommonThemeServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (CommonThemeServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new CommonThemeServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ICommonThemeService
    public int getMainActivityTheme() {
        return R.style.__res_0x7f12055f;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.ICommonThemeService
    public int getMainActivityThemeResId() {
        return R.style.__res_0x7f1200b1;
    }

    public static ICommonThemeService createICommonThemeServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommonThemeService.class, z);
        if (serviceFromMap != null) {
            return (ICommonThemeService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}

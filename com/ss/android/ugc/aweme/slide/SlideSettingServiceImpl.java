package com.ss.android.ugc.aweme.slide;

import X.C21635419f3;
import X.C852290XOu;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;

/* loaded from: classes40.dex */
public final class SlideSettingServiceImpl implements ISlideSettingService {
    public static volatile SlideSettingServiceImpl LIZ;

    public static SlideSettingServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (SlideSettingServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SlideSettingServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.slide.ISlideSettingService
    public final Class<? extends CommonPageFragment> LIZIZ() {
        return C21635419f3.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.slide.ISlideSettingService
    public final float LIZ() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int screenWidth = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
        if (screenWidth <= 0) {
            if (HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen()) {
                return 0.8f;
            }
            return 0.666f;
        }
        return UIUtils.dip2Px(appContextManager.getApplicationContext(), C852290XOu.LIZIZ.LJ()) / screenWidth;
    }
}

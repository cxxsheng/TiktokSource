package com.tt.miniapp.page;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class HomePageSlideABHelper {
    public static final HomePageSlideABHelper INSTANCE = new HomePageSlideABHelper();
    public static final Lazy enableHomePageSlide$delegate = LazyKt__LazyJVMKt.lazy((HomePageSlideABHelper$enableHomePageSlide$2) new Function0<Boolean>() { // from class: com.tt.miniapp.page.HomePageSlideABHelper$enableHomePageSlide$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_slide_config");
            boolean z = true;
            if (settingJson != null && settingJson.optInt("enable_home_slide", 1) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    public final boolean getEnableHomePageSlide() {
        return ((Boolean) enableHomePageSlide$delegate.getValue()).booleanValue();
    }
}

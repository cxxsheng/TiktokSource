package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("business_refresh_sidebar_config_white_list")
/* loaded from: classes.dex */
public final class BusinessRefreshSideBarConfigWhiteList {
    public static final BusinessRefreshSideBarConfigWhiteList LIZ = new BusinessRefreshSideBarConfigWhiteList();

    @Group(isDefault = true, value = "default")
    public static final String[] LIZIZ = {"fkm_back_refresh", "pac_back_refresh"};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((BusinessRefreshSideBarConfigWhiteList$whiteList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.sidebar.setting.BusinessRefreshSideBarConfigWhiteList$whiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            String[] strArr;
            try {
                strArr = (String[]) SettingsManager.getInstance().getValueSafely("business_refresh_sidebar_config_white_list", String[].class, BusinessRefreshSideBarConfigWhiteList.LIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.set.BusinessRefreshSideBarConfigWhiteList$whiteList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("Home-SideBar-BusinessRefreshSideBarConfigDisable, error:" + e);
                strArr = null;
            }
            if (strArr == null) {
                BusinessRefreshSideBarConfigWhiteList.LIZ.getClass();
                return BusinessRefreshSideBarConfigWhiteList.LIZIZ;
            }
            return strArr;
        }
    });

    public static boolean LIZ(String businessScene) {
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        return ArraysKt___ArraysKt.contains((String[]) LIZJ.getValue(), businessScene);
    }
}

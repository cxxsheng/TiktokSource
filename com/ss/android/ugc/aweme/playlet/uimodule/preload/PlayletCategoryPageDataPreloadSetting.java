package com.ss.android.ugc.aweme.playlet.uimodule.preload;

import X.C649802Yr;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("playlet_category_page_data_preload_config")
/* loaded from: classes.dex */
public final class PlayletCategoryPageDataPreloadSetting {

    @Group(isDefault = true)
    public static final C649802Yr LIZ = new C649802Yr(false, -1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PlayletCategoryPageDataPreloadSetting$config$2) new Function0<C649802Yr>() { // from class: com.ss.android.ugc.aweme.playlet.uimodule.preload.PlayletCategoryPageDataPreloadSetting$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C649802Yr invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C649802Yr c649802Yr = PlayletCategoryPageDataPreloadSetting.LIZ;
            C649802Yr c649802Yr2 = (C649802Yr) settingsManager.getValueSafely("playlet_category_page_data_preload_config", C649802Yr.class, c649802Yr);
            if (c649802Yr2 != null) {
                return c649802Yr2;
            }
            return c649802Yr;
        }
    });
}

package com.ss.android.ugc.aweme.commercialize.setting;

import X.C402001aZ;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.commercialize.AdConfigCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_ad_ecommerce_get_rit_by_logextra")
/* loaded from: classes.dex */
public final class SearchAdEcommerceGetRitByLogExtra {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchAdEcommerceGetRitByLogExtra$isOpenConfig$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.setting.SearchAdEcommerceGetRitByLogExtra$isOpenConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = AdConfigCenter.LIZ;
            return (Boolean) C402001aZ.LIZ(Boolean.valueOf(((Boolean) AdConfigCenter.LIZ.getValue()).booleanValue()), Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_ad_ecommerce_get_rit_by_logextra", true)), "search_ad_ecommerce_get_rit_by_logextra");
        }
    });
}

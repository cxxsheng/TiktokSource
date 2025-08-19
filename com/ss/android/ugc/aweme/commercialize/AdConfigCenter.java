package com.ss.android.ugc.aweme.commercialize;

import com.bytedance.ies.ad.settings.SearchAdEcommerceGetRitByLogextraTest_AdSettings;
import com.bytedance.ies.ad.settings.SearchAdStructureButtonDowngradeTest_AdSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class AdConfigCenter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdConfigCenter$searchAdEcommerceGetRitByLogExtra$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.AdConfigCenter$searchAdEcommerceGetRitByLogExtra$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(SearchAdEcommerceGetRitByLogextraTest_AdSettings.INSTANCE.getInstance());
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AdConfigCenter$searchAdStructureButtonDowngrade$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.AdConfigCenter$searchAdStructureButtonDowngrade$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(SearchAdStructureButtonDowngradeTest_AdSettings.INSTANCE.getInstance());
        }
    });
}

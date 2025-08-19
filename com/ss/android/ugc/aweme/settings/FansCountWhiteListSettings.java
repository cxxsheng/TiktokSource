package com.ss.android.ugc.aweme.settings;

import X.C5778026z;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("fans_count_white_list_settings")
/* loaded from: classes.dex */
public final class FansCountWhiteListSettings {

    @Group
    public static final C5778026z LIZ = new C5778026z(true, new String[]{"58544496104", "562575903556992", "97952757558", "84990209480", "6556303280", "927583046739879", "70258503077", "58078054954", "6796248446", "68310389333", "71912868448"});
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final String[] LIZLLL;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((FansCountWhiteListSettings$config$2) new Function0<C5778026z>() { // from class: com.ss.android.ugc.aweme.settings.FansCountWhiteListSettings$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C5778026z invoke() {
                SettingsManager settingsManager = SettingsManager.getInstance();
                C5778026z c5778026z = FansCountWhiteListSettings.LIZ;
                C5778026z c5778026z2 = (C5778026z) settingsManager.getValueSafely("fans_count_white_list_settings", C5778026z.class, c5778026z);
                if (c5778026z2 == null) {
                    C5778026z c5778026z3 = FansCountWhiteListSettings.LIZ;
                    return c5778026z;
                }
                return c5778026z2;
            }
        });
        LIZIZ = lazy;
        LIZJ = ((C5778026z) lazy.getValue()).LIZ();
        LIZLLL = ((C5778026z) lazy.getValue()).LIZIZ();
    }
}

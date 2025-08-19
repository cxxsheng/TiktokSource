package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BO;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ThemeSwitchShow;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonAppearanceRegistry extends C03BO {
    public static volatile CommonAppearanceRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static CommonAppearanceRegistry LJI() {
        if (LJ == null) {
            synchronized (CommonAppearanceRegistry.class) {
                if (LJ == null) {
                    LJ = new CommonAppearanceRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public CommonAppearanceRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117f64);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "common_appearance";
        this.LIZLLL = title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(ThemeSwitchShow.INSTANCE.isShow());
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}

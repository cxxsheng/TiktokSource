package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BL;
import X.C03BS;
import X.C2252361Cz1;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.services.DefaultSettingPageFlavorService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AboutAmeRegistry extends C03BL {
    public static volatile AboutAmeRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static AboutAmeRegistry LJI() {
        if (LJ == null) {
            synchronized (AboutAmeRegistry.class) {
                if (LJ == null) {
                    LJ = new AboutAmeRegistry();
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    public AboutAmeRegistry() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (DefaultSettingPageFlavorService.LJIIJ().isCurrentAppCallOnAdapted()) {
            callScope.getCallResult().value = C2252361Cz1.LIZIZ.LIZLLL();
            callScope.setHasMatched(true);
        }
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = C03BS.LIZ(R.string.__res_0x7f110155);
        }
        String title = (String) callScope.getCallResult().value;
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "about_ame";
        this.LIZLLL = title;
    }
}

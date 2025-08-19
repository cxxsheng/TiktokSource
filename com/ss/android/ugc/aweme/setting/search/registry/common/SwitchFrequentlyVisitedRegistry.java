package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC759602r9;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchFrequentlyVisitedRegistry extends AbstractC759602r9 {
    public static volatile SwitchFrequentlyVisitedRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchFrequentlyVisitedRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchFrequentlyVisitedRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchFrequentlyVisitedRegistry();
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

    public SwitchFrequentlyVisitedRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117fa9);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_frequently_visited";
        this.LIZLLL = title;
    }
}

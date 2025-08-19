package com.ss.android.ugc.aweme.setting.search.registry.chat;

import X.AbstractC769302si;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchImDbRepairRegistry extends AbstractC769302si {
    public static volatile SwitchImDbRepairRegistry LJFF;
    public final String LIZLLL;
    public final String LJ;

    public static SwitchImDbRepairRegistry LJI() {
        if (LJFF == null) {
            synchronized (SwitchImDbRepairRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SwitchImDbRepairRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    public SwitchImDbRepairRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117ce1);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZLLL = "switch_im_db_repair";
        this.LJ = title;
    }
}

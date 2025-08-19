package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC762602rd;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchImDbRepairRegistry extends AbstractC762602rd {
    public static volatile SwitchImDbRepairRegistry LJFF;
    public final String LIZJ;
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

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        IMProxy.get().getExperimentService().LJIIJ();
        return false;
    }

    public SwitchImDbRepairRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117ce1);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_im_db_repair_in_common";
        this.LIZLLL = title;
        this.LJ = "switch_im_db_repair";
    }
}

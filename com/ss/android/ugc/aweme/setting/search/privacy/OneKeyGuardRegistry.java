package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760102rE;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OneKeyGuardRegistry extends AbstractC760102rE {
    public static volatile OneKeyGuardRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static OneKeyGuardRegistry LJI() {
        if (LJFF == null) {
            synchronized (OneKeyGuardRegistry.class) {
                if (LJFF == null) {
                    LJFF = new OneKeyGuardRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public OneKeyGuardRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e2d);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "one_key_guard";
        this.LIZLLL = title;
        this.LJ = "//setting/privacy_one_key_guard";
    }
}

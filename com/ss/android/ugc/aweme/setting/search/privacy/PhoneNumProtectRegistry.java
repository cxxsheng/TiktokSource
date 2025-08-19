package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC759302r6;
import X.C03BS;
import X.C805902yc;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PhoneNumProtectRegistry extends AbstractC759302r6 {
    public static volatile PhoneNumProtectRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static PhoneNumProtectRegistry LJI() {
        if (LJFF == null) {
            synchronized (PhoneNumProtectRegistry.class) {
                if (LJFF == null) {
                    LJFF = new PhoneNumProtectRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC759302r6, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJ() {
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

    public PhoneNumProtectRegistry() {
        String str;
        String title = C03BS.LIZ(R.string.__res_0x7f117e5d);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_phone_num_protect";
        this.LIZLLL = title;
        if (C805902yc.LIZ()) {
            str = "e_commerce";
        } else {
            str = "live";
        }
        this.LJ = str;
    }
}

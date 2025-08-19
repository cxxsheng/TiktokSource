package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.C03BS;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PrivateAccountRegistry extends AbstractC760702rK {
    public static volatile PrivateAccountRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PrivateAccountRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivateAccountRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivateAccountRegistry();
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

    public PrivateAccountRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e2f);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "private_account";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        boolean z;
        if (SettingsManager.getInstance().getIntValue("private_permission", 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}

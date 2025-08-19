package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BO;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonProtocolSettingRegistry extends C03BO {
    public static volatile CommonProtocolSettingRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static CommonProtocolSettingRegistry LJI() {
        if (LJFF == null) {
            synchronized (CommonProtocolSettingRegistry.class) {
                if (LJFF == null) {
                    LJFF = new CommonProtocolSettingRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public CommonProtocolSettingRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117bb3);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "common_protocol";
        this.LIZLLL = title;
        this.LJ = "//setting/common";
    }
}

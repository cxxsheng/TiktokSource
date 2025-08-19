package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BL;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SelfInfoV1Registry extends C03BL {
    public static volatile SelfInfoV1Registry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SelfInfoV1Registry LJI() {
        if (LJ == null) {
            synchronized (SelfInfoV1Registry.class) {
                if (LJ == null) {
                    LJ = new SelfInfoV1Registry();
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

    public SelfInfoV1Registry() {
        String title = ComplianceServiceProvider.businessService().selfInfoSettingTitle();
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "self_info_v1";
        this.LIZLLL = title;
    }
}

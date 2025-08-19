package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BO;
import X.C03BS;
import X.C0FVR;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonSubscribeManagerRegistry extends C03BO {
    public static volatile CommonSubscribeManagerRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static CommonSubscribeManagerRegistry LJI() {
        if (LJ == null) {
            synchronized (CommonSubscribeManagerRegistry.class) {
                if (LJ == null) {
                    LJ = new CommonSubscribeManagerRegistry();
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

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C0FVR.LIZIZ.LIZIZ(true);
    }

    public CommonSubscribeManagerRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f111d7a);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "common_subscribe_manager";
        this.LIZLLL = title;
    }
}

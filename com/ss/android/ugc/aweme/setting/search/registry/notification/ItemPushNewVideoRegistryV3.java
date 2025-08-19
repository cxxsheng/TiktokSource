package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777302u0;
import X.C03BS;
import X.C768902se;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushNewVideoRegistryV3 extends AbstractC777302u0 {
    public static volatile ItemPushNewVideoRegistryV3 LJ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemPushNewVideoRegistryV3 LJI() {
        if (LJ == null) {
            synchronized (ItemPushNewVideoRegistryV3.class) {
                if (LJ == null) {
                    LJ = new ItemPushNewVideoRegistryV3();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C768902se.LIZ();
    }

    public ItemPushNewVideoRegistryV3() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d37);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "update_video_push";
        this.LIZJ = "update_video_push";
        this.LIZLLL = title;
    }
}

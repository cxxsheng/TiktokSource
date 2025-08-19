package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777402u1;
import X.C03BS;
import X.C768902se;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushOtherRecommendRegistry extends AbstractC777402u1 {
    public static volatile ItemPushOtherRecommendRegistry LJ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemPushOtherRecommendRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemPushOtherRecommendRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemPushOtherRecommendRegistry();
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

    public ItemPushOtherRecommendRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117279);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "item_push_other_user_recommend";
        this.LIZJ = "other_recommend_video_push";
        this.LIZLLL = title;
    }
}

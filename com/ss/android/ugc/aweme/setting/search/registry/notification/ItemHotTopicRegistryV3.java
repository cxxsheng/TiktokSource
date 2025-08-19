package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768402sZ;
import X.C03BS;
import X.C768902se;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemHotTopicRegistryV3 extends AbstractC768402sZ {
    public static volatile ItemHotTopicRegistryV3 LJFF;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ItemHotTopicRegistryV3 LJI() {
        if (LJFF == null) {
            synchronized (ItemHotTopicRegistryV3.class) {
                if (LJFF == null) {
                    LJFF = new ItemHotTopicRegistryV3();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJFF() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C768902se.LIZ();
    }

    public ItemHotTopicRegistryV3() {
        String title = C03BS.LIZ(R.string.__res_0x7f117cd5);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "item_hot_topic_v3";
        this.LIZJ = "热点";
        this.LIZLLL = "hot_topics_push";
        this.LJ = title;
    }
}

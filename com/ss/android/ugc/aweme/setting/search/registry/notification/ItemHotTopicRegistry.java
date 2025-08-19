package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777302u0;
import X.C03BS;
import X.C768102sW;
import X.C768902se;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ab.HotspotSettingsPositionAB;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemHotTopicRegistry extends AbstractC777302u0 {
    public static volatile ItemHotTopicRegistry LJ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemHotTopicRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemHotTopicRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemHotTopicRegistry();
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
        return !C768902se.LIZ();
    }

    public ItemHotTopicRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117cd5);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "item_hot_topic";
        this.LIZJ = "hot_topics_push";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZ() {
        if (!((Boolean) HotspotSettingsPositionAB.LIZ.getValue()).booleanValue() && C768102sW.LIZIZ()) {
            return true;
        }
        return false;
    }
}

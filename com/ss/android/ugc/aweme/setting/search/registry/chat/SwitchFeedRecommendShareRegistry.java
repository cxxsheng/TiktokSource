package com.ss.android.ugc.aweme.setting.search.registry.chat;

import X.AbstractC769302si;
import com.ss.android.ugc.aweme.im.service.experiment.FeedRecommendShareSwitch;
import com.ss.android.ugc.aweme.im.service.experiment.FeedRecommendShareSwitchConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchFeedRecommendShareRegistry extends AbstractC769302si {
    public static volatile SwitchFeedRecommendShareRegistry LJFF;
    public final String LIZLLL;
    public final String LJ;

    public static SwitchFeedRecommendShareRegistry LJI() {
        if (LJFF == null) {
            synchronized (SwitchFeedRecommendShareRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SwitchFeedRecommendShareRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LJ;
    }

    @Override // X.AbstractC769502sk, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return ((Boolean) FeedRecommendShareSwitch.LIZ.getValue()).booleanValue();
    }

    public SwitchFeedRecommendShareRegistry() {
        String title = (String) FeedRecommendShareSwitchConfig.LIZ.getValue();
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZLLL = "switch_recommend_share";
        this.LJ = title;
    }
}

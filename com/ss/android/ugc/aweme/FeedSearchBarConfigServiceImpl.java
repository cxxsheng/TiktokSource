package com.ss.android.ugc.aweme;

import X.AnonymousClass0333;
import com.ss.android.ugc.aweme.search.IFeedSearchBarConfigService;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarDefaultWordExperiment;
import com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarSetting;
import kotlin.Lazy;

/* loaded from: classes20.dex */
public final class FeedSearchBarConfigServiceImpl implements IFeedSearchBarConfigService {
    public static volatile FeedSearchBarConfigServiceImpl LIZ;

    public static FeedSearchBarConfigServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedSearchBarConfigServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedSearchBarConfigServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.IFeedSearchBarConfigService
    public final String LIZ() {
        String strLIZ = ((AnonymousClass0333) FeedSearchBarSetting.LIZJ.getValue()).LIZ();
        if (strLIZ == null) {
            Lazy lazy = FeedSearchBarDefaultWordExperiment.LIZ;
            return "搜索";
        }
        String str = (String) FeedSearchBarDefaultWordExperiment.LIZ.getValue();
        if (str == null) {
            return strLIZ;
        }
        return str;
    }
}

package com.ss.android.ugc.aweme.framework;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public interface ITabFeed extends ITabFeatureCenterProvider {

    /* loaded from: classes15.dex */
    public static final class DefaultImpls {
        public static void createTabFeatureCenter(ITabFeed iTabFeed, String tabType, FragmentActivity fragmentActivity) {
            Intrinsics.checkNotNullParameter(tabType, "tabType");
        }

        public static IFeatureCenter getTabFeatureCenter(ITabFeed iTabFeed, String tabType) {
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            return null;
        }
    }

    TabFeedModel Ig();

    @Override // com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    void createTabFeatureCenter(String str, FragmentActivity fragmentActivity);

    @Override // com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    IFeatureCenter getTabFeatureCenter(String str);

    boolean mD();

    void n();

    void z5(TabFeedModel tabFeedModel);
}

package com.ss.android.ugc.aweme.teen.homepage.ui.component;

import X.InterfaceC21315518Na;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.model.TeenChannel;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelSelectActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.TabConfig;
import java.util.List;
import kotlin.Lazy;

/* loaded from: classes22.dex */
public final class TeenHomePageTopTabComponent extends TeenBaseFragmentComponent implements InterfaceC21315518Na {
    public final Lazy b = LLFZ(HomePageTabActivityVM.class);
    public final Lazy c = LLFZ(TeenFeedChannelSelectActivityVM.class);

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIIZ() {
        ComplianceServiceProvider.businessService().addTeenPersonalRecommendStatusListener(this);
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        ComplianceServiceProvider.businessService().removeTeenPersonalRecommendStatusListener(this);
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        MutableLiveData<List<TabConfig>> tabConfigs;
        HomePageTabActivityVM homePageTabActivityVM = (HomePageTabActivityVM) this.b.getValue();
        if (homePageTabActivityVM != null) {
            tabConfigs = homePageTabActivityVM.getTabConfigs();
        } else {
            tabConfigs = null;
        }
        LLIILZL(tabConfigs, new TeenHomePageTopTabComponent$initViewModel$1(this));
    }

    @Override // X.InterfaceC21315518Na
    public final void LJJLL(boolean z) {
        String recommendTabDefaultName;
        MutableLiveData<TeenChannel> selectChannel;
        TeenChannel value;
        TeenFeedChannelSelectActivityVM teenFeedChannelSelectActivityVM = (TeenFeedChannelSelectActivityVM) this.c.getValue();
        if (teenFeedChannelSelectActivityVM == null || (selectChannel = teenFeedChannelSelectActivityVM.getSelectChannel()) == null || (value = selectChannel.getValue()) == null || (recommendTabDefaultName = value.getChannelName()) == null || recommendTabDefaultName.length() <= 0) {
            recommendTabDefaultName = HomePageTabActivityVM.Companion.getRecommendTabDefaultName();
        }
        HomePageTabActivityVM homePageTabActivityVM = (HomePageTabActivityVM) this.b.getValue();
        if (homePageTabActivityVM != null) {
            homePageTabActivityVM.changeTabName("TEEN_TAB_HOME_RECOMMEND", recommendTabDefaultName);
        }
    }
}

package com.ss.android.ugc.aweme.feed.panel;

import X.C1FQA;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.specact.pendant.IFeedFragmentPanelService;
import com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;

/* loaded from: classes19.dex */
public class FeedFragmentPanelServiceImpl implements IFeedFragmentPanelService {
    public C1FQA manager;

    @Override // com.ss.android.ugc.aweme.specact.pendant.IFeedFragmentPanelService
    public C1FQA getLastFissionFeedPendantManager() {
        return this.manager;
    }

    @Override // com.ss.android.ugc.aweme.specact.pendant.IFeedFragmentPanelService
    public C1FQA newFissionFeedPendantManager(View view, FragmentActivity fragmentActivity, UgAwemeActivitySetting ugAwemeActivitySetting) {
        if (this.manager != null) {
            CampaignLogger.INSTANCE.e("newpendant", "FeedFragmentPanelServiceImpl:UniversalPendantManager onReplaceManager()", new Throwable("pendant disappear"));
            this.manager.LJIL();
        }
        CampaignLogger.INSTANCE.e("newpendant", "FeedFragmentPanelServiceImpl: manager == null", new Throwable("pendant disappear"));
        UniversalPendantManager universalPendantManagerLJIIIZ = GlobalAcViewModelImpl.LJIIJJI().LJIIIZ(view, fragmentActivity, ugAwemeActivitySetting);
        this.manager = universalPendantManagerLJIIIZ;
        return universalPendantManagerLJIIIZ;
    }
}

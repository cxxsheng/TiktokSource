package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.C2262441DaB;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes33.dex */
public final class CollectBatchManageDetailDataExtension extends MVPDataExtension<FeedParam, C2262441DaB> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension
    public C2262441DaB createModel() {
        User curUser = AccountProxyService.userService().getCurUser();
        return new C2262441DaB(true, curUser.getUid(), curUser.getSecUid());
    }
}

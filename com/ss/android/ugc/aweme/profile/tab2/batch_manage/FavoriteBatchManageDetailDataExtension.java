package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel;

/* loaded from: classes33.dex */
public final class FavoriteBatchManageDetailDataExtension extends MVPDataExtension<FeedParam, FavAwemeModel> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.MVPDataExtension
    public FavAwemeModel createModel() {
        User curUser = AccountProxyService.userService().getCurUser();
        return new FavAwemeModel(true, curUser.getUid(), curUser.getSecUid());
    }
}

package com.ss.android.ugc.aweme.discover.commodity.marketing.service;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingLynxServiceImpl;
import com.ss.android.ugc.aweme.discover.model.pushtimecard.PushTimeLynxFeedOutData;

/* loaded from: classes20.dex */
public interface MarketingLynxService {
    MarketingLynxServiceImpl LIZ(boolean z);

    MarketingLynxServiceImpl LIZIZ(Context context, ViewGroup viewGroup, PushTimeLynxFeedOutData pushTimeLynxFeedOutData, boolean z);

    MarketingLynxService addGlobalProps(String str, Object obj);

    int getNoShow();

    BulletContainerView getView();

    int lifeCycleStrategy();

    void release();
}

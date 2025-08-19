package com.ss.android.ugc.aweme.commercialize.search.service;

import X.C19BV;
import X.InterfaceC890820YqL;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;

/* loaded from: classes15.dex */
public interface ISearchAdCCRService {
    void handleAdCcrFromButton(String str, Map<String, ? extends Object> map);

    void handleAdCcrFromLongClick(Aweme aweme, List<? extends AdFeedbackTag> list);

    void onResume(boolean z);

    void registerReportEvent();

    void setListFetch(C19BV c19bv);

    void setReRankInnerListFetch(InterfaceC890820YqL interfaceC890820YqL);

    void unRegisterReportEvent();
}

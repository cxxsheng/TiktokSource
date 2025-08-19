package com.ss.android.ugc.aweme.familiar.service;

import X.C0RID;
import X.C158P;
import X.C19333310dc;
import X.C1BT7;
import X.InterfaceC1655660t4r;
import X.InterfaceC19330310d8;
import X.InterfaceC19351910gc;
import X.InterfaceC21338618Vx;
import X.InterfaceC2253761D3b;
import X.InterfaceC816190VtG;
import X.InterfaceC987703mq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes44.dex */
public interface IFamiliarTabService {
    IFamiliarTabBaseService baseService();

    IFamiliarCachePreloadService cachePreloadService();

    InterfaceC21338618Vx cornerExtensionsService();

    PublishCallback createPromotePublishCallback();

    void dismissCornerExtensionsView(ViewGroup viewGroup);

    C158P dotService();

    View feedFamiliarEmptyGuideView(Context context, C19333310dc c19333310dc);

    HashMap<String, Integer> getAwemeImprIdMap();

    int getCurrentAwemeUnreadType(Aweme aweme);

    QIPresenter getFTVideoInteractionPresenter();

    InterfaceC19351910gc getFamiliarFeedNonVideoContentControlManager();

    InterfaceC1655660t4r getFamiliarGroupAwemeService();

    InterfaceC2253761D3b getFamiliarTabStatics();

    int getFamiliarVideoPlayType(String str);

    int getFeedFamiliarTopSearchIvId();

    String getForceInsertIds(boolean z);

    Integer getFriendCount();

    IFamiliarLandingService getLandingService();

    InterfaceC816190VtG getLastReadDataManager();

    InterfaceC987703mq getNewFriendDotHelper();

    InterfaceC19330310d8 getRecommendDotHelper();

    HashMap<String, String> getRecommendReasonMap();

    ISocialSceneService getSocialSceneService();

    C0RID getSocialShootSceneUtils();

    List<String> getSortedFamiliarFeedComponentIds();

    boolean isAwemeFromRecommend(Aweme aweme);

    boolean isStoryFlowCacheFilterReadEnable();

    void logFamiliarTab(String str, String str2);

    C1BT7 redEnvelopeService();

    void refreshTopBar();

    IFamiliarRepetitionService repetitionService();

    void resetFeedDrawStatistics();

    void setForceInsertIds(String str, String str2);

    void setHistoryType(Integer num);

    void updateFriendCount(String str);
}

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
import com.ss.android.ugc.aweme.familiar.multitab.service.FamiliarTabServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FamiliarTabService implements IFamiliarTabService {
    public static final FamiliarTabService INSTANCE = new FamiliarTabService();
    public final /* synthetic */ IFamiliarTabService $$delegate_0 = FamiliarTabServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public IFamiliarTabBaseService baseService() {
        return this.$$delegate_0.baseService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public IFamiliarCachePreloadService cachePreloadService() {
        return this.$$delegate_0.cachePreloadService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public InterfaceC21338618Vx cornerExtensionsService() {
        return this.$$delegate_0.cornerExtensionsService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public PublishCallback createPromotePublishCallback() {
        return this.$$delegate_0.createPromotePublishCallback();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public void dismissCornerExtensionsView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.$$delegate_0.dismissCornerExtensionsView(parent);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public C158P dotService() {
        return this.$$delegate_0.dotService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public View feedFamiliarEmptyGuideView(Context context, C19333310dc param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        return this.$$delegate_0.feedFamiliarEmptyGuideView(context, param);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public HashMap<String, Integer> getAwemeImprIdMap() {
        return this.$$delegate_0.getAwemeImprIdMap();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public int getCurrentAwemeUnreadType(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.$$delegate_0.getCurrentAwemeUnreadType(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public QIPresenter getFTVideoInteractionPresenter() {
        return this.$$delegate_0.getFTVideoInteractionPresenter();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public InterfaceC19351910gc getFamiliarFeedNonVideoContentControlManager() {
        return this.$$delegate_0.getFamiliarFeedNonVideoContentControlManager();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public InterfaceC1655660t4r getFamiliarGroupAwemeService() {
        return this.$$delegate_0.getFamiliarGroupAwemeService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public InterfaceC2253761D3b getFamiliarTabStatics() {
        return this.$$delegate_0.getFamiliarTabStatics();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public int getFamiliarVideoPlayType(String str) {
        return this.$$delegate_0.getFamiliarVideoPlayType(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public int getFeedFamiliarTopSearchIvId() {
        return this.$$delegate_0.getFeedFamiliarTopSearchIvId();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public String getForceInsertIds(boolean z) {
        return this.$$delegate_0.getForceInsertIds(z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public Integer getFriendCount() {
        return this.$$delegate_0.getFriendCount();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public IFamiliarLandingService getLandingService() {
        return this.$$delegate_0.getLandingService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public InterfaceC816190VtG getLastReadDataManager() {
        return this.$$delegate_0.getLastReadDataManager();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public InterfaceC987703mq getNewFriendDotHelper() {
        return this.$$delegate_0.getNewFriendDotHelper();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public InterfaceC19330310d8 getRecommendDotHelper() {
        return this.$$delegate_0.getRecommendDotHelper();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public HashMap<String, String> getRecommendReasonMap() {
        return this.$$delegate_0.getRecommendReasonMap();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public ISocialSceneService getSocialSceneService() {
        return this.$$delegate_0.getSocialSceneService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public C0RID getSocialShootSceneUtils() {
        return this.$$delegate_0.getSocialShootSceneUtils();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public List<String> getSortedFamiliarFeedComponentIds() {
        return this.$$delegate_0.getSortedFamiliarFeedComponentIds();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public boolean isAwemeFromRecommend(Aweme aweme) {
        return this.$$delegate_0.isAwemeFromRecommend(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public boolean isStoryFlowCacheFilterReadEnable() {
        return this.$$delegate_0.isStoryFlowCacheFilterReadEnable();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public void logFamiliarTab(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.$$delegate_0.logFamiliarTab(tag, msg);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public C1BT7 redEnvelopeService() {
        return this.$$delegate_0.redEnvelopeService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public void refreshTopBar() {
        this.$$delegate_0.refreshTopBar();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public IFamiliarRepetitionService repetitionService() {
        return this.$$delegate_0.repetitionService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public void resetFeedDrawStatistics() {
        this.$$delegate_0.resetFeedDrawStatistics();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public void setForceInsertIds(String str, String str2) {
        this.$$delegate_0.setForceInsertIds(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public void setHistoryType(Integer num) {
        this.$$delegate_0.setHistoryType(num);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTabService
    public void updateFriendCount(String friendCount) {
        Intrinsics.checkNotNullParameter(friendCount, "friendCount");
        this.$$delegate_0.updateFriendCount(friendCount);
    }
}

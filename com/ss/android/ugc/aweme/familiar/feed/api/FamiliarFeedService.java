package com.ss.android.ugc.aweme.familiar.feed.api;

import X.C1658570t9Y;
import X.InterfaceC1069600dpb;
import X.InterfaceC1345220l09;
import X.InterfaceC1658610t9c;
import X.InterfaceC8240033r;
import X.InterfaceC8241033s;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.common.FamiliarFeedServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FamiliarFeedService implements IFamiliarFeedService {
    public static final FamiliarFeedService INSTANCE = new FamiliarFeedService();
    public final /* synthetic */ IFamiliarFeedService $$delegate_0 = FamiliarFeedServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean checkIsResourcePrepared(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.$$delegate_0.checkIsResourcePrepared(packageName);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public InterfaceC1658610t9c createStoryRepository(C1658570t9Y params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.$$delegate_0.createStoryRepository(params);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public void executeOperationInPadMode(Function0<Unit> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.$$delegate_0.executeOperationInPadMode(operation);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public String getDiggResourcePath(String packageName, String fileName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return this.$$delegate_0.getDiggResourcePath(packageName, fileName);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public IFamiliar24StoryService getFamiliar24StoryService() {
        return this.$$delegate_0.getFamiliar24StoryService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public QGroupPresenter getFamiliarFeedGroupPresenter(View view) {
        return this.$$delegate_0.getFamiliarFeedGroupPresenter(view);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public QIPresenter getFamiliarFeedPlayPresenter(Fragment itemFragment) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        return this.$$delegate_0.getFamiliarFeedPlayPresenter(itemFragment);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public InterfaceC1069600dpb getFamiliarFeedStaticsService() {
        return this.$$delegate_0.getFamiliarFeedStaticsService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public IFamiliarStoryService getFamiliarStoryService() {
        return this.$$delegate_0.getFamiliarStoryService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public Set<String> getFeedBottomGroupBarrageModeModuleNameSet() {
        return this.$$delegate_0.getFeedBottomGroupBarrageModeModuleNameSet();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public Set<String> getFeedBottomGroupMusicCardModuleNameSet() {
        return this.$$delegate_0.getFeedBottomGroupMusicCardModuleNameSet();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public IFeedMixService getFeedMixService() {
        return this.$$delegate_0.getFeedMixService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public InterfaceC8241033s getFeedShareStoryPhotosViewHolder(InterfaceC8240033r interfaceC8240033r) {
        return this.$$delegate_0.getFeedShareStoryPhotosViewHolder(interfaceC8240033r);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public Map<String, Object> getPinchModeWhiteListModule() {
        return this.$$delegate_0.getPinchModeWhiteListModule();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public InterfaceC1345220l09 getShootGuideService() {
        return this.$$delegate_0.getShootGuideService();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public QUIModule getStoryTagModule(int i) {
        return this.$$delegate_0.getStoryTagModule(i);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public void handleMixData(Aweme aweme, boolean z) {
        this.$$delegate_0.handleMixData(aweme, z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean isEnableStoryCache(String str, int i, List<? extends Aweme> list, List<? extends Aweme> list2) {
        return this.$$delegate_0.isEnableStoryCache(str, i, list, list2);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean isFeedMixAggregatedAweme(Aweme aweme) {
        return this.$$delegate_0.isFeedMixAggregatedAweme(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean isFeedMixAggregatedEnabled(String str, Aweme aweme) {
        return this.$$delegate_0.isFeedMixAggregatedEnabled(str, aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean isFeedShareCurrentUserNotOperator(Fragment fragment) {
        return this.$$delegate_0.isFeedShareCurrentUserNotOperator(fragment);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean isFromFeedShareEventType(String str) {
        return this.$$delegate_0.isFromFeedShareEventType(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean isHideAwemeIntroInBarrageMode(Aweme aweme) {
        return this.$$delegate_0.isHideAwemeIntroInBarrageMode(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean isMixWrappedAweme(Aweme aweme) {
        return this.$$delegate_0.isMixWrappedAweme(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean isPinchMixAweme(Aweme aweme, String str) {
        return this.$$delegate_0.isPinchMixAweme(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean isSlidesGalleryMode(Context context, String str) {
        return this.$$delegate_0.isSlidesGalleryMode(context, str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean isSocialProduceReverse() {
        return this.$$delegate_0.isSocialProduceReverse();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean momentPhotoWithoutMusic(Aweme aweme) {
        return this.$$delegate_0.momentPhotoWithoutMusic(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public void onCommentButtonClickIn520Room(Fragment fragment, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.$$delegate_0.onCommentButtonClickIn520Room(fragment, l, l2, str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public void onLive520RoomDetach() {
        this.$$delegate_0.onLive520RoomDetach();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public String replaceBrand(String str) {
        return this.$$delegate_0.replaceBrand(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean shouldHideCommentIcon(Aweme aweme) {
        return this.$$delegate_0.shouldHideCommentIcon(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarFeedService
    public boolean shouldShowDetailBottomReplyAction(FeedParam feedParam, Aweme aweme) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.$$delegate_0.shouldShowDetailBottomReplyAction(feedParam, aweme);
    }
}

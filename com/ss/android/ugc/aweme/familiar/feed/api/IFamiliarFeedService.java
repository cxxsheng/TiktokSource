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

/* loaded from: classes28.dex */
public interface IFamiliarFeedService {
    boolean checkIsResourcePrepared(String str);

    InterfaceC1658610t9c createStoryRepository(C1658570t9Y c1658570t9Y);

    void executeOperationInPadMode(Function0<Unit> function0);

    String getDiggResourcePath(String str, String str2);

    IFamiliar24StoryService getFamiliar24StoryService();

    QGroupPresenter getFamiliarFeedGroupPresenter(View view);

    QIPresenter getFamiliarFeedPlayPresenter(Fragment fragment);

    InterfaceC1069600dpb getFamiliarFeedStaticsService();

    IFamiliarStoryService getFamiliarStoryService();

    Set<String> getFeedBottomGroupBarrageModeModuleNameSet();

    Set<String> getFeedBottomGroupMusicCardModuleNameSet();

    IFeedMixService getFeedMixService();

    InterfaceC8241033s getFeedShareStoryPhotosViewHolder(InterfaceC8240033r interfaceC8240033r);

    Map<String, Object> getPinchModeWhiteListModule();

    InterfaceC1345220l09 getShootGuideService();

    QUIModule getStoryTagModule(int i);

    void handleMixData(Aweme aweme, boolean z);

    boolean isEnableStoryCache(String str, int i, List<? extends Aweme> list, List<? extends Aweme> list2);

    boolean isFeedMixAggregatedAweme(Aweme aweme);

    boolean isFeedMixAggregatedEnabled(String str, Aweme aweme);

    boolean isFeedShareCurrentUserNotOperator(Fragment fragment);

    boolean isFromFeedShareEventType(String str);

    boolean isHideAwemeIntroInBarrageMode(Aweme aweme);

    boolean isMixWrappedAweme(Aweme aweme);

    boolean isPinchMixAweme(Aweme aweme, String str);

    boolean isSlidesGalleryMode(Context context, String str);

    boolean isSocialProduceReverse();

    boolean momentPhotoWithoutMusic(Aweme aweme);

    void onCommentButtonClickIn520Room(Fragment fragment, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10);

    void onLive520RoomDetach();

    String replaceBrand(String str);

    boolean shouldHideCommentIcon(Aweme aweme);

    boolean shouldShowDetailBottomReplyAction(FeedParam feedParam, Aweme aweme);
}

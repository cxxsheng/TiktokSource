package com.ss.android.ugc.aweme.profile;

import X.AbstractC1023460cdB;
import X.AbstractC19287710Rc;
import X.AbstractC19405910pK;
import X.AbstractC194740110t;
import X.AbstractC856610XcG;
import X.C03B7;
import X.C0L02;
import X.C0XZE;
import X.C1052850dOa;
import X.C10DZ;
import X.C10GO;
import X.C10VR;
import X.C10VT;
import X.C10WS;
import X.C1327980kYL;
import X.C19300110Vw;
import X.C19385110ly;
import X.C19398410o7;
import X.C19405810pJ;
import X.C19406010pL;
import X.C19574811bT;
import X.C1BT8;
import X.C801500VPl;
import X.C806850VeC;
import X.C809900Vj7;
import X.InterfaceC1017790cU2;
import X.InterfaceC1091930ePc;
import X.InterfaceC1145930foi;
import X.InterfaceC1277160jEN;
import X.InterfaceC1350000l7r;
import X.InterfaceC1477705jg;
import X.InterfaceC1571210qse;
import X.InterfaceC19266010It;
import X.InterfaceC19284810Pz;
import X.InterfaceC19298310Ve;
import X.InterfaceC19299710Vs;
import X.InterfaceC19302410Wt;
import X.InterfaceC19331810dN;
import X.InterfaceC19362810iN;
import X.InterfaceC19395910ni;
import X.InterfaceC19396310nm;
import X.InterfaceC19396510no;
import X.InterfaceC19397010nt;
import X.InterfaceC1975107hi;
import X.InterfaceC20341614br;
import X.InterfaceC2201201Ayh;
import X.InterfaceC2253061D0j;
import X.InterfaceC2264181Dcz;
import X.InterfaceC2264241Dd5;
import X.InterfaceC2330151G2w;
import X.InterfaceC414170G5s;
import X.InterfaceC539640KzH;
import X.InterfaceC5697023w;
import X.InterfaceC792710UwU;
import X.InterfaceC801690VQe;
import X.InterfaceC803270VWg;
import X.InterfaceC853830XUs;
import X.InterfaceC869940Xxl;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.router.interceptor.IInterceptor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.profile.component.MPFProfileTabClickComponent;
import com.ss.android.ugc.aweme.homepage.profile.mainpagefragment.MPFPreloadProfileComponent;
import com.ss.android.ugc.aweme.homepage.profile.mainpagefragment.MPFProfileDotComponent;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadProfileClass;
import com.ss.android.ugc.aweme.profile.api.ProfileApi;
import com.ss.android.ugc.aweme.profile.center.EntryScene;
import com.ss.android.ugc.aweme.profile.center.IEntryItem;
import com.ss.android.ugc.aweme.profile.model.EntranceHandlerParams;
import com.ss.android.ugc.aweme.profile.model.FollowBackGuideParams;
import com.ss.android.ugc.aweme.profile.model.FollowerDetail;
import com.ss.android.ugc.aweme.profile.model.NewUserCount;
import com.ss.android.ugc.aweme.profile.model.PanelParam;
import com.ss.android.ugc.aweme.profile.model.ProfileTabDotNoticeMobParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.service.IAvatarService;
import com.ss.android.ugc.aweme.profile.ui.AwemeListFragment;
import com.ss.android.ugc.aweme.profile.util.RegionLevel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.viewmodel.Resource;
import com.ss.ugc.aweme.CoverTopLeftCorner;
import com.ss.ugc.aweme.ProfileNewFollowerNotice;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class BaseProfileServiceImpl implements IProfileService {
    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ Class<?> addProfileTabInMain();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void appendCoreMobParam(String str, C03B7 c03b7, FeedParam feedParam, int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ IAvatarService avatarService();

    public abstract /* synthetic */ void blockUser(Handler handler, String str, String str2, int i, int i2);

    public abstract /* synthetic */ boolean canProfileGuideShow();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean canShowAwemeInWhiteList(Aweme aweme);

    public abstract /* synthetic */ boolean canUsePostSmartPreLoad();

    public abstract /* synthetic */ boolean checkAwemeCoverUrlModelValid(UrlModel urlModel);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void clearMarkJustFollowedFromFans();

    public abstract /* synthetic */ void clickBottomTabToLandingMyProfileTab(String str);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC19284810Pz collectionFolderService();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ Drawable createAlphaGradientDrawableV2(int i, int i2);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    @Deprecated(message = "仅供老逻辑跳转DetailActivity使用，新逻辑请自己完成列表传递")
    public abstract /* synthetic */ AbstractC1023460cdB<Aweme, ?> createAwemeModel(List<? extends Aweme> list);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ AbstractC1023460cdB<User, FollowerItemList> createFollowerFetchModel(String str, String str2);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC539640KzH createHeadUploadHelper(Activity activity, Fragment fragment, WeakHandler weakHandler, C0L02 c0l02);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ AbstractC194740110t createMoreSettingAdapter(Context context, List<? extends C19398410o7> list);

    public abstract /* synthetic */ Pair<View, ImageView> createProfileCloseFriendsMemoriesMomentView(View view);

    public abstract /* synthetic */ Pair<View, ImageView> createProfileCloseFriendsShootMomentView(View view);

    public abstract /* synthetic */ C10VR createProfileMoreItemsAction(String str, C10VT c10vt);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ C10VR createProfileMoreItemsAction(String str, C10VT c10vt, C19300110Vw c19300110Vw);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void createProfileMoreListItems(List<String> list, ViewGroup viewGroup, C10VT c10vt, User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void createProfileMoreRectItems(List<String> list, ViewGroup viewGroup, C10VT c10vt, User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ DialogFragment createProfileTabBatchDownloadFragment(String str);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ DialogFragment createProfileTabBatchManageFragment(String str);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ PublishCallback createPublishCallback();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC1571210qse createSelectCityPopWindow(Activity activity);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC1277160jEN createUpdateUserInfoTimeWatcher();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean disableProfileVisitor();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void doLandingToProfile(FragmentActivity fragmentActivity, Intent intent, TabRouteConfig tabRouteConfig);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void downloadVideo(String str, Activity activity, String str2, Video video, Function1<? super String, Unit> function1, Function0<Unit> function0);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void ecomImEvent(String str, User user, String str2, View view);

    public abstract /* synthetic */ int emptyInfoImageResource();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ View fetchLayout(Context context, int i);

    public abstract /* synthetic */ RecyclerView.ItemDecoration getAmeDecoration(int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ BaseAdapter<Aweme> getAwemeAdapter(FragmentActivity fragmentActivity, boolean z, int i, InterfaceC1477705jg interfaceC1477705jg, InterfaceC869940Xxl<? extends RecyclerView.ViewHolder> interfaceC869940Xxl, String str, String str2, boolean z2);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC1091930ePc getAwemeApi();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(AwemeListFragment.AwemeListCategory awemeListCategory);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(List<? extends Aweme> list, String str, String str2, boolean z);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(List<? extends Aweme> list, String str, String str2, boolean z, String str3);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(List<? extends Aweme> list, String str, String str2, boolean z, String str3, String str4);

    public abstract /* synthetic */ int getAwemeTypeImage();

    public abstract /* synthetic */ RecyclerView.ViewHolder getAwemeViewHolder(ViewGroup viewGroup, int i, String str, InterfaceC1477705jg interfaceC1477705jg);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC19302410Wt getBlockService();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC19298310Ve getBlockUserPresenter(int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ String getBrowseRecordPermissionCommentPanelDesc();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ String getBrowseRecordPermissionSwitchDesc();

    public abstract /* synthetic */ Map<String, String> getBtmParams(String str, View view);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ IInterceptor getCardEntryRouterInterceptor();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ String getCollectViewTabName(Object obj);

    public abstract /* synthetic */ void getCompleteUserProfileActivityInfo(MutableLiveData<Boolean> mutableLiveData);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ ImageRequest getCoverImageRequest(Aweme aweme);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ CoverTopLeftCorner getCoverTopLeftCorner(Aweme aweme);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ IEntryItem getDefaultEntryItem(EntryScene entryScene, int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC801690VQe getEasySwitchAccountData(Function5<? super C806850VeC, ? super List<C806850VeC>, ? super Set<C801500VPl>, ? super Map<String, Triple<Long, Boolean, Integer>>, ? super Boolean, Unit> function5);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC1145930foi getEditAvatarNameDialogService();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ RecyclerView.Adapter<?> getEnterpriseChallengeAdapter(boolean z, Activity activity, List<? extends Challenge> list, InterfaceC1350000l7r interfaceC1350000l7r);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ AbstractC856610XcG getFamiliarProfileGuideFillFlowTask(String str, String str2, String str3, boolean z);

    public abstract /* synthetic */ RecyclerView.Adapter<RecyclerView.ViewHolder> getFansAdapter(Context context, int i, List<? extends FollowerDetail> list, boolean z, User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ QUIModule getFeedBottomCollectModule();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ QIPresenter getFeedCollectPresenter(InterfaceC792710UwU interfaceC792710UwU);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ AbstractC19287710Rc getFireFoxFragment();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ int getFollowFromPre(Object obj);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ ProfileNewFollowerNotice getFollowerNotice();

    public abstract /* synthetic */ RecyclerView.ViewHolder getHistoryAwemeViewHolder(ViewGroup viewGroup, int i, String str, InterfaceC1477705jg interfaceC1477705jg);

    public abstract /* synthetic */ RecyclerView.ViewHolder getHistoryImageViewHolder(ViewGroup viewGroup, int i, String str, InterfaceC1477705jg interfaceC1477705jg);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ AbstractC856610XcG getIMProfileGuideFillFlowTask(String str, String str2, String str3, boolean z);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC853830XUs getIProfileDotManager();

    public abstract /* synthetic */ RecyclerView.ViewHolder getImageViewHolder(ViewGroup viewGroup, int i, String str, InterfaceC1477705jg interfaceC1477705jg);

    public abstract /* synthetic */ int getInjectEntranceViewId();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ int getLastFollowerCount(User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ int getLastFollowingCount(User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ int getLastNewHtsGreetCount(User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ int getLastNewVisitorCount(User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ BaseComponentGroup<? extends ViewModel> getMFProfileComponentGroup();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ BaseComponentGroup<? extends ViewModel> getMPFProfileComponentGroup();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC1017790cU2 getMainActivityProfileAsyncInflater(Activity activity);

    public abstract /* synthetic */ int getMainTopLeftScanDarkImageResource();

    public abstract /* synthetic */ int getMainTopLeftScanImageResource();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ int getMainTopLeftScanShadowDarkImageResource();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ int getMainTopLeftScanShadowImageResource();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public int getMessageProfile() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ QIPresenter getMusicCardCollectPresenter();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC19266010It getOrderCenterManager();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ String getPcGuideSchema();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ PostSerialType getPostCacheSerialType();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ Fragment getPostCollectInfoFragment(Aweme aweme, Bundle bundle);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ C1052850dOa getPostLocalStoreType();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC803270VWg getProfileApi();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ Intent getProfileCollectionPageIntent(Context context);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ List<BaseComponent<ViewModel>> getProfileComponents();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC1975107hi getProfileExperiment();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ C0XZE getProfileLargeFontModeUtil();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ C1052850dOa getProfileLocalStoreType();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC19299710Vs getProfileMoreItemViewModel(Fragment fragment);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ int getProfilePopupLocationDrawable();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ AbstractC1023460cdB<Aweme, FeedItemList> getProfilePostAwemeModel(String str, String str2, boolean z, int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC19396510no getProfilePreloadManager();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC414170G5s getProfilePushSettingManager();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ IInterceptor getProfileSchemaInterceptor();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC20341614br getProfileSyncHelper();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ View getProfileTabEmptyStatusView(Context context, User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ IInterceptor getProfileUserActivityPreloadInterceptor();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC2264241Dd5 getProfileWeakPostAbility();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC5697023w getProfileYellowPointUtils();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ C10GO getQuickCollectPopupWindowHorizontal(PanelParam panelParam);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ C10GO getQuickCollectPopupWindowVertical(PanelParam panelParam);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC2264181Dcz getRecordAbility();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ int getSetCoverActionIconResId(Aweme aweme, NewFaceSticker newFaceSticker);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ String getTabNameByType(int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ View getUserInfoBelowHeadView(Context context, int i, User user);

    public abstract /* synthetic */ View getUserProfileMainPageEmptyView(Context context);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC19331810dN getUserProfileTaskManager();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean handleScannedUserProfileUrl(String str, RenamedArrayMap<String, Object> renamedArrayMap);

    public abstract /* synthetic */ void injectEntranceView(FrameLayout frameLayout, EntranceHandlerParams entranceHandlerParams);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isBrowseRecordBarrageEnabled();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isDouyinOfficialEffectArtist(User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isEffectArtist(User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isEnableProfileEmptyStatusUIOptExp();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isFollowerCountNotAvailable(User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isFollowerNoticeExperimentEnable();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isFollowingCountNotAvailable(User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isFromGeneralSearchOutflow(Object obj);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isInMainPageProfile(FragmentActivity fragmentActivity);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isInstalledCardEntry(int i, User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isLandingToProfile(Intent intent);

    public abstract /* synthetic */ boolean isLikeToCollectPlanB();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isMyProfileFragment(Object obj);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isProfileFeedBottomCollectView(Object obj);

    public abstract /* synthetic */ boolean isProfileFragment(Object obj);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isShootDraftMixed();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isShowUpdateUserInfoDialog(boolean z);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isShownCardEntry(int i, User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isSlideSceneRequestOptEnable();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isUnwatchedCollectionVideo(Aweme aweme);

    public abstract /* synthetic */ boolean isUserBanned(User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean isUserProfileActivity(Object obj);

    public abstract /* synthetic */ boolean isUserStateFragment(Object obj);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void jumpToAvatarWithoutView(Activity activity, Bundle bundle);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void loadImageFromGeckoAsyncForProfile(String str, String str2, View view);

    public abstract /* synthetic */ void loadImageFromGeckoSyncForProfile(String str, String str2, View view);

    public abstract /* synthetic */ void logConnectedRelationView(String str);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void markFamiliarRecommendInterest();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void markFollowerNoticeRead(String str, String str2);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void markJustFollowedFromFans(String str);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void markJustFollowedFromVideo(Aweme aweme, String str);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void markPostTabSerialStyleGuideShown();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ C1BT8 mateGuideService();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void mobFollowFromRecommendCard(Aweme aweme, String str, String str2, int i, long j, String str3, String str4);

    public abstract /* synthetic */ void mobProfileTabDotNotice(ProfileTabDotNoticeMobParams profileTabDotNoticeMobParams);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean multiAccountReverseCloseEntrance();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean multiAccountReverseCloseEntrance2();

    public abstract /* synthetic */ <T extends Activity> void navSide(Activity activity, Class<T> cls);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean needCloudGameUIPreload();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean needCollectsInfoWhenCollect();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean needLikeToCollectBtn(Aweme aweme, FeedParam feedParam);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean needOpenCollectFolderPageBySchema(Uri uri);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean needRedirectToCollectionPage(Uri uri);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean needShowAddMateButton(User user);

    public boolean needShowCompleteProfileGuide() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC2201201Ayh newAvatarPresenter();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ DialogFragment newProfileEditLocationFragmentInstance(String str, String str2, Function1<? super String, Unit> function1);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC19362810iN newProfileTagLayoutManager(LinearLayout linearLayout, int i, boolean z, boolean z2, boolean z3);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void notifyUserTabChange(User user);

    public abstract /* synthetic */ void onBindHistoryCardBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<? extends Aweme> list, String str);

    public abstract /* synthetic */ void onBindHistoryListBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<? extends Aweme> list, String str, Map<String, Long> map);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void onFeedItemUnselected();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void onMyProfileFragmentBottomTabClick(Object obj, Activity activity);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void openEcomImPage(View view, User user);

    public abstract /* synthetic */ InterfaceC2330151G2w parseProfileLocationWrapper(Context context, List<? extends RegionLevel> list);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC2330151G2w parseProfileLocationWrapperV3(Context context, List<C1327980kYL> list);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void preloadMyProfile(FragmentActivity fragmentActivity);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ List<Class<?>> preloadProfileClass();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ FeedItemList preloadUserPostList(String str, String str2, int i, String str3);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void preloadView(FragmentActivity fragmentActivity);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ C10DZ profileOutExpService();

    public abstract /* synthetic */ boolean profilePageNeedScrollToTopForPosition(RecyclerView recyclerView, int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void profilePostAwemeSendRequest(BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> baseListPresenter, int i, String str, int i2, String str2);

    public abstract /* synthetic */ boolean profileRefactorV3Enable();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean profileVisitorSwitchAutoOff(User user);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void queryProfileResponseWithDoubleId(Handler handler, String str, String str2, String str3, int i, int i2);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void queryProfileWithId(Handler handler, String str, int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void recordAnchorAction(String str, int i, int i2);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void recordLiveComponentAction(String str, Map<String, String> map);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void recoverCurStatusBarFontColor(Activity activity);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void refreshUserProfile(Integer num);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ List<Class<? extends IDLXBridgeMethod>> registerProfileModuleXBridge();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void removeFollower(LifecycleOwner lifecycleOwner, String str, String str2, Consumer<BaseResponse> consumer, Consumer<Throwable> consumer2);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void removeFollowerDelegate(LifecycleOwner lifecycleOwner, User user, Consumer<BaseResponse> consumer, Consumer<Throwable> consumer2);

    public abstract /* synthetic */ void removeHtsFollower(LifecycleOwner lifecycleOwner, String str, String str2, Consumer<BaseResponse> consumer, Consumer<Throwable> consumer2);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void reportPandaMonitorOnBackground(boolean z);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void requestNewUserCount(MutableLiveData<Resource<NewUserCount>> mutableLiveData, int i);

    public abstract /* synthetic */ void searchNearbySchoolList(Handler handler, boolean z);

    public abstract /* synthetic */ void sendUrgeRequest(User user, InterfaceC19395910ni interfaceC19395910ni);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void sendUrgeRequest(String str, List<String> list, String str2, Function1<? super String, Unit> function1);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void showBigCollectAni(View view, Aweme aweme, Activity activity);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void showBlockSeeMeDialog(Context context, User user, WeakHandler weakHandler, DialogInterface.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener, String str, int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void showBlockSeeMeDialogForCustom(Context context, User user, WeakHandler weakHandler, DialogInterface.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener, C10WS c10ws);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void showCancelFollowPrivateAccountDialog(Context context, Function1<? super Integer, Unit> function1);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void showFollowBackDialog(FollowBackGuideParams followBackGuideParams);

    public abstract /* synthetic */ boolean showLongVideoVV(User user);

    public abstract /* synthetic */ void showMentionItemPrivacyChangePanel(Fragment fragment, Aweme aweme);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean showProfileVisitorSwitch(User user, boolean z);

    public boolean showRemindUserCompleteProfileDialog(Context context, String str, String str2, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public boolean showRemindUserCompleteProfileDialogAfterFollow(Context context, String str, String str2, User user, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        return false;
    }

    public void showRemoveFollowerDialog(FragmentManager fragmentManager, User user, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void showSearchSchoolDialog(Activity activity, InterfaceC19396310nm interfaceC19396310nm, String str);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void showUpdateUserDialogIfNeeded(Activity activity, InterfaceC2201201Ayh interfaceC2201201Ayh, Fragment fragment, boolean z);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ Observable<String> startChooseAvatar(FragmentActivity fragmentActivity, String str);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void storeNewHtsGreetCount(User user, int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void storeNewVisitorCount(User user, int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void storePostSerialType(PostSerialType postSerialType);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ InterfaceC2253061D0j storyTabService();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean supportDarkMode();

    public abstract /* synthetic */ boolean supportProfile(Aweme aweme);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void syncAwemeItemToManager(FeedItemList feedItemList, boolean z, int i, int i2);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void syncDetailFeedWithProfile(String str, String str2, List<Aweme> list, int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void toProfilePageFragment(Object obj, boolean z, String str);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void tryReportCountMismatch(String str, String str2, int i, int i2, boolean z);

    public abstract /* synthetic */ boolean tryToShowProfileGuide(FragmentManager fragmentManager, Bundle bundle);

    public abstract /* synthetic */ DialogFragment tryToShowProfileGuideByPopViewManager(FragmentManager fragmentManager, Bundle bundle);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void updateLocalCollectFolderCache(List<FavoritesFolderInfo> list);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void updateProfileActivityEntranceVisibility(Fragment fragment);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ Single<BaseResponse> updateSettingItem(String str, int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void updateTabLock(Fragment fragment, int i, boolean z);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ void userConfirmPrivacyDialog();

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public abstract /* synthetic */ boolean willShowTab(User user, int i);

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public C809900Vj7 getAccountService() {
        return C809900Vj7.LIZ;
    }

    public InterfaceC19397010nt getPostscriptService() {
        return new InterfaceC19397010nt() { // from class: X.10nn
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public Class<? extends CommonPageFragment> getProfilePageClass() {
        return ProfilePageFragmentV2.class;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public Object getPushSettingCallback() {
        return PushSettingManager.a;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public BaseComponent<? extends ViewModel> getMPFPreloadProfileComponent() {
        return new MPFPreloadProfileComponent();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public BaseComponent<? extends ViewModel> getMPFProfileDotComponent() {
        return new MPFProfileDotComponent();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public BaseComponent<? extends ViewModel> getMPFProfileTabClickComponent() {
        return new MPFProfileTabClickComponent();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public LegoTask getPreloadProfileClass() {
        return new PreloadProfileClass();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public UserPresenter newUserPresenter() {
        return new UserPresenter();
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public boolean isProfileTabShowing() {
        Fragment fragmentTe1;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (fragmentTe1 = bottomTabAbility.te1("homepage_profile")) == null || !fragmentTe1.getUserVisibleHint()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public boolean needShowCompleteProfileGuideBar() {
        boolean z;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser.getProfileCompletion() > 0.0f && curUser.getProfileCompletion() <= 0.7f) {
            z = true;
        } else {
            z = false;
        }
        if (needShowCompleteProfileGuide()) {
            if (z || curUser.nicknameUpdateReminder() || curUser.avatarUpdateReminder()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public void preloadEcomMyProfile(Function1<? super Unit, Unit> preloadConfig) {
        Intrinsics.checkNotNullParameter(preloadConfig, "preloadConfig");
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public void preloadProfile(FragmentActivity activity, String pageName) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        System.out.println("empty block");
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public User queryUser(String url, boolean z, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        return ProfileApi.LIZJ(url, z, str);
    }

    public void turnToutiao(Context context, FollowerDetail fansModel, User user) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fansModel, "fansModel");
        Intrinsics.checkNotNullParameter(user, "user");
        new C19574811bT().LIZIZ(context, fansModel, user, null);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public String userUrl(String str, String str2, String str3, int i) {
        return ProfileApi.LJFF(str, str2, null, i, -1, "BaseProfileServiceImpl_userUrl", 0, null, null, false);
    }

    @Override // com.ss.android.ugc.aweme.profile.IProfileService
    public AbstractC19405910pK createSearchIMUserViewHolder(LifecycleOwner owner, ViewGroup parent, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        C19405810pJ c19405810pJLLLLZIL = C19406010pL.LLLLZIL(owner, parent, bundle);
        Intrinsics.checkNotNullExpressionValue(c19405810pJLLLLZIL, "createSearchViewHolder(...)");
        return c19405810pJLLLLZIL;
    }

    public void queryProfileResponseWithDoubleId(Handler handler, String str, String str2, String uniqueId, int i) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        C19385110ly.LIZ(handler, str, str2, uniqueId, i, -1, "BaseProfileImpl_queryProfileWithDoubleId");
    }
}

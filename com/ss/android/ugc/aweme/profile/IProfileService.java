package com.ss.android.ugc.aweme.profile;

import X.AbstractC1023460cdB;
import X.AbstractC19287710Rc;
import X.AbstractC19405910pK;
import X.AbstractC194740110t;
import X.AbstractC856610XcG;
import X.C03B7;
import X.C0L02;
import X.C0VVC;
import X.C0XZE;
import X.C1052850dOa;
import X.C10DZ;
import X.C10GO;
import X.C10VR;
import X.C10VT;
import X.C10WS;
import X.C1327980kYL;
import X.C19300110Vw;
import X.C19398410o7;
import X.C1BT8;
import X.C801500VPl;
import X.C806850VeC;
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
import X.InterfaceC19396310nm;
import X.InterfaceC19396510no;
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
import android.widget.LinearLayout;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.router.interceptor.IInterceptor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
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
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.profile.center.EntryScene;
import com.ss.android.ugc.aweme.profile.center.IEntryItem;
import com.ss.android.ugc.aweme.profile.model.FollowBackGuideParams;
import com.ss.android.ugc.aweme.profile.model.NewUserCount;
import com.ss.android.ugc.aweme.profile.model.PanelParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.IUserPresenter;
import com.ss.android.ugc.aweme.profile.service.IAvatarService;
import com.ss.android.ugc.aweme.profile.ui.AwemeListFragment;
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
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;

/* loaded from: classes33.dex */
public interface IProfileService {
    Class<?> addProfileTabInMain();

    void appendCoreMobParam(String str, C03B7 c03b7, FeedParam feedParam, int i);

    IAvatarService avatarService();

    boolean canShowAwemeInWhiteList(Aweme aweme);

    void clearMarkJustFollowedFromFans();

    InterfaceC19284810Pz collectionFolderService();

    Drawable createAlphaGradientDrawableV2(int i, int i2);

    @Deprecated(message = "仅供老逻辑跳转DetailActivity使用，新逻辑请自己完成列表传递")
    AbstractC1023460cdB<Aweme, ?> createAwemeModel(List<? extends Aweme> list);

    AbstractC1023460cdB<User, FollowerItemList> createFollowerFetchModel(String str, String str2);

    InterfaceC539640KzH createHeadUploadHelper(Activity activity, Fragment fragment, WeakHandler weakHandler, C0L02 c0l02);

    AbstractC194740110t createMoreSettingAdapter(Context context, List<? extends C19398410o7> list);

    C10VR createProfileMoreItemsAction(String str, C10VT c10vt, C19300110Vw c19300110Vw);

    void createProfileMoreListItems(List<String> list, ViewGroup viewGroup, C10VT c10vt, User user);

    void createProfileMoreRectItems(List<String> list, ViewGroup viewGroup, C10VT c10vt, User user);

    DialogFragment createProfileTabBatchDownloadFragment(String str);

    DialogFragment createProfileTabBatchManageFragment(String str);

    PublishCallback createPublishCallback();

    AbstractC19405910pK createSearchIMUserViewHolder(LifecycleOwner lifecycleOwner, ViewGroup viewGroup, int i, Bundle bundle);

    InterfaceC1571210qse createSelectCityPopWindow(Activity activity);

    InterfaceC1277160jEN createUpdateUserInfoTimeWatcher();

    boolean disableProfileVisitor();

    void doLandingToProfile(FragmentActivity fragmentActivity, Intent intent, TabRouteConfig tabRouteConfig);

    void downloadVideo(String str, Activity activity, String str2, Video video, Function1<? super String, Unit> function1, Function0<Unit> function0);

    void ecomImEvent(String str, User user, String str2, View view);

    View fetchLayout(Context context, int i);

    C0VVC getAccountService();

    BaseAdapter<Aweme> getAwemeAdapter(FragmentActivity fragmentActivity, boolean z, int i, InterfaceC1477705jg interfaceC1477705jg, InterfaceC869940Xxl<? extends RecyclerView.ViewHolder> interfaceC869940Xxl, String str, String str2, boolean z2);

    InterfaceC1091930ePc getAwemeApi();

    AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(AwemeListFragment.AwemeListCategory awemeListCategory);

    AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(List<? extends Aweme> list, String str, String str2, boolean z);

    AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(List<? extends Aweme> list, String str, String str2, boolean z, String str3);

    AbstractC1023460cdB<Aweme, FeedItemList> getAwemeModel(List<? extends Aweme> list, String str, String str2, boolean z, String str3, String str4);

    InterfaceC19302410Wt getBlockService();

    InterfaceC19298310Ve getBlockUserPresenter(int i);

    String getBrowseRecordPermissionCommentPanelDesc();

    String getBrowseRecordPermissionSwitchDesc();

    IInterceptor getCardEntryRouterInterceptor();

    String getCollectViewTabName(Object obj);

    ImageRequest getCoverImageRequest(Aweme aweme);

    CoverTopLeftCorner getCoverTopLeftCorner(Aweme aweme);

    IEntryItem getDefaultEntryItem(EntryScene entryScene, int i);

    InterfaceC801690VQe getEasySwitchAccountData(Function5<? super C806850VeC, ? super List<C806850VeC>, ? super Set<C801500VPl>, ? super Map<String, Triple<Long, Boolean, Integer>>, ? super Boolean, Unit> function5);

    InterfaceC1145930foi getEditAvatarNameDialogService();

    RecyclerView.Adapter<?> getEnterpriseChallengeAdapter(boolean z, Activity activity, List<? extends Challenge> list, InterfaceC1350000l7r interfaceC1350000l7r);

    AbstractC856610XcG getFamiliarProfileGuideFillFlowTask(String str, String str2, String str3, boolean z);

    QUIModule getFeedBottomCollectModule();

    QIPresenter getFeedCollectPresenter(InterfaceC792710UwU interfaceC792710UwU);

    AbstractC19287710Rc getFireFoxFragment();

    int getFollowFromPre(Object obj);

    ProfileNewFollowerNotice getFollowerNotice();

    AbstractC856610XcG getIMProfileGuideFillFlowTask(String str, String str2, String str3, boolean z);

    InterfaceC853830XUs getIProfileDotManager();

    int getLastFollowerCount(User user);

    int getLastFollowingCount(User user);

    int getLastNewHtsGreetCount(User user);

    int getLastNewVisitorCount(User user);

    BaseComponentGroup<? extends ViewModel> getMFProfileComponentGroup();

    BaseComponent<? extends ViewModel> getMPFPreloadProfileComponent();

    BaseComponentGroup<? extends ViewModel> getMPFProfileComponentGroup();

    BaseComponent<? extends ViewModel> getMPFProfileDotComponent();

    BaseComponent<? extends ViewModel> getMPFProfileTabClickComponent();

    InterfaceC1017790cU2 getMainActivityProfileAsyncInflater(Activity activity);

    int getMainTopLeftScanShadowDarkImageResource();

    int getMainTopLeftScanShadowImageResource();

    int getMessageProfile();

    QIPresenter getMusicCardCollectPresenter();

    InterfaceC19266010It getOrderCenterManager();

    String getPcGuideSchema();

    List<Aweme> getPostCacheFeedItemList();

    PostSerialType getPostCacheSerialType();

    Fragment getPostCollectInfoFragment(Aweme aweme, Bundle bundle);

    C1052850dOa getPostLocalStoreType();

    LegoTask getPreloadProfileClass();

    InterfaceC803270VWg getProfileApi();

    Intent getProfileCollectionPageIntent(Context context);

    List<BaseComponent<ViewModel>> getProfileComponents();

    InterfaceC1975107hi getProfileExperiment();

    C0XZE getProfileLargeFontModeUtil();

    C1052850dOa getProfileLocalStoreType();

    InterfaceC19299710Vs getProfileMoreItemViewModel(Fragment fragment);

    Class<? extends CommonPageFragment> getProfilePageClass();

    int getProfilePopupLocationDrawable();

    AbstractC1023460cdB<Aweme, FeedItemList> getProfilePostAwemeModel(String str, String str2, boolean z, int i);

    InterfaceC19396510no getProfilePreloadManager();

    InterfaceC414170G5s getProfilePushSettingManager();

    IInterceptor getProfileSchemaInterceptor();

    InterfaceC20341614br getProfileSyncHelper();

    View getProfileTabEmptyStatusView(Context context, User user);

    IInterceptor getProfileUserActivityPreloadInterceptor();

    InterfaceC2264241Dd5 getProfileWeakPostAbility();

    InterfaceC5697023w getProfileYellowPointUtils();

    Object getPushSettingCallback();

    C10GO getQuickCollectPopupWindowHorizontal(PanelParam panelParam);

    C10GO getQuickCollectPopupWindowVertical(PanelParam panelParam);

    InterfaceC2264181Dcz getRecordAbility();

    int getSetCoverActionIconResId(Aweme aweme, NewFaceSticker newFaceSticker);

    String getTabNameByType(int i);

    View getUserInfoBelowHeadView(Context context, int i, User user);

    InterfaceC19331810dN getUserProfileTaskManager();

    boolean handleScannedUserProfileUrl(String str, RenamedArrayMap<String, Object> renamedArrayMap);

    boolean isBrowseRecordBarrageEnabled();

    boolean isDouyinOfficialEffectArtist(User user);

    boolean isEffectArtist(User user);

    boolean isEnableProfileEmptyStatusUIOptExp();

    boolean isFollowerCountNotAvailable(User user);

    boolean isFollowerNoticeExperimentEnable();

    boolean isFollowingCountNotAvailable(User user);

    boolean isFromGeneralSearchOutflow(Object obj);

    boolean isInMainPageProfile(FragmentActivity fragmentActivity);

    boolean isInstalledCardEntry(int i, User user);

    boolean isLandingToProfile(Intent intent);

    boolean isMyProfileFragment(Object obj);

    boolean isProfileFeedBottomCollectView(Object obj);

    boolean isProfileTabShowing();

    boolean isShootDraftMixed();

    boolean isShowUpdateUserInfoDialog(boolean z);

    boolean isShownCardEntry(int i, User user);

    boolean isSlideSceneRequestOptEnable();

    boolean isUnwatchedCollectionVideo(Aweme aweme);

    boolean isUserProfileActivity(Object obj);

    void jumpToAvatarWithoutView(Activity activity, Bundle bundle);

    void loadImageFromGeckoAsyncForProfile(String str, String str2, View view);

    void loadPostCacheFile();

    void markFamiliarRecommendInterest();

    void markFollowerNoticeRead(String str, String str2);

    void markJustFollowedFromFans(String str);

    void markJustFollowedFromVideo(Aweme aweme, String str);

    void markPostTabSerialStyleGuideShown();

    C1BT8 mateGuideService();

    void mobFollowFromRecommendCard(Aweme aweme, String str, String str2, int i, long j, String str3, String str4);

    boolean multiAccountReverseCloseEntrance();

    boolean multiAccountReverseCloseEntrance2();

    boolean needCloudGameUIPreload();

    boolean needCollectsInfoWhenCollect();

    boolean needLikeToCollectBtn(Aweme aweme, FeedParam feedParam);

    boolean needOpenCollectFolderPageBySchema(Uri uri);

    boolean needRedirectToCollectionPage(Uri uri);

    boolean needShowAddMateButton(User user);

    boolean needShowCompleteProfileGuideBar();

    InterfaceC2201201Ayh newAvatarPresenter();

    DialogFragment newProfileEditLocationFragmentInstance(String str, String str2, Function1<? super String, Unit> function1);

    InterfaceC19362810iN newProfileTagLayoutManager(LinearLayout linearLayout, int i, boolean z, boolean z2, boolean z3);

    IUserPresenter newUserPresenter();

    void notifyUserTabChange(User user);

    void onFeedItemUnselected();

    void onMyProfileFragmentBottomTabClick(Object obj, Activity activity);

    void openEcomImPage(View view, User user);

    InterfaceC2330151G2w parseProfileLocationWrapperV3(Context context, List<C1327980kYL> list);

    void preloadEcomMyProfile(Function1<? super Unit, Unit> function1);

    void preloadMyProfile(FragmentActivity fragmentActivity);

    void preloadProfile(FragmentActivity fragmentActivity, String str);

    List<Class<?>> preloadProfileClass();

    FeedItemList preloadUserPostList(String str, String str2, int i, String str3);

    void preloadView(FragmentActivity fragmentActivity);

    C10DZ profileOutExpService();

    void profilePostAwemeSendRequest(BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> baseListPresenter, int i, String str, int i2, String str2);

    boolean profileVisitorSwitchAutoOff(User user);

    void queryProfileResponseWithDoubleId(Handler handler, String str, String str2, String str3, int i, int i2);

    void queryProfileWithId(Handler handler, String str, int i);

    User queryUser(String str, boolean z, String str2);

    void recordAnchorAction(String str, int i, int i2);

    void recordLiveComponentAction(String str, Map<String, String> map);

    void recoverCurStatusBarFontColor(Activity activity);

    void refreshUserProfile(Integer num);

    List<Class<? extends IDLXBridgeMethod>> registerProfileModuleXBridge();

    void removeFollower(LifecycleOwner lifecycleOwner, String str, String str2, Consumer<BaseResponse> consumer, Consumer<Throwable> consumer2);

    void removeFollowerDelegate(LifecycleOwner lifecycleOwner, User user, Consumer<BaseResponse> consumer, Consumer<Throwable> consumer2);

    void reportPandaMonitorOnBackground(boolean z);

    void requestNewUserCount(MutableLiveData<Resource<NewUserCount>> mutableLiveData, int i);

    void sendUrgeRequest(String str, List<String> list, String str2, Function1<? super String, Unit> function1);

    void showBigCollectAni(View view, Aweme aweme, Activity activity);

    void showBlockSeeMeDialog(Context context, User user, WeakHandler weakHandler, DialogInterface.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener, String str, int i);

    void showBlockSeeMeDialogForCustom(Context context, User user, WeakHandler weakHandler, DialogInterface.OnClickListener onClickListener, DialogInterface.OnCancelListener onCancelListener, C10WS c10ws);

    void showCancelFollowPrivateAccountDialog(Context context, Function1<? super Integer, Unit> function1);

    void showFollowBackDialog(FollowBackGuideParams followBackGuideParams);

    boolean showProfileVisitorSwitch(User user, boolean z);

    boolean showRemindUserCompleteProfileDialogAfterFollow(Context context, String str, String str2, User user, int i);

    void showSearchSchoolDialog(Activity activity, InterfaceC19396310nm interfaceC19396310nm, String str);

    void showUpdateUserDialogIfNeeded(Activity activity, InterfaceC2201201Ayh interfaceC2201201Ayh, Fragment fragment, boolean z);

    Observable<String> startChooseAvatar(FragmentActivity fragmentActivity, String str);

    void storeNewHtsGreetCount(User user, int i);

    void storeNewVisitorCount(User user, int i);

    void storePostSerialType(PostSerialType postSerialType);

    InterfaceC2253061D0j storyTabService();

    boolean supportDarkMode();

    void syncAwemeItemToManager(FeedItemList feedItemList, boolean z, int i, int i2);

    void syncDetailFeedWithProfile(String str, String str2, List<Aweme> list, int i);

    void toProfilePageFragment(Object obj, boolean z, String str);

    void tryReportCountMismatch(String str, String str2, int i, int i2, boolean z);

    void updateLocalCollectFolderCache(List<FavoritesFolderInfo> list);

    void updateProfileActivityEntranceVisibility(Fragment fragment);

    Single<BaseResponse> updateSettingItem(String str, int i);

    void updateTabLock(Fragment fragment, int i, boolean z);

    void userConfirmPrivacyDialog();

    String userUrl(String str, String str2, String str3, int i);

    boolean willShowTab(User user, int i);
}

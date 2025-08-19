package com.ss.android.ugc.aweme.message2.onlinelist;

import X.AbstractC1864240yVH;
import X.C01G2;
import X.C0FQE;
import X.C0ULS;
import X.C1730100v0v;
import X.C1738320vEB;
import X.C1750190vXK;
import X.C1750480vXn;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1847890y4u;
import X.C1848800y6N;
import X.C1849720y7r;
import X.C1849860y85;
import X.C1850650y9M;
import X.C1851000y9v;
import X.C1851030y9y;
import X.C1851040y9z;
import X.C1851050yA0;
import X.C1851060yA1;
import X.C1851080yA3;
import X.C1851090yA4;
import X.C1851100yA5;
import X.C1851110yA6;
import X.C1851220yAH;
import X.C1851230yAI;
import X.C1851270yAM;
import X.C1851290yAO;
import X.C1851480yAh;
import X.C1851490yAi;
import X.C1852390yCA;
import X.C1852590yCU;
import X.C1852610yCW;
import X.C1852670yCc;
import X.C1852790yCo;
import X.C1853530yE0;
import X.C1854520yFb;
import X.C1865870yXu;
import X.C198100im;
import X.C198200in;
import X.C240100pY;
import X.C482901nc;
import X.C510040Jsd;
import X.C568800MCl;
import X.C8155030k;
import X.C960410azU;
import X.InterfaceC1850980y9t;
import X.InterfaceC1851070yA2;
import X.InterfaceC1851280yAN;
import X.InterfaceC1851540yAn;
import X.RunnableC788370UpU;
import android.content.Context;
import android.text.format.DateUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.utils.ListUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.abtest.ABIMBirthdayEmojiSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMSkyLightBirthdayModifyShow;
import com.ss.android.ugc.aweme.im.abtest.ImSkylightFlashFix;
import com.ss.android.ugc.aweme.im.abtest.ImSkylightFlashFixOtherInfo;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImSelfAvatarOptimizeIsVaild;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.GroupSort;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.SkyLightGroupSort;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserPreloader;
import com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.ImSkylightPreloader;
import com.ss.android.ugc.aweme.im.sdk.relations.OnlineUserRecommendPresenter;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.OnlineListPrivacySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.SchoolDailyShoot;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.TopRecommendOnlineUserListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ActiveStatusInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BirthdayInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.MentionFeedInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.PromotInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.SchoolInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.SelfRecommendInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.ShareAwemeFeedInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopOnlineListFilterInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.VirtualAvatarHost;
import com.ss.android.ugc.aweme.im.sdk.relations.vh.components.click.SklightCommonClickComponent;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.message2.onlinelist.controller.LongClickController;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.Disposable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS104S0110000_36;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.ALambdaS4S1211000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS67S0010000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class TopOnlineLogic extends BasicRipsLogic<C1852670yCc> implements InterfaceC1851540yAn, InterfaceC1851070yA2, TopOnlineApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1851290yAO Companion;
    public static final Set<Class<? extends BaseInfo>> imSceneInfo;
    public static boolean isRefreshScrollToTop;
    public static RecommendUserResponse recommendUserResponse;
    public final C1851050yA0 closeFriendsController;
    public final CoroutineScope coroutineScope;
    public final List<BaseInfo> data;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public boolean hasPendingRequest;
    public boolean isSessionListVisible;
    public final MutableLiveData<BaseInfo> itemChangeEvent;
    public final MutableLiveData<Unit> itemChangeEventForResume;
    public final MutableLiveData<BaseInfo> itemRemoveEvent;
    public long lastFetchTime;
    public final LongClickController longClickController;
    public final Lazy mEnableHideListIfPrivacySwitchOff$delegate;
    public List<BaseInfo> mFakeData;
    public final Lazy mFakeDataAll$delegate;
    public final int mFriendsCount;
    public volatile Disposable mSortDisposable;
    public final boolean mUserLogin;
    public final C1851090yA4 mentionFeedController;
    public final MutableLiveData<String> onHiddenChange;
    public final C1851270yAM pRSListener;
    public final C1851080yA3 pastMemoryController;
    public final InterfaceC1851280yAN presenter;
    public final MutableLiveData<Boolean> recyclerViewVisible;
    public final MutableLiveData<Unit> refreshEvent;
    public final MutableLiveData<Unit> removeRecommendGroupChatEvent;
    public final MutableLiveData<Unit> removeSchoolEvent;
    public final C1851040y9z schoolDailyController;
    public final MutableLiveData<Unit> scrollToTopEvent;
    public final C1851110yA6 shareFeedController;
    public final ReadOnlyProperty topOnlineFolderApi$delegate;
    public final MutableLiveData<Unit> updateBubbleEvent;
    public C1851030y9y userActiveStatusController;
    public C1851230yAI userStatusController;
    public final C1851060yA1 virtualAvatarController;

    public final C1851050yA0 getCloseFriendsController() {
        return this.closeFriendsController;
    }

    public final MutableLiveData<BaseInfo> getItemChangeEvent() {
        return this.itemChangeEvent;
    }

    public final MutableLiveData<Unit> getItemChangeEventForResume() {
        return this.itemChangeEventForResume;
    }

    public final MutableLiveData<BaseInfo> getItemRemoveEvent() {
        return this.itemRemoveEvent;
    }

    public final LongClickController getLongClickController() {
        return this.longClickController;
    }

    public final C1851090yA4 getMentionFeedController() {
        return this.mentionFeedController;
    }

    public final MutableLiveData<String> getOnHiddenChange() {
        return this.onHiddenChange;
    }

    public final C1851080yA3 getPastMemoryController() {
        return this.pastMemoryController;
    }

    public final MutableLiveData<Boolean> getRecyclerViewVisible() {
        return this.recyclerViewVisible;
    }

    public final MutableLiveData<Unit> getRefreshEvent() {
        return this.refreshEvent;
    }

    public final MutableLiveData<Unit> getRemoveRecommendGroupChatEvent() {
        return this.removeRecommendGroupChatEvent;
    }

    public final MutableLiveData<Unit> getRemoveSchoolEvent() {
        return this.removeSchoolEvent;
    }

    public final C1851040y9z getSchoolDailyController() {
        return this.schoolDailyController;
    }

    public final MutableLiveData<Unit> getScrollToTopEvent() {
        return this.scrollToTopEvent;
    }

    public final C1851110yA6 getShareFeedController() {
        return this.shareFeedController;
    }

    public final MutableLiveData<Unit> getUpdateBubbleEvent() {
        return this.updateBubbleEvent;
    }

    public final C1851030y9y getUserActiveStatusController() {
        return this.userActiveStatusController;
    }

    public final C1851230yAI getUserStatusController() {
        return this.userStatusController;
    }

    public final C1851060yA1 getVirtualAvatarController() {
        return this.virtualAvatarController;
    }

    public static final class TopOnlinePreloader extends AbstractC1864240yVH {
        public static final TopOnlinePreloader LJ = new TopOnlinePreloader();
        public static final C1852610yCW<List<BaseInfo>> LJFF = new C1852610yCW<>(AFLambdaS334S0000000_36.get$arr$(786));

        public TopOnlinePreloader() {
            super("top_online_preloader");
        }

        public static List LJI() {
            if (C01G2.LIZ(2)) {
                C1852610yCW<List<BaseInfo>> c1852610yCW = LJFF;
                c1852610yCW.LIZ();
                List<BaseInfo> list = c1852610yCW.LIZIZ;
                if (list == null) {
                    return new ArrayList();
                }
                return list;
            }
            C1852610yCW<List<BaseInfo>> c1852610yCW2 = LJFF;
            c1852610yCW2.LIZ();
            List<BaseInfo> list2 = c1852610yCW2.LIZIZ;
            Intrinsics.checkNotNull(list2);
            return list2;
        }

        @Override // X.AbstractC1864240yVH
        public final void LIZLLL(Context activity) {
            C1865870yXu preloader = C1865870yXu.LIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(preloader, "preloader");
            HashMap<String, Pair<Boolean, String>> map = BaseUserViewHolder.E;
            C1865870yXu.LIZIZ(R.layout.__res_0x7f0d1a5a, activity, 5, "IMTopRecommendOnlineUserItemNitaView");
            C1865870yXu.LIZIZ(R.layout.__res_0x7f0d1a5a, activity, 1, "IMTopRecommendOnlineUserLargeNewItemNitaView");
            if (C1852590yCU.LIZIZ) {
                int i = C1852390yCA.f;
                C1865870yXu.LIZIZ(R.layout.__res_0x7f0d1a4f, activity, C1852590yCU.LJ, "IMTopRecommendOnlineSkylightNitaView");
            }
        }

        @Override // X.AbstractC1864240yVH
        public final void LIZJ(Context activity, RunnableC788370UpU taskCollector) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(taskCollector, "taskCollector");
            taskCollector.LIZ(AFLambdaS334S0000000_36.get$arr$(787));
            ImSkylightPreloader.LIZ();
            SessionCacheManager.LIZ.getClass();
            SessionCacheManager.LJIIL(true);
        }
    }

    private final boolean needMoveSelfToFirst() {
        return isPrivacySettingOff();
    }

    @Override // X.InterfaceC1851070yA2
    public List<BaseInfo> getAdapterData() {
        return CollectionsKt___CollectionsKt.toMutableList((Collection) this.data);
    }

    @Override // X.InterfaceC1851070yA2, com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineApi
    public List<BaseInfo> getData() {
        return CollectionsKt___CollectionsKt.toMutableList((Collection) this.data);
    }

    @Override // X.InterfaceC1851070yA2
    public RecommendUserResponse getResponse() {
        Companion.getClass();
        return recommendUserResponse;
    }

    public final void scrollToTopPosition() {
        this.scrollToTopEvent.setValue(Unit.INSTANCE);
    }

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final boolean getMEnableHideListIfPrivacySwitchOff() {
        return ((Boolean) this.mEnableHideListIfPrivacySwitchOff$delegate.getValue()).booleanValue();
    }

    private final RecommendUserResponse getMFakeDataAll() {
        return (RecommendUserResponse) this.mFakeDataAll$delegate.getValue();
    }

    private final boolean isPrivacySettingOff() {
        if (getMEnableHideListIfPrivacySwitchOff() && !UserActiveStatusManager.LJIJJ()) {
            return true;
        }
        return false;
    }

    private final boolean isShowMsgSkylightList() {
        if (isPrivacySettingOff()) {
            this.presenter.LIZ();
            return true;
        }
        return true;
    }

    public final TopOnlineFolderApi getTopOnlineFolderApi() {
        return (TopOnlineFolderApi) this.topOnlineFolderApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        super.onPause();
        if (isInMessageTab()) {
            this.isSessionListVisible = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineApi
    public void refreshForce() {
        setState(AFLambdaS394S0000000_36.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    private final void clearCacheData() {
        if (C01G2.LIZ(2)) {
            TopOnlinePreloader.LJ.LJFF(true);
            C1852610yCW<List<BaseInfo>> c1852610yCW = TopOnlinePreloader.LJFF;
            c1852610yCW.LIZIZ = null;
            c1852610yCW.LIZJ = false;
            SessionCacheManager.LIZ.getClass();
            SessionCacheManager.LIZJ = null;
            SessionCacheManager.LIZLLL = null;
        }
    }

    private final boolean fetchedInOneMinute() {
        if (System.currentTimeMillis() - this.lastFetchTime < 60000) {
            return true;
        }
        return false;
    }

    private final boolean isInMessageTab() {
        return PlatformAbility.LIZIZ.getAwemeMain().I0((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null));
    }

    private final RecommendUserResponse getFakeMessageDataAllNew() {
        if (C01G2.LIZ(2)) {
            IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get mFakeDataAll threadName:");
            sb.append(ThreadMethodProxy.currentThread().getName());
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            SessionCacheManager.LIZ.getClass();
            return SessionCacheManager.LJIIL(false);
        }
        return getMFakeDataAll();
    }

    private final List<BaseInfo> getFakeMessageDataNew() {
        if (C01G2.LIZ(2)) {
            this.mFakeData = null;
            TopOnlinePreloader.LJ.getClass();
            return TopOnlinePreloader.LJI();
        }
        List<BaseInfo> list = this.mFakeData;
        if (list == null) {
            TopOnlinePreloader.LJ.getClass();
            return TopOnlinePreloader.LJI();
        }
        return list;
    }

    private final void onLogout() {
        Companion.getClass();
        recommendUserResponse = null;
        this.lastFetchTime = 0L;
        C1851220yAH.LIZ.getClass();
        C1851220yAH.LIZIZ.clear();
        this.data.clear();
        postState(new ALambdaS920S0100000_36(this, 455));
    }

    @Override // X.InterfaceC1851540yAn
    public void onListRequestError() {
        RecommendFriendsInfo recommendFriendsInfo;
        IMLog2.LIZJ(IMModuleTag.TOP_ONLINE, "onListRequestError");
        if (!ListUtils.isEmpty(this.data)) {
            Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) this.data);
            if (!(objFirst instanceof RecommendFriendsInfo) || (recommendFriendsInfo = (RecommendFriendsInfo) objFirst) == null || !recommendFriendsInfo.f10812t) {
                return;
            }
        }
        sortAndUpdate(null, true, "", 1);
    }

    public final void tryHideOnlineList() {
        if (!isShowMsgSkylightList()) {
            IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hide list: switch=");
            sb.append(getMEnableHideListIfPrivacySwitchOff());
            sb.append(", privateSetting = ");
            sb.append(!UserActiveStatusManager.LJIJJ());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            onLogout();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yAO] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TopOnlineLogic.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TopOnlineLogic.class, "topOnlineFolderApi", "getTopOnlineFolderApi()Lcom/ss/android/ugc/aweme/message2/onlinelist/TopOnlineFolderApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0yAO
        };
        imSceneInfo = SetsKt__SetsKt.setOf((Object[]) new Class[]{SelfRecommendInfo.class, LiveInfo.class, BirthdayInfo.class, ActiveStatusInfo.class, OnlineListPrivacySetting.class, RecommendFriendsInfo.class, ShareAwemeFeedInfo.class, MentionFeedInfo.class});
    }

    public final boolean isNeedTogetherLive() {
        SkyLightGroupSort skyLightGroupSort;
        List<GroupSort> listLIZ;
        IBusinessData iBusinessDataLJJJJLL = C1754270vdu.LIZIZ().LJJJJLL("skylight_function_group_sort", new C1730100v0v(null, null, null, null, null, "skylight_function_group_sort", null, null, null, null, null, null, null, null, false, 65471));
        if ((iBusinessDataLJJJJLL instanceof SkyLightGroupSort) && (skyLightGroupSort = (SkyLightGroupSort) iBusinessDataLJJJJLL) != null && (listLIZ = skyLightGroupSort.LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                List<Integer> listLIZIZ = ((GroupSort) it.next()).LIZIZ();
                if (listLIZIZ != null) {
                    Iterator<T> it2 = listLIZIZ.iterator();
                    while (it2.hasNext()) {
                        if (((Number) it2.next()).intValue() == TopWindowType.TogetherWatchLive.getType()) {
                            return PlatformAbility.LIZIZ.getFeedLiveShare().LIZJ();
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        if (isInMessageTab()) {
            this.isSessionListVisible = true;
        }
        tryHideOnlineList();
        if (fetchedInOneMinute() && isShowMsgSkylightList()) {
            this.itemChangeEventForResume.setValue(Unit.INSTANCE);
        }
        if (isShowMsgSkylightList() && Intrinsics.areEqual(TopRecommendOnlineUserListAdapter.h, Boolean.TRUE)) {
            scrollToTopPosition();
            InterfaceC1851280yAN interfaceC1851280yAN = this.presenter;
            if (interfaceC1851280yAN != null) {
                interfaceC1851280yAN.LIZJ("enter_more_friend_page");
            }
            this.lastFetchTime = System.currentTimeMillis();
            TopRecommendOnlineUserListAdapter.h = Boolean.FALSE;
            C1848800y6N.LLF("enter_more_friend_page", true);
        }
        if (isShowMsgSkylightList() && TopRecommendOnlineUserListAdapter.j) {
            TopRecommendOnlineUserListAdapter.j = false;
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logic onResume, isShow = ");
        sb.append(isShowMsgSkylightList());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        refresh(false, "resume");
        C1851050yA0 c1851050yA0 = this.closeFriendsController;
        if (c1851050yA0 != null) {
            c1851050yA0.LIZIZ = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        C1852790yCo value;
        super.onCreate();
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        if (!C198200in.LIZ && C198100im.LIZ && !C0ULS.LIZ && (value = SklightCommonClickComponent.LJIIJJI.getValue()) != null) {
            value.onInitData();
        }
        C1851230yAI c1851230yAI = this.userStatusController;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
        c1851230yAI.getClass();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeUser().LJIIIZ(lifecycleOwner, c1851230yAI.LIZJ);
        platformAbility.getAwemeUser().LJIILJJIL(lifecycleOwner, c1851230yAI.LIZLLL);
        initData(Integer.valueOf(this.mFriendsCount));
        C1851270yAM listener = this.pRSListener;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it = ((ArrayList) C1851000y9v.b).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((Reference) next).get(), listener)) {
                if (next == null) {
                    break;
                }
            }
        }
        ((ArrayList) C1851000y9v.b).add(new WeakReference(listener));
        PlatformAbility.LIZIZ.getSecurityCompliance().LIZLLL();
        LiveData<Boolean> hiddenChangedLiveData = getFragmentCompactApi().getHiddenChangedLiveData();
        if (hiddenChangedLiveData != null) {
            hiddenChangedLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C510040Jsd(new ALambdaS920S0100000_36(this, 454)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        Object next;
        Disposable disposable;
        super.onDestroy();
        Disposable disposable2 = this.mSortDisposable;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.mSortDisposable) != null) {
            disposable.dispose();
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        C1851050yA0 c1851050yA0 = this.closeFriendsController;
        if (c1851050yA0 != null) {
            c1851050yA0.LIZ();
        }
        LongClickController longClickController = this.longClickController;
        if (longClickController != null) {
            longClickController.LIZ();
        }
        C1851090yA4 c1851090yA4 = this.mentionFeedController;
        if (c1851090yA4 != null) {
            c1851090yA4.LIZ();
        }
        C1851040y9z c1851040y9z = this.schoolDailyController;
        if (c1851040y9z != null) {
            c1851040y9z.LIZ();
        }
        C1851060yA1 c1851060yA1 = this.virtualAvatarController;
        if (c1851060yA1 != null) {
            c1851060yA1.LIZ();
        }
        C1851080yA3 c1851080yA3 = this.pastMemoryController;
        if (c1851080yA3 != null) {
            c1851080yA3.LIZ();
        }
        C1851030y9y c1851030y9y = this.userActiveStatusController;
        if (c1851030y9y != null) {
            c1851030y9y.LIZ();
        }
        C1851110yA6 c1851110yA6 = this.shareFeedController;
        if (c1851110yA6 != null) {
            c1851110yA6.LIZ();
        }
        C1851230yAI c1851230yAI = this.userStatusController;
        if (c1851230yAI != null) {
            c1851230yAI.LIZ();
        }
        CoroutineScopeKt.cancel$default(this.coroutineScope, null, 1, null);
        C1851000y9v c1851000y9v = C1851000y9v.a;
        C1851270yAM listener = this.pRSListener;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it = ((ArrayList) C1851000y9v.b).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Reference) next).get(), listener)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        List<WeakReference<InterfaceC1850980y9t>> list = C1851000y9v.b;
        TypeIntrinsics.asMutableCollection(list).remove(next);
        if (((ArrayList) list).size() == 0) {
            PlatformAbility.LIZIZ.getSecurityCompliance().LJFF(c1851000y9v);
        }
        IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "onDestroy", null);
    }

    public final void setUserActiveStatusController(C1851030y9y c1851030y9y) {
        this.userActiveStatusController = c1851030y9y;
    }

    private final List<BaseInfo> getTopWindowList(List<BaseInfo> list) {
        return CollectionsKt___CollectionsKt.toMutableList((Collection) list);
    }

    public final void setUserStatusController(C1851230yAI c1851230yAI) {
        Intrinsics.checkNotNullParameter(c1851230yAI, "<set-?>");
        this.userStatusController = c1851230yAI;
    }

    private final boolean isImSceneData(BaseInfo baseInfo) {
        return imSceneInfo.contains(baseInfo.getClass());
    }

    @Override // com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineApi
    public void changeFoldStatus(boolean z) {
        setState(new ALambdaS104S0110000_36(this, z, 12));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onClickWatchLiveTogetherEvent(C960410azU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            refresh(true, "watch_live_together_action");
        }
    }

    @Subscribe
    public final void onFullChatEvent(C1738320vEB c1738320vEB) {
        C1854520yFb.LIZIZ(new ALambdaS561S0200000_36(c1738320vEB, this, 158), false);
    }

    private final void cacheTopWindowInfo(RecommendUserResponse recommendUserResponse2) {
        C1853530yE0.LJFF(recommendUserResponse2);
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeLong("key_top_window_friend_list_cache_time", System.currentTimeMillis());
        IMLog2.LIZ(IMModuleTag.TOP_ONLINE, "cacheTopWindowInfo ok", null);
    }

    private final boolean canFetch(boolean z) {
        if (this.hasPendingRequest && this.isSessionListVisible) {
            this.hasPendingRequest = false;
            return true;
        }
        if (!z && fetchedInOneMinute()) {
            return false;
        }
        if (this.isSessionListVisible) {
            return true;
        }
        this.hasPendingRequest = true;
        return false;
    }

    private final void fakeDataRefreshDirectly(List<RecommendFriendsInfo> list) {
        List<RecommendFriendsInfo> cacheFriendList = getCacheFriendList(list);
        Intrinsics.checkNotNull(cacheFriendList, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo>");
        postStateToRefreshList(TypeIntrinsics.asMutableList(cacheFriendList), false, 1, "init_fake_data_directly", false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void OnOnlineListResetFetchTimeEvent(C1847890y4u event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog2.LIZ(IMModuleTag.TOP_ONLINE, "OnOnlineListResetFetchTimeEvent", null);
        this.lastFetchTime = 0L;
    }

    public final void onSessionListFragmentVisibleChange(boolean z) {
        C1854520yFb.LIZIZ(new ALambdaS147S0110000_36(this, z, 20), true);
        C1854520yFb.LIZ(new ALambdaS67S0010000_36(z, 6), true);
    }

    @Subscribe(priority = 1, threadMode = ThreadMode.MAIN)
    public final void onXrtcChatroomUpdateEvent(C1850650y9M c1850650y9M) {
        if (c1850650y9M != null) {
            if (c1850650y9M.LIZIZ) {
                this.lastFetchTime = 0L;
            } else {
                refresh(c1850650y9M.LIZ, "xrtc_event");
            }
        }
    }

    public final boolean enableForceScrollToTop(String str) {
        if (!IMExtensionsKt.isNonNullOrEmpty(str)) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(str, "close_friends_action", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(str, "onUserActiveStatusChangeEvent", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(str, "close_virtual_entrance", false, 2, null)) {
            return false;
        }
        return true;
    }

    private final void fakeDataRefreshDirectlyTwo(RecommendUserResponse recommendUserResponse2) {
        List<RecommendFriendsInfo> mutableList;
        boolean z;
        String str;
        List<RecommendFriendsInfo> friends = recommendUserResponse2.getFriends();
        if (friends != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) friends);
        } else {
            mutableList = null;
        }
        List<RecommendFriendsInfo> cacheFriendList = getCacheFriendList(mutableList);
        Map<String, String> mapLJJLIIIJLJLI = recommendUserResponse2.LJJLIIIJLJLI();
        boolean z2 = false;
        if (mapLJJLIIIJLJLI != null && (str = mapLJJLIIIJLJLI.get("disable_settings")) != null && str.equals(ProfileManager.VERSION)) {
            z = true;
        } else {
            z = false;
        }
        ABImSelfAvatarOptimizeIsVaild.LIZ.getClass();
        if (!ABImSelfAvatarOptimizeIsVaild.LIZJ && needMoveSelfToFirst() && !C1851480yAh.LIZ()) {
            z2 = true;
        }
        C1851220yAH c1851220yAH = C1851220yAH.LIZ;
        List<IconInfo> listLJJLIIIJLLLLLLLZ = recommendUserResponse2.LJJLIIIJLLLLLLLZ();
        this.presenter.LIZ();
        c1851220yAH.getClass();
        postStateToRefreshList(getTopWindowList(C1851220yAH.LIZIZ(listLJJLIIIJLLLLLLLZ, cacheFriendList, true, z2, z)), false, 1, "init_fake_data_directly_two", false);
    }

    private final void postFakeData(RecommendUserResponse recommendUserResponse2) {
        List<RecommendFriendsInfo> arrayList;
        List<RecommendFriendsInfo> friends;
        if (((Boolean) ImSkylightFlashFix.LIZ.getValue()).booleanValue()) {
            if (((Boolean) ImSkylightFlashFixOtherInfo.LIZ.getValue()).booleanValue()) {
                if (recommendUserResponse2 != null) {
                    fakeDataRefreshDirectlyTwo(recommendUserResponse2);
                } else {
                    sortAndUpdate(recommendUserResponse2, false, "fake_data_action", 1);
                }
            } else {
                if (recommendUserResponse2 == null || (friends = recommendUserResponse2.getFriends()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) friends)) == null) {
                    arrayList = new ArrayList<>();
                }
                fakeDataRefreshDirectly(arrayList);
            }
        }
        Companion.getClass();
        recommendUserResponse = recommendUserResponse2;
        sortAndUpdate(recommendUserResponse2, false, "fake_data_action", 1);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendShareFeedEntranceEvent(C1849860y85 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "onCloseFriendShareFeedEntranceEvent", null);
        Companion.getClass();
        RecommendUserResponse recommendUserResponse2 = recommendUserResponse;
        if (recommendUserResponse2 != null) {
            List<RecommendFriendsInfo> friends = recommendUserResponse2.getFriends();
            if (friends != null) {
                for (RecommendFriendsInfo recommendFriendsInfo : friends) {
                    if (recommendFriendsInfo.LJIILIIL() != null && Intrinsics.areEqual(recommendFriendsInfo.LJIIL(), event.LIZ)) {
                        recommendFriendsInfo.LJJIJIIJI();
                    }
                }
            }
            sortAndUpdate(recommendUserResponse2, false, "FriendShareFeedCloseEntranceEvent", 1);
        }
    }

    private final List<RecommendFriendsInfo> getCacheFriendList(List<RecommendFriendsInfo> list) {
        IMUser iMUserLJIIJJI;
        IMUser iMUserLJIIJJI2;
        LongClickController longClickController = this.longClickController;
        if (!longClickController.LIZIZ) {
            longClickController.LIZIZ(C1754050vdY.LJ().LIZ.getStringSet("key_online_list_block_list", null), false);
        }
        Set set = (Set) this.longClickController.LIZJ.getValue();
        Set setLIZIZ = C1849720y7r.LIZIZ(false);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) obj;
                if (CollectionsKt___CollectionsKt.contains(set, recommendFriendsInfo.LJII()) || setLIZIZ.contains(recommendFriendsInfo.LJIILLIIL(false)) || (iMUserLJIIJJI = recommendFriendsInfo.LJIIJJI("TopOnlineLogic-fakeDataRefreshDirectly1")) == null || iMUserLJIIJJI.getFollowStatus() != 2 || ((iMUserLJIIJJI2 = recommendFriendsInfo.LJIIJJI("TopOnlineLogic-fakeDataRefreshDirectly2")) != null && iMUserLJIIJJI2.isBlocked())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                list.remove(it.next());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            arrayList2.addAll(list);
        }
        return arrayList2;
    }

    private final boolean initData(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.mFriendsCount;
        }
        if (this.mUserLogin) {
            this.presenter.LIZ();
            this.presenter.LIZIZ(this);
            this.lastFetchTime = System.currentTimeMillis();
            RecommendUserResponse fakeMessageDataAllNew = getFakeMessageDataAllNew();
            if (fakeMessageDataAllNew != null) {
                postFakeData(fakeMessageDataAllNew);
            } else {
                postStateToRefreshList(getFakeMessageDataNew(), false, 1, "initData_no_fake_data", false);
            }
            this.userActiveStatusController = new C1851030y9y(this, (Context) getInjectionAware().get(Context.class, null));
        }
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        this.presenter.LIZ();
        IMLog2.LJIIJ(iMModuleTag, "init online list", MapsKt__MapsKt.mapOf(TuplesKt.to("fc", Integer.valueOf(iIntValue)), TuplesKt.to("isLogin", Boolean.valueOf(this.mUserLogin)), TuplesKt.to("showList", Boolean.valueOf(C1851490yAi.LIZ(1))), TuplesKt.to("minValue", "0"), TuplesKt.to("isShowSchoolStoryMsgEntryAlways", Boolean.FALSE), TuplesKt.to("enableTopSkyLightByExp", Boolean.TRUE), TuplesKt.to("isPrivacySettingOff", Boolean.valueOf(isPrivacySettingOff()))));
        clearCacheData();
        return true;
    }

    private final void onceShowBirthDay(RecommendFriendsInfo recommendFriendsInfo) {
        if (showBirthDay(recommendFriendsInfo)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lLJJJJLL = C1754050vdY.LJ().LJJJJLL();
            Intrinsics.checkNotNullExpressionValue(lLJJJJLL, "getTopWindowBirthdayShowTime(...)");
            if (jCurrentTimeMillis - lLJJJJLL.longValue() > 86400000) {
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.LIZ.storeLong("key_top_last_birthday_show_time", System.currentTimeMillis());
            }
        }
        if (ABIMSkyLightBirthdayModifyShow.LIZ() && showBirthDay(recommendFriendsInfo)) {
            Set<Long> set = C1750480vXn.LIZ;
            if (recommendFriendsInfo != null) {
                Long lValueOf = Long.valueOf(recommendFriendsInfo.LJIILL());
                if (lValueOf != null) {
                    lValueOf.longValue();
                    if (C1750480vXn.LIZ.contains(lValueOf)) {
                        return;
                    }
                }
                if (recommendFriendsInfo != null) {
                    long jLJIILL = recommendFriendsInfo.LJIILL();
                    IMKevaConfig.Companion.getClass();
                    C1750190vXK.LIZ().setLastTopOnlineBirthdayTime(jLJIILL);
                    int lastTopOnlineBirthdayCount = C1750190vXK.LIZ().getLastTopOnlineBirthdayCount(jLJIILL) + 1;
                    C1750190vXK.LIZ().setLastTopOnlineBirthdayCount(jLJIILL, lastTopOnlineBirthdayCount);
                    Long lValueOf2 = Long.valueOf(jLJIILL);
                    if (lValueOf2 != null) {
                        lValueOf2.longValue();
                        C1750480vXn.LIZ.add(lValueOf2);
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.BIRTHDAY;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onceShowBirthDay, showCount: ");
                    sb.append(lastTopOnlineBirthdayCount);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
            }
        }
    }

    private final boolean showBirthDay(RecommendFriendsInfo recommendFriendsInfo) {
        if (ABIMSkyLightBirthdayModifyShow.LIZ()) {
            if (recommendFriendsInfo == null) {
                return false;
            }
            if (!recommendFriendsInfo.LJIJI()) {
                IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "!info.isBirthday", null);
                return false;
            }
            IMKevaConfig.Companion.getClass();
            long lastBirthdayEmojiShowTime = C1750190vXK.LIZ().getLastBirthdayEmojiShowTime(recommendFriendsInfo.LJIILL());
            if (DateUtils.isToday(lastBirthdayEmojiShowTime)) {
                IMModuleTag iMModuleTag = IMModuleTag.BIRTHDAY;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has show birthday emoji: ");
                sb.append(lastBirthdayEmojiShowTime);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return false;
            }
            long lastTopOnlineBirthdayTime = C1750190vXK.LIZ().getLastTopOnlineBirthdayTime(recommendFriendsInfo.LJIILL());
            if (DateUtils.isToday(lastTopOnlineBirthdayTime)) {
                int lastTopOnlineBirthdayCount = C1750190vXK.LIZ().getLastTopOnlineBirthdayCount(recommendFriendsInfo.LJIILL());
                IMModuleTag iMModuleTag2 = IMModuleTag.BIRTHDAY;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("lastOnlineShowTime: ");
                sb2.append(lastTopOnlineBirthdayTime);
                sb2.append(", showCount: ");
                sb2.append(lastTopOnlineBirthdayCount);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                if (lastTopOnlineBirthdayCount < ((C8155030k) ABIMBirthdayEmojiSetting.LIZIZ.getValue()).LIZJ()) {
                    return true;
                }
                return false;
            }
            IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "can show birthday online", null);
            return true;
        }
        if (recommendFriendsInfo != null && recommendFriendsInfo.LJIJI()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0yAM] */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.0yA6] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0yA4] */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0y9z] */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.0yA1] */
    /* JADX WARN: Type inference failed for: r0v41, types: [X.0yA3] */
    public TopOnlineLogic(InjectionAware injectionAware) {
        MutableLiveData<String> mutableLiveData;
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.mEnableHideListIfPrivacySwitchOff$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(788));
        this.mUserLogin = PlatformAbility.LIZIZ.getAccount().isLogin();
        this.presenter = new OnlineUserRecommendPresenter(new TopOnlineLogic$presenter$1(this));
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.data = new ArrayList();
        this.pRSListener = new InterfaceC1850980y9t() { // from class: X.0yAM
            @Override // X.InterfaceC1850980y9t
            public final void LJJLL(boolean z) {
                if (z) {
                    this.a.refresh(true, "personal_recommend_switch");
                    return;
                }
                MutableLiveData<Unit> removeSchoolEvent = this.a.getRemoveSchoolEvent();
                Unit unit = Unit.INSTANCE;
                removeSchoolEvent.setValue(unit);
                this.a.getRemoveRecommendGroupChatEvent().setValue(unit);
            }
        };
        this.recyclerViewVisible = new MutableLiveData<>();
        this.scrollToTopEvent = new MutableLiveData<>();
        this.refreshEvent = new MutableLiveData<>();
        if (C240100pY.LIZ) {
            mutableLiveData = new MutableLiveData<>();
        } else {
            mutableLiveData = null;
        }
        this.onHiddenChange = mutableLiveData;
        this.itemChangeEventForResume = new MutableLiveData<>();
        this.itemRemoveEvent = new MutableLiveData<>();
        this.itemChangeEvent = new MutableLiveData<>();
        this.removeSchoolEvent = new MutableLiveData<>();
        this.removeRecommendGroupChatEvent = new MutableLiveData<>();
        this.updateBubbleEvent = new MutableLiveData<>();
        TopOnlinePreloader.LJ.getClass();
        this.mFakeData = TopOnlinePreloader.LJI();
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        this.mFakeDataAll$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(789));
        this.mFriendsCount = C0FQE.LIZIZ().getFriendCount();
        this.closeFriendsController = new C1851050yA0(this);
        this.shareFeedController = new C1851100yA5(this) { // from class: X.0yA6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "iListHandler");
            }
        };
        this.longClickController = new LongClickController(this);
        this.mentionFeedController = new C1851100yA5(this) { // from class: X.0yA4
            public static final /* synthetic */ int LIZIZ = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "iListHandler");
                EventBusWrapper.register(this);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onMentionFeedStatusChangeEvent(C1072860dur event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.refresh(true, "mention_feed_event");
            }
        };
        this.schoolDailyController = new C1851100yA5(this) { // from class: X.0y9z
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "iListHandler");
                EventBusWrapper.register(this);
            }

            @Subscribe(priority = 1, threadMode = ThreadMode.MAIN)
            public final void onSchoolChange(C1851180yAD c1851180yAD) {
                if (c1851180yAD != null) {
                    this.LIZ.refresh(true, "school_daily");
                }
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onSchoolClickEvent(C1850720y9T event) {
                BaseInfo baseInfo;
                SchoolDailyShoot schoolDailyShoot;
                SchoolInfo schoolInfo;
                String strLIZ;
                RecommendUserResponse response;
                Object next;
                Intrinsics.checkNotNullParameter(event, "event");
                List<BaseInfo> adapterData = this.LIZ.getAdapterData();
                if (adapterData != null) {
                    Iterator<T> it = adapterData.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof SchoolDailyShoot) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    baseInfo = (BaseInfo) next;
                } else {
                    baseInfo = null;
                }
                if ((baseInfo instanceof SchoolDailyShoot) && (schoolDailyShoot = (SchoolDailyShoot) baseInfo) != null && (schoolInfo = schoolDailyShoot.b) != null && (strLIZ = schoolInfo.LIZ()) != null && Intrinsics.areEqual(strLIZ, event.LIZ) && (response = this.LIZ.getResponse()) != null) {
                    response.LJJZZI();
                    this.LIZ.handleAction(1, response);
                    this.LIZ.sortAndUpdate(response, false, "onSchoolClickEvent", 1);
                }
            }

            @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
            public final void onSchoolDailyOpen(C1851160yAB c1851160yAB) {
                if (c1851160yAB != null) {
                    boolean z = c1851160yAB.LIZ;
                    List<BaseInfo> data = this.LIZ.getData();
                    RecommendUserResponse response = this.LIZ.getResponse();
                    if (z && response != null && response.LJJLJLI() != null) {
                        int size = data.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                break;
                            }
                            if (!(data.get(i) instanceof PromotInfo)) {
                                Intrinsics.checkNotNull(response);
                                SchoolInfo schoolInfoLJJLJLI = response.LJJLJLI();
                                Intrinsics.checkNotNull(schoolInfoLJJLJLI);
                                data.add(i, new SchoolDailyShoot(schoolInfoLJJLJLI));
                                break;
                            }
                            i++;
                        }
                    } else {
                        Iterator<T> it = data.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (next instanceof SchoolDailyShoot) {
                                if (next != null) {
                                    data.remove(next);
                                }
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : data) {
                        if (!(obj instanceof SchoolDailyShoot)) {
                            arrayList.add(obj);
                        }
                    }
                    this.LIZ.refreshAdapter(arrayList, null, 0, false, "controlSchoolDaily", 1);
                    this.LIZ.handleAction(3, null);
                }
            }
        };
        this.virtualAvatarController = new C1851100yA5(this) { // from class: X.0yA1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "iListHandler");
                EventBusWrapper.register(this);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onVirtualAvatarGeneral(C1851200yAF event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.refresh(true, "virtual_avatar_success");
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onCloseVirtualEntranceActionEvent(C1848020y57 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                RecommendUserResponse response = this.LIZ.getResponse();
                if (response != null) {
                    this.LIZ.sortAndUpdate(response, false, "close_virtual_entrance", 1);
                }
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onVirtualAvatarEdit(C1851190yAE event) {
                Intrinsics.checkNotNullParameter(event, "event");
                C1848000y55.LIZIZ = false;
                RecommendUserResponse response = this.LIZ.getResponse();
                if (response != null) {
                    VirtualAvatarHost virtualAvatarHostLJJLL = response.LJJLL();
                    if (virtualAvatarHostLJJLL != null) {
                        virtualAvatarHostLJJLL.LIZLLL();
                    }
                    this.LIZ.handleAction(1, response);
                    this.LIZ.sortAndUpdate(response, false, "virtual_avatar_success", 1);
                }
            }
        };
        this.pastMemoryController = new C1851100yA5(this) { // from class: X.0yA3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "iListHandler");
                EventBusWrapper.register(this);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onRefreshPastMemoryEntranceEvent(C1389030m8o event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.sortAndUpdate(this.LIZ.getResponse(), false, "refresh_pastmemory_entrance", 1);
            }
        };
        this.userStatusController = new C1851230yAI(this);
        this.topOnlineFolderApi$delegate = getInjectionAware().LJI(this, TopOnlineFolderApi.class, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo> transform(java.util.List<com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo> r11) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic.transform(java.util.List):java.util.List");
    }

    public final void addToSet(List<RecommendFriendsInfo> list, Set<String> set) {
        String strLIZJ = C568800MCl.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        set.add(strLIZJ);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String strLJIIL = ((RecommendFriendsInfo) it.next()).LJIIL();
                if (strLJIIL == null) {
                    strLJIIL = "";
                }
                set.add(strLJIIL);
            }
        }
    }

    @Override // X.InterfaceC1851070yA2
    public void handleAction(int i, Object obj) {
        Long l;
        RecommendUserResponse recommendUserResponse2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        scrollToTopPosition();
                    }
                } else {
                    tryHideOnlineList();
                }
            } else if ((obj instanceof RecommendUserResponse) && (recommendUserResponse2 = (RecommendUserResponse) obj) != null) {
                cacheTopWindowInfo(recommendUserResponse2);
            }
        } else if ((obj instanceof Long) && (l = (Long) obj) != null) {
            this.lastFetchTime = l.longValue();
        }
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("action=");
        sb.append(i);
        sb.append(", data=");
        sb.append(obj);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC1851540yAn
    public void onListRequestSuccess(RecommendUserResponse recommendUserResponse2, String source) {
        String str;
        Long lValueOf;
        List<RecommendFriendsInfo> friends;
        List<TopOnlineListFilterInfo> filterList;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        BaseResponse.ServerTimeExtra serverTimeExtra2;
        Intrinsics.checkNotNullParameter(source, "source");
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        Pair[] pairArr = new Pair[3];
        if (recommendUserResponse2 != null && (serverTimeExtra2 = recommendUserResponse2.extra) != null) {
            str = serverTimeExtra2.logid;
        } else {
            str = null;
        }
        pairArr[0] = TuplesKt.to("logid", str);
        if (recommendUserResponse2 != null && (serverTimeExtra = recommendUserResponse2.extra) != null) {
            lValueOf = Long.valueOf(serverTimeExtra.now);
        } else {
            lValueOf = null;
        }
        pairArr[1] = TuplesKt.to("now", lValueOf);
        pairArr[2] = TuplesKt.to("localTime", Long.valueOf(System.currentTimeMillis()));
        IMLog2.LJIIJ(iMModuleTag, "onListRequestSuccess", MapsKt__MapsKt.mapOf(pairArr));
        if (recommendUserResponse2 != null) {
            friends = recommendUserResponse2.getFriends();
        } else {
            friends = null;
        }
        IMUserPreloader.LIZIZ(friends);
        Companion.getClass();
        recommendUserResponse = recommendUserResponse2;
        LongClickController longClickController = this.longClickController;
        if (longClickController != null) {
            if (recommendUserResponse2 != null && (filterList = recommendUserResponse2.getFilterList()) != null) {
                HashSet hashSet = new HashSet();
                Iterator<T> it = filterList.iterator();
                while (it.hasNext()) {
                    String strLIZJ = ((TopOnlineListFilterInfo) it.next()).LIZJ();
                    if (strLIZJ != null) {
                        hashSet.add(strLIZJ);
                    }
                }
                longClickController.LIZIZ(hashSet, true);
            } else {
                longClickController.LIZIZ(null, true);
            }
        }
        if (ABImGlobalPlaneExp.LIZ() && recommendUserResponse2 != null) {
            SessionCacheManager.LIZ.getClass();
            SessionCacheManager.LIZLLL = recommendUserResponse2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request-");
        sb.append(source);
        sortAndUpdate(recommendUserResponse2, true, StringBuilderCache.release(sb), 0);
    }

    @Override // X.InterfaceC1851070yA2
    public void refresh(boolean z, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        boolean zCanFetch = canFetch(z);
        boolean z2 = false;
        if (isShowMsgSkylightList()) {
            if (zCanFetch) {
                scrollToTopPosition();
                this.presenter.LIZJ(source);
                this.lastFetchTime = System.currentTimeMillis();
            } else {
                C1851050yA0 c1851050yA0 = this.closeFriendsController;
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getFriends().LJJIJL();
                boolean zLIZIZ = c1851050yA0.LIZIZ(3);
                if (!zLIZIZ) {
                    this.refreshEvent.setValue(Unit.INSTANCE);
                }
                C1851230yAI c1851230yAI = this.userStatusController;
                c1851230yAI.getClass();
                IMLog iMLog = IMLog.LIZ;
                if (c1851230yAI.LIZIZ) {
                    c1851230yAI.LIZIZ = false;
                    InterfaceC1851070yA2 interfaceC1851070yA2 = c1851230yAI.LIZ;
                    interfaceC1851070yA2.sortAndUpdate(interfaceC1851070yA2.getResponse(), false, "userStatusChange", 1);
                }
                if (platformAbility.getMoment().LJJJLZIJ()) {
                    this.updateBubbleEvent.setValue(Unit.INSTANCE);
                }
                z2 = zLIZIZ;
            }
            C1848800y6N.LLF(source, zCanFetch);
        }
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh: ");
        sb.append(zCanFetch);
        sb.append(", ");
        sb.append(isShowMsgSkylightList());
        sb.append(", ");
        sb.append(z2);
        sb.append(", ");
        sb.append(source);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo> loadIMUsersIfListLessThan20(java.util.List<com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo> r17, java.util.Set<java.lang.String> r18) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic.loadIMUsersIfListLessThan20(java.util.List, java.util.Set):java.util.List");
    }

    public final List<BaseInfo> mergeAndSort(List<RecommendFriendsInfo> list, PromotInfo promotInfo, boolean z) {
        boolean z2;
        List<IconInfo> listLJJLIIIJLLLLLLLZ;
        ABImSelfAvatarOptimizeIsVaild.LIZ.getClass();
        if (!ABImSelfAvatarOptimizeIsVaild.LIZJ && needMoveSelfToFirst() && !C1851480yAh.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1851220yAH c1851220yAH = C1851220yAH.LIZ;
        Companion.getClass();
        RecommendUserResponse recommendUserResponse2 = recommendUserResponse;
        if (recommendUserResponse2 != null) {
            listLJJLIIIJLLLLLLLZ = recommendUserResponse2.LJJLIIIJLLLLLLLZ();
        } else {
            listLJJLIIIJLLLLLLLZ = null;
        }
        this.presenter.LIZ();
        c1851220yAH.getClass();
        return getTopWindowList(C1851220yAH.LIZIZ(listLJJLIIIJLLLLLLLZ, list, true, z2, z));
    }

    @Override // X.InterfaceC1851070yA2
    public void sortAndUpdate(RecommendUserResponse recommendUserResponse2, boolean z, String source, int i) {
        Intrinsics.checkNotNullParameter(source, "source");
        C482901nc.LIZIZ(new ALambdaS4S1211000_36(z, source, i, recommendUserResponse2, this, 1));
    }

    @Override // com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineApi
    public void postStateToRefreshList(List<BaseInfo> list, final boolean z, final int i, final String str, final boolean z2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.data.clear();
        this.data.addAll(list);
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postStateToRefreshList, list size is ");
        sb.append(list.size());
        sb.append(", from is ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        TopOnlineFolderApi topOnlineFolderApi = getTopOnlineFolderApi();
        if (topOnlineFolderApi != null) {
            topOnlineFolderApi.onRequestSuccess(CollectionsKt___CollectionsKt.toMutableList((Collection) this.data), z, i, str);
        }
        setState(new Function1<C1852670yCc, C1852670yCc>() { // from class: com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic.postStateToRefreshList.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ X.C1852670yCc invoke(X.C1852670yCc r10) {
                /*
                    r9 = this;
                    X.0yCc r10 = (X.C1852670yCc) r10
                    java.lang.String r0 = "$this$setState"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic r0 = com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic.this
                    java.util.List<com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo> r1 = r0.data
                    boolean r0 = r3
                    if (r0 != 0) goto L47
                    X.0yAO r0 = com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic.Companion
                    r0.getClass()
                    boolean r0 = com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic.isRefreshScrollToTop
                    if (r0 != 0) goto L47
                    r2 = 0
                L19:
                    java.lang.String r4 = r4
                    if (r4 != 0) goto L1f
                    java.lang.String r4 = ""
                L1f:
                    com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic r0 = com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic.this
                    com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderApi r0 = r0.getTopOnlineFolderApi()
                    if (r0 == 0) goto L45
                    java.lang.Boolean r0 = r0.isFold()
                    if (r0 == 0) goto L45
                    boolean r5 = r0.booleanValue()
                L31:
                    int r3 = r5
                    boolean r6 = r6
                    r7 = 1
                    r8 = 0
                    r10.getClass()
                    java.lang.String r0 = "items"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    X.0yCc r0 = new X.0yCc
                    r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                    return r0
                L45:
                    r5 = 0
                    goto L31
                L47:
                    r2 = 1
                    goto L19
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
            }
        });
        isRefreshScrollToTop = false;
    }

    @Override // X.InterfaceC1851070yA2
    public void refreshAdapter(List<? extends BaseInfo> list, BaseInfo baseInfo, int i, final boolean z, final String str, final int i2) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (i != 1) {
            if (i != 2) {
                this.data.clear();
                this.data.addAll(list);
                postState(new Function1<C1852670yCc, C1852670yCc>() { // from class: com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic.refreshAdapter.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ C1852670yCc invoke(C1852670yCc c1852670yCc) {
                        C1852670yCc postState = c1852670yCc;
                        Intrinsics.checkNotNullParameter(postState, "$this$postState");
                        List<BaseInfo> list2 = TopOnlineLogic.this.data;
                        String str2 = str;
                        if (str2 == null) {
                            str2 = "";
                        }
                        return C1852670yCc.LIZ(postState, list2, z, i2, str2, false, false, false, ReportExperiment.MASK_REPORT);
                    }
                });
                return;
            }
            this.itemChangeEvent.setValue(baseInfo);
            return;
        }
        this.itemRemoveEvent.setValue(baseInfo);
    }
}

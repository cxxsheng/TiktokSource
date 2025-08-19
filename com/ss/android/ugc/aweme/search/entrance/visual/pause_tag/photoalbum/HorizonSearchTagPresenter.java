package com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum;

import X.AbstractC21647719h2;
import X.C039M;
import X.C1223320hpX;
import X.C1223360hpb;
import X.C1680020ti9;
import X.C565630M0g;
import Y.AContinuationS310S0200000_26;
import Y.AObjectS164S0100000_26;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.feed.vm.SearchVTagViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.land.IHomePageTabsChangeService;
import com.ss.android.ugc.aweme.homepage.landing.listen.HomePageTabsOnSelectDelegte;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagViewGroup;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagDefaultTagEnable;
import com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionTagPitayaConfig;
import com.ss.android.ugc.aweme.search.tag.helper.TagOriginHelper;
import com.ss.android.ugc.aweme.search.tag.network.model.request.SearchVTagRequest;
import com.ss.android.ugc.aweme.search.tag.network.model.response.SearchVTagResponse;
import com.ss.android.ugc.aweme.search.tag.network.repo.SearchVTagRepository;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.VSearchTagStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class HorizonSearchTagPresenter extends BaseCommonHorizonPresenter implements ByteXGenericLifecycleObserver {
    public final Lazy A;
    public volatile String B;
    public boolean C;
    public final AObjectS164S0100000_26 D;
    public final AObjectS164S0100000_26 E;
    public final AObjectS164S0100000_26 F;
    public final AObjectS164S0100000_26 G;
    public final AObjectS164S0100000_26 H;
    public FeedItemFragmentVM l;

    /* renamed from: m, reason: collision with root package name */
    public IFeedSlidesPhotosVM f12117m;
    public QPlayVM n;
    public int o;
    public int p;
    public int q;
    public final ArrayList<SearchVTagInfo> r;
    public Fragment s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<Integer, List<SearchVTagInfo>> f12118t;
    public IHomePageTabsChangeService u;
    public AbstractC21647719h2 v;
    public String w;
    public String x;
    public boolean y;
    public String z;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.y = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.y = false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final boolean LJJIJIL() {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.l;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE) && LJJJJ()) {
            return false;
        }
        return true;
    }

    public final boolean LJJIL() {
        IPlayerContext playerContext = getParams().getPlayerContext();
        if (playerContext == null || !playerContext.isPlaying()) {
            return false;
        }
        return true;
    }

    public final boolean LJJJJ() {
        String strBl1;
        AbstractC21647719h2 abstractC21647719h2 = this.v;
        String str = null;
        if (abstractC21647719h2 != null) {
            strBl1 = abstractC21647719h2.bl1();
        } else {
            strBl1 = null;
        }
        if (Intrinsics.areEqual(strBl1, this.w)) {
            AbstractC21647719h2 abstractC21647719h22 = this.v;
            if (abstractC21647719h22 != null) {
                str = abstractC21647719h22.j;
            }
            if (Intrinsics.areEqual(str, this.x)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJIZ() {
        SearchTagViewGroup searchTagViewGroup;
        ICommonHorizonView commonHorizonView = getParams().getCommonHorizonView();
        if (commonHorizonView == null) {
            return;
        }
        HandyViewPager handyViewPager = commonHorizonView.getHandyViewPager();
        int childCount = handyViewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager, i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            HorizonPagerAdapter.Holder childViewHolder = commonHorizonView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            if (childViewHolder != null) {
                ViewModel viewModel = new ViewModelProvider(childViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
                Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
                View searchTagViewGroup2 = ((HolderAbilityVM) viewModel).getSearchTagViewGroup();
                if ((searchTagViewGroup2 instanceof SearchTagViewGroup) && (searchTagViewGroup = (SearchTagViewGroup) searchTagViewGroup2) != null) {
                    searchTagViewGroup.LJFF();
                }
            }
        }
        this.B = null;
        this.C = false;
    }

    public final void LJJJ() {
        SearchTagViewGroup searchTagViewGroup;
        NextLiveData<Pair<String, Boolean>> searchVTagVisible;
        String aid;
        this.r.clear();
        this.z = null;
        this.o = 0;
        this.q = 0;
        this.p = 0;
        SearchVTagViewModel.Companion companion = SearchVTagViewModel.Companion;
        Fragment feedItemFragment = getParams().getFeedItemFragment();
        if (feedItemFragment == null) {
            feedItemFragment = getParams().getFragment();
        }
        SearchVTagViewModel searchVTagViewModel = companion.get(feedItemFragment);
        if (searchVTagViewModel != null && (searchVTagVisible = searchVTagViewModel.getSearchVTagVisible()) != null) {
            Aweme aweme = getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            searchVTagVisible.setValue(new Pair<>(aid, Boolean.TRUE));
        }
        ICommonHorizonView commonHorizonView = getParams().getCommonHorizonView();
        if (commonHorizonView == null) {
            return;
        }
        HandyViewPager handyViewPager = commonHorizonView.getHandyViewPager();
        int childCount = handyViewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager, i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            HorizonPagerAdapter.Holder childViewHolder = commonHorizonView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            if (childViewHolder != null) {
                ViewModel viewModel = new ViewModelProvider(childViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
                Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
                View searchTagViewGroup2 = ((HolderAbilityVM) viewModel).getSearchTagViewGroup();
                if ((searchTagViewGroup2 instanceof SearchTagViewGroup) && (searchTagViewGroup = (SearchTagViewGroup) searchTagViewGroup2) != null) {
                    searchTagViewGroup.LJIIJ();
                }
            }
        }
        this.B = null;
        this.C = false;
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        C1680020ti9 c1680020ti9;
        QArchLiveData<FeedPausePlayParam> qArchLiveData;
        FragmentActivity activity;
        Lifecycle lifecycle;
        QLiveData<String> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        FeedItemFragmentVM feedItemFragmentVM = this.l;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.b) != null) {
            qLiveData3.removeObserver(this.D);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.l;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.Y5) != null) {
            qLiveData2.removeObserver(this.E);
        }
        IHomePageTabsChangeService iHomePageTabsChangeService = this.u;
        if (iHomePageTabsChangeService != null) {
            iHomePageTabsChangeService.removeAllHomePageTabsChangeListener();
        }
        if (((Boolean) this.A.getValue()).booleanValue()) {
            EventBusWrapper.unregister(this);
        } else {
            QPlayVM qPlayVM = this.n;
            if (qPlayVM != null && (qArchLiveData = qPlayVM.mPausePlay) != null) {
                qArchLiveData.removeObserver(this.G);
            }
            QPlayVM qPlayVM2 = this.n;
            if (qPlayVM2 != null && (c1680020ti9 = qPlayVM2.e) != null) {
                c1680020ti9.removeObserver(this.H);
            }
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.l;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.k) != null) {
            qLiveData.removeObserver(this.F);
        }
        Fragment fragment = getParams().getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.l = null;
        this.s = null;
        ((LinkedHashMap) this.f12118t).clear();
        this.v = null;
        this.w = null;
        this.x = null;
        this.o = 0;
        this.z = null;
        this.B = null;
        this.C = false;
        this.B = null;
        this.C = false;
    }

    public final boolean LJJJIL() {
        Pair<String, Boolean> value;
        String aid;
        String first;
        String aid2;
        NextLiveData<Pair<String, Boolean>> searchVTagVisible;
        SearchVTagViewModel.Companion companion = SearchVTagViewModel.Companion;
        Fragment fragment = this.s;
        if (fragment == null) {
            fragment = getParams().getFragment();
        }
        SearchVTagViewModel searchVTagViewModel = companion.get(fragment);
        String aid3 = null;
        if (searchVTagViewModel != null && (searchVTagVisible = searchVTagViewModel.getSearchVTagVisible()) != null) {
            value = searchVTagVisible.getValue();
        } else {
            value = null;
        }
        if (LJJIJIL() || this.o != 2) {
            return false;
        }
        String str = this.z;
        Aweme aweme = getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str, aid) || this.p != 0) {
            return false;
        }
        if (!((Boolean) this.A.getValue()).booleanValue() && LJJIL()) {
            return false;
        }
        if (value != null) {
            first = value.getFirst();
        } else {
            first = null;
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(first, aid2) && value != null && !value.getSecond().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isCurAid = ");
            String first2 = value.getFirst();
            Aweme aweme3 = getAweme();
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            }
            sb.append(Intrinsics.areEqual(first2, aid3));
            sb.append(", isCurAwemeVisible = ");
            sb.append(value.getSecond().booleanValue());
            CrashlyticsWrapper.log(4, "SlidesPhotosSearchTagPresenter", StringBuilderCache.release(sb));
            return false;
        }
        if (CleanModeService.INSTANCE.isCleanModeOn(getParams().getFragment(), getParams().getEventType())) {
            CrashlyticsWrapper.log(4, "SlidesPhotosSearchTagPresenter", "clean mode is enabled");
            return false;
        }
        TagOriginHelper.INSTANCE.getClass();
        if (!TagOriginHelper.LIZIZ(null, null)) {
            CrashlyticsWrapper.log(4, "SlidesPhotosSearchTagPresenter", "checkPrivacy failed");
            return false;
        }
        if (PrivacyPermissionService.LIZIZ.LIZ(getAweme())) {
            CrashlyticsWrapper.log(4, "VideoSearchTagPresenter", "isPrivate video or photos");
            return false;
        }
        if (this.y) {
            return false;
        }
        return true;
    }

    public final void LJJIJIIJI() {
        ICommonHorizonView commonHorizonView;
        HorizonPagerAdapter.Holder currentViewHolder;
        SearchTagViewGroup searchTagViewGroup;
        View feedHolderRootView;
        boolean z;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        VSearchTagStruct vSearchTagStruct;
        VSearchTagStruct vSearchTagStruct2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        VSearchTagStruct vSearchTagStruct3;
        VSearchTagStruct vSearchTagStruct4;
        VSearchTagStruct vSearchTagStruct5;
        Integer numLIZ;
        if (LJJJIL() && (commonHorizonView = getParams().getCommonHorizonView()) != null && (currentViewHolder = commonHorizonView.getCurrentViewHolder()) != null) {
            ViewModel viewModel = new ViewModelProvider(currentViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
            Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
            HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
            if (holderAbilityVM != null) {
                View searchTagViewGroup2 = holderAbilityVM.getSearchTagViewGroup();
                SearchVTagInfo searchVTagInfo = null;
                if ((searchTagViewGroup2 instanceof SearchTagViewGroup) && (searchTagViewGroup = (SearchTagViewGroup) searchTagViewGroup2) != null) {
                    searchTagViewGroup.setItemPlayTime(this.q);
                    IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.f12117m;
                    if (iFeedSlidesPhotosVM != null) {
                        feedHolderRootView = iFeedSlidesPhotosVM.getFeedHolderRootView();
                    } else {
                        feedHolderRootView = null;
                    }
                    searchTagViewGroup.setHolderRootView(feedHolderRootView);
                    searchTagViewGroup.setEnterFrom(getParams().getEventType());
                    searchTagViewGroup.setPhotoBitmap(new ALambdaS857S0100000_26(holderAbilityVM, 884));
                    Fragment fragment = this.s;
                    if (fragment == null) {
                        fragment = getParams().getFragment();
                    }
                    searchTagViewGroup.LIZIZ(fragment, getParams().getAweme());
                    if (!this.f12118t.containsKey(Integer.valueOf(this.q))) {
                        ArrayList<SearchVTagInfo> arrayList = this.r;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<SearchVTagInfo> it = arrayList.iterator();
                        while (it.hasNext()) {
                            SearchVTagInfo next = it.next();
                            SearchVTagInfo searchVTagInfo2 = next;
                            Integer num = searchVTagInfo2.start;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                Integer num2 = searchVTagInfo2.end;
                                if (num2 != null) {
                                    int iIntValue2 = num2.intValue();
                                    int i = this.q;
                                    if (iIntValue <= i && i <= iIntValue2) {
                                        arrayList2.add(next);
                                    }
                                }
                            }
                        }
                        this.f12118t.put(Integer.valueOf(this.q), CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
                    }
                    C1223360hpb c1223360hpb = (C1223360hpb) SearchVisionTagPitayaConfig.LIZIZ.getValue();
                    if (c1223360hpb != null && (numLIZ = c1223360hpb.LIZ()) != null && numLIZ.intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        Lazy lazy = SearchVisionTagDefaultTagEnable.LIZ;
                        Aweme aweme = getParams().getAweme();
                        if (aweme != null && (vSearchTagStruct5 = aweme.vtagSearch) != null) {
                            boolValueOf3 = Boolean.valueOf(vSearchTagStruct5.defaultVtagEnable);
                        } else {
                            boolValueOf3 = null;
                        }
                        if (SearchVisionTagDefaultTagEnable.LIZ(boolValueOf3)) {
                            List<SearchVTagInfo> listEmptyList = (List) ((LinkedHashMap) this.f12118t).get(Integer.valueOf(this.q));
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            Aweme aweme2 = getParams().getAweme();
                            if (aweme2 != null && (vSearchTagStruct4 = aweme2.vtagSearch) != null) {
                                boolValueOf4 = Boolean.valueOf(vSearchTagStruct4.defaultVtagEnable);
                            } else {
                                boolValueOf4 = null;
                            }
                            if (SearchVisionTagDefaultTagEnable.LIZ(boolValueOf4) && SearchVisionTagDefaultTagEnable.LIZ(Boolean.TRUE)) {
                                Aweme aweme3 = getParams().getAweme();
                                if (aweme3 != null && (vSearchTagStruct3 = aweme3.vtagSearch) != null) {
                                    boolValueOf5 = Boolean.valueOf(vSearchTagStruct3.defaultVtagEnable);
                                } else {
                                    boolValueOf5 = null;
                                }
                                if (SearchVisionTagDefaultTagEnable.LIZ(boolValueOf5)) {
                                    Iterator<SearchVTagInfo> it2 = this.r.iterator();
                                    while (it2.hasNext()) {
                                        SearchVTagInfo next2 = it2.next();
                                        SearchVTagInfo searchVTagInfo3 = next2;
                                        if (StringsKt__StringsJVMKt.equals$default(searchVTagInfo3.tagUid, "search_same_item", false, 2, null) || StringsKt__StringsJVMKt.equals$default(searchVTagInfo3.tagUid, "search_select_item", false, 2, null)) {
                                            searchVTagInfo = next2;
                                            break;
                                        }
                                    }
                                    searchVTagInfo = searchVTagInfo;
                                }
                            }
                            searchTagViewGroup.LJII(listEmptyList, searchVTagInfo, new ALambdaS499S0200000_26(this, holderAbilityVM, 81), new ALambdaS499S0200000_26(this, searchTagViewGroup, 82));
                            return;
                        }
                    }
                    List<SearchVTagInfo> listEmptyList2 = (List) ((LinkedHashMap) this.f12118t).get(Integer.valueOf(this.q));
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Lazy lazy2 = SearchVisionTagDefaultTagEnable.LIZ;
                    Aweme aweme4 = getParams().getAweme();
                    if (aweme4 != null && (vSearchTagStruct2 = aweme4.vtagSearch) != null) {
                        boolValueOf = Boolean.valueOf(vSearchTagStruct2.defaultVtagEnable);
                    } else {
                        boolValueOf = null;
                    }
                    if (SearchVisionTagDefaultTagEnable.LIZ(boolValueOf) && SearchVisionTagDefaultTagEnable.LIZ(Boolean.TRUE)) {
                        Aweme aweme5 = getParams().getAweme();
                        if (aweme5 != null && (vSearchTagStruct = aweme5.vtagSearch) != null) {
                            boolValueOf2 = Boolean.valueOf(vSearchTagStruct.defaultVtagEnable);
                        } else {
                            boolValueOf2 = null;
                        }
                        if (SearchVisionTagDefaultTagEnable.LIZ(boolValueOf2)) {
                            Iterator<SearchVTagInfo> it3 = this.r.iterator();
                            while (it3.hasNext()) {
                                SearchVTagInfo next3 = it3.next();
                                SearchVTagInfo searchVTagInfo4 = next3;
                                if (StringsKt__StringsJVMKt.equals$default(searchVTagInfo4.tagUid, "search_same_item", false, 2, null) || StringsKt__StringsJVMKt.equals$default(searchVTagInfo4.tagUid, "search_select_item", false, 2, null)) {
                                    searchVTagInfo = next3;
                                    break;
                                }
                            }
                            searchVTagInfo = searchVTagInfo;
                        }
                    }
                    searchTagViewGroup.LJI(listEmptyList2, searchVTagInfo);
                    searchTagViewGroup.LIZ(Float.valueOf(this.q));
                    if (searchTagViewGroup.getCurrentTagNum() > 0) {
                        C039M.LIZ(getAweme(), Integer.valueOf(this.q), getParams().getEventType());
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        Aweme aweme;
        VSearchTagStruct vSearchTagStruct;
        String aid;
        super.onPageSelected(i);
        this.q = i;
        if (!LJJIJIL() && (aweme = getAweme()) != null && (vSearchTagStruct = aweme.vtagSearch) != null) {
            int i2 = vSearchTagStruct.vtagDelayTs;
            if (this.o != 0) {
                String str = this.z;
                Aweme aweme2 = getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(str, aid)) {
                    return;
                }
            }
            if (i >= i2) {
                LJJIJIIJIL("auto", null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonSearchTagPresenter(CommonHorizonParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.r = new ArrayList<>();
        this.f12118t = new LinkedHashMap();
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(819));
        this.D = new AObjectS164S0100000_26(this, 158);
        this.E = new AObjectS164S0100000_26(this, 157);
        this.F = new AObjectS164S0100000_26(this, 159);
        this.G = new AObjectS164S0100000_26(this, BalanceExecutionNormalLow.ID);
        this.H = new AObjectS164S0100000_26(this, 161);
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        HorizonPagerAdapter.Holder currentViewHolder;
        SearchTagViewGroup searchTagViewGroup;
        super.onPageScrollStateChanged(i);
        this.p = i;
        if (LJJIJIL()) {
            return;
        }
        int i2 = this.p;
        if (i2 != 0) {
            if (i2 == 2) {
                LJJIZ();
                return;
            }
            return;
        }
        if (LJJIL()) {
            ICommonHorizonView commonHorizonView = getParams().getCommonHorizonView();
            if (commonHorizonView == null || (currentViewHolder = commonHorizonView.getCurrentViewHolder()) == null) {
                return;
            }
            ViewModel viewModel = new ViewModelProvider(currentViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
            Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
            HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
            if (holderAbilityVM == null) {
                return;
            }
            View searchTagViewGroup2 = holderAbilityVM.getSearchTagViewGroup();
            if ((searchTagViewGroup2 instanceof SearchTagViewGroup) && (searchTagViewGroup = (SearchTagViewGroup) searchTagViewGroup2) != null) {
                searchTagViewGroup.LJFF();
            }
            this.B = null;
            this.C = false;
            return;
        }
        LJJIJIIJI();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSimulateVideoPauseEvent(PlayerControllerVideoStatusEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZJ;
        if (i != 1) {
            if (i == 2 && !LJJIJIL()) {
                LJJIZ();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(event.getIsFromUser(), Boolean.TRUE) || LJJIJIL()) {
            return;
        }
        if (this.o != 0) {
            String str = this.z;
            Aweme aweme = event.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                LJJIJIIJI();
                return;
            }
        }
        LJJIJIIJIL("pause", new ALambdaS857S0100000_26(this, 885));
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        boolean z;
        Fragment feedItemFragment;
        Aweme aweme;
        C1680020ti9 c1680020ti9;
        QArchLiveData<FeedPausePlayParam> qArchLiveData;
        Lifecycle lifecycle;
        QLiveData<String> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        String strBl1;
        List<InteractStickerStruct> interactStickerStructs;
        Boolean boolValueOf;
        VSearchTagStruct vSearchTagStruct;
        VSearchTagStruct vSearchTagStruct2;
        Intrinsics.checkNotNullParameter(model, "model");
        if (getAweme() == null) {
            return;
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null && (vSearchTagStruct2 = aweme2.vtagSearch) != null && vSearchTagStruct2.vtagEnable) {
            z = true;
        } else {
            z = false;
        }
        String str = null;
        if (!z) {
            Lazy lazy = SearchVisionTagDefaultTagEnable.LIZ;
            Aweme aweme3 = getAweme();
            if (aweme3 != null && (vSearchTagStruct = aweme3.vtagSearch) != null) {
                boolValueOf = Boolean.valueOf(vSearchTagStruct.defaultVtagEnable);
            } else {
                boolValueOf = null;
            }
            if (!SearchVisionTagDefaultTagEnable.LIZ(boolValueOf)) {
                return;
            }
        }
        TagOriginHelper.INSTANCE.getClass();
        if (!TagOriginHelper.LIZIZ(null, null)) {
            return;
        }
        Aweme aweme4 = getAweme();
        if ((aweme4 != null && (interactStickerStructs = aweme4.getInteractStickerStructs()) != null && !interactStickerStructs.isEmpty()) || (feedItemFragment = getParams().getFeedItemFragment()) == null) {
            return;
        }
        this.s = feedItemFragment;
        Fragment fragment = getParams().getFragment();
        if (fragment != null && (aweme = getAweme()) != null && aweme.getAwemeType() == 68) {
            if (this.l == null) {
                this.l = (FeedItemFragmentVM) ViewModelProviders.of(feedItemFragment).get(FeedItemFragmentVM.class);
            }
            if (this.f12117m == null) {
                this.f12117m = PhotosService.LIZIZ.getFeedSlidesPhotosVM(feedItemFragment);
            }
            if (this.n == null) {
                this.n = (QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class);
            }
            FragmentActivity activity = feedItemFragment.getActivity();
            if (activity != null) {
                AbstractC21647719h2.w.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
                this.v = abstractC21647719h2LIZ;
                if (abstractC21647719h2LIZ != null) {
                    strBl1 = abstractC21647719h2LIZ.bl1();
                } else {
                    strBl1 = null;
                }
                this.w = strBl1;
                AbstractC21647719h2 abstractC21647719h2 = this.v;
                if (abstractC21647719h2 != null) {
                    str = abstractC21647719h2.j;
                }
                this.x = str;
            }
            if (this.u == null) {
                this.u = HomePageTabsOnSelectDelegte.LIZ();
            }
            FeedItemFragmentVM feedItemFragmentVM = this.l;
            if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.b) != null) {
                qLiveData3.observe(feedItemFragment, this.D);
            }
            FeedItemFragmentVM feedItemFragmentVM2 = this.l;
            if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.Y5) != null) {
                qLiveData2.observe(feedItemFragment, this.E);
            }
            IHomePageTabsChangeService iHomePageTabsChangeService = this.u;
            if (iHomePageTabsChangeService != null) {
                iHomePageTabsChangeService.registerHomePageTabsChangeListener(new ALambdaS910S0100000_26(this, 536));
            }
            if (((Boolean) this.A.getValue()).booleanValue()) {
                EventBusWrapper.register(this);
            } else {
                QPlayVM qPlayVM = this.n;
                if (qPlayVM != null && (qArchLiveData = qPlayVM.mPausePlay) != null) {
                    qArchLiveData.observe(fragment, this.G);
                }
                QPlayVM qPlayVM2 = this.n;
                if (qPlayVM2 != null && (c1680020ti9 = qPlayVM2.e) != null) {
                    c1680020ti9.observe(fragment, this.H);
                }
            }
            FeedItemFragmentVM feedItemFragmentVM3 = this.l;
            if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.k) != null) {
                qLiveData.observe(feedItemFragment, this.F);
            }
            FragmentActivity activity2 = fragment.getActivity();
            if (activity2 != null && (lifecycle = activity2.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        }
    }

    public final synchronized void LJJJI(String threadName, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.B == null && this.C) {
            this.B = threadName;
            callback.invoke();
        }
    }

    public final void LJJIJL(boolean z, boolean z2) {
        String aid;
        JSONObject jSONObject = new JSONObject();
        Aweme aweme = getParams().getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("aweme_id", aid);
        jSONObject.put(Scene.SCENE_SERVICE, "album");
        jSONObject.put("model_timeout", Intrinsics.areEqual(this.B, "timeout"));
        jSONObject.put("tag_show", z);
        jSONObject.put("pause_time", this.q);
        jSONObject.put("is_model_result", z2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("visual_search_pause_default_tag_show", jSONObject, "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchTagPresenter", "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchTagPresenter", "performPauseDefaultTagMobAction", "(ZZ)V", "0");
    }

    public final void LJJIJLIJ(String str, C1223320hpX c1223320hpX) throws JSONException {
        Task<SearchVTagResponse> taskCall;
        String aid;
        String authorUid;
        VSearchTagStruct vSearchTagStruct;
        this.o = 1;
        if (c1223320hpX.LIZJ) {
            SearchVTagRepository searchVTagRepository = SearchVTagRepository.INSTANCE;
            SearchVTagRequest searchVTagRequest = new SearchVTagRequest();
            Aweme aweme = getAweme();
            Integer numValueOf = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            searchVTagRequest.awemeId = aid;
            Aweme aweme2 = getAweme();
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            searchVTagRequest.authorId = authorUid;
            JSONObject jSONObject = new JSONObject();
            Aweme aweme3 = getAweme();
            if (aweme3 != null && (vSearchTagStruct = aweme3.vtagSearch) != null) {
                numValueOf = Integer.valueOf(vSearchTagStruct.vtagDelayTs);
            }
            jSONObject.put("vtag_delay_ts", numValueOf);
            jSONObject.put("ts", this.q);
            jSONObject.put("vtag_req_type", str);
            searchVTagRequest.extraInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            taskCall = searchVTagRepository.fetchSearchVTag(searchVTagRequest);
        } else {
            taskCall = Task.call(new Callable() { // from class: X.0hhB
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new SearchVTagResponse();
                }
            });
        }
        taskCall.continueWith(new AContinuationS310S0200000_26(this, c1223320hpX, 6), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJJIJIIJIL(String str, Function0<Unit> function0) {
        VSearchTagStruct vSearchTagStruct;
        Boolean boolValueOf = null;
        TagOriginHelper.INSTANCE.getClass();
        if (!TagOriginHelper.LIZIZ(null, null)) {
            return;
        }
        Aweme aweme = getAweme();
        if (aweme != null) {
            vSearchTagStruct = aweme.vtagSearch;
        } else {
            vSearchTagStruct = null;
        }
        Lazy lazy = SearchVisionTagDefaultTagEnable.LIZ;
        if (vSearchTagStruct != null) {
            boolValueOf = Boolean.valueOf(vSearchTagStruct.defaultVtagEnable);
        }
        if (SearchVisionTagDefaultTagEnable.LIZ(boolValueOf)) {
            ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(vSearchTagStruct, 535);
            if (SearchVisionTagDefaultTagEnable.LIZJ() == 1) {
                if (vSearchTagStruct != null && vSearchTagStruct.vtagEnable) {
                    C1223320hpX c1223320hpX = new C1223320hpX();
                    c1223320hpX.LIZ = function0;
                    c1223320hpX.LIZIZ = aLambdaS910S0100000_26;
                    LJJIJLIJ(str, c1223320hpX);
                } else {
                    C1223320hpX c1223320hpX2 = new C1223320hpX();
                    c1223320hpX2.LIZ = function0;
                    c1223320hpX2.LIZIZ = aLambdaS910S0100000_26;
                    c1223320hpX2.LIZJ = false;
                    LJJIJLIJ(str, c1223320hpX2);
                }
            }
            if (SearchVisionTagDefaultTagEnable.LIZJ() == 2 || SearchVisionTagDefaultTagEnable.LIZJ() == 3) {
                if (vSearchTagStruct != null && vSearchTagStruct.defaultVtagEnable && StringExtKt.isNotNullOrEmpty(vSearchTagStruct.defaultVtagData)) {
                    C1223320hpX c1223320hpX3 = new C1223320hpX();
                    c1223320hpX3.LIZ = function0;
                    c1223320hpX3.LIZIZ = aLambdaS910S0100000_26;
                    c1223320hpX3.LIZJ = false;
                    LJJIJLIJ(str, c1223320hpX3);
                    return;
                }
                C1223320hpX c1223320hpX4 = new C1223320hpX();
                c1223320hpX4.LIZ = function0;
                LJJIJLIJ(str, c1223320hpX4);
                return;
            }
            return;
        }
        C1223320hpX c1223320hpX5 = new C1223320hpX();
        c1223320hpX5.LIZ = function0;
        LJJIJLIJ(str, c1223320hpX5);
    }
}

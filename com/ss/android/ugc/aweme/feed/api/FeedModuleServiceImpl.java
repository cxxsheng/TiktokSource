package com.ss.android.ugc.aweme.feed.api;

import X.C1225580htB;
import X.C1238510iE2;
import X.C1240550iHK;
import X.C140Z;
import X.C1B2O;
import X.C20234413zf;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.FeedApiService;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.component.MARecommendFeedQuitOptComponent;
import com.ss.android.ugc.aweme.feed.experiment.MAQuitOptExp;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.feed.tetris.component.MARecommendFeedComponent;
import com.ss.android.ugc.aweme.inflate.LegoInflaterRazorOpt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoInflate;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.legoImp.inflate.IMainBottomInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.MainBottomInflate;
import com.ss.android.ugc.aweme.requesttask.p0.FeedPreloadRequest;
import com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedModuleServiceImpl extends FeedModuleServiceCommonImpl {
    public static volatile FeedModuleServiceImpl LIZ;

    public static FeedModuleServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedModuleServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedModuleServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl, com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public final void initPosterSRProcessorOnHotStart() {
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl, com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public final boolean isLandingSunroof(boolean z, String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl, com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public final void posterSRProcessorOnDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl, com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public final BaseComponentGroup<ViewModel> getRecommendFeedComponentGroup() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.035X
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MARecommendFeedComponentGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MARecommendFeedComponent());
                if (((Boolean) MAQuitOptExp.LIZ.getValue()).booleanValue()) {
                    LIZ(new MARecommendFeedQuitOptComponent());
                }
            }
        };
    }

    public static IFeedModuleService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedModuleService.class, false);
        if (serviceFromMap != null) {
            return (IFeedModuleService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl, com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public final void preloadFeedRequest() {
        Lego.RequestTransaction requestTransaction = Lego.INSTANCE.requestTransaction();
        requestTransaction.addRequest((LegoRequest) new FeedPreloadRequest(false, true));
        requestTransaction.commit();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl, com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public final void releaseRecommendFeedApiLock() {
        C1238510iE2.LIZIZ();
        C1240550iHK.LIZIZ();
        FeedCacheLoader.LIZ.getClass();
        FeedCacheLoader.LIZLLL().LJJJJLL();
        FeedCacheLoader.LJIIIIZZ = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl, com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public final void initLegoInflate() {
        if (!LegoInflaterRazorOpt.LIZ()) {
            Lego lego = Lego.INSTANCE;
            lego.addProvider(IMainBottomInflate.class, new MainBottomInflate());
            Lego.InflateTransaction inflateTransaction = lego.inflateTransaction();
            inflateTransaction.add((LegoInflate) new MainBottomInflate());
            inflateTransaction.commit();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl, com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public final void attachActivityToGlobalAcViewModel(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        GlobalAcViewModelImpl.LJIIJJI().LIZJ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl
    public final boolean isFromBaseFeedListFragment(Fragment fragment) {
        if (fragment != null && (fragment instanceof C140Z)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl
    public final Fragment recommendFragmentNewInstance(Context context) {
        Intrinsics.checkNotNull(context);
        Fragment fragmentInstantiate = Fragment.instantiate(context, C20234413zf.class.getName());
        Intrinsics.checkNotNullExpressionValue(fragmentInstantiate, "instantiate(...)");
        return fragmentInstantiate;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl, com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public final boolean isSearchLongBarVisible(Fragment fragment) {
        FragmentActivity activity;
        C1225580htB value;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        if (activity == null || (value = ((SearchLongBarViewModel) ViewModelProviders.of(fragment).get(SearchLongBarViewModel.class)).l.getValue()) == null || !value.LIZ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl, com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public final void refreshFeedFragment(Fragment fragment, boolean z) {
        if (fragment != null && (fragment instanceof C20234413zf)) {
            ((C1B2O) fragment).nf(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedModuleServiceCommonImpl, com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public final Object fetchOpenRecommendFeed(String str, String str2, String str3, String str4, String str5, boolean z) {
        Bundle bundle;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("card_type", str4);
        linkedHashMap.put("__is_push_launch__", String.valueOf(z));
        if (!TextUtils.isEmpty(str5)) {
            bundle = new Bundle();
            bundle.putString("gd_label", str5);
        } else {
            bundle = null;
        }
        return FeedApiService.createIFeedApibyMonsterPlugin(false).fetchFeedList(0, 0L, 0L, 6, null, str, 0, 0, "", str2, str3, 0L, null, bundle, 0, linkedHashMap);
    }
}

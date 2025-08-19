package com.ss.android.ugc.aweme.discover.presenter;

import X.C08LE;
import X.C0G0D;
import X.C0Z2A;
import X.C0Z2B;
import X.C0Z54;
import X.C0ZC7;
import X.C1165780gKj;
import X.C885570Yhs;
import X.C891380YrF;
import X.C893280YuJ;
import X.C894520YwJ;
import X.C897090Z1c;
import X.C897110Z1e;
import X.C897120Z1f;
import X.InterfaceC2194661Ao9;
import Y.AObjectS159S0100000_21;
import Y.AObjectS742S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchTemplatePreloadConfigExperiment;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.discover.model.SearchMusicHeaderInfoItem;
import com.ss.android.ugc.aweme.discover.model.SearchMusicList;
import com.ss.android.ugc.aweme.discover.model.SearchObserver;
import com.ss.android.ugc.aweme.discover.model.SearchStateListener;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.presenter.SearchMusicFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.search.dynamic.business.config.TabDynamicDocumentFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.MusicSearchFeedbackClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

@BtmPage("a1128.b5095")
/* loaded from: classes15.dex */
public final class SearchMusicFragment extends C0ZC7<SearchMusic> {
    public MusicPlayHelper T1;
    public C897110Z1e V1;
    public final Lazy b2 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 507));

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0Z53
    public final String cx() {
        return "search_music";
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/presenter/SearchMusicFragment";
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchMusicFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void nW() {
    }

    @Override // X.InterfaceC1176160gbT
    public final String o2() {
        return "music";
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        MusicPlayHelper musicPlayHelper = this.T1;
        if (musicPlayHelper != null) {
            musicPlayHelper.g.LJIJI = Boolean.FALSE;
        }
        super.onPause();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        MusicPlayHelper musicPlayHelper = this.T1;
        if (musicPlayHelper != null) {
            Intrinsics.checkNotNull(musicPlayHelper);
            musicPlayHelper.sl1();
        }
    }

    public final C08LE yW() {
        return (C08LE) this.b2.getValue();
    }

    public SearchMusicFragment() {
        BtmSDK.INSTANCE.registerPageClass(SearchMusicFragment.class, "a1128.b5095", true);
        this.f = C1165780gKj.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        MusicPlayHelper musicPlayHelper = this.T1;
        if (musicPlayHelper != null) {
            musicPlayHelper.ml1();
        }
        MusicPlayHelper musicPlayHelper2 = this.T1;
        if (musicPlayHelper2 != null) {
            musicPlayHelper2.g.LJIJI = Boolean.TRUE;
        }
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0XH9
    public final void showLoadEmpty() {
        super.showLoadEmpty();
        MusicSearchFeedbackClickMobEvent musicSearchFeedbackClickMobEvent = new MusicSearchFeedbackClickMobEvent();
        musicSearchFeedbackClickMobEvent.LJJIJIIJI("music_search_result");
        musicSearchFeedbackClickMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final int GV() {
        int i = 0;
        for (Object obj : VV()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Integer num = ((TabFeedModel) obj).feedType;
            if (num != null && num.intValue() == 4) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void initPresenter() {
        this.L1 = new C0Z54<C897120Z1f>() { // from class: X.0Z1y
            public final C0Z2I c = new C0Z2I(new AObjectS742S0100000_21(this, 0));

            /* JADX WARN: Multi-variable type inference failed */
            public final JSONObject LJJLIIIJLJLI() throws JSONException {
                String strLJJLIIIJLLLLLLLZ;
                JSONObject jSONObject = new JSONObject();
                try {
                    T t2 = this.mModel.mData;
                    if (t2 == 0) {
                        strLJJLIIIJLLLLLLLZ = null;
                    } else {
                        strLJJLIIIJLLLLLLLZ = ((SearchMusicList) t2).LJJLIIIJLLLLLLLZ();
                    }
                    jSONObject.put("search_channel", strLJJLIIIJLLLLLLLZ);
                    return jSONObject;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.pre.SearchMusicPresenter", "getJsonExtra", "org/json/JSONException", ProfileManager.VERSION);
                    return jSONObject;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0Z54, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                ViewGroup viewGroup;
                super.onSuccess();
                T t2 = this.mModel;
                if (t2 != 0 && ((SearchMusicList) t2.mData).renderType != 0 && (this.a instanceof SearchMusicFragment)) {
                    if (C3303019u.LIZ("music")) {
                        C0Z15 c0z15LJJLIIIJJI = LJJLIIIJJI(LoadState.SUCCESS, null);
                        C0Z2I c0z2i = this.c;
                        Map<String, ? extends Object> map = c0z15LJJLIIIJJI.LJ;
                        C0Z2H c0z2h = new C0Z2H("music");
                        if (TextUtils.isEmpty(c0z2h.LIZLLL)) {
                            c0z2h.LIZLLL = "music";
                        }
                        c0z2i.LIZIZ(map, null, c0z15LJJLIIIJJI, c0z2h, LJJLIIIJLJLI());
                    }
                    SearchMusicFragment searchMusicFragment = (SearchMusicFragment) this.a;
                    List<SearchMusicHeaderInfoItem> list = ((C897120Z1f) this.mModel).b;
                    if (list != null && !list.isEmpty()) {
                        List<SearchMusicHeaderInfoItem> filterData = ((C897120Z1f) this.mModel).b;
                        searchMusicFragment.getClass();
                        Intrinsics.checkNotNullParameter(filterData, "filterData");
                        if (searchMusicFragment.yW().getParent() == null || !Intrinsics.areEqual(searchMusicFragment.yW().getParent(), searchMusicFragment._$_findCachedViewById(R.id.y54))) {
                            ViewParent parent = searchMusicFragment.yW().getParent();
                            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, searchMusicFragment.yW());
                            }
                            ViewGroup viewGroup2 = (ViewGroup) searchMusicFragment._$_findCachedViewById(R.id.y54);
                            if (viewGroup2 != null) {
                                viewGroup2.addView(searchMusicFragment.yW());
                            }
                        }
                        C08LE c08leYW = searchMusicFragment.yW();
                        c08leYW.getClass();
                        if (filterData.size() == 2) {
                            c08leYW.b = filterData;
                            c08leYW.LIZJ();
                        }
                    } else {
                        ViewGroup viewGroup3 = (ViewGroup) searchMusicFragment._$_findCachedViewById(R.id.y54);
                        if (viewGroup3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, searchMusicFragment.yW());
                        }
                    }
                    int i = ((SearchMusicList) this.mModel.mData).renderType;
                    if (i != 1) {
                        if (i == 2) {
                            int iRound = Math.round(TypedValue.applyDimension(1, 16.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            RecyclerView mRecyclerView = searchMusicFragment.getMRecyclerView();
                            if (mRecyclerView != null) {
                                mRecyclerView.setPadding(mRecyclerView.getPaddingLeft(), iRound, mRecyclerView.getPaddingRight(), mRecyclerView.getPaddingBottom());
                            }
                        }
                    } else {
                        RecyclerView mRecyclerView2 = searchMusicFragment.getMRecyclerView();
                        if (mRecyclerView2 != null) {
                            mRecyclerView2.setPadding(mRecyclerView2.getPaddingLeft(), 0, mRecyclerView2.getPaddingRight(), mRecyclerView2.getPaddingBottom());
                        }
                    }
                    searchMusicFragment.T.setShowFooter(true);
                    FragmentActivity activity = searchMusicFragment.getActivity();
                    if (activity != null) {
                        MusicPlayHelper musicPlayHelper = (MusicPlayHelper) ViewModelProviders.of(activity).get(MusicPlayHelper.class);
                        List<Track> trackList = ((C897120Z1f) this.mModel).f;
                        musicPlayHelper.getClass();
                        Intrinsics.checkNotNullParameter(trackList, "trackList");
                        musicPlayHelper.a = trackList;
                    }
                }
            }

            @Override // X.C0Z54, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                super.onFailed(exc);
                if (C3303019u.LIZ("music")) {
                    C0Z2I c0z2i = this.c;
                    C0Z15 c0z15LJJLIIIJJI = LJJLIIIJJI(LoadState.ERROR, exc);
                    C0Z2H c0z2h = new C0Z2H("music");
                    if (TextUtils.isEmpty(c0z2h.LIZLLL)) {
                        c0z2h.LIZLLL = "music";
                    }
                    c0z2i.LIZ(c0z15LJJLIIIJJI, c0z2h, LJJLIIIJLJLI());
                }
            }

            public final C0Z15 LJJLIIIJJI(LoadState loadState, Throwable th) {
                RequestType requestType = RequestType.REFRESH;
                if (((AbstractC1023460cdB) this.mModel).getListQueryType() == 4) {
                    requestType = RequestType.LOAD_MORE;
                }
                HashMap map = new HashMap();
                map.put("keyword", ((AbstractC897200Z1n) this.mModel).LJJIJIL());
                return new C0Z15(requestType, ResponseType.COMMON, loadState, false, map, null, th, null);
            }
        };
        C897120Z1f c897120Z1f = new C897120Z1f();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            c897120Z1f.LJJJJZ(activity);
        }
        C0Z54<?> c0z54VW = vW();
        Intrinsics.checkNotNull(c0z54VW, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.presenter.SearchMusicPresenter");
        c0z54VW.bindModel(c897120Z1f);
        vW().b = this;
        vW().LJJ(this);
        vW().LJJLIIIJ(this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Z26] */
    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void initAdapter() {
        DynamicDocument dynamicDocumentLIZ;
        Context context;
        MusicPlayHelper musicPlayHelper = this.T1;
        SearchResultParam searchResultParam = new SearchResultParam();
        ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenterAV = AV();
        RecyclerView mRecyclerView = getMRecyclerView();
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        if (C894520YwJ.LJ("music") && (context = getContext()) != null) {
            dynamicDocumentLIZ = TabDynamicDocumentFactory.LIZ.LIZ(new C893280YuJ(null, "music", null, this, context, new C885570Yhs(getMRecyclerView()), false, false, null, 1989));
        } else {
            dynamicDocumentLIZ = null;
        }
        C891380YrF c891380YrF = new C891380YrF(musicPlayHelper, searchResultParam, iSearchKeywordContract$IKeywordPresenterAV, this, mRecyclerView, lifecycle, dynamicDocumentLIZ);
        c891380YrF.M = new ALambdaS546S0200000_21(c891380YrF, this, 54);
        this.T = c891380YrF;
        RecyclerView mRecyclerView2 = getMRecyclerView();
        ?? r2 = new C0Z2A() { // from class: X.0Z26
            @Override // X.C0Z2A
            public final SearchMusic LIZ(int i) {
                List<SearchMusic> data = this.LIZ.OV().getData();
                if (data != null && i >= 0 && i < data.size()) {
                    return data.get(i);
                }
                return null;
            }
        };
        if (mRecyclerView2 != null && !(mRecyclerView2.getTag(R.id.vq2) instanceof C0Z2B)) {
            mRecyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0Z2C
                /* JADX WARN: Removed duplicated region for block: B:58:0x010b  */
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onScrolled(androidx.recyclerview.widget.RecyclerView r15, int r16, int r17) {
                    /*
                        Method dump skipped, instructions count: 314
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0Z2C.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
                }
            });
            mRecyclerView2.setTag(R.id.vq2, new C0Z2B(r2));
        }
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIILLIIL(C0G0D.LIZ(SearchTemplatePreloadConfigExperiment.LIZ().getMusicSearch()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0G80] */
    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        MusicPlayHelper musicPlayHelper;
        Map<String, ? extends Object> map;
        Object obj;
        String strLJJLIIIJLLLLLLLZ;
        if (z && !this.V && (map = SV().k) != null && (obj = map.get("search_channel")) != null) {
            C0Z54<?> c0z54VW = vW();
            Intrinsics.checkNotNull(c0z54VW, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.presenter.SearchMusicPresenter");
            T t2 = c0z54VW.getModel().mData;
            if (t2 == 0) {
                strLJJLIIIJLLLLLLLZ = null;
            } else {
                strLJJLIIIJLLLLLLLZ = ((SearchMusicList) t2).LJJLIIIJLLLLLLLZ();
            }
            this.V = !Intrinsics.areEqual(strLJJLIIIJLLLLLLLZ, obj);
        }
        super.setUserVisibleHint(z);
        if (!z && (musicPlayHelper = this.T1) != null) {
            Intrinsics.checkNotNull(musicPlayHelper);
            musicPlayHelper.sl1();
        }
    }

    @Subscribe
    public final void onMinibarEvent(C897090Z1c event) {
        long jLongValue;
        AbsLunaMinibarView absLunaMinibarView;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ;
        Long lValueOf;
        InterfaceC2194661Ao9 interfaceC2194661Ao9LJ2;
        Long lValueOf2;
        WeakReference<AbsLunaMinibarView> weakReference;
        C897110Z1e c897110Z1e;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZIZ;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        if (i != activity.hashCode()) {
            return;
        }
        C897110Z1e c897110Z1e2 = this.V1;
        if (c897110Z1e2 != null && event.LIZ == c897110Z1e2.isShow()) {
            return;
        }
        AbsLunaMinibarView absLunaMinibarView2 = null;
        if (event.LIZ) {
            ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.y57);
            if (viewGroup != null && (c897110Z1e = this.V1) != null) {
                c897110Z1e.Yk1(viewGroup);
            }
            MusicPlayHelper musicPlayHelper = this.T1;
            if (musicPlayHelper != null) {
                C897110Z1e c897110Z1e3 = this.V1;
                if (c897110Z1e3 != null && (weakReference = c897110Z1e3.a) != null) {
                    absLunaMinibarView2 = weakReference.get();
                }
                musicPlayHelper.Zk1(absLunaMinibarView2);
            }
            C897110Z1e c897110Z1e4 = this.V1;
            if (c897110Z1e4 != null) {
                c897110Z1e4.show();
            }
            C897110Z1e c897110Z1e5 = this.V1;
            if (c897110Z1e5 != null) {
                MusicPlayHelper musicPlayHelper2 = this.T1;
                long jLongValue2 = 0;
                if (musicPlayHelper2 != null && (interfaceC2194661Ao9LJ2 = musicPlayHelper2.g.LJ()) != null && (lValueOf2 = Long.valueOf(interfaceC2194661Ao9LJ2.getCurrentPlaybackTime())) != null) {
                    jLongValue = lValueOf2.longValue();
                } else {
                    jLongValue = 0;
                }
                MusicPlayHelper musicPlayHelper3 = this.T1;
                if (musicPlayHelper3 != null && (interfaceC2194661Ao9LJ = musicPlayHelper3.g.LJ()) != null && (lValueOf = Long.valueOf(interfaceC2194661Ao9LJ.getDuration())) != null) {
                    jLongValue2 = lValueOf.longValue();
                }
                WeakReference<AbsLunaMinibarView> weakReference2 = c897110Z1e5.a;
                if (weakReference2 != null && (absLunaMinibarView = weakReference2.get()) != null) {
                    absLunaMinibarView.updatePlaybackTime(jLongValue, jLongValue2);
                    return;
                }
                return;
            }
            return;
        }
        MusicPlayHelper musicPlayHelper4 = this.T1;
        if (musicPlayHelper4 != null) {
            musicPlayHelper4.Zk1(null);
        }
        C897110Z1e c897110Z1e6 = this.V1;
        if (c897110Z1e6 == null) {
            return;
        }
        c897110Z1e6.hide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0169  */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, com.ss.android.ugc.aweme.discover.model.SearchMusicList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zW(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.presenter.SearchMusicFragment.zW(java.lang.String):void");
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void kW(int i, FilterOption filterOption) {
        C0Z54<?> c0z54VW = vW();
        Intrinsics.checkNotNull(c0z54VW, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.presenter.SearchMusicPresenter");
        C897120Z1f c897120Z1f = (C897120Z1f) c0z54VW.getModel();
        if (c897120Z1f != null) {
            c897120Z1f.d.clear();
        }
        MusicPlayHelper musicPlayHelper = this.T1;
        if (musicPlayHelper != null) {
            musicPlayHelper.g.LJIIL();
        }
        MusicPlayHelper musicPlayHelper2 = this.T1;
        if (musicPlayHelper2 != null) {
            musicPlayHelper2.k = false;
            musicPlayHelper2.Zk1(null);
        }
        C897110Z1e c897110Z1e = this.V1;
        if (c897110Z1e != null) {
            c897110Z1e.hide();
        }
        super.kW(i, filterOption);
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        this.T1 = (MusicPlayHelper) ViewModelProviders.of(activity).get(MusicPlayHelper.class);
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        SearchStateViewModel searchStateViewModelYk1 = SearchStateViewModel.Yk1(activity2);
        SearchObserver searchObserver = new SearchObserver();
        searchObserver.LIZ(new SearchStateListener() { // from class: X.0Yv3
            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
            public final /* synthetic */ void LIZIZ() {
                SearchStateListener.CC.$default$onPageHidden(this);
            }

            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
            public final /* synthetic */ void onPageResume() {
                SearchStateListener.CC.$default$onPageResume(this);
            }

            @Override // com.ss.android.ugc.aweme.discover.model.SearchStateListener
            public final void LIZ(boolean z) {
                MusicPlayHelper musicPlayHelper;
                if (!z && (musicPlayHelper = this.LIZ.T1) != null) {
                    Intrinsics.checkNotNull(musicPlayHelper);
                    musicPlayHelper.sl1();
                }
            }
        });
        searchStateViewModelYk1.searchState.observe(this, searchObserver);
        super.onViewCreated(view, bundle);
        FragmentActivity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3);
        C897110Z1e c897110Z1e = (C897110Z1e) ViewModelProviders.of(activity3).get(C897110Z1e.class);
        FragmentActivity owner = getActivity();
        Intrinsics.checkNotNull(owner);
        AObjectS159S0100000_21 aObjectS159S0100000_21 = new AObjectS159S0100000_21(this, 233);
        c897110Z1e.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        c897110Z1e.b.observe(owner, aObjectS159S0100000_21);
        this.V1 = c897110Z1e;
        EventBusWrapper.register(this);
    }
}

package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C1339190kqQ;
import X.C2211391Ba2;
import X.C2281841EDb;
import X.C2281891EDg;
import X.C2281901EDh;
import X.C510070Jsg;
import X.C566310M2w;
import X.InterfaceC2264641Ddj;
import X.InterfaceC2281981EDp;
import android.graphics.Typeface;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class DspMusicChartDataExtension extends DetailFeedDataExtension<DetailFeedParam, C2211391Ba2> implements InterfaceC2281981EDp {
    public final Lazy canLoadNextMusic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 204));
    public volatile boolean isLoadingLatest;
    public volatile boolean isLoadingMore;
    public volatile boolean isRefreshing;
    public volatile String restoreAwemeId;

    private final String getChartId() {
        return "7088298745502646280";
    }

    private final boolean fixLoadLatestBug() {
        return !isShowingLoadLatest();
    }

    private final boolean getCanLoadNextMusic() {
        return ((Boolean) this.canLoadNextMusic$delegate.getValue()).booleanValue();
    }

    private final String getInitMusicId() {
        C2211391Ba2 injectData = getInjectData();
        if (injectData != null) {
            return injectData.LIZJ;
        }
        return null;
    }

    private final String getSessionId() {
        C2211391Ba2 injectData = getInjectData();
        if (injectData != null) {
            return injectData.LIZ;
        }
        return null;
    }

    private final String getVersion() {
        String sessionId = getSessionId();
        if (sessionId != null) {
            return MusicChartManager.LIZ.LJII(sessionId);
        }
        return null;
    }

    public final boolean isLoading() {
        if (!this.isLoadingMore && !this.isLoadingLatest && !this.isRefreshing) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        if (isLoading()) {
            cancelRequest(-1, false);
        } else {
            this.isRefreshing = true;
        }
    }

    private final MusicChartDetailViewModel getViewModel() {
        return (MusicChartDetailViewModel) LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(getDetailFeedContext(), 206)).getValue();
    }

    private final boolean isShowingLoadLatest() {
        return getDetailFeedContext().getFeedContext().feedViewPagerContext().LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        if (!getCanLoadNextMusic() || !isLoading() || !fixLoadLatestBug()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        if (getCanLoadNextMusic()) {
            if (isLoading() && fixLoadLatestBug()) {
                return true;
            }
            return false;
        }
        return isLoading();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        if (!getCanLoadNextMusic() || !isLoading() || !fixLoadLatestBug()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        String sessionId = getSessionId();
        if (sessionId != null) {
            MusicChartManager musicChartManager = MusicChartManager.LIZ;
            musicChartManager.LJIIL(sessionId, "DspMusicChartDataExtension");
            musicChartManager.LJIILL(sessionId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getCurrentMusicId() {
        String aid;
        Aweme aweme = (Aweme) getViewModel().j.getValue();
        MusicChartManager musicChartManager = MusicChartManager.LIZ;
        String sessionId = getSessionId();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Music musicLJFF = musicChartManager.LJFF(sessionId, aid);
        if (musicLJFF == null) {
            return null;
        }
        return Long.valueOf(musicLJFF.getId()).toString();
    }

    private final String getFirstMusicId() {
        Aweme aweme;
        String aid;
        List list = (List) getViewModel().f.getValue();
        if (list != null) {
            aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull(list);
        } else {
            aweme = null;
        }
        MusicChartManager musicChartManager = MusicChartManager.LIZ;
        String sessionId = getSessionId();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Music musicLJFF = musicChartManager.LJFF(sessionId, aid);
        if (musicLJFF == null) {
            return null;
        }
        return Long.valueOf(musicLJFF.getId()).toString();
    }

    private final String getLastMusicId() {
        Aweme aweme;
        String aid;
        List list = (List) getViewModel().f.getValue();
        if (list != null) {
            aweme = (Aweme) CollectionsKt___CollectionsKt.lastOrNull(list);
        } else {
            aweme = null;
        }
        MusicChartManager musicChartManager = MusicChartManager.LIZ;
        String sessionId = getSessionId();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Music musicLJFF = musicChartManager.LJFF(sessionId, aid);
        if (musicLJFF == null) {
            return null;
        }
        return Long.valueOf(musicLJFF.getId()).toString();
    }

    private final boolean isShowingLoadMore() {
        DmtStatusView dmtStatusViewLJI;
        LoadMoreFrameLayout loadMoreFrameLayout = (LoadMoreFrameLayout) getDetailFeedContext().LIZIZ().LIZIZ(C566310M2w.LIZ);
        if (loadMoreFrameLayout == null || (dmtStatusViewLJI = loadMoreFrameLayout.LJI(false)) == null || dmtStatusViewLJI.isReset()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        String str;
        C2281901EDh c2281901EDh;
        String sessionId = getSessionId();
        if (sessionId == null) {
            return true;
        }
        String firstMusicId = getFirstMusicId();
        if (firstMusicId == null && (firstMusicId = getInitMusicId()) == null) {
            return true;
        }
        MusicChartResult<C2281901EDh> musicChartResultLIZLLL = MusicChartManager.LIZ.LIZLLL(sessionId, firstMusicId);
        C2281901EDh c2281901EDh2 = musicChartResultLIZLLL.LIZIZ;
        if (c2281901EDh2 != null) {
            str = c2281901EDh2.LIZLLL;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "0") && ((c2281901EDh = musicChartResultLIZLLL.LIZIZ) == null || c2281901EDh.LIZIZ)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
        boolean zBooleanValue = false;
        if (isLoading()) {
            cancelRequest(1, false);
            return;
        }
        String sessionId = getSessionId();
        String firstMusicId = getFirstMusicId();
        if (sessionId != null && firstMusicId != null) {
            MusicChartManager musicChartManager = MusicChartManager.LIZ;
            Boolean boolLJIIIIZZ = musicChartManager.LJIIIIZZ(sessionId);
            if (boolLJIIIIZZ != null) {
                zBooleanValue = boolLJIIIIZZ.booleanValue();
            }
            this.isLoadingLatest = true;
            musicChartManager.LJIIIZ(sessionId, firstMusicId, getChartId(), getVersion(), 1, zBooleanValue, C2281841EDb.LIZ().LIZ(), this);
            return;
        }
        cancelRequest(1, true);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        String sessionId;
        String lastMusicId;
        boolean z;
        String strZk1;
        if ((getCanLoadNextMusic() && getViewModel().d.getValue() == 0) || (sessionId = getSessionId()) == null || (lastMusicId = getLastMusicId()) == null) {
            return true;
        }
        C2281901EDh c2281901EDh = MusicChartManager.LIZ.LIZLLL(sessionId, lastMusicId).LIZIZ;
        if (c2281901EDh != null) {
            z = c2281901EDh.LIZJ;
        } else {
            z = true;
        }
        if (getCanLoadNextMusic()) {
            if (!z) {
                strZk1 = getViewModel().Zk1(lastMusicId);
                if (getCanLoadNextMusic() || strZk1 == null) {
                }
            }
        } else {
            strZk1 = null;
            if (!z) {
                return getCanLoadNextMusic() ? false : false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        C2211391Ba2 injectData;
        String str;
        String initMusicId;
        Music musicLJ;
        String str2;
        List<Aweme> listLJ;
        String sessionId = getSessionId();
        Aweme aweme = null;
        if (sessionId == null || (injectData = getInjectData()) == null || (str = injectData.LIZIZ) == null || (initMusicId = getInitMusicId()) == null) {
            return null;
        }
        MusicChartManager musicChartManager = MusicChartManager.LIZ;
        synchronized (musicChartManager) {
            MusicChartSessionCache musicChartSessionCacheLIZIZ = MusicChartManager.LIZIZ(sessionId, initMusicId);
            if (musicChartSessionCacheLIZIZ != null) {
                musicLJ = musicChartSessionCacheLIZIZ.LJ();
            } else {
                musicLJ = null;
            }
        }
        if (musicLJ == null) {
            return null;
        }
        C2211391Ba2 injectData2 = getInjectData();
        if (injectData2 != null && (str2 = injectData2.LIZLLL) != null && (listLJ = musicChartManager.LJ(sessionId, initMusicId)) != null) {
            Iterator<T> it = listLJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Aweme) next).getAid(), str2)) {
                    aweme = next;
                    break;
                }
            }
            aweme = aweme;
        }
        MusicChartManager musicChartManager2 = MusicChartManager.LIZ;
        musicChartManager2.LJIIJJI(sessionId, "DspMusicChartDataExtension");
        initViewModel(sessionId, str, musicLJ, aweme);
        List<Aweme> listLJ2 = musicChartManager2.LJ(sessionId, initMusicId);
        if (listLJ2 != null) {
            getViewModel().el1(listLJ2);
        }
        return listLJ2;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        boolean zBooleanValue;
        boolean z;
        if (isLoading()) {
            cancelRequest(0, false);
            return;
        }
        String sessionId = getSessionId();
        String lastMusicId = getLastMusicId();
        if (sessionId != null && lastMusicId != null) {
            getViewModel().bl1();
            MusicChartManager musicChartManager = MusicChartManager.LIZ;
            Boolean boolLJIIIIZZ = musicChartManager.LJIIIIZZ(sessionId);
            if (boolLJIIIIZZ != null) {
                zBooleanValue = boolLJIIIIZZ.booleanValue();
            } else {
                zBooleanValue = false;
            }
            C2281901EDh c2281901EDh = musicChartManager.LIZLLL(sessionId, lastMusicId).LIZIZ;
            if (c2281901EDh != null) {
                z = c2281901EDh.LIZJ;
            } else {
                z = true;
            }
            if (getCanLoadNextMusic() && !z) {
                String strZk1 = getViewModel().Zk1(lastMusicId);
                if (strZk1 == null) {
                    cancelRequest(0, false);
                    return;
                }
                this.isLoadingMore = true;
                musicChartManager.LJIILJJIL(sessionId, strZk1, getChartId(), zBooleanValue, getVersion(), this);
                return;
            }
            this.isLoadingMore = true;
            musicChartManager.LJIIIZ(sessionId, lastMusicId, getChartId(), getVersion(), 0, zBooleanValue, C2281841EDb.LIZ().LIZ(), this);
            return;
        }
        cancelRequest(0, true);
    }

    private final void showRefreshError(Exception exc) {
        getDetailPageView().showLoadError(exc);
    }

    private final void showLoadLatestError(Exception exc) {
        if (isShowingLoadLatest()) {
            getDetailPageView().showLoadLatestError(exc);
        }
    }

    private final void showLoadMoreError(Exception exc) {
        if (isShowingLoadMore()) {
            getDetailPageView().showLoadMoreError(exc);
        }
    }

    private final boolean isSuccess(C2281891EDg c2281891EDg) {
        if (c2281891EDg.LIZLLL == null) {
            if ((!c2281891EDg.LIZ.isEmpty()) || c2281891EDg.LIZJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        if (getInjectData() != null) {
            return true;
        }
        return false;
    }

    private final boolean hasMoreForPage(C2281891EDg c2281891EDg) {
        Music music;
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.lastOrNull((List) c2281891EDg.LIZ);
        String string = null;
        if (aweme != null && (music = aweme.getMusic()) != null) {
            string = Long.valueOf(music.getId()).toString();
        }
        if (!c2281891EDg.LIZIZ) {
            if (getCanLoadNextMusic() && string != null && getViewModel().Zk1(string) != null) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2281931EDk
    public synchronized void onLoadMore(C2281891EDg result) {
        boolean z;
        Intrinsics.checkNotNullParameter(result, "result");
        boolean z2 = false;
        i = 0;
        int i = 0;
        boolean z3 = false;
        if (isSuccess(result)) {
            if (this.isRefreshing) {
                List<Aweme> list = result.LIZ;
                getViewModel().el1(list);
                this.isRefreshing = false;
                getDetailPageView().onRefreshResult(list, hasMoreForPage(result));
                Iterator<Aweme> it = result.LIZ.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!Intrinsics.areEqual(it.next().getAid(), this.restoreAwemeId)) {
                        i2++;
                    } else if (i2 >= 0) {
                        i = i2;
                    }
                }
                MusicChartDetailViewModel viewModel = getViewModel();
                String aid = list.get(i).getAid();
                if (aid == null) {
                    viewModel.getClass();
                } else {
                    viewModel.s = aid;
                }
                getDetailFeedContext().getFeedContext().feedViewPagerContext().LJIILJJIL(i);
            } else if (this.isLoadingMore) {
                List<Aweme> fullAwemeList = getFullAwemeList(result, 0);
                getViewModel().el1(fullAwemeList);
                this.isLoadingMore = false;
                InterfaceC2264641Ddj detailPageView = getDetailPageView();
                if (!isShowingLoadMore()) {
                    z = true;
                } else {
                    z = false;
                }
                detailPageView.Sn(z);
                getDetailPageView().onLoadMoreResult(fullAwemeList, hasMoreForPage(result));
                if (result.LIZJ) {
                    InterfaceC2264641Ddj detailPageView2 = getDetailPageView();
                    if (!isShowingLoadLatest()) {
                        z3 = true;
                    }
                    detailPageView2.Sn(z3);
                    getDetailPageView().onLoadLatestResult(fullAwemeList, hasMoreForPage(result));
                }
            } else if (this.isLoadingLatest) {
                List<Aweme> fullAwemeList2 = getFullAwemeList(result, 1);
                getViewModel().el1(fullAwemeList2);
                this.isLoadingLatest = false;
                InterfaceC2264641Ddj detailPageView3 = getDetailPageView();
                if (!isShowingLoadLatest()) {
                    z2 = true;
                }
                detailPageView3.Sn(z2);
                getDetailPageView().onLoadLatestResult(fullAwemeList2, result.LIZIZ);
            }
        } else {
            String str = result.LIZLLL;
            if (str == null) {
                str = "";
            }
            Exception exc = new Exception(str);
            if (this.isRefreshing) {
                if (result.LIZLLL == null) {
                    getDetailPageView().showLoadEmpty();
                } else {
                    showRefreshError(exc);
                }
                this.isRefreshing = false;
            } else if (this.isLoadingMore) {
                showLoadMoreError(exc);
                this.isLoadingMore = false;
            } else if (this.isLoadingLatest) {
                showLoadLatestError(exc);
                this.isLoadingLatest = false;
            }
        }
    }

    private final List<Aweme> getFullAwemeList(C2281891EDg c2281891EDg, int i) {
        List list = (List) getViewModel().f.getValue();
        ArrayList arrayList = new ArrayList();
        if (i == 0) {
            if (list != null) {
                arrayList.addAll(list);
            }
            arrayList.addAll(c2281891EDg.LIZ);
        } else {
            arrayList.addAll(c2281891EDg.LIZ);
            if (list != null) {
                arrayList.addAll(list);
                return arrayList;
            }
        }
        return arrayList;
    }

    private final void cancelRequest(int i, boolean z) {
        Exception exc = new Exception("param_error");
        if (i != -1) {
            if (i != 0) {
                if (i == 1) {
                    if (z) {
                        showLoadLatestError(exc);
                        return;
                    } else {
                        if (this.isLoadingLatest) {
                            return;
                        }
                        getDetailPageView().onLoadLatestResult((List) getViewModel().f.getValue(), true);
                        return;
                    }
                }
                return;
            }
            if (z) {
                showLoadMoreError(exc);
                return;
            } else {
                if (this.isLoadingMore) {
                    return;
                }
                getDetailPageView().onLoadMoreResult((List) getViewModel().f.getValue(), true);
                return;
            }
        }
        if (z) {
            showRefreshError(exc);
        } else {
            if (this.isRefreshing) {
                return;
            }
            getDetailPageView().onRefreshResult((List) getViewModel().f.getValue(), true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean jumpMusic(C1339190kqQ c1339190kqQ, MusicChartDetailViewModel musicChartDetailViewModel) {
        Music music;
        String string;
        String currentMusicId;
        String aid;
        String sessionId = getSessionId();
        boolean zBooleanValue = false;
        if (sessionId == null || (music = c1339190kqQ.LIZ) == null || (string = Long.valueOf(music.getId()).toString()) == null || (currentMusicId = getCurrentMusicId()) == null) {
            return false;
        }
        Aweme aweme = (Aweme) musicChartDetailViewModel.j.getValue();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        MusicChartManager musicChartManager = MusicChartManager.LIZ;
        String strLJII = musicChartManager.LJII(sessionId);
        Boolean boolLJIIIIZZ = musicChartManager.LJIIIIZZ(sessionId);
        if (boolLJIIIIZZ != null) {
            zBooleanValue = boolLJIIIIZZ.booleanValue();
        }
        this.isRefreshing = true;
        ((HashMap) musicChartDetailViewModel.u.getValue()).put(currentMusicId, aid);
        this.restoreAwemeId = (String) ((HashMap) musicChartDetailViewModel.u.getValue()).get(string);
        musicChartManager.LJIILJJIL(sessionId, string, "7088298745502646280", zBooleanValue, strLJII, this);
        musicChartDetailViewModel.k.setValue(c1339190kqQ);
        musicChartDetailViewModel.o.postValue(Boolean.TRUE);
        return true;
    }

    private final void initViewModel(String sessionId, String chartId, Music music, Aweme aweme) {
        final MusicChartDetailViewModel musicChartDetailViewModel = (MusicChartDetailViewModel) LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(getDetailFeedContext(), 205)).getValue();
        IDetailFeedContext feedContext = getDetailFeedContext();
        musicChartDetailViewModel.getClass();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(chartId, "chartId");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        musicChartDetailViewModel.a = sessionId;
        musicChartDetailViewModel.r = feedContext;
        if (music != null) {
            musicChartDetailViewModel.k.setValue(new C1339190kqQ(music, null, null, false, 14));
        }
        if (aweme != null) {
            musicChartDetailViewModel.i.setValue(aweme);
            musicChartDetailViewModel.dl1(aweme.getAid());
        }
        MusicChartDetailViewModel.cl1(musicChartDetailViewModel, sessionId, chartId);
        DuxFontHelper.INSTANCE.getFont(AppContextManager.INSTANCE.getApplicationContext(), "DouyinSansBold.otf", new DuxFontHelper.Callback() { // from class: X.1EDf
            @Override // com.bytedance.dux.font.DuxFontHelper.Callback
            public final void onFailed(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.dux.font.DuxFontHelper.Callback
            public final void onSuccess(Typeface result) {
                Intrinsics.checkNotNullParameter(result, "result");
                musicChartDetailViewModel.g.postValue(result);
            }
        }, "dux_typeface", 6000L);
        C510070Jsg.LIZ(getDetailFeedContext().getActivity(), musicChartDetailViewModel.n, new ALambdaS501S0200000_28(musicChartDetailViewModel, this, 21));
    }
}

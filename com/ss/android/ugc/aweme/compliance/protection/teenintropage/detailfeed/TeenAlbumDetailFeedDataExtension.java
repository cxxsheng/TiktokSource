package com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed;

import X.C1320950kN0;
import X.C1320980kN3;
import X.C1320990kN4;
import X.C1321080kND;
import X.C1321110kNG;
import X.C1321120kNH;
import X.C1397690mMm;
import X.InterfaceC1321070kNC;
import X.InterfaceC2264641Ddj;
import Y.ACallableS392S0100000_4;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedDataExtension;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedParam;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.landing.api.TeenContentAlbumListResponse;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.landing.api.TeenContentIntroApi;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS140S0110000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes22.dex */
public final class TeenAlbumDetailFeedDataExtension extends DetailFeedDataExtension<TeenAlbumDetailFeedParam, TeenContentAlbumListResponse> {
    public static final C1321110kNG Companion = new Object() { // from class: X.0kNG
    };
    public final C1397690mMm playListener = new FeedPlayContextObserver() { // from class: X.0mMm
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.FLAG_Playing;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LI(FeedPausePlayParam feedPausePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Na(FeedResumePlayParam feedResumePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
            FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
            FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void wm(FeedResumeParam feedResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yF(boolean z) {
            FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void I1(FeedTryPreRenderParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void In(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ks(FeedSeekStartParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void OG(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void PJ(FeedSeekEndParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void SL(FeedSubtitleInfoParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void a4(FeedPlayStopParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yD(FeedResumePlayParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void eN(FeedPlayingParam param) {
            String requestId;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(param, "param");
            TeenAlbumDetailFeedDataExtension teenAlbumDetailFeedDataExtension = this.a;
            IFeedViewHolder currentViewHolderP = teenAlbumDetailFeedDataExtension.getFeedContext().getCurrentViewHolderP();
            if (currentViewHolderP != null && (aweme = currentViewHolderP.getAweme()) != null) {
                requestId = aweme.getRequestId();
            } else {
                requestId = null;
            }
            teenAlbumDetailFeedDataExtension.getFeedParam().setmImprId(requestId);
            TeenAlbumDetailFeedDataExtension teenAlbumDetailFeedDataExtension2 = this.a;
            Runnable runnable = teenAlbumDetailFeedDataExtension2.resumePlayProgressTask;
            if (Intrinsics.areEqual(((TeenAlbumDetailFeedParam) teenAlbumDetailFeedDataExtension2.getFeedParam()).getTeenAlbumAnchorId(), param.getId()) && runnable != null) {
                teenAlbumDetailFeedDataExtension2.resumePlayProgressTask = null;
                runnable.run();
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
            Intrinsics.checkNotNullParameter(param, "param");
        }
    };
    public Runnable resumePlayProgressTask;
    public C1320990kN4 viewModel;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
        ALog.i("TeenAlbumDetailFeedDataExtension", "loadLatest");
        C1320990kN4 c1320990kN4 = this.viewModel;
        if (c1320990kN4 != null) {
            c1320990kN4.al1(new C1320950kN0<Aweme, Integer>() { // from class: X.0kN8
                @Override // X.C1320950kN0, X.InterfaceC1315140kDd
                public final void onError(Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadLatest, but error=");
                    sb.append((String) null);
                    ALog.w("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb), th);
                    this.LIZ.getDetailPageView().showLoadLatestError(C1321100kNF.LIZ(th));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        ALog.i("TeenAlbumDetailFeedDataExtension", "loadMore");
        C1320990kN4 c1320990kN4 = this.viewModel;
        if (c1320990kN4 != null) {
            c1320990kN4.bl1(new C1321080kND<Aweme, Integer>() { // from class: X.0kN9
                @Override // X.C1321080kND, X.InterfaceC1315130kDc
                public final void onError(Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadMore, but error=");
                    sb.append((String) null);
                    ALog.w("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb), th);
                    this.LIZ.getDetailPageView().showLoadMoreError(C1321100kNF.LIZ(th));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
        ALog.i("TeenAlbumDetailFeedDataExtension", "refresh");
        getDetailPageView().showLoading();
        C1320990kN4 c1320990kN4 = this.viewModel;
        if (c1320990kN4 != null) {
            c1320990kN4.bl1(new C1321080kND<Aweme, Integer>() { // from class: X.0kN7
                @Override // X.C1321080kND, X.InterfaceC1315130kDc
                public final void onError(Throwable th) {
                    this.LIZ.getDetailPageView().showLoadError(C1321100kNF.LIZ(th));
                }

                @Override // X.C1321080kND, X.InterfaceC1315130kDc
                public final void LIZ(Object obj, List newData, boolean z) {
                    Intrinsics.checkNotNullParameter(newData, "newData");
                    Task.call(new ACallableS392S0100000_4(new ALambdaS140S0110000_28(this.LIZ, z, 3), 36), Task.UI_THREAD_EXECUTOR);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        Boolean boolValueOf;
        C1320980kN3<Aweme, Integer> c1320980kN3;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasLatest=");
        C1320990kN4 c1320990kN4 = this.viewModel;
        if (c1320990kN4 != null) {
            C1320980kN3<Aweme, Integer> c1320980kN32 = c1320990kN4.g;
            if (c1320980kN32 != null) {
                z = c1320980kN32.LJI;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALog.i("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb));
        C1320990kN4 c1320990kN42 = this.viewModel;
        if (c1320990kN42 == null || (c1320980kN3 = c1320990kN42.g) == null) {
            return false;
        }
        return c1320980kN3.LJI;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        Boolean boolValueOf;
        C1320980kN3<Aweme, Integer> c1320980kN3;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasMore=");
        C1320990kN4 c1320990kN4 = this.viewModel;
        if (c1320990kN4 != null) {
            C1320980kN3<Aweme, Integer> c1320980kN32 = c1320990kN4.g;
            if (c1320980kN32 != null) {
                z = c1320980kN32.LJFF;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALog.i("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb));
        C1320990kN4 c1320990kN42 = this.viewModel;
        if (c1320990kN42 == null || (c1320980kN3 = c1320990kN42.g) == null) {
            return false;
        }
        return c1320980kN3.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        Integer numValueOf;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        List list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData, list size: ");
        C1320990kN4 c1320990kN4 = this.viewModel;
        if (c1320990kN4 != null && (mutableLiveData2 = c1320990kN4.e) != null && (list = (List) mutableLiveData2.getValue()) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALog.i("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb));
        C1320990kN4 c1320990kN42 = this.viewModel;
        if (c1320990kN42 == null || (mutableLiveData = c1320990kN42.e) == null) {
            return null;
        }
        return (List) mutableLiveData.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLoadingMore=");
        C1320990kN4 c1320990kN4 = this.viewModel;
        if (c1320990kN4 != null) {
            boolValueOf = Boolean.valueOf(c1320990kN4.Zk1());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALog.i("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb));
        C1320990kN4 c1320990kN42 = this.viewModel;
        if (c1320990kN42 != null) {
            return c1320990kN42.Zk1();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        Collection collection;
        C1320990kN4 c1320990kN4 = this.viewModel;
        boolean z = false;
        if (c1320990kN4 != null && c1320990kN4.Zk1() && ((collection = (Collection) c1320990kN4.e.getValue()) == null || collection.isEmpty())) {
            z = true;
        }
        ALog.i("TeenAlbumDetailFeedDataExtension", "isRefreshing=" + z);
        return z;
    }

    public final void startObserverDataUpdate() {
        C1320990kN4 c1320990kN4 = this.viewModel;
        if (c1320990kN4 != null) {
            C1321080kND<Aweme, Integer> c1321080kND = new C1321080kND<Aweme, Integer>() { // from class: X.0kN5
                @Override // X.C1321080kND, X.InterfaceC1315130kDc
                public final void LIZ(Object obj, List newData, boolean z) {
                    Integer numValueOf;
                    C1320980kN3<Aweme, Integer> c1320980kN3;
                    List<Aweme> listYk1;
                    Intrinsics.checkNotNullParameter(newData, "newData");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadMore, onSuccess size=");
                    C1320990kN4 c1320990kN42 = this.LIZ.viewModel;
                    List<Aweme> listYk12 = null;
                    if (c1320990kN42 != null && (listYk1 = c1320990kN42.Yk1()) != null) {
                        numValueOf = Integer.valueOf(listYk1.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", hasMore=");
                    sb.append(z);
                    sb.append(", passback=");
                    sb.append(obj);
                    ALog.i("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb));
                    InterfaceC2264641Ddj detailPageView = this.LIZ.getDetailPageView();
                    C1320990kN4 c1320990kN43 = this.LIZ.viewModel;
                    if (c1320990kN43 != null) {
                        listYk12 = c1320990kN43.Yk1();
                    }
                    C1320990kN4 c1320990kN44 = this.LIZ.viewModel;
                    boolean z2 = false;
                    if (c1320990kN44 != null && (c1320980kN3 = c1320990kN44.g) != null) {
                        z2 = c1320980kN3.LJFF;
                    }
                    detailPageView.onLoadMoreResult(listYk12, z2);
                }
            };
            C1320980kN3<Aweme, Integer> c1320980kN3 = c1320990kN4.g;
            if (c1320980kN3 != null) {
                c1320980kN3.LIZ(c1321080kND);
            }
        }
        C1320990kN4 c1320990kN42 = this.viewModel;
        if (c1320990kN42 != null) {
            C1320950kN0<Aweme, Integer> c1320950kN0 = new C1320950kN0<Aweme, Integer>() { // from class: X.0kMz
                @Override // X.C1320950kN0, X.InterfaceC1315140kDd
                public final void LIZ(Object obj, List newData, boolean z) {
                    Integer numValueOf;
                    List<Aweme> listYk1;
                    Intrinsics.checkNotNullParameter(newData, "newData");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadLatest, onSuccess size=");
                    C1320990kN4 c1320990kN43 = this.LIZ.viewModel;
                    List<Aweme> listYk12 = null;
                    if (c1320990kN43 != null && (listYk1 = c1320990kN43.Yk1()) != null) {
                        numValueOf = Integer.valueOf(listYk1.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", hasLatest=");
                    sb.append(z);
                    sb.append(", passback=");
                    sb.append(obj);
                    ALog.i("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb));
                    InterfaceC2264641Ddj detailPageView = this.LIZ.getDetailPageView();
                    C1320990kN4 c1320990kN44 = this.LIZ.viewModel;
                    if (c1320990kN44 != null) {
                        listYk12 = c1320990kN44.Yk1();
                    }
                    detailPageView.onLoadLatestResult(listYk12, z);
                }
            };
            C1320980kN3<Aweme, Integer> c1320980kN32 = c1320990kN42.g;
            if (c1320980kN32 != null && !((ArrayList) c1320980kN32.LJIIJ).contains(c1320950kN0)) {
                synchronized (c1320980kN32.LJIIJ) {
                    ((ArrayList) c1320980kN32.LJIIJ).add(c1320950kN0);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        Boolean boolValueOf;
        C1320980kN3<Aweme, Integer> c1320980kN3;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLoadingLatest=");
        C1320990kN4 c1320990kN4 = this.viewModel;
        if (c1320990kN4 != null) {
            C1320980kN3<Aweme, Integer> c1320980kN32 = c1320990kN4.g;
            if (c1320980kN32 != null) {
                z = !((ArrayList) c1320980kN32.LJIIJJI).isEmpty();
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALog.i("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb));
        C1320990kN4 c1320990kN42 = this.viewModel;
        if (c1320990kN42 == null || (c1320980kN3 = c1320990kN42.g) == null) {
            return false;
        }
        return !((ArrayList) c1320980kN3.LJIIJJI).isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0kDM] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInit with albumId=");
        sb.append(((TeenAlbumDetailFeedParam) getFeedParam()).getMinorAlbumId());
        sb.append(", anchorId=");
        sb.append(((TeenAlbumDetailFeedParam) getFeedParam()).getTeenAlbumAnchorId());
        sb.append(", anchorIdx=");
        sb.append(((TeenAlbumDetailFeedParam) getFeedParam()).getTeenAlbumAnchorIndex());
        sb.append(", progress=");
        sb.append(((TeenAlbumDetailFeedParam) getFeedParam()).getTeenAlbumAnchorProgress());
        ALog.i("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb));
        final C1320990kN4 c1320990kN4 = (C1320990kN4) ViewModelProviders.of(getDetailFeedContext().getActivity()).get(C1320990kN4.class);
        this.viewModel = c1320990kN4;
        if (c1320990kN4 != null) {
            String minorAlbumId = ((TeenAlbumDetailFeedParam) getFeedParam()).getMinorAlbumId();
            String str = "";
            if (minorAlbumId == null) {
                minorAlbumId = "";
            }
            int teenAlbumAnchorIndex = ((TeenAlbumDetailFeedParam) getFeedParam()).getTeenAlbumAnchorIndex();
            String teenAlbumAnchorId = ((TeenAlbumDetailFeedParam) getFeedParam()).getTeenAlbumAnchorId();
            if (teenAlbumAnchorId != null) {
                str = teenAlbumAnchorId;
            }
            int fakeAlbumType = ((TeenAlbumDetailFeedParam) getFeedParam()).getFakeAlbumType();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init with album=");
            sb2.append(minorAlbumId);
            sb2.append(", anchorIdx=");
            sb2.append(teenAlbumAnchorIndex);
            sb2.append(", anchorId=");
            sb2.append(str);
            ALog.i("TeenContentAlbumDetailViewModel", StringBuilderCache.release(sb2));
            C1321120kNH c1321120kNH = InterfaceC1321070kNC.LIZ;
            ?? r0 = new InterfaceC1321070kNC<Aweme, Integer>(teenAlbumAnchorIndex, fakeAlbumType, minorAlbumId, str) { // from class: X.0kDM
                public final String LIZIZ;
                public final int LIZJ;
                public final String LIZLLL;
                public final int LJ;
                public final int LJFF;

                @Override // X.InterfaceC1321070kNC
                public final void LIZ(Object obj, final C1320970kN2 callback) {
                    final boolean z;
                    int iIntValue;
                    String str2;
                    Integer num = (Integer) obj;
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (num == null) {
                        z = true;
                        iIntValue = this.LIZJ;
                    } else {
                        z = false;
                        iIntValue = num.intValue();
                    }
                    String str3 = "";
                    if (!z) {
                        str2 = "";
                    } else {
                        str2 = this.LIZLLL;
                    }
                    TeenContentIntroApi.Companion companion = TeenContentIntroApi.LIZ;
                    String str4 = this.LIZIZ;
                    int i = this.LJ;
                    if (str2 != null) {
                        str3 = str2;
                    }
                    companion.getAlbumItems(str4, iIntValue, i, 2, str3, this.LJFF).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TeenContentAlbumListResponse>() { // from class: X.0kDb
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            callback.onError(e);
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(TeenContentAlbumListResponse teenContentAlbumListResponse) {
                            boolean z2;
                            String imprId;
                            TeenContentAlbumListResponse resp = teenContentAlbumListResponse;
                            Intrinsics.checkNotNullParameter(resp, "resp");
                            List<Aweme> awemeList = resp.getAwemeList();
                            if (awemeList == null) {
                                awemeList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            for (Aweme aweme : awemeList) {
                                LogPbBean logPb = resp.getLogPb();
                                if (logPb != null) {
                                    imprId = logPb.getImprId();
                                } else {
                                    imprId = null;
                                }
                                aweme.setRequestId(imprId);
                            }
                            if (z) {
                                InterfaceC1315130kDc<Aweme, Integer> interfaceC1315130kDc = callback;
                                boolean hasMore = resp.getHasMore();
                                Integer numValueOf = Integer.valueOf(resp.LJJLIIIJLJLI());
                                if (resp.getMinCursor() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                interfaceC1315130kDc.LIZIZ(numValueOf, hasMore, Integer.valueOf(resp.getMinCursor()), z2);
                            }
                            callback.LIZ(Integer.valueOf(resp.LJJLIIIJLJLI()), awemeList, resp.getHasMore());
                        }
                    });
                }

                @Override // X.InterfaceC1321070kNC
                public final void LIZIZ(Object obj, final C1320960kN1 callback) {
                    Integer num = (Integer) obj;
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (num != null && num.intValue() > 0) {
                        TeenContentIntroApi.LIZ.getAlbumItems(this.LIZIZ, num.intValue(), this.LJ, 1, "", this.LJFF).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<TeenContentAlbumListResponse>() { // from class: X.0kDa
                            @Override // io.reactivex.Observer
                            public final void onComplete() {
                            }

                            @Override // io.reactivex.Observer
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.Observer
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                callback.onError(e);
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(TeenContentAlbumListResponse teenContentAlbumListResponse) {
                                boolean z;
                                TeenContentAlbumListResponse resp = teenContentAlbumListResponse;
                                Intrinsics.checkNotNullParameter(resp, "resp");
                                List<Aweme> awemeList = resp.getAwemeList();
                                if (awemeList == null) {
                                    awemeList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                InterfaceC1315140kDd<Aweme, Integer> interfaceC1315140kDd = callback;
                                if (resp.getMinCursor() > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                interfaceC1315140kDd.LIZ(Integer.valueOf(resp.getMinCursor()), awemeList, z);
                            }
                        });
                    } else {
                        callback.LIZ(null, CollectionsKt__CollectionsKt.emptyList(), false);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(minorAlbumId, "albumId");
                    this.LIZIZ = minorAlbumId;
                    this.LIZJ = teenAlbumAnchorIndex;
                    this.LIZLLL = str;
                    this.LJ = 16;
                    this.LJFF = fakeAlbumType;
                }
            };
            c1321120kNH.getClass();
            C1320980kN3<Aweme, Integer> c1320980kN3 = new C1320980kN3<>(r0);
            c1320990kN4.g = c1320980kN3;
            c1320980kN3.LIZ(new C1321080kND<Aweme, Integer>() { // from class: X.0kN6
                @Override // X.C1321080kND, X.InterfaceC1315130kDc
                public final void LIZ(Object obj, List newData, boolean z) {
                    List<? extends Aweme> list;
                    Sequence sequenceAsSequence;
                    Sequence map;
                    Object objFirstOrNull;
                    Intrinsics.checkNotNullParameter(newData, "newData");
                    C1320990kN4 c1320990kN42 = c1320990kN4;
                    LiveData liveData = c1320990kN42.a;
                    C1320980kN3<Aweme, Integer> c1320980kN32 = c1320990kN42.g;
                    List<? extends Aweme> list2 = null;
                    if (c1320980kN32 != null) {
                        list2 = c1320980kN32.LJII;
                    }
                    liveData.postValue(list2);
                    c1320990kN4.b.postValue(Boolean.valueOf(z));
                    C1320980kN3<Aweme, Integer> c1320980kN33 = c1320990kN4.g;
                    if (c1320980kN33 != null && (list = c1320980kN33.LJII) != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(list)) != null && (map = SequencesKt___SequencesKt.map(sequenceAsSequence, AFLambdaS386S0000000_28.get$arr$(46))) != null && (objFirstOrNull = SequencesKt___SequencesKt.firstOrNull(map)) != null) {
                        c1320990kN4.c.postValue(objFirstOrNull);
                    }
                }
            });
        }
        getFeedContext().feedPlayerContext().observer(getDetailFeedContext().getActivity(), this.playListener);
        return true;
    }
}

package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse;

import X.C1075970dzs;
import X.C1201010hFY;
import X.C1225190hsY;
import X.C400030Ffa;
import X.C957203hv;
import X.InterfaceC1075960dzr;
import Y.AObserverS235S0100000_1;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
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
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoNoteItem;
import com.ss.android.ugc.aweme.feed.model.search.VideoNotesV2;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class DPPAIParseChapterPresenter extends C1225190hsY {
    public static final Map<String, List<ChapterInfo>> w = new LinkedHashMap();
    public InterfaceC1075960dzr s;

    /* renamed from: t, reason: collision with root package name */
    public RecyclerView f9863t;
    public C1075970dzs u;
    public int v = -1;

    public final void LJJJZ() {
        Fragment fragment;
        Fragment fragment2;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
        InterfaceC1075960dzr interfaceC1075960dzrE = null;
        activity = null;
        FragmentActivity activity = null;
        if (iSearchService != null) {
            DetailPagePanelParams detailPagePanelParams = this.q;
            if (detailPagePanelParams != null && (fragment2 = detailPagePanelParams.fragment) != null) {
                activity = fragment2.getActivity();
            }
            interfaceC1075960dzrE = iSearchService.e(activity);
        }
        this.s = interfaceC1075960dzrE;
        DetailPagePanelParams detailPagePanelParams2 = this.q;
        if (detailPagePanelParams2 != null && (fragment = detailPagePanelParams2.fragment) != null) {
            if (interfaceC1075960dzrE != null) {
                ((C1201010hFY) interfaceC1075960dzrE).e.observe(fragment, new AObserverS235S0100000_1(this, 10));
            }
            LJJIZ().mFeedContext.feedPlayerContext().observer(fragment, new FeedPlayContextObserver() { // from class: X.0mMZ
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.C0;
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
                public final void eN(FeedPlayingParam feedPlayingParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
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

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam param, String str) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (!Intrinsics.areEqual(param.LIZJ(), this.a.LJJIZ().getAweme().getAid())) {
                        return;
                    }
                    this.a.LJJLI(param.LJFF(), param.LIZLLL());
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0126  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLL() {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.DPPAIParseChapterPresenter.LJJJLL():void");
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        super.LJJJJJL(qModel);
        if (!LJJL(LJJIZ().getAweme())) {
            return;
        }
        LJJJLL();
        LJJJZ();
    }

    public final boolean LJJL(Aweme aweme) {
        DetailPagePanelParams detailPagePanelParams;
        SearchExtraStruct searchExtraStruct;
        Boolean boolValueOf;
        VideoNotesV2 videoNotesV2;
        List<VideoNoteItem> notes;
        boolean z;
        boolean z2;
        if (aweme == null || (detailPagePanelParams = this.q) == null || C957203hv.LIZ(detailPagePanelParams)) {
            return false;
        }
        SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
        Boolean boolValueOf2 = null;
        if (searchExtraStruct2 == null || searchExtraStruct2.getGeneralAbstract() == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || searchExtraStruct.getCaptionGeneralAbstract() == null) {
            return false;
        }
        List<ChapterInfo> listLIZ = C400030Ffa.LIZ(aweme);
        if (listLIZ != null) {
            if (!listLIZ.isEmpty()) {
                Iterator<ChapterInfo> it = listLIZ.iterator();
                while (it.hasNext()) {
                    if (AwemeRawAdExtensions.LJIIZILJ(it.next().searchDesc)) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                boolValueOf = Boolean.valueOf(z2);
            } else {
                z2 = false;
                boolValueOf = Boolean.valueOf(z2);
            }
        } else {
            boolValueOf = null;
        }
        if (!NullableExtensionsKt.LIZ(boolValueOf)) {
            SearchExtraStruct searchExtraStruct3 = aweme.getSearchExtraStruct();
            if (searchExtraStruct3 != null && (videoNotesV2 = searchExtraStruct3.getVideoNotesV2()) != null && (notes = videoNotesV2.getNotes()) != null) {
                if ((notes instanceof Collection) && notes.isEmpty()) {
                    z = false;
                    boolValueOf2 = Boolean.valueOf(z);
                } else {
                    Iterator<T> it2 = notes.iterator();
                    while (it2.hasNext()) {
                        if (AwemeRawAdExtensions.LJIIZILJ(((VideoNoteItem) it2.next()).getDescForSearch())) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    boolValueOf2 = Boolean.valueOf(z);
                }
            }
            if (!NullableExtensionsKt.LIZ(boolValueOf2) && !w.containsKey(aweme.getAid())) {
                return false;
            }
        }
        return true;
    }

    public static final void LJJLIIIIJ(DPPAIParseChapterPresenter dPPAIParseChapterPresenter, int i) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView = dPPAIParseChapterPresenter.f9863t;
        final Context context = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (!(layoutManager instanceof LinearLayoutManager)) {
            layoutManager = null;
        }
        RecyclerView recyclerView2 = dPPAIParseChapterPresenter.f9863t;
        if (recyclerView2 != null) {
            context = recyclerView2.getContext();
        }
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0dzu
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                return i4 - i2;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getVerticalSnapPreference() {
                return -1;
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(linearSmoothScroller);
        }
    }

    public final void LJJLI(float f, long j) {
        List<ChapterInfo> list;
        ChapterInfo chapterInfo;
        C1075970dzs c1075970dzs = this.u;
        if (c1075970dzs != null && (list = c1075970dzs.a) != null && !list.isEmpty()) {
            int i = (int) ((f * j) / 100);
            if (i <= ((ChapterInfo) CollectionsKt___CollectionsKt.first((List) list)).timestamp && this.v == CollectionsKt__CollectionsKt.getLastIndex(list)) {
                LJJLIIIIJ(this, 0);
            }
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                ChapterInfo chapterInfo2 = list.get(i2);
                int i3 = i2 + 1;
                if (i3 < list.size()) {
                    chapterInfo = list.get(i3);
                } else {
                    chapterInfo = null;
                }
                if (i >= chapterInfo2.timestamp && (chapterInfo == null || i < chapterInfo.timestamp)) {
                    int i4 = this.v;
                    if (i4 != i2) {
                        this.v = i2;
                        LJJLIIIIJ(this, i2);
                        C1075970dzs c1075970dzs2 = this.u;
                        if (c1075970dzs2 != null) {
                            c1075970dzs2.notifyItemChanged(i4);
                        }
                        C1075970dzs c1075970dzs3 = this.u;
                        if (c1075970dzs3 != null) {
                            c1075970dzs3.notifyItemChanged(this.v);
                            return;
                        }
                        return;
                    }
                    return;
                }
                i2 = i3;
            }
            int i5 = this.v;
            if (i5 == -1) {
                return;
            }
            this.v = -1;
            C1075970dzs c1075970dzs4 = this.u;
            if (c1075970dzs4 == null) {
                return;
            }
            c1075970dzs4.notifyItemChanged(i5);
        }
    }
}

package com.ss.android.ugc.aweme.chapter.detailbutton;

import X.AbstractC1321470kNq;
import X.AnonymousClass0387;
import X.C1025120cfr;
import X.C1076070e02;
import X.C1076170e0C;
import X.C1181120gjT;
import X.C1397670mMk;
import X.C1IUN;
import X.C507960JpH;
import X.C808802z5;
import X.C870700Xyz;
import X.InterfaceC1659530tB6;
import X.ViewTreeObserverOnGlobalLayoutListenerC1076010dzw;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.chapter.detailbutton.SearchVideoChapterBottomBtnPresenter;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchAiRefineExp;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoNoteItem;
import com.ss.android.ugc.aweme.feed.model.search.VideoNotesV2;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class SearchVideoChapterBottomBtnPresenter extends FeedKtAsyncPresenter implements IFeedBottomBtnPresenter {
    public final IFeedBottomBtnAbility q;
    public RecyclerView r;
    public final NextLiveData<Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public final VideoChapterAdapter f8887t;
    public C1397670mMk u;
    public ViewTreeObserverOnGlobalLayoutListenerC1076010dzw v;
    public FeedItemFragmentVM w;
    public AnonymousClass0387 x;
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        if (!(!SearchIterationCodeSettings.LIZIZ("fix_bottom_btn_on_selected"))) {
            LJJJJLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        if (!(!SearchIterationCodeSettings.LIZIZ("fix_bottom_btn_on_selected"))) {
            LJJJJLI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        ((C1076170e0C) this.y.getValue()).LIZIZ();
    }

    public final void LJJJJLL() {
        final FrameLayout frameLayout = (FrameLayout) getQuery().LJIIJ(R.id._4c8_res_0x7f0ac529).LJJIJL();
        if (frameLayout != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0dzx
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r1v1, types: [X.0dzw] */
                @Override // java.lang.Runnable
                public final void run() {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    final SearchVideoChapterBottomBtnPresenter searchVideoChapterBottomBtnPresenter = this.a;
                    if (searchVideoChapterBottomBtnPresenter.v == null) {
                        final FrameLayout frameLayout2 = frameLayout;
                        searchVideoChapterBottomBtnPresenter.v = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0dzw
                            /* JADX WARN: Type inference failed for: r2v0, types: [T, android.graphics.Rect, java.lang.Object] */
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                FeedItemFragmentVM feedItemFragmentVM;
                                QLiveData<Boolean> qLiveData;
                                if ((!SearchIterationCodeSettings.LIZIZ("fix_search_video_seekbar_touch_abnormal")) && (!searchVideoChapterBottomBtnPresenter.q.isActivated() || (feedItemFragmentVM = searchVideoChapterBottomBtnPresenter.w) == null || (qLiveData = feedItemFragmentVM.b) == null || !Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE))) {
                                    return;
                                }
                                ?? LIZ = C1076070e02.LIZ(frameLayout2);
                                C1076070e02.LIZJ("search_video_chapter", LIZ);
                                Rect rect = objectRef.element;
                                if (rect != null && Intrinsics.areEqual(rect, (Object) LIZ)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(frameLayout2.getViewTreeObserver(), this);
                                    objectRef.element = null;
                                }
                                objectRef.element = LIZ;
                            }
                        };
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(frameLayout.getViewTreeObserver(), this.a.v);
                }
            });
        }
    }

    public final void LJJJJLI() {
        if ((!SearchIterationCodeSettings.LIZIZ("fix_search_video_seekbar_touch_abnormal")) && !this.q.isActivated()) {
            return;
        }
        C1076070e02.LIZJ("search_video_chapter", null);
        View viewLJJIJL = getQuery().LJIIJ(R.id._4c8_res_0x7f0ac529).LJJIJL();
        if (viewLJJIJL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewLJJIJL.getViewTreeObserver(), this.v);
            this.v = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_fullscreen", 1);
        jSONObject.put("search_id", LJJIZ().LJJ().getSearchId());
        jSONObject.put("search_result_id", LJJIZ().LJJ().getSearchResultId());
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        VideoItemParams videoItemParamsLJJIZ;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        this.f8887t.h = false;
        if ((!SearchIterationCodeSettings.LIZIZ("fix_search_video_seekbar_touch_abnormal")) && this.q.isActivated() && (feedItemFragmentVM = this.w) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            LJJJJLI();
        }
        C1397670mMk c1397670mMk = this.u;
        if (c1397670mMk != null && (videoItemParamsLJJIZ = LJJIZ()) != null && (interfaceC1659530tB6 = videoItemParamsLJJIZ.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(c1397670mMk);
        }
        this.u = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    public SearchVideoChapterBottomBtnPresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.q = ability;
        this.s = new NextLiveData<>();
        this.f8887t = new VideoChapterAdapter(this);
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 192));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Object objCreateFailure;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!(!SearchIterationCodeSettings.LIZIZ("fix_bottom_btn_on_selected")) || !isVideoItemParamInitialized()) {
            return;
        }
        try {
            QContext qContext = getQContext();
            C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            objCreateFailure = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cha3.det34.sea309", "obsvm", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) objCreateFailure;
        this.w = feedItemFragmentVM;
        if (feedItemFragmentVM == null) {
            return;
        }
        QLiveData<Boolean> qLiveData2 = feedItemFragmentVM.b;
        if (qLiveData2 != null && Intrinsics.areEqual(qLiveData2.getValue(), Boolean.TRUE)) {
            LJJJJLL();
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.w;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null) {
            C1025120cfr feedItemFragment2 = LJJIZ().feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            qLiveData.observe(feedItemFragment2, new AbstractC1321470kNq<Boolean>() { // from class: X.0dzy
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Boolean bool) {
                    if (bool.booleanValue()) {
                        this.a.LJJJJLL();
                    } else {
                        this.a.LJJJJLI();
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.w;
        if (feedItemFragmentVM3 != null && (mutableLiveDataYk1 = feedItemFragmentVM3.Yk1()) != null) {
            mutableLiveDataYk1.observe(fragment, new C507960JpH(new ALambdaS908S0100000_24(this, 115)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [com.ss.android.ugc.aweme.chapter.detailbutton.VideoChapterAdapter] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0mMk] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        final VideoItemParams videoItemParams;
        final Aweme aweme;
        Integer numValueOf;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoNotesV2 videoNotesV2;
        List<VideoNoteItem> notes;
        int iLongValue;
        int iLongValue2;
        Integer numValueOf2 = null;
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null) {
            return;
        }
        final ?? LJ = C870700Xyz.LJ(aweme);
        if (LJ == 0) {
            SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
            if (searchExtraStruct != null && (videoNotesV2 = searchExtraStruct.getVideoNotesV2()) != null && (notes = videoNotesV2.getNotes()) != null) {
                LJ = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(notes, 10));
                for (VideoNoteItem videoNoteItem : notes) {
                    ChapterInfo chapterInfo = new ChapterInfo();
                    chapterInfo.desc = videoNoteItem.getDesc();
                    chapterInfo.searchDesc = videoNoteItem.getDescForSearch();
                    Long timestamp = videoNoteItem.getTimestamp();
                    if (timestamp != null) {
                        iLongValue = (int) timestamp.longValue();
                    } else {
                        iLongValue = 0;
                    }
                    chapterInfo.timestamp = iLongValue;
                    Long endTime = videoNoteItem.getEndTime();
                    if (endTime != null) {
                        iLongValue2 = (int) endTime.longValue();
                    } else {
                        iLongValue2 = 0;
                    }
                    chapterInfo.endTime = iLongValue2;
                    LJ.add(chapterInfo);
                }
            } else {
                LJ = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onSyncBind] chapterList.size ");
        if (LJ != 0) {
            numValueOf = Integer.valueOf(LJ.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C808802z5.LIZ(StringBuilderCache.release(sb), C870700Xyz.LJFF(aweme));
        VideoChapterAdapter videoChapterAdapter = this.f8887t;
        videoChapterAdapter.e = videoItemParams;
        videoChapterAdapter.c = aweme;
        videoChapterAdapter.g = new ALambdaS298S0300000_24(this, aweme, videoItemParams, 2);
        RecyclerView recyclerView = (RecyclerView) getQuery().LJIIJ(R.id._4c9_res_0x7f0ac52a).LJJIJL();
        if (recyclerView != null) {
            this.r = recyclerView;
            recyclerView.setAdapter(this.f8887t);
        }
        this.s.setValue(-1);
        RecyclerView recyclerView2 = this.r;
        if (recyclerView2 == null) {
            return;
        }
        final Context context = recyclerView2.getContext();
        recyclerView2.setLayoutManager(new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.chapter.detailbutton.SearchVideoChapterBottomBtnPresenter$onSyncBind$3
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                try {
                    super.onLayoutChildren(recycler, state);
                } catch (IndexOutOfBoundsException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha3.det34.SearchVideoChapterBottomBtnPresenter$onSyncBind$3", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                } catch (NullPointerException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cha3.det34.SearchVideoChapterBottomBtnPresenter$onSyncBind$3", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e2);
                }
            }
        });
        if (this.u == null) {
            this.u = new FeedPlayContextObserver() { // from class: X.0mMk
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
                public final void Pz(FeedPlayProgressParam param) {
                    ChapterInfo chapterInfo2;
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                    if (Intrinsics.areEqual(param.LIZJ(), aweme.getAid()) && ViewExtensionsKt.isVisibile(this.getView())) {
                        SearchVideoChapterBottomBtnPresenter searchVideoChapterBottomBtnPresenter = this;
                        Aweme aweme2 = aweme;
                        searchVideoChapterBottomBtnPresenter.getClass();
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        ArrayList arrayList = (ArrayList) searchVideoChapterBottomBtnPresenter.f8887t.b;
                        if (!arrayList.isEmpty()) {
                            RecyclerView recyclerView3 = searchVideoChapterBottomBtnPresenter.r;
                            if (recyclerView3 != null && !recyclerView3.isLaidOut()) {
                                return;
                            }
                            int iLJFF = (int) ((param.LJFF() / 100) * param.LIZLLL());
                            if (iLJFF <= ((ChapterInfo) CollectionsKt___CollectionsKt.first((List) arrayList)).timestamp) {
                                Integer value = searchVideoChapterBottomBtnPresenter.s.getValue();
                                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList);
                                if (value != null && value.intValue() == lastIndex) {
                                    SearchVideoChapterBottomBtnPresenter.LJJJJZ(searchVideoChapterBottomBtnPresenter, aweme2, 0);
                                }
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[videoProgressChanged]: curMillisSec: ");
                            sb2.append(iLJFF);
                            sb2.append(", curPlayingItem: ");
                            sb2.append(searchVideoChapterBottomBtnPresenter.s.getValue());
                            C808802z5.LIZ(StringBuilderCache.release(sb2), C870700Xyz.LJFF(aweme2));
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                ChapterInfo chapterInfo3 = (ChapterInfo) arrayList.get(i);
                                int i2 = i + 1;
                                if (i2 < arrayList.size()) {
                                    chapterInfo2 = (ChapterInfo) arrayList.get(i2);
                                } else {
                                    chapterInfo2 = null;
                                }
                                if (iLJFF >= chapterInfo3.timestamp && (chapterInfo2 == null || iLJFF < chapterInfo2.timestamp)) {
                                    Integer value2 = searchVideoChapterBottomBtnPresenter.s.getValue();
                                    if (value2 != null && value2.intValue() == i) {
                                        return;
                                    }
                                    searchVideoChapterBottomBtnPresenter.s.setValue(Integer.valueOf(i));
                                    SearchVideoChapterBottomBtnPresenter.LJJJJZ(searchVideoChapterBottomBtnPresenter, aweme2, i);
                                    return;
                                }
                                i = i2;
                            }
                            Integer value3 = searchVideoChapterBottomBtnPresenter.s.getValue();
                            if (value3 != null && value3.intValue() == -1) {
                                return;
                            }
                            searchVideoChapterBottomBtnPresenter.s.setValue(-1);
                        }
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
        }
        if (!recyclerView2.isComputingLayout() && recyclerView2.getScrollState() == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[setList1] ");
            if (LJ != 0) {
                numValueOf2 = Integer.valueOf(LJ.size());
            }
            sb2.append(numValueOf2);
            C808802z5.LIZ(StringBuilderCache.release(sb2), C870700Xyz.LJFF(aweme));
            this.f8887t.LLLLIL(LJ);
            this.f8887t.notifyDataSetChanged();
            C1397670mMk c1397670mMk = this.u;
            if (c1397670mMk != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.observerForever(c1397670mMk);
            }
        } else {
            recyclerView2.stopScroll();
            TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0dzq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1659530tB6 interfaceC1659530tB62;
                    FeedPlayerContext feedPlayerContext2;
                    Integer numValueOf3;
                    try {
                        StringBuilder sb3 = new StringBuilder("[setList2] ");
                        List<ChapterInfo> list = LJ;
                        if (list != null) {
                            numValueOf3 = Integer.valueOf(list.size());
                        } else {
                            numValueOf3 = null;
                        }
                        sb3.append(numValueOf3);
                        C808802z5.LIZ(sb3.toString(), C870700Xyz.LJFF(aweme));
                        this.f8887t.LLLLIL(LJ);
                        this.f8887t.notifyDataSetChanged();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha3.det34.SearchVideoChapterBottomBtnPresenter$onSyncBind$6", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                    C1397670mMk c1397670mMk2 = this.u;
                    if (c1397670mMk2 != null && (interfaceC1659530tB62 = videoItemParams.mFeedContext) != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null) {
                        feedPlayerContext2.observerForever(c1397670mMk2);
                    }
                }
            });
        }
        this.f8887t.h = false;
        if (!SearchIterationCodeSettings.LIZIZ("fix_bottom_btn_show")) {
            QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: com.ss.android.ugc.aweme.chapter.detailbutton.SearchVideoChapterBottomBtnPresenter$onSyncBind$7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Handler handlerMain = QExecutor.INSTANCE.main();
                    final SearchVideoChapterBottomBtnPresenter searchVideoChapterBottomBtnPresenter = this.a;
                    final Aweme aweme2 = aweme;
                    final VideoItemParams videoItemParams2 = videoItemParams;
                    handlerMain.post(new Runnable() { // from class: com.ss.android.ugc.aweme.chapter.detailbutton.SearchVideoChapterBottomBtnPresenter$onSyncBind$7.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            searchVideoChapterBottomBtnPresenter.q.showBtn(new ALambdaS497S0200000_24(aweme2, videoItemParams2, 15));
                        }
                    });
                }
            });
        } else {
            this.q.showBtn(new ALambdaS497S0200000_24(aweme, videoItemParams, 16));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        Context context;
        FragmentActivity fragmentActivity;
        super.mustBind(qModel, qUIManager);
        ((C1076170e0C) this.y.getValue()).LIZ(qModel);
        Boolean boolValueOf = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            if (qUIManager != null) {
                context = qUIManager.getContext();
            } else {
                context = null;
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && C1IUN.LIZJ.G(videoItemParams.getAweme()) && C870700Xyz.LJIJ(videoItemParams.getAweme())) {
                Intent intent = fragmentActivity.getIntent();
                if (intent != null) {
                    boolValueOf = Boolean.valueOf(intent.getBooleanExtra("key_auto_open_ai_refine_panel", false));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("autoOpenAiRefinePanel: ");
                sb.append(boolValueOf);
                C1181120gjT.LIZ("SearchVideoChapterBotto", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    String strLIZIZ = GeneralSearchAiRefineExp.LIZIZ();
                    if (Intrinsics.areEqual(strLIZIZ, "panel_ai")) {
                        intent.removeExtra("key_auto_open_ai_refine_panel");
                        this.x = new AnonymousClass0387(fragmentActivity, videoItemParams, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_second", "ai_video_abstract_icon_outer"), TuplesKt.to("content_type", "abstract")));
                    } else {
                        if (!Intrinsics.areEqual(strLIZIZ, "panel_search")) {
                            return;
                        }
                        C1181120gjT.LIZ("SearchVideoChapterBotto", "[mustBind] panelSearch");
                    }
                }
            }
        }
    }

    public static final void LJJJJZ(SearchVideoChapterBottomBtnPresenter searchVideoChapterBottomBtnPresenter, Aweme aweme, int i) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView = searchVideoChapterBottomBtnPresenter.r;
        final Context context = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (!(layoutManager instanceof LinearLayoutManager)) {
            layoutManager = null;
        }
        RecyclerView recyclerView2 = searchVideoChapterBottomBtnPresenter.r;
        if (recyclerView2 != null) {
            context = recyclerView2.getContext();
        }
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0dzz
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[startSmoothScroll]: targetPosition: ");
        sb.append(i);
        sb.append(", curPlayingItem: ");
        sb.append(searchVideoChapterBottomBtnPresenter.s.getValue());
        C808802z5.LIZ(StringBuilderCache.release(sb), C870700Xyz.LJFF(aweme));
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(linearSmoothScroller);
        }
    }
}

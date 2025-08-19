package com.ss.android.ugc.aweme.search.vision.video;

import X.AbstractC1321470kNq;
import X.C1025120cfr;
import X.C1076070e02;
import X.C1078500e3x;
import X.ViewTreeObserverOnGlobalLayoutListenerC1076080e03;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.vision.video.VideoImageSearchBottomBtnPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.BtnUnit;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS600S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class VideoImageSearchBottomBtnPresenter extends FeedKtAsyncPresenter implements IFeedBottomBtnPresenter {
    public final IFeedBottomBtnAbility q;
    public FeedItemFragmentVM r;
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public C1078500e3x f12193t;
    public final NextLiveData<Integer> u;
    public ViewTreeObserverOnGlobalLayoutListenerC1076080e03 v;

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

    public final void LJJJJLL() {
        final FrameLayout frameLayout = (FrameLayout) getQuery().LJIIJ(R.id._4fh_res_0x7f0ac586).LJJIJL();
        if (frameLayout != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0e04
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r1v1, types: [X.0e03] */
                @Override // java.lang.Runnable
                public final void run() {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    final VideoImageSearchBottomBtnPresenter videoImageSearchBottomBtnPresenter = this.a;
                    if (videoImageSearchBottomBtnPresenter.v == null) {
                        final FrameLayout frameLayout2 = frameLayout;
                        videoImageSearchBottomBtnPresenter.v = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0e03
                            /* JADX WARN: Type inference failed for: r2v0, types: [T, android.graphics.Rect, java.lang.Object] */
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                FeedItemFragmentVM feedItemFragmentVM;
                                QLiveData<Boolean> qLiveData;
                                if ((!SearchIterationCodeSettings.LIZIZ("fix_search_video_seekbar_touch_abnormal")) && (!videoImageSearchBottomBtnPresenter.q.isActivated() || (feedItemFragmentVM = videoImageSearchBottomBtnPresenter.r) == null || (qLiveData = feedItemFragmentVM.b) == null || !Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE))) {
                                    return;
                                }
                                ?? LIZ = C1076070e02.LIZ(frameLayout2);
                                C1076070e02.LIZJ("video_image_search", LIZ);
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

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        if ((!SearchIterationCodeSettings.LIZIZ("fix_search_video_seekbar_touch_abnormal")) && this.q.isActivated() && (feedItemFragmentVM = this.r) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            LJJJJLI();
        }
    }

    public final void LJJJJLI() {
        if (!this.q.isActivated()) {
            return;
        }
        C1076070e02.LIZJ("video_image_search", null);
        View viewLJJIJL = getQuery().LJIIJ(R.id._4fh_res_0x7f0ac586).LJJIJL();
        if (viewLJJIJL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewLJJIJL.getViewTreeObserver(), this.v);
            this.v = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", LJJIZ().LJJ().getSearchId());
        jSONObject.put("search_result_id", LJJIZ().LJJ().getSearchResultId());
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    public VideoImageSearchBottomBtnPresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.q = ability;
        this.u = new NextLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Object objCreateFailure;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!isVideoItemParamInitialized()) {
            return;
        }
        try {
            QContext qContext = getQContext();
            C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            objCreateFailure = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.vi.VideoImageSearchBottomBtnPresenter", "obsvm", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) objCreateFailure;
        this.r = feedItemFragmentVM;
        if (feedItemFragmentVM == null) {
            return;
        }
        QLiveData<Boolean> qLiveData2 = feedItemFragmentVM.b;
        if (qLiveData2 != null && Intrinsics.areEqual(qLiveData2.getValue(), Boolean.TRUE)) {
            LJJJJLL();
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.r;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null) {
            C1025120cfr feedItemFragment2 = LJJIZ().feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            qLiveData.observe(feedItemFragment2, new AbstractC1321470kNq<Boolean>() { // from class: X.0e06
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
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list;
        String str;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStruct;
        List<BtnUnit> list2;
        final List<BtnUnit> list3;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (commonBtnStruct = aweme.commonButton) != null && (list = commonBtnStruct.buttonList) != null) {
            for (CommonBtnInfoStruct commonBtnInfoStruct : list) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct2 = commonBtnInfoStruct.basicInfo;
                if (commonBtnBasicInfoStruct2 != null) {
                    str = commonBtnBasicInfoStruct2.btnName;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "video_image_search") && (commonBtnBasicInfoStruct = commonBtnInfoStruct.basicInfo) != null && (list2 = commonBtnBasicInfoStruct.buttons) != null && !list2.isEmpty()) {
                    CommonBtnBasicInfoStruct commonBtnBasicInfoStruct3 = commonBtnInfoStruct.basicInfo;
                    if (commonBtnBasicInfoStruct3 != null && (list3 = commonBtnBasicInfoStruct3.buttons) != null) {
                        this.f12193t = new C1078500e3x(videoItemParams.LJJ().getSearchId(), new ALambdaS600S0200000_24(this, videoItemParams, 13));
                        RecyclerView recyclerView = (RecyclerView) getQuery().LJIIJ(R.id._4fi_res_0x7f0ac587).LJJIJL();
                        if (recyclerView != null) {
                            this.s = recyclerView;
                            recyclerView.setAdapter(this.f12193t);
                        }
                        RecyclerView recyclerView2 = this.s;
                        if (recyclerView2 == null) {
                            return;
                        }
                        this.u.setValue(-1);
                        final Context context = recyclerView2.getContext();
                        recyclerView2.setLayoutManager(new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.search.vision.video.VideoImageSearchBottomBtnPresenter$onSyncBind$3
                            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                            public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                                try {
                                    super.onLayoutChildren(recycler, state);
                                } catch (IndexOutOfBoundsException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vi.VideoImageSearchBottomBtnPresenter$onSyncBind$3", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e);
                                } catch (NullPointerException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis.vi.VideoImageSearchBottomBtnPresenter$onSyncBind$3", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e2);
                                }
                            }
                        });
                        if (!recyclerView2.isComputingLayout() && recyclerView2.getScrollState() == 0) {
                            C1078500e3x c1078500e3x = this.f12193t;
                            if (c1078500e3x != null) {
                                c1078500e3x.LLLLIL(list3);
                            }
                            C1078500e3x c1078500e3x2 = this.f12193t;
                            if (c1078500e3x2 != null) {
                                c1078500e3x2.notifyDataSetChanged();
                            }
                        } else {
                            recyclerView2.stopScroll();
                            TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0e05
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        C1078500e3x c1078500e3x3 = this.a.f12193t;
                                        if (c1078500e3x3 != null) {
                                            c1078500e3x3.LLLLIL(list3);
                                        }
                                        C1078500e3x c1078500e3x4 = this.a.f12193t;
                                        if (c1078500e3x4 != null) {
                                            c1078500e3x4.notifyDataSetChanged();
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vi.VideoImageSearchBottomBtnPresenter$onSyncBind$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        EnsureManager.ensureNotReachHere(e);
                                    }
                                }
                            });
                        }
                        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: com.ss.android.ugc.aweme.search.vision.video.VideoImageSearchBottomBtnPresenter$onSyncBind$5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Handler handlerMain = QExecutor.INSTANCE.main();
                                final VideoImageSearchBottomBtnPresenter videoImageSearchBottomBtnPresenter = this.a;
                                handlerMain.post(new Runnable() { // from class: com.ss.android.ugc.aweme.search.vision.video.VideoImageSearchBottomBtnPresenter$onSyncBind$5.1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        videoImageSearchBottomBtnPresenter.q.showBtn(AFLambdaS382S0000000_24.get$arr$(124));
                                    }
                                });
                            }
                        });
                        return;
                    }
                    return;
                }
            }
        }
    }
}

package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter;

import X.AbstractC1230380i0v;
import X.C0G0D;
import X.C1229530hzY;
import X.C1230400i0x;
import X.C1230700i1R;
import X.C1230710i1S;
import X.C1230730i1U;
import X.C1230780i1Z;
import X.C1230830i1e;
import X.C1418805aB;
import X.C1690690tzM;
import X.C21629519e6;
import X.C2227308hI;
import X.C959310axi;
import X.InterfaceC1311600k7v;
import X.InterfaceC20176913qO;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS63S0100000_26;
import Y.AObjectS164S0100000_26;
import android.graphics.SurfaceTexture;
import android.util.TypedValue;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewConfig;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewLayout;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewVideoPlayer;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.ClickDescFeedLayerMaskScrollPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskConstraintLayout;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskLinearLayout;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskNestedScrollView;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS104S0400000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ClickDescFeedLayerMaskScrollPresenter extends AbstractC1230380i0v implements ByteXGenericLifecycleObserver {
    public ImageView A;
    public ImageView B;
    public FrameLayout C;
    public final double D;
    public int E;
    public final double F;
    public int G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f9947J;
    public FloatViewLayout K;
    public FrameLayout L;
    public FrameLayout M;
    public final ArrayList<Float> N;

    /* renamed from: O, reason: collision with root package name */
    public final int[] f9948O;
    public final ArrayList<Double> P;
    public final int[] Q;
    public int R;
    public FrameLayout S;
    public VideoSurfaceHolderImpl T;
    public final Set<Integer> U;
    public C1230780i1Z V;
    public DuxImageView W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f9949X;
    public final Fragment q;
    public final FloatViewVideoPlayer r;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public LayerMaskConstraintLayout f9950t;
    public SmartImageView u;
    public View v;
    public LayerMaskLinearLayout w;
    public LayerMaskNestedScrollView x;
    public RecyclerView y;
    public View z;

    @Override // X.AbstractC1230380i0v, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        return qModel;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onActivityPause() {
        this.H = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onActivityResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onActivityPause();
        }
    }

    @Override // X.AbstractC1230380i0v
    public final void LJJIJLIJ() {
        getQuery().LJJ(new ALambdaS857S0100000_26(this, 282));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onActivityResume() {
        this.H = false;
        LayerMaskNestedScrollView layerMaskNestedScrollView = this.x;
        if (layerMaskNestedScrollView != null) {
            TimonTransmit.android_view_View_post(layerMaskNestedScrollView, new Runnable() { // from class: X.0i1a
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    ClickDescFeedLayerMaskScrollPresenter clickDescFeedLayerMaskScrollPresenter = this.a;
                    LayerMaskNestedScrollView layerMaskNestedScrollView2 = clickDescFeedLayerMaskScrollPresenter.x;
                    if (layerMaskNestedScrollView2 != null) {
                        iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(layerMaskNestedScrollView2);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
                    }
                    clickDescFeedLayerMaskScrollPresenter.LJJIZ(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                }
            });
        }
    }

    public final void LJJJ() {
        final StaggeredGridLayoutManager staggeredGridLayoutManager;
        C1229530hzY c1229530hzY;
        QLiveData<DetailPagePanelFlow> qLiveData;
        DetailPagePanelFlow value;
        final List<Aweme> listNl1;
        final RecyclerView recyclerView = this.y;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null && (c1229530hzY = this.l) != null && (qLiveData = c1229530hzY.l) != null && (value = qLiveData.getValue()) != null && (listNl1 = value.nl1()) != null) {
            LegoExecutor.INSTANCE.workExecutor(false).submit(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.ClickDescFeedLayerMaskScrollPresenter$onPanelScroll$runnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iIntValue;
                    ALambdaS104S0400000_26 aLambdaS104S0400000_26 = new ALambdaS104S0400000_26(staggeredGridLayoutManager, (StaggeredGridLayoutManager) this, (ClickDescFeedLayerMaskScrollPresenter) listNl1, (List<? extends Aweme>) recyclerView, (RecyclerView) 1);
                    int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
                    Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
                    Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArrFindFirstVisibleItemPositions);
                    if (numMinOrNull != null) {
                        int iIntValue2 = numMinOrNull.intValue();
                        int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                        Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
                        Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
                        if (numMaxOrNull == null || iIntValue2 > (iIntValue = numMaxOrNull.intValue())) {
                            return;
                        }
                        while (true) {
                            if (!this.U.contains(Integer.valueOf(iIntValue2))) {
                                aLambdaS104S0400000_26.invoke(Integer.valueOf(iIntValue2));
                            }
                            if (iIntValue2 != iIntValue) {
                                iIntValue2++;
                            } else {
                                return;
                            }
                        }
                    }
                }
            });
        }
    }

    public final void LJJJI(final String clickMethod) {
        final String aid;
        String authorUid;
        final String eventType = LJJIJIIJIL().getEventType();
        final String str = "";
        if (eventType == null) {
            eventType = "";
        }
        Aweme aweme = LJJIJIIJIL().getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Aweme aweme2 = LJJIJIIJIL().getAweme();
        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
            str = authorUid;
        }
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        Task.call(new Callable() { // from class: X.01xX
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String str2 = eventType;
                String str3 = aid;
                String str4 = str;
                String str5 = clickMethod;
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                eventMapBuilderNewBuilder.appendParam("group_id", str3);
                eventMapBuilderNewBuilder.appendParam("author_id", str4);
                eventMapBuilderNewBuilder.appendParam("click_method", str5);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("toast_window_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent$toastWindowClick$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }

    public final void LJJIZ(int i) {
        FloatViewLayout floatViewLayout;
        QLiveData<Boolean> qLiveData;
        final VideoSurfaceHolderImpl videoSurfaceHolderImpl;
        QLiveData<Boolean> qLiveData2;
        FloatViewLayout floatViewLayout2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<Boolean> qLiveData4;
        QLiveData<Boolean> qLiveData5;
        QLiveData<Boolean> qLiveData6;
        QLiveData<Boolean> qLiveData7;
        QLiveData<Boolean> qLiveData8;
        if (!ClickDescLayerMaskRelatedCommendExp.LIZ() && this.I && !this.H) {
            boolean zIsPlaying = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
            int i2 = this.G;
            if (i > i2 && zIsPlaying) {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                C1230400i0x c1230400i0x = this.f3093m;
                if (c1230400i0x != null && (qLiveData8 = c1230400i0x.b) != null) {
                    qLiveData8.setValue(Boolean.FALSE);
                }
            } else if (i <= i2 && !zIsPlaying) {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                C1230400i0x c1230400i0x2 = this.f3093m;
                if (c1230400i0x2 != null && (qLiveData7 = c1230400i0x2.b) != null) {
                    qLiveData7.setValue(Boolean.TRUE);
                }
            }
        }
        if (ClickDescLayerMaskRelatedCommendExp.LIZ() && !ClickDescLayerMaskRelatedCommendExp.LIZIZ() && this.I && !this.H) {
            boolean zIsPlaying2 = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
            if (C21629519e6.LJJJIL(this.h)) {
                int i3 = this.G;
                if (i > i3 && zIsPlaying2) {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                    C1230400i0x c1230400i0x3 = this.f3093m;
                    if (c1230400i0x3 != null && (qLiveData6 = c1230400i0x3.b) != null) {
                        qLiveData6.setValue(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                if (i > i3 || zIsPlaying2) {
                    return;
                }
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                C1230400i0x c1230400i0x4 = this.f3093m;
                if (c1230400i0x4 == null || (qLiveData5 = c1230400i0x4.b) == null) {
                    return;
                }
                qLiveData5.setValue(Boolean.TRUE);
                return;
            }
            if (this.f9947J && (floatViewLayout2 = this.K) != null && floatViewLayout2.getVisibility() == 8) {
                int i4 = this.G;
                if (i > i4 && zIsPlaying2) {
                    FloatViewVideoPlayer floatViewVideoPlayer = this.r;
                    if (floatViewVideoPlayer != null && Intrinsics.areEqual(floatViewVideoPlayer.LJII, C1230710i1S.LIZ)) {
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                    }
                    C1230400i0x c1230400i0x5 = this.f3093m;
                    if (c1230400i0x5 == null || (qLiveData4 = c1230400i0x5.b) == null) {
                        return;
                    }
                    qLiveData4.setValue(Boolean.FALSE);
                    return;
                }
                if (i > i4 || zIsPlaying2) {
                    return;
                }
                FloatViewVideoPlayer floatViewVideoPlayer2 = this.r;
                if (floatViewVideoPlayer2 != null) {
                    floatViewVideoPlayer2.LIZIZ(this.h);
                }
                C1230400i0x c1230400i0x6 = this.f3093m;
                if (c1230400i0x6 == null || (qLiveData3 = c1230400i0x6.b) == null) {
                    return;
                }
                qLiveData3.setValue(Boolean.TRUE);
                return;
            }
            FloatViewLayout floatViewLayout3 = this.K;
            if (floatViewLayout3 != null && floatViewLayout3.getVisibility() == 8 && i > this.G && !this.f9947J) {
                FloatViewLayout floatViewLayout4 = this.K;
                if (floatViewLayout4 != null) {
                    floatViewLayout4.setVisibility(0);
                }
                C1230400i0x c1230400i0x7 = this.f3093m;
                if (c1230400i0x7 != null && (qLiveData2 = c1230400i0x7.e) != null) {
                    qLiveData2.setValue(Boolean.TRUE);
                }
                final FloatViewVideoPlayer floatViewVideoPlayer3 = this.r;
                if (floatViewVideoPlayer3 != null && (videoSurfaceHolderImpl = this.T) != null && Intrinsics.areEqual(floatViewVideoPlayer3.LJII, C1230710i1S.LIZ)) {
                    if (videoSurfaceHolderImpl.isTextureAvailable()) {
                        floatViewVideoPlayer3.LJII = C1230700i1R.LIZ;
                        floatViewVideoPlayer3.LJI = videoSurfaceHolderImpl;
                        IPlayerManager iPlayerManager = floatViewVideoPlayer3.LIZIZ;
                        if (iPlayerManager != null) {
                            iPlayerManager.LJIIJ(videoSurfaceHolderImpl.getSurface());
                        }
                    } else {
                        InterfaceC20176913qO interfaceC20176913qO = new InterfaceC20176913qO() { // from class: X.0i1W
                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceDestroyed() {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i5, int i6) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i5, int i6) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceAvailable(int i5, int i6) {
                                FloatViewVideoPlayer floatViewVideoPlayer4 = floatViewVideoPlayer3;
                                floatViewVideoPlayer4.LJII = C1230700i1R.LIZ;
                                VideoSurfaceHolder videoSurfaceHolder = videoSurfaceHolderImpl;
                                floatViewVideoPlayer4.LJI = videoSurfaceHolder;
                                IPlayerManager iPlayerManager2 = floatViewVideoPlayer4.LIZIZ;
                                if (iPlayerManager2 != null) {
                                    iPlayerManager2.LJIIJ(videoSurfaceHolder.getSurface());
                                }
                            }

                            @Override // X.InterfaceC20176913qO
                            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i5, int i6) {
                                onSurfaceAvailable(i5, i6);
                            }
                        };
                        floatViewVideoPlayer3.LJ = interfaceC20176913qO;
                        videoSurfaceHolderImpl.LJ(interfaceC20176913qO);
                    }
                }
            }
            if (this.f9947J || i > this.G || (floatViewLayout = this.K) == null || floatViewLayout.getVisibility() != 0) {
                return;
            }
            FloatViewLayout floatViewLayout5 = this.K;
            if (floatViewLayout5 != null) {
                floatViewLayout5.setVisibility(8);
            }
            C1230400i0x c1230400i0x8 = this.f3093m;
            if (c1230400i0x8 != null && (qLiveData = c1230400i0x8.e) != null) {
                qLiveData.setValue(Boolean.FALSE);
            }
            FloatViewVideoPlayer floatViewVideoPlayer4 = this.r;
            if (floatViewVideoPlayer4 == null) {
                return;
            }
            floatViewVideoPlayer4.LIZIZ(this.h);
        }
    }

    /* JADX WARN: Type inference failed for: r1v21, types: [X.0i1Z, java.lang.Object] */
    @Override // X.AbstractC1230380i0v
    public final void LJJIL(QModel qModel) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxImageView duxImageView;
        BaseDataFlowViewModel<T, K>.a aVar;
        QLiveData<Integer> qLiveData;
        QLiveData<Boolean> qLiveData2;
        Integer num;
        final View view;
        Integer numValueOf;
        Double dValueOf;
        Integer numValueOf2;
        Double dValueOf2;
        Integer numValueOf3;
        Float fValueOf;
        Double dValueOf3;
        Double dValueOf4;
        Float fValueOf2;
        Integer num2;
        QLiveData<Boolean> qLiveData3;
        UrlModel cover;
        Video video;
        View view2;
        View view3;
        int screenHeight;
        if (qModel == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" presenter class ");
            sb.append(ClickDescFeedLayerMaskScrollPresenter.class);
            CrashlyticsWrapper.log(3, "ClickDescFeedLayerRoot", StringBuilderCache.release(sb));
            return;
        }
        this.s = (LinearLayout) getQuery().LJIIJ(R.id.content_layout).LJJIJL();
        this.f9950t = (LayerMaskConstraintLayout) getQuery().LJIIJ(R.id.root_layout).LJJIJL();
        this.v = getQuery().LJIIJ(R.id.n_o).LJJIJL();
        LayerMaskNestedScrollView layerMaskNestedScrollView = (LayerMaskNestedScrollView) getQuery().LJIIJ(R.id.sr_).LJJIJL();
        Double dValueOf5 = null;
        final View view4 = null;
        if (layerMaskNestedScrollView != null) {
            if (layerMaskNestedScrollView.getMeasuredHeight() > 0) {
                screenHeight = layerMaskNestedScrollView.getMeasuredHeight();
            } else {
                screenHeight = ScreenUtil.INSTANCE.getScreenHeight();
            }
            this.R = screenHeight;
        } else {
            layerMaskNestedScrollView = null;
        }
        this.x = layerMaskNestedScrollView;
        this.y = (RecyclerView) getQuery().LJIIJ(R.id.vvs).LJJIJL();
        Fragment fragment = this.q;
        if (fragment.isAdded() && !fragment.isDetached() && (view3 = fragment.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.apg);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.A = (ImageView) getQuery().LJIIJ(R.id.h1r).LJJIJL();
        this.B = (ImageView) getQuery().LJIIJ(R.id.h1q).LJJIJL();
        FrameLayout frameLayout = (FrameLayout) getQuery().LJIIJ(R.id._0wd_res_0x7f0aaefd).LJJIJL();
        if (frameLayout != null) {
            frameLayout.setClickable(true);
        } else {
            frameLayout = null;
        }
        this.C = frameLayout;
        Fragment fragment2 = this.q;
        if (fragment2.isAdded() && !fragment2.isDetached() && (view2 = fragment2.getView()) != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dw__res_0x7f0a1d7d);
        } else {
            duxImageView = null;
        }
        this.W = duxImageView;
        this.u = (SmartImageView) getQuery().LJIIJ(R.id.i_l_res_0x7f0a3fbd).LJJIJL();
        this.w = (LayerMaskLinearLayout) getQuery().LJIIJ(R.id.fv__res_0x7f0a2a32).LJJIJL();
        this.K = (FloatViewLayout) getQuery().LJIIJ(R.id.n_p).LJJIJL();
        this.L = (FrameLayout) getQuery().LJIIJ(R.id.zka).LJJIJL();
        this.M = (FrameLayout) getQuery().LJIIJ(R.id.zkb).LJJIJL();
        this.S = (FrameLayout) getQuery().LJIIJ(R.id.yl__res_0x7f0aa0bb).LJJIJL();
        SmartImageView smartImageView = this.u;
        if (smartImageView != null) {
            Aweme aweme = this.h;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                cover = video.getCover();
            } else {
                cover = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        ?? r1 = new InterfaceC1311600k7v() { // from class: X.0i1Z
            @Override // X.InterfaceC1311600k7v
            public final void LIZ() {
                Integer numValueOf4;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("coverHide: coverImage = ");
                SmartImageView smartImageView2 = this.LIZ.u;
                if (smartImageView2 != null) {
                    numValueOf4 = Integer.valueOf(smartImageView2.getVisibility());
                } else {
                    numValueOf4 = null;
                }
                sb2.append(numValueOf4);
                StringBuilderCache.release(sb2);
                SmartImageView smartImageView3 = this.LIZ.u;
                if (smartImageView3 != null) {
                    smartImageView3.setVisibility(8);
                }
            }

            @Override // X.InterfaceC1311600k7v
            public final void LIZIZ() {
                Integer numValueOf4;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("coverShow: coverImage = ");
                SmartImageView smartImageView2 = this.LIZ.u;
                if (smartImageView2 != null) {
                    numValueOf4 = Integer.valueOf(smartImageView2.getVisibility());
                } else {
                    numValueOf4 = null;
                }
                sb2.append(numValueOf4);
                StringBuilderCache.release(sb2);
                SmartImageView smartImageView3 = this.LIZ.u;
                if (smartImageView3 != null) {
                    smartImageView3.setVisibility(0);
                }
            }
        };
        FloatViewVideoPlayer floatViewVideoPlayer = this.r;
        if (floatViewVideoPlayer != null) {
            C1230730i1U c1230730i1U = floatViewVideoPlayer.LIZLLL;
            c1230730i1U.getClass();
            ((ArrayList) c1230730i1U.LIZ).add(r1);
        }
        this.V = r1;
        C1230400i0x c1230400i0x = this.f3093m;
        if (c1230400i0x != null && (qLiveData3 = c1230400i0x.e) != null) {
            qLiveData3.observe(this.q, new AObjectS164S0100000_26(this, 64));
        }
        FloatViewLayout floatViewLayout = this.K;
        if (floatViewLayout != null) {
            C1230830i1e c1230830i1e = new C1230830i1e(floatViewLayout);
            float f = 8;
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float fRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f2 = 60;
            float fRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f3 = 16;
            float fRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            FloatViewConfig floatViewConfig = c1230830i1e.LIZ;
            floatViewConfig.LIZJ = fRoundToInt;
            floatViewConfig.LIZLLL = fRoundToInt2;
            floatViewConfig.LJ = fRoundToInt3;
            floatViewConfig.LJFF = fRoundToInt4;
            float fRoundToInt5 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float fRoundToInt6 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float fRoundToInt7 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float fRoundToInt8 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            FloatViewConfig floatViewConfig2 = c1230830i1e.LIZ;
            floatViewConfig2.LJI = fRoundToInt5;
            floatViewConfig2.LJII = fRoundToInt6;
            floatViewConfig2.LJIIIIZZ = fRoundToInt7;
            floatViewConfig2.LJIIIZ = fRoundToInt8;
            floatViewConfig2.setAdsorptionLeftFlag(true);
            FloatViewConfig floatViewConfig3 = c1230830i1e.LIZ;
            floatViewConfig3.LJIIJJI = true;
            floatViewConfig3.LJJI = false;
            floatViewConfig3.LJJII = 250L;
            floatViewConfig3.LJJ = 2;
            c1230830i1e.LIZIZ.setFloatViewConfig(floatViewConfig3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(floatViewLayout, new ACListenerS40S0100000_2(this, 2093));
        }
        FrameLayout frameLayout2 = this.S;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS63S0100000_26(this, 14));
        }
        if (!C21629519e6.LJJJIL(this.h)) {
            this.T = VideoSurfaceHolderImpl.LJIIJ(this.L, false);
            Aweme aweme2 = this.h;
            Lazy lazy = UtilsKt.LIZ;
            if (aweme2 != null && (num2 = aweme2.horizontalType) != null && num2.intValue() == 1) {
                VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.T;
                if (videoSurfaceHolderImpl != null) {
                    view4 = videoSurfaceHolderImpl.getView();
                }
                FloatViewLayout floatViewLayout2 = this.K;
                Aweme aweme3 = this.h;
                if (view4 != null && floatViewLayout2 != null && aweme3 != null) {
                    C959310axi c959310axiLIZJ = UtilsKt.LIZJ(floatViewLayout2);
                    UtilsKt.LJFF(floatViewLayout2);
                    Video video2 = aweme3.getVideo();
                    if (video2 != null) {
                        int width = video2.getWidth();
                        Video video3 = aweme3.getVideo();
                        if (video3 != null) {
                            int height = video3.getHeight();
                            if (width > 0 && height > 0) {
                                int i = c959310axiLIZJ.LIZ;
                                view4.getLayoutParams().width = i;
                                view4.getLayoutParams().height = (height * i) / width;
                            } else if (c959310axiLIZJ.LIZ > 0 && c959310axiLIZJ.LIZIZ > 0) {
                                view4.getLayoutParams().height = c959310axiLIZJ.LIZIZ;
                                view4.getLayoutParams().width = c959310axiLIZJ.LIZ;
                            }
                            if (view4.isInLayout()) {
                                TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.0i1g
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        view4.requestLayout();
                                    }
                                });
                            } else {
                                view4.requestLayout();
                            }
                        }
                    }
                }
            } else {
                Aweme aweme4 = this.h;
                if (aweme4 != null && (num = aweme4.horizontalType) != null && num.intValue() == 2 && aweme4.fakeHorizontalInfo != null) {
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.T;
                    if (videoSurfaceHolderImpl2 != null) {
                        view = videoSurfaceHolderImpl2.getView();
                    } else {
                        view = null;
                    }
                    FrameLayout frameLayout3 = this.L;
                    FrameLayout frameLayout4 = this.M;
                    FloatViewLayout floatViewLayout3 = this.K;
                    Aweme aweme5 = this.h;
                    if (view != null && frameLayout3 != null && frameLayout4 != null && floatViewLayout3 != null && aweme5 != null) {
                        C959310axi c959310axiLIZJ2 = UtilsKt.LIZJ(floatViewLayout3);
                        UtilsKt.LJFF(floatViewLayout3);
                        Video video4 = aweme5.getVideo();
                        if (video4 != null) {
                            numValueOf = Integer.valueOf(video4.getHeight());
                        } else {
                            numValueOf = null;
                        }
                        double dLJI = C0G0D.LJI(numValueOf);
                        FakeHorizontalStruct fakeHorizontalStruct = aweme5.fakeHorizontalInfo;
                        if (fakeHorizontalStruct != null) {
                            dValueOf = Double.valueOf(fakeHorizontalStruct.top);
                        } else {
                            dValueOf = null;
                        }
                        int iLJ = (int) (dLJI * C0G0D.LJ(dValueOf));
                        Video video5 = aweme5.getVideo();
                        if (video5 != null) {
                            numValueOf2 = Integer.valueOf(video5.getHeight());
                        } else {
                            numValueOf2 = null;
                        }
                        double dLJI2 = C0G0D.LJI(numValueOf2);
                        FakeHorizontalStruct fakeHorizontalStruct2 = aweme5.fakeHorizontalInfo;
                        if (fakeHorizontalStruct2 != null) {
                            dValueOf2 = Double.valueOf(fakeHorizontalStruct2.bottom);
                        } else {
                            dValueOf2 = null;
                        }
                        int iLJ2 = ((int) (dLJI2 * C0G0D.LJ(dValueOf2))) - iLJ;
                        Video video6 = aweme5.getVideo();
                        if (video6 != null) {
                            numValueOf3 = Integer.valueOf(video6.getWidth());
                        } else {
                            numValueOf3 = null;
                        }
                        float fLJFF = iLJ2;
                        float fLJI = C0G0D.LJI(numValueOf3) / fLJFF;
                        float fLJFF2 = c959310axiLIZJ2.LIZ;
                        if (fLJFF2 / c959310axiLIZJ2.LIZIZ >= fLJI) {
                            if (aweme5.getVideo() != null) {
                                fValueOf2 = Float.valueOf(r0.getHeight());
                            } else {
                                fValueOf2 = null;
                            }
                            fLJFF2 = C0G0D.LJFF(fValueOf2);
                        } else {
                            if (aweme5.getVideo() != null) {
                                fValueOf = Float.valueOf(r0.getWidth());
                            } else {
                                fValueOf = null;
                            }
                            fLJFF = C0G0D.LJFF(fValueOf);
                        }
                        float f4 = fLJFF2 / fLJFF;
                        ViewGroup.LayoutParams layoutParams = frameLayout4.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.width = (int) (c959310axiLIZJ2.LIZ * f4);
                        marginLayoutParams.height = (int) (c959310axiLIZJ2.LIZIZ * f4);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, marginLayoutParams);
                        int i2 = marginLayoutParams.height;
                        int i3 = i2 / 2;
                        double d = i2;
                        FakeHorizontalStruct fakeHorizontalStruct3 = aweme5.fakeHorizontalInfo;
                        if (fakeHorizontalStruct3 != null) {
                            dValueOf3 = Double.valueOf(fakeHorizontalStruct3.top);
                        } else {
                            dValueOf3 = null;
                        }
                        double dLJ = d * C0G0D.LJ(dValueOf3);
                        double d2 = marginLayoutParams.height;
                        FakeHorizontalStruct fakeHorizontalStruct4 = aweme5.fakeHorizontalInfo;
                        if (fakeHorizontalStruct4 != null) {
                            dValueOf4 = Double.valueOf(fakeHorizontalStruct4.bottom);
                        } else {
                            dValueOf4 = null;
                        }
                        double dLJ2 = d2 * C0G0D.LJ(dValueOf4);
                        double d3 = marginLayoutParams.height;
                        FakeHorizontalStruct fakeHorizontalStruct5 = aweme5.fakeHorizontalInfo;
                        if (fakeHorizontalStruct5 != null) {
                            dValueOf5 = Double.valueOf(fakeHorizontalStruct5.top);
                        }
                        double dLJ3 = (dLJ + ((dLJ2 - (d3 * C0G0D.LJ(dValueOf5))) / 2)) - i3;
                        if (Math.abs(dLJ3) > 1.0d) {
                            frameLayout4.setTranslationY(-((float) dLJ3));
                        }
                        if (view.isInLayout()) {
                            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0i1f
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    view.requestLayout();
                                }
                            });
                        } else {
                            view.requestLayout();
                        }
                    }
                }
            }
        }
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.0i1Y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int measuredHeight;
                    int[] iArr = new int[2];
                    LinearLayout linearLayout2 = this.a.s;
                    if (linearLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(linearLayout2, iArr);
                    }
                    ClickDescFeedLayerMaskScrollPresenter clickDescFeedLayerMaskScrollPresenter = this.a;
                    int i4 = clickDescFeedLayerMaskScrollPresenter.R;
                    int i5 = iArr[1];
                    double d4 = i4;
                    clickDescFeedLayerMaskScrollPresenter.E = (int) (i5 - (clickDescFeedLayerMaskScrollPresenter.D * d4));
                    clickDescFeedLayerMaskScrollPresenter.G = (((int) (i4 * clickDescFeedLayerMaskScrollPresenter.F)) - i4) + i5;
                    int[] iArr2 = clickDescFeedLayerMaskScrollPresenter.f9948O;
                    float f5 = i5;
                    float f6 = i4;
                    Float f7 = clickDescFeedLayerMaskScrollPresenter.N.get(0);
                    Intrinsics.checkNotNullExpressionValue(f7, "get(...)");
                    iArr2[0] = (int) (f5 - (f7.floatValue() * f6));
                    ClickDescFeedLayerMaskScrollPresenter clickDescFeedLayerMaskScrollPresenter2 = this.a;
                    int[] iArr3 = clickDescFeedLayerMaskScrollPresenter2.f9948O;
                    float f8 = iArr[1];
                    Float f9 = clickDescFeedLayerMaskScrollPresenter2.N.get(1);
                    Intrinsics.checkNotNullExpressionValue(f9, "get(...)");
                    iArr3[1] = (int) (f8 - (f6 * f9.floatValue()));
                    LayerMaskLinearLayout layerMaskLinearLayout = this.a.w;
                    if (layerMaskLinearLayout != null && layerMaskLinearLayout.getShowShadow()) {
                        View view5 = this.a.v;
                        if (view5 != null) {
                            view5.setVisibility(0);
                        }
                        int i6 = iArr[1];
                        LinearLayout linearLayout3 = this.a.s;
                        if (linearLayout3 != null) {
                            measuredHeight = linearLayout3.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                        int i7 = i6 + measuredHeight;
                        ClickDescFeedLayerMaskScrollPresenter clickDescFeedLayerMaskScrollPresenter3 = this.a;
                        int[] iArr4 = clickDescFeedLayerMaskScrollPresenter3.Q;
                        double d5 = i7;
                        Double d6 = clickDescFeedLayerMaskScrollPresenter3.P.get(0);
                        Intrinsics.checkNotNullExpressionValue(d6, "get(...)");
                        iArr4[0] = (int) (d5 - (d6.doubleValue() * d4));
                        ClickDescFeedLayerMaskScrollPresenter clickDescFeedLayerMaskScrollPresenter4 = this.a;
                        int[] iArr5 = clickDescFeedLayerMaskScrollPresenter4.Q;
                        Double d7 = clickDescFeedLayerMaskScrollPresenter4.P.get(1);
                        Intrinsics.checkNotNullExpressionValue(d7, "get(...)");
                        iArr5[1] = (int) (d5 - (d4 * d7.doubleValue()));
                    }
                }
            });
        }
        this.q.getLifecycle().addObserver(this);
        boolean zIsPlaying = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
        this.I = zIsPlaying;
        C1230400i0x c1230400i0x2 = this.f3093m;
        if (c1230400i0x2 != null && (qLiveData2 = c1230400i0x2.b) != null) {
            qLiveData2.setValue(Boolean.valueOf(zIsPlaying));
        }
        LayerMaskNestedScrollView layerMaskNestedScrollView2 = this.x;
        if (layerMaskNestedScrollView2 != null) {
            layerMaskNestedScrollView2.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: X.0i1X
                /* JADX WARN: Removed duplicated region for block: B:87:0x0130  */
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onScrollChange(androidx.core.widget.NestedScrollView r12, int r13, int r14, int r15, int r16) {
                    /*
                        Method dump skipped, instructions count: 318
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1230760i1X.onScrollChange(androidx.core.widget.NestedScrollView, int, int, int, int):void");
                }
            });
        }
        LayerMaskNestedScrollView layerMaskNestedScrollView3 = this.x;
        if (layerMaskNestedScrollView3 != null) {
            layerMaskNestedScrollView3.setOnNestedPreScrollListener(new Function5<View, Integer, Integer, int[], Integer, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.ClickDescFeedLayerMaskScrollPresenter$addOnScrollListener$2
                {
                    super(5);
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Unit invoke(View view5, Integer num3, Integer num4, int[] iArr, Integer num5) {
                    View target = view5;
                    num3.intValue();
                    int iIntValue = num4.intValue();
                    num5.intValue();
                    Intrinsics.checkNotNullParameter(target, "target");
                    Intrinsics.checkNotNullParameter(iArr, "<unused var>");
                    ClickDescFeedLayerMaskScrollPresenter clickDescFeedLayerMaskScrollPresenter = this.this$0;
                    new Pair(target, Integer.valueOf(iIntValue));
                    clickDescFeedLayerMaskScrollPresenter.LJJJ();
                    return Unit.INSTANCE;
                }
            });
        }
        ImageView imageView = this.A;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2091));
        }
        ImageView imageView2 = this.B;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 2092));
        }
        C1229530hzY c1229530hzY = this.l;
        if (c1229530hzY != null && (qLiveData = c1229530hzY.j) != null) {
            qLiveData.observeForever((Observer) this.f9949X.getValue());
        }
        RecyclerView recyclerView = this.y;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0i1d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJJ();
                }
            });
        }
        DetailPagePanelFlow detailPagePanelFlow = this.j;
        if (detailPagePanelFlow != null && (aVar = detailPagePanelFlow.f10126t) != null) {
            BaseDataFlowViewModel.this.j.observe(this.q, new C1418805aB(new ALambdaS910S0100000_26(this, 179)));
            BaseDataFlowViewModel.this.g.observe(this.q, new C1418805aB(new ALambdaS910S0100000_26(this, 180)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickDescFeedLayerMaskScrollPresenter(Fragment fragment, FloatViewVideoPlayer floatViewVideoPlayer) {
        float fFloatValue;
        float fFloatValue2;
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.q = fragment;
        this.r = floatViewVideoPlayer;
        this.D = 0.14d;
        this.F = 0.86d;
        Float fLJIILJJIL = ClickDescLayerMaskRelatedCommendExp.LIZJ().LJIILJJIL();
        if (fLJIILJJIL != null) {
            fFloatValue = fLJIILJJIL.floatValue();
        } else {
            fFloatValue = 0.76f;
        }
        Float fLJIILIIL = ClickDescLayerMaskRelatedCommendExp.LIZJ().LJIILIIL();
        if (fLJIILIIL != null) {
            fFloatValue2 = fLJIILIIL.floatValue();
        } else {
            fFloatValue2 = 0.86f;
        }
        float f = 1;
        this.N = CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(f - fFloatValue), Float.valueOf(f - fFloatValue2));
        this.f9948O = new int[2];
        this.P = CollectionsKt__CollectionsKt.arrayListOf(Double.valueOf(0.97d), Double.valueOf(0.95d));
        this.Q = new int[2];
        this.U = Collections.synchronizedSet(new LinkedHashSet());
        this.f9949X = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 281));
    }
}

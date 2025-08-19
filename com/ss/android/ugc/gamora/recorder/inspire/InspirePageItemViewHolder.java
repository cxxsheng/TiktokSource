package com.ss.android.ugc.gamora.recorder.inspire;

import X.C0GWO;
import X.C1223780hqH;
import X.C1364305Fm;
import X.C290770BLc;
import X.C423870Gcw;
import X.C424230GdW;
import X.C424250GdY;
import X.C424380Gdl;
import X.InterfaceC1223800hqJ;
import X.InterfaceC1797070wkw;
import X.InterfaceC383470Ety;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.rv.IPageItemViewHolder;
import com.ss.android.ugc.aweme.setting.AigcUgcFusionInspireCardUiOptimize;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class InspirePageItemViewHolder implements IPageItemViewHolder {
    public final Activity LIZ;
    public final InspireCategory LIZIZ;
    public final InspireRVFetcher LIZJ;
    public final Function1<Class<? extends InterfaceC383470Ety>, InterfaceC383470Ety> LIZLLL;
    public final Function0<InspireCategory> LJ;
    public final RecyclerView LJFF;
    public final InspireRVAdapter LJI;
    public final DmtStatusView LJII;
    public final SwipeRefreshLayout LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public volatile boolean LJIIJ;
    public final List<Integer> LJIIJJI;
    public final C1223780hqH LJIIL;
    public final Lazy LJIILIIL;

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final RecyclerView getRecyclerView() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final void clearShownCards() {
        ((ArrayList) this.LJIIJJI).clear();
    }

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final void triggerMob() {
        this.LJIIL.LIZ();
    }

    public final void LIZ() {
        this.LJIIIIZZ.setRefreshing(true);
        this.LJIIIZ = true;
        C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ != null && this.LIZIZ.getId() == c424380GdlLIZ.LIZJ()) {
            this.LIZJ.LIZ(this.LIZIZ, this.LJI, true, null, null);
        } else {
            this.LJIIJ = true;
            this.LIZJ.loadMore(this.LIZIZ, this.LJI);
        }
    }

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final void tryStartCoverAnimation() {
        int childCount = this.LJFF.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView.ViewHolder childViewHolder = this.LJFF.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LJFF, i));
            if (childViewHolder instanceof C424230GdW) {
                InspireRVAdapter inspireRVAdapter = this.LJI;
                SmartImageView smartImageView = ((C424230GdW) childViewHolder).b;
                Intrinsics.checkNotNullExpressionValue(smartImageView, "<get-coverView>(...)");
                inspireRVAdapter.getClass();
                smartImageView.setUserVisibleHint(true);
                smartImageView.setAttached(true);
                smartImageView.startAnimation();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final void tryStopCoverAnimation() {
        int childCount = this.LJFF.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView.ViewHolder childViewHolder = this.LJFF.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LJFF, i));
            if (childViewHolder instanceof C424230GdW) {
                InspireRVAdapter inspireRVAdapter = this.LJI;
                SmartImageView smartImageView = ((C424230GdW) childViewHolder).b;
                Intrinsics.checkNotNullExpressionValue(smartImageView, "<get-coverView>(...)");
                inspireRVAdapter.getClass();
                smartImageView.setUserVisibleHint(false);
                smartImageView.stopAnimation();
            }
        }
    }

    public final void LIZIZ(boolean z) {
        this.LJIIIZ = true;
        LIZLLL(false);
        LIZJ(false);
        this.LIZJ.LIZ(this.LIZIZ, this.LJI, z, null, null);
    }

    public final void LJ(String callFrom) {
        Intrinsics.checkNotNullParameter(callFrom, "callFrom");
        InspireVideoCoverController inspireVideoCoverController = (InspireVideoCoverController) this.LJIILIIL.getValue();
        if (inspireVideoCoverController != null) {
            inspireVideoCoverController.LIZIZ(callFrom);
        }
    }

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final void onScreenWidthChanged(int i) {
        this.LJI.LLLZL(i);
        TimonTransmit.android_view_View_postDelayed(this.LJFF, new Runnable() { // from class: X.0Gd6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ("on_screen_width_changed");
            }
        }, 300L);
    }

    public final void LIZJ(boolean z) {
        if (z) {
            this.LJIIIIZZ.setVisibility(8);
            this.LJII.reset(false);
            this.LJII.showEmpty(true);
        } else {
            this.LJIIIIZZ.setVisibility(0);
            this.LJII.reset(true);
        }
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            this.LJIIIIZZ.setVisibility(8);
            this.LJII.reset(false);
            this.LJII.showError(true);
        } else {
            this.LJIIIIZZ.setVisibility(0);
            this.LJII.reset(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InspirePageItemViewHolder(Activity activity, ShortVideoContext shortVideoContext, View pagerView, InspireCategory category, InspireRVFetcher fetcher, C0GWO callbackDelegate, Function1<? super Class<? extends InterfaceC383470Ety>, ? extends InterfaceC383470Ety> apiProvider, Function0<InspireCategory> function0) {
        CreativeRecommendEffectMobModel effectRecommendModel;
        boolean z;
        C1364305Fm c1364305Fm;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(pagerView, "pagerView");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(callbackDelegate, "callbackDelegate");
        Intrinsics.checkNotNullParameter(apiProvider, "apiProvider");
        this.LIZ = activity;
        this.LIZIZ = category;
        this.LIZJ = fetcher;
        this.LIZLLL = apiProvider;
        this.LJ = function0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.wl9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJFF = recyclerView;
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        String str = shortVideoContext.F;
        String enterFrom = shortVideoContext.getEditReportModel().getEnterFrom();
        String shootEnterFrom = shortVideoContext.getEditReportModel().getShootEnterFrom();
        String fromGroupId = shortVideoContext.getEditReportModel().getFromGroupId();
        long jUptimeMillis = SystemClock.uptimeMillis();
        CreativeRecommendMobModel creativeRecommendmobModel = shortVideoContext.getEditReportModel().getCreativeRecommendmobModel();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (creativeRecommendmobModel != null) {
            effectRecommendModel = creativeRecommendmobModel.getEffectRecommendModel();
        } else {
            effectRecommendModel = null;
        }
        InspireRVAdapter inspireRVAdapter = new InspireRVAdapter(activity, category, fetcher, new C424250GdY(shootWay, str, enterFrom, shootEnterFrom, fromGroupId, null, null, jUptimeMillis, null, null, effectRecommendModel, new ALambdaS840S0100000_9(this, 554), new ALambdaS840S0100000_9(this, 555), new ALambdaS840S0100000_9(this, 556), new ALambdaS840S0100000_9(this, 557), AFLambdaS305S0000000_9.get$arr$(848), 1760));
        this.LJI = inspireRVAdapter;
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.uje);
        this.LJII = dmtStatusView;
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.wqq);
        this.LJIIIIZZ = swipeRefreshLayout;
        this.LJIIJJI = new ArrayList();
        C1223780hqH c1223780hqH = new C1223780hqH();
        this.LJIIL = c1223780hqH;
        InterfaceC1223800hqJ interfaceC1223800hqJ = new InterfaceC1223800hqJ() { // from class: X.0Gct
            @Override // X.InterfaceC1223800hqJ
            public final void LIZJ(int i, boolean z2) {
            }

            @Override // X.InterfaceC1223800hqJ
            public final void LIZIZ(int i) {
                ((ArrayList) this.LIZ.LJIIJJI).remove(Integer.valueOf(i));
            }

            @Override // X.InterfaceC1223800hqJ
            public final void LIZ(int i, boolean z2) {
                boolean z3;
                LiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> liveDataI50;
                Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse> value;
                if (!((ArrayList) this.LIZ.LJIIJJI).contains(Integer.valueOf(i)) && z2) {
                    InspirePageItemViewHolder inspirePageItemViewHolder = this.LIZ;
                    InspireRVAdapter inspireRVAdapter2 = inspirePageItemViewHolder.LJI;
                    InspireCategory category2 = inspirePageItemViewHolder.LIZIZ;
                    inspireRVAdapter2.getClass();
                    Intrinsics.checkNotNullParameter(category2, "category");
                    if (i == 0 && inspireRVAdapter2.r.LIZ) {
                        InterfaceC420390GTq interfaceC420390GTqInvoke = inspireRVAdapter2.d.LJIILL.invoke();
                        if (interfaceC420390GTqInvoke != null && (liveDataI50 = interfaceC420390GTqInvoke.i50()) != null && (value = liveDataI50.getValue()) != null && value.getFirst() == AiPortraitTaskStatusEnum.AiPortraitFinished && value.getSecond() != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
                        if (c424380GdlLIZ != null && category2.getId() == c424380GdlLIZ.LJIIIIZZ() && !inspireRVAdapter2.B) {
                            inspireRVAdapter2.B = true;
                            AIGCMobUtils.LJJIIZ(z3);
                        }
                        C424380Gdl c424380GdlLIZ2 = RecordInspireApiConfigSettings.LIZ();
                        if (c424380GdlLIZ2 != null && category2.getId() == c424380GdlLIZ2.LIZIZ() && !inspireRVAdapter2.C) {
                            inspireRVAdapter2.C = true;
                            AIGCMobUtils.LJJIIZ(z3);
                        }
                    }
                    MaterialDetail materialDetailLLLLLZL = this.LIZ.LJI.LLLLLZL(i);
                    if (materialDetailLLLLLZL == null) {
                        return;
                    }
                    InspirePageItemViewHolder inspirePageItemViewHolder2 = this.LIZ;
                    inspirePageItemViewHolder2.LJI.LLLLZLL(inspirePageItemViewHolder2.LIZIZ, i, materialDetailLLLLLZL);
                    ((ArrayList) this.LIZ.LJIIJJI).add(Integer.valueOf(i));
                }
            }
        };
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 553));
        this.LJIILIIL = lazy;
        InterfaceC1797070wkw interfaceC1797070wkw = new InterfaceC1797070wkw() { // from class: X.0wkv
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ String getEncryptedLocalTime() {
                return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
                VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onAVBadInterlaced(Map map) {
                VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferEnd(int i) {
                VideoEngineCallback.CC.$default$onBufferEnd(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferStart(int i, int i2, int i3) {
                VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCompletion(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onCompletion(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onError(Error error) {
                VideoEngineCallback.CC.$default$onError(this, error);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
                VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameDraw(int i, Map map) {
                VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onInfoIdChanged(int i) {
                VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onPlaybackStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepared(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRenderStart(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRenderStart(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onSARChanged(int i, int i2) {
                VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStatusException(int i) {
                VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
                VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str2) {
                VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str2);
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0013 A[PHI: r6
              0x0013: PHI (r6v1 X.0GdW) = (r6v0 X.0GdW), (r6v5 X.0GdW) binds: [B:3:0x0001, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1797070wkw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(int r5, X.C424230GdW r6) {
                /*
                    r4 = this;
                    r3 = 0
                    if (r6 != 0) goto L13
                    com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = r4.a
                    androidx.recyclerview.widget.RecyclerView r0 = r0.LJFF
                    androidx.recyclerview.widget.RecyclerView$ViewHolder r6 = r0.findViewHolderForAdapterPosition(r5)
                    boolean r0 = r6 instanceof X.C424230GdW
                    if (r0 == 0) goto L52
                    X.0GdW r6 = (X.C424230GdW) r6
                    if (r6 == 0) goto L1b
                L13:
                    com.bytedance.lighten.loader.SmartImageView r1 = r6.b
                    if (r1 == 0) goto L1b
                    r0 = 0
                    r1.setVisibility(r0)
                L1b:
                    com.ss.android.ugc.aweme.log.ToolsLogBusiness$RecordInspire r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.RecordInspire.INSTANCE
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "外部回调[onItemStop]： position = "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = ", 停止播放 "
                    r1.append(r0)
                    if (r6 == 0) goto L39
                    android.widget.TextView r0 = r6.d
                    if (r0 == 0) goto L39
                    java.lang.CharSequence r3 = r0.getText()
                L39:
                    r1.append(r3)
                    java.lang.String r0 = ", 展示静态封面，holder = "
                    r1.append(r0)
                    int r0 = java.lang.System.identityHashCode(r6)
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "InspireVideoCoverController"
                    com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.d(r2, r0, r1)
                    return
                L52:
                    r6 = r3
                    goto L1b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1797060wkv.LIZ(int, X.0GdW):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0013 A[PHI: r6
              0x0013: PHI (r6v1 X.0GdW) = (r6v0 X.0GdW), (r6v5 X.0GdW) binds: [B:3:0x0001, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1797070wkw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(int r5, X.C424230GdW r6) {
                /*
                    r4 = this;
                    r3 = 0
                    if (r6 != 0) goto L13
                    com.ss.android.ugc.gamora.recorder.inspire.InspirePageItemViewHolder r0 = r4.a
                    androidx.recyclerview.widget.RecyclerView r0 = r0.LJFF
                    androidx.recyclerview.widget.RecyclerView$ViewHolder r6 = r0.findViewHolderForAdapterPosition(r5)
                    boolean r0 = r6 instanceof X.C424230GdW
                    if (r0 == 0) goto L57
                    X.0GdW r6 = (X.C424230GdW) r6
                    if (r6 == 0) goto L1b
                L13:
                    com.bytedance.lighten.loader.SmartImageView r1 = r6.b
                    if (r1 == 0) goto L1b
                    r0 = 0
                    r1.setVisibility(r0)
                L1b:
                    com.ss.android.ugc.aweme.log.ToolsLogBusiness$RecordInspire r2 = com.ss.android.ugc.aweme.log.ToolsLogBusiness.RecordInspire.INSTANCE
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "外部回调[onPlayCompletion]： position = "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = ", 完成播放 "
                    r1.append(r0)
                    if (r6 == 0) goto L39
                    android.widget.TextView r0 = r6.d
                    if (r0 == 0) goto L39
                    java.lang.CharSequence r3 = r0.getText()
                L39:
                    r1.append(r3)
                    java.lang.String r0 = ", 展示静态封面，holder = "
                    r1.append(r0)
                    int r0 = java.lang.System.identityHashCode(r6)
                    r1.append(r0)
                    r0 = 41
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "InspireVideoCoverController"
                    com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.d(r2, r0, r1)
                    return
                L57:
                    r6 = r3
                    goto L1b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1797060wkv.LIZJ(int, X.0GdW):void");
            }

            @Override // X.InterfaceC1797070wkw
            public final void LJ(int i, C424230GdW c424230GdW) {
                SmartImageView smartImageView;
                TextView textView;
                CharSequence text = null;
                if (c424230GdW == null) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.a.LJFF.findViewHolderForAdapterPosition(i);
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C424230GdW) {
                        c424230GdW = (C424230GdW) viewHolderFindViewHolderForAdapterPosition;
                    } else {
                        c424230GdW = null;
                    }
                }
                ToolsLogBusiness.RecordInspire recordInspire = ToolsLogBusiness.RecordInspire.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("外部回调[onItemPlay]： position = ");
                sb.append(i);
                sb.append(", 播放 ");
                if (c424230GdW != null && (textView = c424230GdW.d) != null) {
                    text = textView.getText();
                }
                sb.append((Object) text);
                sb.append(", 静态封面隐藏，holder = ");
                sb.append(System.identityHashCode(c424230GdW));
                sb.append(' ');
                ToolsLogUtil.d(recordInspire, "InspireVideoCoverController", StringBuilderCache.release(sb));
                if (c424230GdW != null && (smartImageView = c424230GdW.b) != null) {
                    smartImageView.setVisibility(4);
                }
            }
        };
        inspireRVAdapter.e = new ALambdaS840S0100000_9(this, 549);
        inspireRVAdapter.f = new ALambdaS946S0100000_9(this, 92);
        inspireRVAdapter.LLLLJI(new ALambdaS893S0100000_9(this, 1125));
        inspireRVAdapter.h = new ALambdaS840S0100000_9(this, 550);
        inspireRVAdapter.i = new ALambdaS840S0100000_9(this, 551);
        inspireRVAdapter.j = new ALambdaS840S0100000_9(this, 552);
        recyclerView.setAdapter(inspireRVAdapter);
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        recyclerView.setLayoutManager(staggeredGridLayoutManager);
        inspireRVAdapter.k = new ALambdaS482S0200000_9(staggeredGridLayoutManager, this, 272);
        if (AigcUgcFusionInspireCardUiOptimize.INSTANCE.enableOptimize()) {
            float f = 4;
            recyclerView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            recyclerView.addItemDecoration(new C290770BLc());
        }
        callbackDelegate.LIZJ(category, inspireRVAdapter);
        c1223780hqH.LIZJ(recyclerView, interfaceC1223800hqJ);
        InspireVideoCoverController inspireVideoCoverController = (InspireVideoCoverController) lazy.getValue();
        if (inspireVideoCoverController != null) {
            inspireVideoCoverController.LJII(recyclerView, interfaceC1797070wkw);
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext());
        Context context = dmtStatusView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1364305Fm c1364305Fm2 = new C1364305Fm(context);
        Context context2 = dmtStatusView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c1364305Fm2.setImageResource(C423870Gcw.LIZLLL(R.attr.__res_0x7f040726, context2));
        String string = dmtStatusView.getContext().getString(R.string.__res_0x7f114eb4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c1364305Fm2.setPrimaryText(string);
        String string2 = dmtStatusView.getContext().getString(R.string.__res_0x7f114eb3);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c1364305Fm2.setSecondaryText(string2);
        String string3 = dmtStatusView.getContext().getString(R.string.__res_0x7f114eb2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        c1364305Fm2.setActionButtonText(string3);
        c1364305Fm2.setActionButtonClickListener(new ACListenerS40S0100000_2(this, 4442));
        builderCreateDefaultBuilder.setErrorView(c1364305Fm2);
        C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
        if (c424380GdlLIZ != null && category.getId() == c424380GdlLIZ.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LinearLayout linearLayout = new LinearLayout(dmtStatusView.getContext());
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            Context context3 = dmtStatusView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            DuxTextView duxTextView = new DuxTextView(context3, null, 0);
            duxTextView.setTextSize(2, 16.0f);
            Context context4 = dmtStatusView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            duxTextView.setTextColor(C423870Gcw.LIZJ(R.attr.__res_0x7f040746, context4));
            duxTextView.setIncludeFontPadding(false);
            duxTextView.setGravity(17);
            duxTextView.setText(R.string.__res_0x7f117415);
            duxTextView.setTypeface(duxTextView.getTypeface(), 1);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
            linearLayout.addView(duxTextView);
            Context context5 = dmtStatusView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            DuxTextView duxTextView2 = new DuxTextView(context5, null, 0);
            duxTextView2.setTextSize(2, 13.0f);
            Context context6 = dmtStatusView.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            duxTextView2.setTextColor(C423870Gcw.LIZJ(R.attr.__res_0x7f040747, context6));
            duxTextView2.setIncludeFontPadding(false);
            duxTextView2.setGravity(17);
            duxTextView2.setText(R.string.__res_0x7f117414);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.gravity = 1;
            layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 108, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams3);
            linearLayout.addView(duxTextView2);
            c1364305Fm = linearLayout;
        } else {
            Context context7 = dmtStatusView.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            C1364305Fm c1364305Fm3 = new C1364305Fm(context7);
            Context context8 = dmtStatusView.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            c1364305Fm3.setImageResource(C423870Gcw.LIZLLL(R.attr.__res_0x7f04071f, context8));
            String string4 = dmtStatusView.getContext().getString(R.string.__res_0x7f117415);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            c1364305Fm3.setPrimaryText(string4);
            String string5 = dmtStatusView.getContext().getString(R.string.__res_0x7f117413);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            c1364305Fm3.setSecondaryText(string5);
            String string6 = dmtStatusView.getContext().getString(R.string.__res_0x7f116227);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            c1364305Fm3.setActionButtonText(string6);
            c1364305Fm3.setActionButtonClickListener(new ACListenerS40S0100000_2(this, 4443));
            c1364305Fm = c1364305Fm3;
        }
        builderCreateDefaultBuilder.setEmptyView(c1364305Fm);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        if (AigcUgcFusionMainConfig.LIZ() && (layoutParams = dmtStatusView.getLayoutParams()) != null) {
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 150, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, marginLayoutParams);
        }
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0Gd8
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                this.LIZ.LIZ();
            }
        });
        LIZIZ(false);
    }
}

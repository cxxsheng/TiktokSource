package com.bytedance.ies.ugc.aweme.learning.detail;

import X.C1398940mOn;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.aweme.learning.detail.LearningBigCardComponentExtension;
import com.bytedance.ies.ugc.aweme.learning.utils.annotation.LearningFeedException;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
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
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LearningBigCardComponentExtension extends DetailFeedComponentExtension<FeedParam> {
    public static final C1398940mOn Companion = new Object() { // from class: X.0mOn
    };
    public static Map<String, Bitmap> lastFrameMap = new LinkedHashMap();
    public long clickTimeStamp;
    public long firstFrameTimeStamp;
    public long pageOnCreatedTimeStamp;
    public long viewAfterOnCreatedTimeStamp;

    public final long getFirstFrameTimeStamp() {
        return this.firstFrameTimeStamp;
    }

    public final long getPageOnCreatedTimeStamp() {
        return this.pageOnCreatedTimeStamp;
    }

    public final long getViewAfterOnCreatedTimeStamp() {
        return this.viewAfterOnCreatedTimeStamp;
    }

    public static final Map<String, Bitmap> getLastFrameMap() {
        Companion.getClass();
        return lastFrameMap;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<FeedParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<FeedParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        final IDetailFeedContext<PARAM> detailFeedContext = detailFeedComponentGroup.getDetailFeedContext();
        detailFeedComponentGroup.addComponent(new AbsDetailFeedComponent<FeedParam>(this, detailFeedContext) { // from class: X.0mOi
            public final /* synthetic */ LearningBigCardComponentExtension b;

            public static void LIZ(SurfaceView surfaceView, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC1398920mOl pixelCopyOnPixelCopyFinishedListenerC1398920mOl, TransmitHandler transmitHandler) {
                if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                    PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1398920mOl, transmitHandler);
                    return;
                }
                Object[] objArr = {surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1398920mOl, transmitHandler};
                if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                    PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1398920mOl, transmitHandler);
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                extraInfo.setHashTokenValue(-1907401134);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1398920mOl, transmitHandler);
            }

            /* JADX WARN: Type inference failed for: r2v3, types: [X.0mOl] */
            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityPause() {
                IFeedPlayerView feedPlayerView;
                View videoView;
                Aweme aweme;
                IFeedViewHolder currentViewHolderP = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
                String aid = null;
                if (currentViewHolderP != null && (feedPlayerView = currentViewHolderP.getFeedPlayerView()) != null && (videoView = feedPlayerView.getVideoView()) != null) {
                    if (videoView instanceof KeepSurfaceTextureView) {
                        Bitmap bitmap = ((TextureView) videoView).getBitmap();
                        if (bitmap != null) {
                            IFeedViewHolder currentViewHolderP2 = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
                            if (currentViewHolderP2 != null && (aweme = currentViewHolderP2.getAweme()) != null) {
                                aid = aweme.getAid();
                            }
                            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(aid)) {
                                LearningBigCardComponentExtension.Companion.getClass();
                                Map<String, Bitmap> map = LearningBigCardComponentExtension.lastFrameMap;
                                Intrinsics.checkNotNull(aid);
                                map.put(aid, bitmap);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!(videoView instanceof SurfaceView)) {
                        return;
                    }
                    final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(videoView.getContext().getResources().getDisplayMetrics(), videoView.getWidth(), videoView.getHeight(), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                    if (Build.VERSION.SDK_INT < 24) {
                        return;
                    }
                    try {
                        ?? r2 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0mOl
                            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                            public final void onPixelCopyFinished(int i) {
                                String aid2;
                                Aweme aweme2;
                                if (i == 0) {
                                    IFeedViewHolder currentViewHolderP3 = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
                                    if (currentViewHolderP3 != null && (aweme2 = currentViewHolderP3.getAweme()) != null) {
                                        aid2 = aweme2.getAid();
                                    } else {
                                        aid2 = null;
                                    }
                                    if (LoaderUtil.INSTANCE.isNotNullOrEmpty(aid2)) {
                                        LearningBigCardComponentExtension.Companion.getClass();
                                        Map<String, Bitmap> map2 = LearningBigCardComponentExtension.lastFrameMap;
                                        Intrinsics.checkNotNull(aid2);
                                        map2.put(aid2, bitmapCreateBitmap);
                                        return;
                                    }
                                    return;
                                }
                                bitmapCreateBitmap.recycle();
                            }
                        };
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "LearningBigCardComponentExtension$LearningLifecycleComponent_getLastFrame");
                        LIZ((SurfaceView) videoView, bitmapCreateBitmap, r2, transmitHandler);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.lea.de.lea11", "glasfra", "java/lang/Throwable", ProfileManager.VERSION);
                        LearningFeedException.Companion.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("learning_feed_exception");
                        sb.append(-1);
                        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityCreate(Bundle bundle) {
                super.onActivityCreate(bundle);
                this.b.setPageOnCreatedTimeStamp(System.currentTimeMillis());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "context");
                this.b = this;
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void afterOnViewCreated(View view, Bundle bundle) {
                long j;
                Bundle arguments;
                Intrinsics.checkNotNullParameter(view, "view");
                super.afterOnViewCreated(view, bundle);
                LearningBigCardComponentExtension learningBigCardComponentExtension = this.b;
                Fragment fragmentP = learningBigCardComponentExtension.getFeedContext().getFragmentP();
                if (fragmentP != null && (arguments = fragmentP.getArguments()) != null) {
                    j = arguments.getLong(" outside_click_time_stamp");
                } else {
                    j = 0;
                }
                learningBigCardComponentExtension.clickTimeStamp = j;
                this.b.setViewAfterOnCreatedTimeStamp(System.currentTimeMillis());
                Fragment fragmentP2 = this.b.getFeedContext().getFragmentP();
                if (fragmentP2 == null) {
                    return;
                }
                FeedPlayerContext feedPlayerContext = this.b.getFeedContext().feedPlayerContext();
                final LearningBigCardComponentExtension learningBigCardComponentExtension2 = this.b;
                feedPlayerContext.observer(fragmentP2, new FeedPlayContextObserver() { // from class: X.0mN3
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                    public final long getFeedPlayerContextFlags() {
                        return FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
                    public final void j9(FeedFirstFrameParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                        learningBigCardComponentExtension2.setFirstFrameTimeStamp(System.currentTimeMillis());
                        learningBigCardComponentExtension2.mobRenderFirstFrame();
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }
                });
            }
        });
        return detailFeedComponentGroup;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    public final void mobRenderFirstFrame() {
        String enterFrom = getFeedParam().getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        long j = this.firstFrameTimeStamp;
        long j2 = this.clickTimeStamp;
        long j3 = j - j2;
        long j4 = this.pageOnCreatedTimeStamp;
        long j5 = j4 - j2;
        long j6 = this.viewAfterOnCreatedTimeStamp;
        LearningMob.LIZJ(j3, j5, j6 - j4, j - j6, enterFrom);
    }

    public final void setFirstFrameTimeStamp(long j) {
        this.firstFrameTimeStamp = j;
    }

    public final void setPageOnCreatedTimeStamp(long j) {
        this.pageOnCreatedTimeStamp = j;
    }

    public final void setViewAfterOnCreatedTimeStamp(long j) {
        this.viewAfterOnCreatedTimeStamp = j;
    }

    public static final void setLastFrameMap(Map<String, Bitmap> map) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        lastFrameMap = map;
    }
}

package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C0XNV;
import X.C0XNY;
import X.C1397620mMf;
import X.C1D5L;
import X.C21629519e6;
import X.C2252611CzQ;
import X.C851880XNf;
import X.InterfaceC1659530tB6;
import X.InterfaceC851870XNe;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.experiment.FeedSurfaceSizeMonitorSettings;
import com.ss.android.ugc.aweme.feed.experiment.FeedVideoSizeErrorReplay;
import com.ss.android.ugc.aweme.feed.experiment.FeedVideoSizeErrorUpload;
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
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.replay.setting.ReplaySdkExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayUploadExp;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class FeedSurfaceViewMonitor extends AbsFeedComponent {
    public final String j;
    public C1397620mMf k;
    public String l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedSurfaceViewMonitor";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        C1397620mMf c1397620mMf = this.k;
        if (c1397620mMf != null) {
            CrashlyticsWrapper.log(this.j, "remove surface view size observer");
            this.a.feedPlayerContext().removeObserverForever(c1397620mMf);
        }
        this.k = null;
    }

    public final void LJJZ() throws JSONException {
        Aweme currentAweme;
        String aid;
        Aweme currentAweme2;
        IFeedViewHolder currentViewHolder;
        IFeedPlayerView feedPlayerView;
        View videoView;
        View view;
        int i;
        int i2;
        String aid2;
        int i3;
        boolean z;
        if (((Boolean) FeedSurfaceSizeMonitorSettings.LIZJ.getValue()).booleanValue() && (currentAweme = getCurrentAweme()) != null && currentAweme.getAid() != null) {
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 != null) {
                aid = currentAweme3.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid, this.l) && (currentAweme2 = getCurrentAweme()) != null && currentAweme2.getVideo() != null && !C21629519e6.LJJJIL(getCurrentAweme()) && !C21629519e6.LJJIJIL(getCurrentAweme()) && (currentViewHolder = getCurrentViewHolder()) != null && (feedPlayerView = currentViewHolder.getFeedPlayerView()) != null && (videoView = feedPlayerView.getVideoView()) != null && videoView.getWidth() > 0 && videoView.getHeight() > 0) {
                Object parent = videoView.getParent();
                if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                    int[] screenSize = ScreenUtils.getScreenSize();
                    if (screenSize.length >= 2 && (i = screenSize[0]) != 0 && (i2 = screenSize[1]) != 0) {
                        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, i2);
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(screenSize[0], screenSize[1]);
                        Aweme currentAweme4 = getCurrentAweme();
                        if (currentAweme4 != null) {
                            aid2 = currentAweme4.getAid();
                        } else {
                            aid2 = null;
                        }
                        this.l = aid2;
                        float width = videoView.getWidth() / videoView.getHeight();
                        float f = iCoerceAtLeast * 0.8f;
                        float f2 = iCoerceAtMost / f;
                        if (view.getWidth() >= iCoerceAtMost && view.getHeight() >= f) {
                            i3 = 0;
                        } else {
                            i3 = 2;
                        }
                        if (width > f2 ? videoView.getWidth() < iCoerceAtMost : !(videoView.getHeight() >= f && videoView.getWidth() >= f / 2)) {
                            i3 = 1;
                        } else {
                            if (i3 > 0) {
                            }
                            String str = this.j;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("videoView width: ");
                            sb.append(videoView.getWidth());
                            sb.append(", height: ");
                            sb.append(videoView.getHeight());
                            sb.append(", container width: ");
                            sb.append(view.getWidth());
                            sb.append(", height: ");
                            sb.append(view.getHeight());
                            sb.append(" report type: ");
                            sb.append(i3);
                            CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
                            if (i3 <= 0 && FeedVideoSizeErrorUpload.LJ.LIZIZ()) {
                                ((C1D5L) FeedVideoSizeErrorUpload.LJFF.getValue()).trigger();
                                ((C1D5L) FeedVideoSizeErrorUpload.LJI.getValue()).trigger();
                                boolean zLIZIZ = FeedVideoSizeErrorReplay.LJ.LIZIZ();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("video_size_error", i3);
                                Lazy lazy = FeedSurfaceSizeMonitorSettings.LIZLLL;
                                if (((Boolean) lazy.getValue()).booleanValue() && zLIZIZ) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                jSONObject.put("use_replay", z);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("aid", this.l);
                                jSONObject2.put("screen_width", iCoerceAtMost);
                                jSONObject2.put("screen_height", iCoerceAtLeast);
                                jSONObject2.put("video_width", videoView.getWidth());
                                jSONObject2.put("video_height", videoView.getHeight());
                                jSONObject2.put("container_width", view.getWidth());
                                jSONObject2.put("container_height", view.getHeight());
                                ApmAgent.monitorEvent("common_feed_video_size_monitor", jSONObject, null, jSONObject2);
                                String str2 = this.j;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("replay enable: ");
                                sb2.append(((Boolean) lazy.getValue()).booleanValue());
                                sb2.append(", replay limit: ");
                                sb2.append(!zLIZIZ);
                                CrashlyticsWrapper.log(str2, StringBuilderCache.release(sb2));
                                if (((Boolean) lazy.getValue()).booleanValue() && zLIZIZ) {
                                    ((C1D5L) FeedVideoSizeErrorReplay.LJFF.getValue()).trigger();
                                    ((C1D5L) FeedVideoSizeErrorReplay.LJI.getValue()).trigger();
                                    if ((ReplayUploadExp.LIZ() & 32) != 0 && ReplaySdkExp.LIZ()) {
                                        C851880XNf c851880XNf = C851880XNf.LIZJ;
                                        C2252611CzQ c2252611CzQ = new InterfaceC851870XNe() { // from class: X.1CzQ
                                            @Override // X.InterfaceC851870XNe
                                            public final int LIZ() {
                                                return 1;
                                            }

                                            @Override // X.InterfaceC851870XNe
                                            public final int LIZIZ() {
                                                return 1;
                                            }

                                            @Override // X.InterfaceC851870XNe
                                            public final int getPriority() {
                                                return 1;
                                            }

                                            @Override // X.InterfaceC851870XNe
                                            public final String getTag() {
                                                return "feed_video_size_monitor";
                                            }
                                        };
                                        C851880XNf.LIZJ(c851880XNf, new C0XNY(c2252611CzQ, false, null, 0L, null, 28));
                                        C851880XNf.LIZLLL(new C0XNV(c2252611CzQ, null, null, 0L, 14), null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        if (CleanModeService.INSTANCE.isCleanModeOn(getFragment(), getEventType())) {
                            i3 = 0;
                        }
                        String str3 = this.j;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("videoView width: ");
                        sb3.append(videoView.getWidth());
                        sb3.append(", height: ");
                        sb3.append(videoView.getHeight());
                        sb3.append(", container width: ");
                        sb3.append(view.getWidth());
                        sb3.append(", height: ");
                        sb3.append(view.getHeight());
                        sb3.append(" report type: ");
                        sb3.append(i3);
                        CrashlyticsWrapper.log(str3, StringBuilderCache.release(sb3));
                        if (i3 <= 0) {
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) throws JSONException {
        super.onPageSelected(i);
        LJJZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSurfaceViewMonitor(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "FeedSurfaceViewMonitor";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onConfigurationChanged(Configuration configuration) throws JSONException {
        CrashlyticsWrapper.log(this.j, "onConfigurationChanged");
        LJJZ();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0mMf] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (((Boolean) FeedSurfaceSizeMonitorSettings.LIZJ.getValue()).booleanValue()) {
            CrashlyticsWrapper.log(this.j, "add surface view size observer");
            if (this.k == null) {
                this.k = new FeedPlayContextObserver() { // from class: X.0mMf
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                    public final long getFeedPlayerContextFlags() {
                        return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.A0;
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
                    public final void Ao(FeedFirstFrameFromResumeParam param) throws JSONException {
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.a.LJJZ();
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void j9(FeedFirstFrameParam param) throws JSONException {
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.a.LJJZ();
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
            C1397620mMf c1397620mMf = this.k;
            if (c1397620mMf != null) {
                this.a.feedPlayerContext().observerForever(c1397620mMf);
            }
        }
    }
}

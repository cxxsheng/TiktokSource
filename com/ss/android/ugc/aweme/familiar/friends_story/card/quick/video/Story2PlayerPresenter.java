package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video;

import X.AbstractC1078480e3v;
import X.C045D;
import X.C08FO;
import X.C1078470e3u;
import X.C1093580eSH;
import X.C1668510tPa;
import X.C1668520tPb;
import X.C1668530tPc;
import X.C1677760teV;
import X.C1677920tel;
import X.C1678040tex;
import X.C1690670tzK;
import X.C1690690tzM;
import X.C20055213Sh;
import X.C20073313Zg;
import X.C871930Y2i;
import X.C987203ml;
import X.C988103mu;
import X.InterfaceC20176913qO;
import X.InterfaceC987503mo;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.Story2PlayerPresenter;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.resolution.ResolutionWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class Story2PlayerPresenter extends AbstractC1078480e3v {
    public C1677920tel n;
    public C1668510tPa o;
    public KeepSurfaceTextureView q;
    public final PlayStatusHelper p = new PlayStatusHelper();
    public final C1678040tex r = new OnUIPlayListener() { // from class: X.0tex
        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
            return OnUIPlayListener.CC.$default$getWrapperedListener(this);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
            OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
            OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
            OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
            OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
            OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompleted(String str, int i) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPause(String str) {
            OnUIPlayListener.CC.$default$onPlayPause(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepare(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepared(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(float f) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayRelease(String str) {
            OnUIPlayListener.CC.$default$onPlayRelease(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, boolean z) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlaying(String str) {
            OnUIPlayListener.CC.$default$onPlaying(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreRenderSessionMissed(String str) {
            OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreparePlay(String str) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
            OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekEnd(String str, boolean z) {
            OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekStart(String str, int i, float f) {
            OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSpeedChanged(String str, float f) {
            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
            OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayCompleted(String str) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("story2_player_pre:onPlayCompleted source id = ");
            sb.append(str);
            C1677760teV.LIZ(StringBuilderCache.release(sb));
            C1668510tPa c1668510tPa = this.a.o;
            if (c1668510tPa != null) {
                c1668510tPa.f3605m.setValue(str);
            }
            this.a.b0(7);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayCompletedFirstTime(String str) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayCompletedFirstTime source id = ");
            sb.append(str);
            sb.append(", index = ");
            sb.append(this.a.g.LIZ());
            StringBuilderCache.release(sb);
            C1668510tPa c1668510tPa = this.a.o;
            if (c1668510tPa != null) {
                c1668510tPa.n.setValue(str);
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onResumePlay(String str) {
            Integer numValueOf;
            OnUIPlayListener.CC.$default$onResumePlay(this, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResumePlay source id = ");
            sb.append(str);
            sb.append(",  isFromCache = ");
            Aweme aweme = this.a.j;
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.isFromFamiliarCache());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            Story2PlayerPresenter story2PlayerPresenter = this.a;
            story2PlayerPresenter.p.LIZ = 4;
            story2PlayerPresenter.b0(3);
            C1668510tPa c1668510tPa = this.a.o;
            if (c1668510tPa != null) {
                c1668510tPa.Yk1(1);
            }
            C1668510tPa c1668510tPa2 = this.a.o;
            if (c1668510tPa2 != null) {
                c1668510tPa2.j.setValue(str);
            }
            C1668510tPa c1668510tPa3 = this.a.o;
            if (c1668510tPa3 != null) {
                c1668510tPa3.b.setValue("resume_play_video");
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPausePlay(String str) {
            Integer numValueOf;
            MutableLiveData mutableLiveData;
            OnUIPlayListener.CC.$default$onPausePlay(this, str);
            Story2PlayerPresenter story2PlayerPresenter = this.a;
            PlayStatusHelper playStatusHelper = story2PlayerPresenter.p;
            if (playStatusHelper.LIZ == 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPausePlay : sourceId = ");
                sb.append(str);
                sb.append(", index = ");
                sb.append(this.a.g.LIZ());
                sb.append(", return ");
                StringBuilderCache.release(sb);
                return;
            }
            playStatusHelper.LIZ = 3;
            C1668510tPa c1668510tPa = story2PlayerPresenter.o;
            if (c1668510tPa != null) {
                c1668510tPa.Yk1(2);
            }
            this.a.b0(4);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("story2_player_pre: onPausePlay : sourceId = ");
            sb2.append(str);
            sb2.append(", isFromCache = ");
            Aweme aweme = this.a.j;
            Object value = null;
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.isFromFamiliarCache());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            sb2.append(", index = ");
            sb2.append(this.a.g.LIZ());
            sb2.append(", now player state = ");
            C1668510tPa c1668510tPa2 = this.a.o;
            if (c1668510tPa2 != null && (mutableLiveData = c1668510tPa2.w) != null) {
                value = mutableLiveData.getValue();
            }
            sb2.append(value);
            C1677760teV.LIZ(StringBuilderCache.release(sb2));
            C1668510tPa c1668510tPa3 = this.a.o;
            if (c1668510tPa3 != null) {
                c1668510tPa3.k.setValue(str);
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onBuffering(String str, boolean z) {
            int i;
            OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBuffering source id = ");
            sb.append(str);
            sb.append(", index = ");
            sb.append(this.a.g.LIZ());
            StringBuilderCache.release(sb);
            C1668510tPa c1668510tPa = this.a.o;
            if (c1668510tPa != null) {
                if (z) {
                    i = 3;
                } else {
                    i = 1;
                }
                c1668510tPa.Yk1(i);
            }
            this.a.b0(8);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayFailed(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayFailed source id = ");
            sb.append(str);
            sb.append(", index = ");
            sb.append(this.a.g.LIZ());
            StringBuilderCache.release(sb);
            C1668510tPa c1668510tPa = this.a.o;
            if (c1668510tPa != null) {
                c1668510tPa.Yk1(2);
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlaying(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlaying source id ");
            sb.append(str);
            sb.append(", index = ");
            sb.append(this.a.g.LIZ());
            StringBuilderCache.release(sb);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPreparePlay(String str, PlayerEvent playerEvent) {
            Integer numValueOf;
            OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("story2_player_pre: onPreparePlay source id = ");
            sb.append(str);
            sb.append(", isFromCache = ");
            Aweme aweme = this.a.j;
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.isFromFamiliarCache());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", index = ");
            sb.append(this.a.g.LIZ());
            C1677760teV.LIZ(StringBuilderCache.release(sb));
            Story2PlayerPresenter story2PlayerPresenter = this.a;
            story2PlayerPresenter.p.LIZ = 1;
            C1668510tPa c1668510tPa = story2PlayerPresenter.o;
            if (c1668510tPa != null) {
                c1668510tPa.a.setValue("on_prepare_play_video");
            }
            C1668510tPa c1668510tPa2 = this.a.o;
            if (c1668510tPa2 != null) {
                c1668510tPa2.Yk1(3);
            }
            this.a.b0(2);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            String id;
            String id2;
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            Story2PlayerPresenter story2PlayerPresenter = this.a;
            story2PlayerPresenter.p.LIZ = 2;
            C1668510tPa c1668510tPa = story2PlayerPresenter.o;
            if (c1668510tPa != null) {
                c1668510tPa.b.setValue("resume_play_video");
            }
            this.a.b0(5);
            C1668510tPa c1668510tPa2 = this.a.o;
            Integer numValueOf = null;
            if (c1668510tPa2 != null) {
                if (playerFirstFrameEvent != null) {
                    id2 = playerFirstFrameEvent.getId();
                } else {
                    id2 = null;
                }
                c1668510tPa2.f.setValue(id2);
            }
            C1668510tPa c1668510tPa3 = this.a.o;
            if (c1668510tPa3 != null) {
                c1668510tPa3.Yk1(1);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("story2_player_pre: onRenderFirstFrame source id = ");
            sb.append(str);
            sb.append(", eventId = ");
            if (playerFirstFrameEvent != null) {
                id = playerFirstFrameEvent.getId();
            } else {
                id = null;
            }
            sb.append(id);
            sb.append(",  isFromCache = ");
            Aweme aweme = this.a.j;
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.isFromFamiliarCache());
            }
            sb.append(numValueOf);
            sb.append(", index = ");
            sb.append(this.a.g.LIZ());
            C1677760teV.LIZ(StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayProgressChange(String str, long j, long j2) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            if ((j * 100.0f) / j2 > 0.0f) {
                C1668510tPa c1668510tPa = this.a.o;
                if (c1668510tPa != null) {
                    c1668510tPa.b.setValue("start_play_video");
                }
                C1668510tPa c1668510tPa2 = this.a.o;
                if (c1668510tPa2 != null) {
                    c1668510tPa2.l.setValue(new C968760bCx(str, j, j2));
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayFailed with event, source id = ");
            sb.append(str);
            sb.append(", index = ");
            sb.append(this.a.g.LIZ());
            StringBuilderCache.release(sb);
            C1668510tPa c1668510tPa = this.a.o;
            if (c1668510tPa != null) {
                c1668510tPa.Yk1(2);
            }
        }
    };
    public final C1668520tPb s = new InterfaceC20176913qO() { // from class: X.0tPb
        @Override // X.InterfaceC20176913qO
        public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
        }

        @Override // X.InterfaceC20176913qO
        public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceDestroyed() {
            C1668510tPa c1668510tPa = this.a.o;
            if (c1668510tPa != null) {
                c1668510tPa.i.setValue(Unit.INSTANCE);
            }
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            onSurfaceDestroyed();
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceAvailable(int i, int i2) {
            C1668510tPa c1668510tPa = this.a.o;
            if (c1668510tPa != null) {
                c1668510tPa.g.setValue(new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
            }
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceTextureSizeChanged(int i, int i2) {
            C1668510tPa c1668510tPa = this.a.o;
            if (c1668510tPa != null) {
                c1668510tPa.h.setValue(new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
            }
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            onSurfaceAvailable(i, i2);
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            onSurfaceTextureSizeChanged(i, i2);
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final C1668530tPc f9740t = new ByteXGenericLifecycleObserver() { // from class: X.0tPc
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroy() {
            C08FO.LIZ(this.a.g.LIZIZ());
        }
    };

    public final void Z() {
        String aid;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        C1677920tel c1677920tel = this.n;
        if (c1677920tel != null) {
            VideoSurfaceHolderImpl videoSurfaceHolderImpl = c1677920tel.LIZ;
            if (videoSurfaceHolderImpl != null) {
                videoSurfaceHolderImpl.LIZJ();
            }
            ISimPlayer iSimPlayer = c1677920tel.LJ;
            if (iSimPlayer != null) {
                iSimPlayer.pause();
            }
            ISimPlayer iSimPlayer2 = c1677920tel.LJ;
            if (iSimPlayer2 != null && (videoInfoProvider = iSimPlayer2.getVideoInfoProvider()) != null) {
                videoInfoProvider.stopSamplePlayProgress();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("story2_play_proxy, pause and aid = ");
            Aweme aweme = c1677920tel.LIZLLL;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            C1677760teV.LIZ(StringBuilderCache.release(sb));
        }
    }

    public final void a0() {
        KeepSurfaceTextureView keepSurfaceTextureView;
        Aweme aweme;
        Video video;
        if (!C1093580eSH.LIZIZ.LIZIZ().LIZLLL(this.j, this.h) && (keepSurfaceTextureView = this.q) != null && (aweme = this.j) != null && aweme.getVideo() != null) {
            Aweme aweme2 = this.j;
            float height = 1.0f;
            if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                height = (video.getHeight() * 1.0f) / video.getWidth();
            }
            float fLIZ = C988103mu.LIZ(this.j, height);
            Intrinsics.checkNotNullExpressionValue(keepSurfaceTextureView.getContext(), "getContext(...)");
            keepSurfaceTextureView.getLayoutParams().height = (int) (((Number) C045D.LIZ(fLIZ, C045D.LIZIZ(r1)).getFirst()).intValue() * fLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(keepSurfaceTextureView, keepSurfaceTextureView.getLayoutParams());
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void unBind() {
        OnUIPlayListener onUIPlayListener;
        ISimPlayer.IConfigSetter configSetter;
        ISimPlayer iSimPlayer;
        C1668510tPa c1668510tPa = this.o;
        if (c1668510tPa != null) {
            c1668510tPa.q = false;
            c1668510tPa.r = 0;
        }
        C1677920tel c1677920tel = this.n;
        if (c1677920tel != null) {
            ISimPlayer iSimPlayer2 = c1677920tel.LJ;
            if (iSimPlayer2 != null) {
                onUIPlayListener = iSimPlayer2.getOnUIPlayListener();
            } else {
                onUIPlayListener = null;
            }
            if (onUIPlayListener == c1677920tel.LIZIZ && (iSimPlayer = c1677920tel.LJ) != null) {
                iSimPlayer.setOnUIPlayListener(null);
            }
            ISimPlayer iSimPlayer3 = c1677920tel.LJ;
            if (iSimPlayer3 != null && (configSetter = iSimPlayer3.getConfigSetter()) != null) {
                configSetter.clearSdkReporterListener(c1677920tel.LJII);
            }
            VideoSurfaceHolderImpl videoSurfaceHolderImpl = c1677920tel.LIZ;
            if (videoSurfaceHolderImpl != null) {
                videoSurfaceHolderImpl.LJII(c1677920tel.LJI);
            }
            VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = c1677920tel.LIZ;
            if (videoSurfaceHolderImpl2 != null) {
                videoSurfaceHolderImpl2.LIZLLL();
            }
            c1677920tel.LIZIZ("unbind");
        }
        C1677920tel c1677920tel2 = this.n;
        if (c1677920tel2 != null) {
            C1668520tPb listener = this.s;
            Intrinsics.checkNotNullParameter(listener, "listener");
            VideoSurfaceHolderImpl videoSurfaceHolderImpl3 = c1677920tel2.LIZ;
            if (videoSurfaceHolderImpl3 != null) {
                videoSurfaceHolderImpl3.LJII(listener);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, r1) == true) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X() {
        /*
            r4 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.familiar.story.exp.StoryFlowCheckOnResume.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 0
            if (r0 == 0) goto L34
            X.0tel r2 = r4.n
            if (r2 == 0) goto L88
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.j
            if (r0 == 0) goto L86
            java.lang.String r1 = r0.getAid()
        L1b:
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r2.LJ
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.getVideoInfoProvider()
            if (r0 == 0) goto L84
            com.ss.android.ugc.playerkit.model.PrepareData r0 = r0.LJJIJIIJI()
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.LJI
        L2d:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r0 = 1
            if (r1 != r0) goto L88
        L34:
            X.0tel r2 = r4.n
            if (r2 == 0) goto L83
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener r0 = r2.LIZIZ
            r2.LIZ(r0)
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r2.LJ
            if (r0 == 0) goto L46
            r0.resume()
        L46:
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r2.LJ
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.getVideoInfoProvider()
            if (r0 == 0) goto L53
            r0.startSamplePlayProgress()
        L53:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r2.LJ
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IConfigSetter r0 = r0.getConfigSetter()
            if (r0 == 0) goto L68
            r0.mute()
        L68:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "story2_play_proxy, resumePlay and aid = "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZLLL
            if (r0 == 0) goto L79
            java.lang.String r3 = r0.getAid()
        L79:
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1677760teV.LIZ(r0)
        L83:
            return
        L84:
            r0 = r3
            goto L2d
        L86:
            r1 = r3
            goto L1b
        L88:
            r4.Y()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.Story2PlayerPresenter.X():void");
    }

    public final void Y() {
        String aid;
        VideoSurfaceHolderImpl videoSurfaceHolderImpl;
        View view;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        C1677920tel c1677920tel = this.n;
        if (c1677920tel != null) {
            Boolean bool = Boolean.FALSE;
            c1677920tel.LIZ(c1677920tel.LIZIZ);
            C20073313Zg c20073313Zg = new C20073313Zg();
            c20073313Zg.LJFF("story_24");
            c20073313Zg.LJ("waterfall_flow");
            c20073313Zg.LIZ.LJIIIZ = true;
            Video video = c1677920tel.LIZJ;
            Aweme aweme = c1677920tel.LIZLLL;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c20073313Zg.LIZ.LIZJ = C20055213Sh.LJIIJ(aid, video);
            IResolution resolution = ResolutionWrapper.SuperHigh.getResolution();
            PlayRequest playRequest = c20073313Zg.LIZ;
            playRequest.LJ = resolution;
            playRequest.setInitialStartTimeMs(0);
            c20073313Zg.LIZ.setLoop(true);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                c20073313Zg.LIZ.LJJJJLL = true;
            }
            ISimPlayer iSimPlayer = c1677920tel.LJ;
            if (iSimPlayer != null) {
                iSimPlayer.prepare(c20073313Zg.LIZ());
            }
            ISimPlayer iSimPlayer2 = c1677920tel.LJ;
            if (iSimPlayer2 != null && (videoInfoProvider = iSimPlayer2.getVideoInfoProvider()) != null) {
                videoInfoProvider.startSamplePlayProgress();
            }
            VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = c1677920tel.LIZ;
            if (videoSurfaceHolderImpl2 != null && videoSurfaceHolderImpl2.getView() != null && (videoSurfaceHolderImpl = c1677920tel.LIZ) != null && (view = videoSurfaceHolderImpl.getView()) != null) {
                view.setKeepScreenOn(true);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("story2_play_proxy, startPlay and aid = ");
            Aweme aweme2 = c1677920tel.LIZLLL;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            sb.append(aid2);
            C1677760teV.LIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void V(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.V(fragment);
        this.o = (C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class);
    }

    public final void b0(int i) {
        long videoLength;
        long currentPosition;
        C1690670tzK c1690670tzKLIZIZ;
        ISimPlayer iSimPlayer;
        Video video;
        Aweme aweme = this.j;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            videoLength = video.getVideoLength();
        } else {
            videoLength = 0;
        }
        C1677920tel c1677920tel = this.n;
        if (c1677920tel != null && ((c1690670tzKLIZIZ = c1677920tel.LJFF) != null || ((iSimPlayer = c1677920tel.LJ) != null && (c1690670tzKLIZIZ = C1690690tzM.LIZIZ(iSimPlayer)) != null))) {
            currentPosition = c1690670tzKLIZIZ.getCurrentPosition();
        } else {
            currentPosition = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateProgressStatus: status = ");
        sb.append(i);
        sb.append(", duration = ");
        sb.append(videoLength);
        sb.append(", position = ");
        sb.append(currentPosition);
        sb.append(", index = ");
        sb.append(this.g.LIZ());
        StringBuilderCache.release(sb);
        C1668510tPa c1668510tPa = this.o;
        if (c1668510tPa != null) {
            c1668510tPa.e.setValue(new C871930Y2i(i, videoLength, currentPosition));
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Pair<Integer, Integer>> qArchLiveDataQG;
        MutableLiveData mutableLiveDataY00;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveDataU80;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (mutableLiveDataU80 = interfaceC987503mo.u80()) != null) {
            mutableLiveDataU80.observe(fragment, new C987203ml(new ALambdaS917S0100000_33(this, 232)));
        }
        C1668510tPa c1668510tPa = this.o;
        if (c1668510tPa != null && (mutableLiveData2 = c1668510tPa.D) != null) {
            mutableLiveData2.observe(fragment, new C987203ml(new ALambdaS917S0100000_33(this, 233)));
        }
        C1668510tPa c1668510tPa2 = this.o;
        if (c1668510tPa2 != null && (mutableLiveData = c1668510tPa2.v) != null) {
            mutableLiveData.observe(fragment, new C987203ml(new ALambdaS917S0100000_33(this, 234)));
        }
        InterfaceC987503mo interfaceC987503mo2 = this.k;
        if (interfaceC987503mo2 != null && (mutableLiveDataY00 = interfaceC987503mo2.Y00()) != null) {
            mutableLiveDataY00.observe(fragment, new C987203ml(new ALambdaS917S0100000_33(this, 235)));
        }
        InterfaceC987503mo interfaceC987503mo3 = this.k;
        if (interfaceC987503mo3 != null && (qArchLiveDataQG = interfaceC987503mo3.QG()) != null) {
            qArchLiveDataQG.observe(fragment, new C987203ml(new ALambdaS917S0100000_33(this, 236)), false);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        MutableLiveData mutableLiveDataU80;
        Aweme aweme;
        super.T(c1078470e3u);
        a0();
        if (this.n == null) {
            if (this.q == null || this.g.d == null) {
                return;
            } else {
                this.n = new C1677920tel(this.g.d, this.q, this.r);
            }
        }
        C1677920tel c1677920tel = this.n;
        Object value = null;
        if (c1677920tel != null) {
            if (C1093580eSH.LIZIZ.LIZIZ().LIZLLL(this.j, this.h)) {
                Aweme aweme2 = this.j;
                if (aweme2 != null) {
                    aweme = aweme2.sharePostOriginItem;
                } else {
                    aweme = null;
                }
            } else {
                aweme = this.j;
            }
            C1678040tex c1678040tex = this.r;
            if (aweme != null) {
                c1677920tel.LIZLLL = aweme;
                Video video = aweme.getVideo();
                c1677920tel.LIZJ = video;
                if (video != null) {
                    if (c1678040tex != null) {
                        c1677920tel.LIZIZ = c1678040tex;
                    }
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl = c1677920tel.LIZ;
                    if (videoSurfaceHolderImpl != null) {
                        videoSurfaceHolderImpl.LIZJ();
                    }
                    c1677920tel.LIZ(c1678040tex);
                }
            }
        }
        C1677920tel c1677920tel2 = this.n;
        if (c1677920tel2 != null) {
            C1668520tPb videoSurfaceLifecycleListener = this.s;
            Intrinsics.checkNotNullParameter(videoSurfaceLifecycleListener, "videoSurfaceLifecycleListener");
            VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = c1677920tel2.LIZ;
            if (videoSurfaceHolderImpl2 != null) {
                videoSurfaceHolderImpl2.LJ(videoSurfaceLifecycleListener);
            }
        }
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (mutableLiveDataU80 = interfaceC987503mo.u80()) != null) {
            value = mutableLiveDataU80.getValue();
        }
        if (!Intrinsics.areEqual(value, Boolean.TRUE)) {
            b0(-1);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        KeepSurfaceTextureView keepSurfaceTextureView;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.q = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._0ff_res_0x7f0aac3f);
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        if (c1093580eSH.LIZIZ().LIZLLL(this.j, this.h) && (keepSurfaceTextureView = this.q) != null) {
            String hash = String.valueOf(keepSurfaceTextureView.hashCode());
            String pageTag = this.g.LIZIZ();
            String eventType = this.h;
            Aweme aweme = this.j;
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(hash, "hash");
            Intrinsics.checkNotNullParameter(pageTag, "pageTag");
            if (c1093580eSH.LIZIZ().LIZLLL(aweme, eventType)) {
                C08FO.LIZIZ(keepSurfaceTextureView, hash, pageTag);
            }
            Fragment fragment = this.g.d;
            if (fragment != null) {
                if (!fragment.isDetached()) {
                    ((C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class)).E = hash;
                    ((C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class)).p.setValue(new Object() { // from class: X.0tKh
                    });
                } else {
                    return;
                }
            }
            Fragment fragment2 = this.g.e;
            if (fragment2 != null && (lifecycle = fragment2.getLifecycle()) != null) {
                lifecycle.addObserver(this.f9740t);
            }
        }
    }
}

package com.ss.android.ugc.aweme.poi.player.video;

import X.C0D6A;
import X.C20577015Wz;
import X.InterfaceC20575915Wo;
import X.InterfaceC20576015Wp;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.player.api.PlayState;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.VideoPatchLayout;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiVideoView extends IVideoPlayListener.Stub implements InterfaceC20576015Wp {
    public final ViewGroup a;
    public InterfaceC20575915Wo b;
    public final Context c;
    public int d;
    public C20577015Wz e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    public final VideoPatchLayout LJ() {
        return (VideoPatchLayout) this.i.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.videoshop.entity.PlayEntity LJFF() {
        /*
            r6 = this;
            com.ss.android.videoshop.entity.PlayEntity r2 = new com.ss.android.videoshop.entity.PlayEntity
            r2.<init>()
            X.15X5 r1 = X.C15X5.LIZ
            X.15Wz r0 = r6.e
            r1.getClass()
            boolean r0 = X.C15X5.LIZIZ(r0)
            if (r0 == 0) goto L7f
            X.15Wz r0 = r6.e
            if (r0 == 0) goto L98
            X.0zve r0 = r0.LIZ()
            if (r0 == 0) goto L98
            java.lang.String r0 = r0.LIZ()
        L20:
            r2.setVideoUrl(r0)
            r5 = 1
            kotlin.Pair[] r3 = new kotlin.Pair[r5]
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getCurUserId()
            java.lang.String r0 = "user-id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r4 = 0
            r3[r4] = r0
            java.util.Map r3 = kotlin.collections.MapsKt.mutableMapOf(r3)
            android.webkit.CookieManager r1 = android.webkit.CookieManager.getInstance()
            java.lang.String r0 = r2.getVideoUrl()
            java.lang.String r1 = r1.getCookie(r0)
            boolean r0 = X.C931360aEd.LIZLLL(r1)
            if (r0 == 0) goto L52
            java.lang.String r0 = "Cookie"
            r3.put(r0, r1)
        L52:
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.service.AccountService.LIZLLL()
            java.lang.String r1 = r0.getUserTTToken()
            if (r1 == 0) goto L61
            java.lang.String r0 = "X-Tt-Token"
            r3.put(r0, r1)
        L61:
            r2.setCustomHeaders(r3)
            com.ss.android.videoshop.settings.PlaySettings$Builder r1 = new com.ss.android.videoshop.settings.PlaySettings$Builder
            r1.<init>()
            r0 = 30
            r1.progressUpdateInterval(r0)
            r1.loop(r5)
            r1.keepPosition(r5)
            r1.setBackgroundColor(r4)
            com.ss.android.videoshop.settings.PlaySettings r0 = r1.build()
            r2.setPlaySettings(r0)
            return r2
        L7f:
            X.15Wz r0 = r6.e
            if (r0 == 0) goto L98
            X.0D6A r0 = r0.LJI()
            if (r0 == 0) goto L98
            java.util.List r1 = r0.LIZ()
            if (r1 == 0) goto L98
            int r0 = r6.d
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L20
        L98:
            r0 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.player.video.PoiVideoView.LJFF():com.ss.android.videoshop.entity.PlayEntity");
    }

    public final void LIZLLL(C20577015Wz media) {
        Intrinsics.checkNotNullParameter(media, "media");
        this.e = media;
        this.d = 0;
        LJ().setPlayEntity(LJFF());
        TTVideoEngine videoEngine = LJ().getVideoEngine();
        if (videoEngine != null) {
            videoEngine.prepare();
        }
    }

    public PoiVideoView(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        VideoShop.setAppContext(ApplicationHolder.getApplication());
        this.c = container.getContext();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 288));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 289));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 530));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 485));
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onBufferEnd(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onBufferEnd(videoStateInquirer, playEntity);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onBufferStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onBufferStart(videoStateInquirer, playEntity);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onFirstPlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onFirstPlayStart(videoStateInquirer, playEntity);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onPrepared(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onPrepared(videoStateInquirer, playEntity);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoPause(videoStateInquirer, playEntity);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoPlay(videoStateInquirer, playEntity);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoCompleted(videoStateInquirer, playEntity);
        InterfaceC20575915Wo interfaceC20575915Wo = this.b;
        if (interfaceC20575915Wo != null) {
            interfaceC20575915Wo.onPlayCompleted();
        }
    }

    @Override // X.InterfaceC20576015Wp
    public final void LIZ(int i, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        ViewGroup viewGroup = this.a;
        if (viewGroup.indexOfChild(LJ()) == -1) {
            viewGroup.addView(LJ(), i, layoutParams);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onPrepare(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onPrepare(videoStateInquirer, playEntity);
        ((ImageView) this.g.getValue()).setVisibility(0);
        ((View) this.h.getValue()).setVisibility(8);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoReleased(videoStateInquirer, playEntity);
        ((ImageView) this.g.getValue()).setVisibility(8);
        ((View) this.h.getValue()).setVisibility(8);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onRenderStart(videoStateInquirer, playEntity);
        InterfaceC20575915Wo interfaceC20575915Wo = this.b;
        if (interfaceC20575915Wo != null) {
            interfaceC20575915Wo.onRenderStart();
        }
        ((ImageView) this.g.getValue()).setVisibility(8);
        ((View) this.h.getValue()).setVisibility(8);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        super.onBufferingUpdate(videoStateInquirer, playEntity, i);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onRenderSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        super.onRenderSeekComplete(videoStateInquirer, playEntity, z);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        super.onVideoSeekComplete(videoStateInquirer, playEntity, z);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoSeekStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        super.onVideoSeekStart(videoStateInquirer, playEntity, j);
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onPlaybackStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        PlayState playState;
        super.onPlaybackStateChanged(videoStateInquirer, playEntity, i);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        playState = PlayState.PLAY_STATE_UNKNOWN;
                    } else {
                        playState = PlayState.PLAY_STATE_ERROR;
                    }
                } else {
                    playState = PlayState.PLAY_STATE_PAUSED;
                }
            } else {
                playState = PlayState.PLAY_STATE_PLAYING;
            }
        } else {
            playState = PlayState.PLAY_STATE_STOPPED;
        }
        InterfaceC20575915Wo interfaceC20575915Wo = this.b;
        if (interfaceC20575915Wo != null) {
            interfaceC20575915Wo.LIZJ(playState);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
        int size;
        String str;
        C0D6A c0d6aLJI;
        List<String> listLIZ;
        super.onError(videoStateInquirer, playEntity, error);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPlayer onError: ");
        sb.append(error);
        ALog.e("PoiVideoView", StringBuilderCache.release(sb));
        int i = this.d + 1;
        this.d = i;
        C20577015Wz c20577015Wz = this.e;
        if (c20577015Wz != null && (c0d6aLJI = c20577015Wz.LJI()) != null && (listLIZ = c0d6aLJI.LIZ()) != null) {
            size = listLIZ.size();
        } else {
            size = 0;
        }
        if (i >= size) {
            ((ImageView) this.g.getValue()).setVisibility(8);
            ((View) this.h.getValue()).setVisibility(0);
            InterfaceC20575915Wo interfaceC20575915Wo = this.b;
            if (interfaceC20575915Wo != null) {
                if (error != null) {
                    str = error.description;
                } else {
                    str = null;
                }
                interfaceC20575915Wo.onError(new Throwable(str));
                return;
            }
            return;
        }
        LJ().setPlayEntity(LJFF());
        LJ().play();
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        super.onProgressUpdate(videoStateInquirer, playEntity, i, i2);
        InterfaceC20575915Wo interfaceC20575915Wo = this.b;
        if (interfaceC20575915Wo != null) {
            interfaceC20575915Wo.onProgressUpdate(i, i2);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        int i3;
        super.onVideoSizeChanged(videoStateInquirer, playEntity, i, i2);
        InterfaceC20575915Wo interfaceC20575915Wo = this.b;
        if (interfaceC20575915Wo != null) {
            interfaceC20575915Wo.onVideoSizeChanged(i, i2);
        }
        VideoPatchLayout videoPatchLayoutLJ = LJ();
        int i4 = 2;
        if (i2 > i) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        videoPatchLayoutLJ.setRenderMode(i3);
        VideoPatchLayout videoPatchLayoutLJ2 = LJ();
        if (i2 <= i) {
            i4 = 0;
        }
        videoPatchLayoutLJ2.setTextureLayout(i4);
    }
}

package com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.preload;

import X.C14B1;
import X.C18RH;
import X.C20264814Ax;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C2195731Aps;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC2197461Asf;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199991Awk;
import Y.ACallableS432S0100000_46;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.MediaQuality;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.Logger;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PreloadService extends C2195731Aps implements InterfaceC2197461Asf, InterfaceC2199991Awk, IMusicQueueListener, InterfaceC2199061AvF {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(256));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(227));

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean play(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean resume(C18RH c18rh) {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean seek() {
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean stop(C18RH c18rh) {
        return false;
    }

    public final C20264814Ax LJJJLL() {
        return (C20264814Ax) this.a.getValue();
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
        Task.call(new ACallableS432S0100000_46(this, 1), ThreadPoolHelper.getIOExecutor());
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.removeMusicQueueListener(this);
        }
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJZ(this);
            interfaceC2194661Ao9.LJJ(this);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespace) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        super.onRegister(namespace);
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.addMusicQueueListener(this);
        }
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJI(this);
            interfaceC2194661Ao9.LJJJIL(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    @Override // X.InterfaceC2199991Awk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2194581Ao1 processPlayable(X.C2194581Ao1 r10) {
        /*
            r9 = this;
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.player.queue.MediaType r0 = r10.getMediaType()
            int[] r1 = X.C2194781AoL.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r2 = 0
            r0 = 1
            if (r1 != r0) goto L57
            boolean r0 = r10 instanceof X.C2194521Anv
            if (r0 == 0) goto L54
            r0 = r10
            X.1Anv r0 = (X.C2194521Anv) r0
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r0.LIZ
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.musicdsp.MDAweme r0 = r0.getAweme()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto L54
            long r6 = r0.cdnUrlExpired
        L2e:
            kotlin.Lazy r0 = r9.b
            java.lang.Object r1 = r0.getValue()
            X.1AqH r1 = (X.C2195981AqH) r1
            X.13oz r0 = r1.LIZ
            if (r0 != 0) goto L41
            X.13oz r0 = new X.13oz
            r0.<init>()
            r1.LIZ = r0
        L41:
            X.13oz r3 = r1.LIZ
            if (r3 == 0) goto L50
            java.util.List r8 = r10.getPlayUrl()
            long r4 = r10.getCreateTime()
            r3.LIZ(r4, r6, r8)
        L50:
            r9.LJJJLIIL(r10, r2, r2)
            return r10
        L54:
            r6 = 0
            goto L2e
        L57:
            boolean r1 = r10 instanceof X.C2194521Anv
            if (r1 == 0) goto Laa
            r0 = r10
            X.1Anv r0 = (X.C2194521Anv) r0
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r0.LIZ
            if (r0 == 0) goto La6
            com.ss.android.ugc.aweme.musicdsp.MDMusic r0 = r0.getMusic()
            if (r0 == 0) goto La6
            java.util.List r3 = r0.getBitRate()
        L6c:
            r0 = r10
            X.1Anv r0 = (X.C2194521Anv) r0
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r0.LIZ
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.musicdsp.MDMusic r0 = r0.getMusic()
            if (r0 == 0) goto L7c
            r0.getCdnUrlExpired()
        L7c:
            if (r3 == 0) goto Laa
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto Laa
            kotlin.Lazy r0 = r9.b
            java.lang.Object r1 = r0.getValue()
            X.1AqH r1 = (X.C2195981AqH) r1
            X.13oz r0 = r1.LIZ
            if (r0 != 0) goto L97
            X.13oz r0 = new X.13oz
            r0.<init>()
            r1.LIZ = r0
        L97:
            X.13oz r0 = r1.LIZ
            if (r0 == 0) goto La2
            r10.getCreateTime()
            com.ss.android.ugc.aweme.feed.model.BitRate r2 = r0.LIZIZ(r3)
        La2:
            r9.LJJJLIIL(r10, r3, r2)
            return r10
        La6:
            r3 = r2
            if (r1 == 0) goto L7c
            goto L6c
        Laa:
            r9.LJJJLIIL(r10, r2, r2)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.preload.PreloadService.processPlayable(X.1Ao1):X.1Ao1");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        String id;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCurrentDataSourceChanged, source:[");
        String songName = null;
        if (c2194581Ao1 != null) {
            id = c2194581Ao1.getId();
        } else {
            id = null;
        }
        sb.append(id);
        sb.append(", ");
        if (c2194581Ao1 != null) {
            songName = c2194581Ao1.getSongName();
        }
        sb.append(songName);
        sb.append("], operation: ");
        sb.append(c18rh);
        Logger.d("Dsp.PreloadService", StringBuilderCache.release(sb));
        Task.call(new ACallableS432S0100000_46(this, 0), ThreadPoolHelper.getIOExecutor());
    }

    public final void LJJJLIIL(C2194581Ao1 c2194581Ao1, List<? extends BitRate> list, BitRate bitRate) {
        List<String> urlList;
        String uri;
        Object next;
        List<String> urlList2 = null;
        if (bitRate == null) {
            C20264814Ax c20264814AxLJJJLL = LJJJLL();
            MediaQuality mediaQuality = MediaQuality.AUDIO_DEFAULT;
            c20264814AxLJJJLL.getClass();
            c2194581Ao1.setCacheInfo(C20264814Ax.LIZIZ(c2194581Ao1, mediaQuality, null));
            return;
        }
        C20264814Ax c20264814AxLJJJLL2 = LJJJLL();
        C20264814Ax c20264814AxLJJJLL3 = LJJJLL();
        int qualityType = bitRate.getQualityType();
        c20264814AxLJJJLL3.getClass();
        MediaQuality mediaQualityLIZ = C20264814Ax.LIZ(qualityType);
        c20264814AxLJJJLL2.getClass();
        C14B1 c14b1LIZIZ = C20264814Ax.LIZIZ(c2194581Ao1, mediaQualityLIZ, list);
        c2194581Ao1.setCacheInfo(c14b1LIZIZ);
        if (c14b1LIZIZ.LIZJ != c14b1LIZIZ.LIZIZ) {
            if (list == null) {
                return;
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((BitRate) next).getQualityType() == c14b1LIZIZ.LIZJ.getLevel()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            bitRate = (BitRate) next;
            if (bitRate == null) {
                return;
            }
        }
        UrlModel playAddr = bitRate.getPlayAddr();
        if (playAddr == null || (urlList = playAddr.getUrlList()) == null || urlList.isEmpty()) {
            return;
        }
        UrlModel playAddr2 = bitRate.getPlayAddr();
        if (playAddr2 == null || (uri = playAddr2.getUri()) == null) {
            uri = "";
        }
        c2194581Ao1.setPlayUri(uri);
        UrlModel playAddr3 = bitRate.getPlayAddr();
        if (playAddr3 != null) {
            urlList2 = playAddr3.getUrlList();
        }
        c2194581Ao1.setPlayUrl(urlList2);
        C20264814Ax c20264814AxLJJJLL4 = LJJJLL();
        int qualityType2 = bitRate.getQualityType();
        c20264814AxLJJJLL4.getClass();
        c2194581Ao1.setSelectQuality(C20264814Ax.LIZ(qualityType2));
    }
}

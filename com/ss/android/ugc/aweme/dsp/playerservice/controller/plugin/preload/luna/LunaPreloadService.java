package com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.preload.luna;

import X.C18RH;
import X.C20049013Px;
import X.C20265014Az;
import X.C2194581Ao1;
import X.C2195431ApO;
import X.C2195581Apd;
import X.C2195731Aps;
import X.C2199041AvD;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199991Awk;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.VideoQuality;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.PlayerInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.plugin.ILunaPreloadService;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LunaPreloadService extends C2195731Aps implements ILunaPreloadService, InterfaceC2199991Awk, IMusicQueueListener, InterfaceC2199061AvF {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(228));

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
        C2195431ApO c2195431ApO = (C2195431ApO) this.a.getValue();
        c2195431ApO.LIZ.dispose();
        c2195431ApO.LIZ = new CompositeDisposable();
        TTVideoEngine.cancelAllPreloadTasks();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2 A[PHI: r4
      0x00e2: PHI (r4v4 io.reactivex.Observable) = (r4v2 io.reactivex.Observable), (r4v5 io.reactivex.Observable) binds: [B:33:0x00e0, B:29:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC2199061AvF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRenderStart() {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.preload.luna.LunaPreloadService.onRenderStart():void");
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

    @Override // X.InterfaceC2199991Awk
    public final C2194581Ao1 processPlayable(C2194581Ao1 dataSource) {
        MDLunaDataSource mDLunaDataSource;
        VideoModel videoModel;
        VideoRef videoRef;
        List<VideoInfo> videoInfoList;
        Object next;
        DataLoaderHelper.DataLoaderCacheInfo cacheInfo;
        PlayerInfo playerInfo;
        VideoModel videoModel2;
        VideoRef videoRef2;
        List<VideoInfo> videoInfoList2;
        Object next2;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        DataLoaderHelper.DataLoaderCacheInfo cacheInfo2 = null;
        if ((dataSource instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) dataSource) != null) {
            IPlayable lunaOriginData = mDLunaDataSource.getLunaOriginData();
            if (lunaOriginData instanceof TrackPlayable) {
                TrackPlayable trackPlayable = (TrackPlayable) lunaOriginData;
                Quality preloadQuality = trackPlayable.getPreloadQuality();
                Quality preloadQuality2 = trackPlayable.getPreloadQuality();
                if (preloadQuality2 != null && (playerInfo = trackPlayable.getTrack().getPlayerInfo()) != null && (videoModel2 = playerInfo.getVideoModel()) != null && (videoRef2 = videoModel2.getVideoRef()) != null && (videoInfoList2 = videoRef2.getVideoInfoList()) != null) {
                    Iterator<T> it = videoInfoList2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (Intrinsics.areEqual(((VideoInfo) next2).mQuality, preloadQuality2.getServerKey())) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    VideoInfo videoInfo = (VideoInfo) next2;
                    if (videoInfo != null) {
                        cacheInfo2 = TTVideoEngine.getCacheInfo(videoInfo.mFileHash);
                    }
                }
                mDLunaDataSource.setCacheInfo(C20265014Az.LIZ(cacheInfo2, C20049013Px.LJ().getSpeed(), preloadQuality, preloadQuality));
            } else if (lunaOriginData instanceof VideoPlayable) {
                VideoPlayable videoPlayable = (VideoPlayable) lunaOriginData;
                Intrinsics.checkNotNullParameter(videoPlayable, "<this>");
                VideoQuality quality = VideoQuality.H_720;
                Intrinsics.checkNotNullParameter(quality, "quality");
                PlayerInfo playerInfo2 = videoPlayable.getVideo().getPlayerInfo();
                if (playerInfo2 != null && (videoModel = playerInfo2.getVideoModel()) != null && (videoRef = videoModel.getVideoRef()) != null && (videoInfoList = videoRef.getVideoInfoList()) != null) {
                    Iterator<T> it2 = videoInfoList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((VideoInfo) next).mDefinition, quality.getDefinition())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    VideoInfo videoInfo2 = (VideoInfo) next;
                    if (videoInfo2 != null && (cacheInfo = TTVideoEngine.getCacheInfo(videoInfo2.mFileHash)) != null) {
                        cacheInfo2 = cacheInfo;
                    }
                }
                mDLunaDataSource.setCacheInfo(C20265014Az.LIZ(cacheInfo2, C20049013Px.LJ().getSpeed(), C2199041AvD.LIZ(quality), C2199041AvD.LIZ(quality)));
                return mDLunaDataSource;
            }
            return mDLunaDataSource;
        }
        return dataSource;
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        C2195431ApO c2195431ApO = (C2195431ApO) this.a.getValue();
        c2195431ApO.LIZ.dispose();
        c2195431ApO.LIZ = new CompositeDisposable();
        TTVideoEngine.cancelAllPreloadTasks();
    }
}

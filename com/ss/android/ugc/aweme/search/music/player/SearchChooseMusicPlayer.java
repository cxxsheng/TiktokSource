package com.ss.android.ugc.aweme.search.music.player;

import X.C900990ZGc;
import X.InterfaceC2199061AvF;
import X.InterfaceC900980ZGb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.music.MusicServiceController;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.search.music.player.SearchChooseMusicPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchChooseMusicPlayer {
    public Music LIZ;
    public String LIZIZ;
    public Long LIZJ;
    public InterfaceC900980ZGb LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(548));
    public final C900990ZGc LJFF = new InterfaceC2199061AvF() { // from class: X.0ZGc
        @Override // X.InterfaceC2199061AvF
        public final void onBufferingUpdate(float f) {
        }

        @Override // X.InterfaceC2199061AvF
        public final void onPlaybackTimeChanged(long j) {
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

        @Override // X.InterfaceC2199061AvF
        public final void onCompletion() {
            String mid;
            InterfaceC900980ZGb interfaceC900980ZGb;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCompletion: ");
            Music music = this.a.LIZ;
            if (music != null) {
                mid = music.getMid();
            } else {
                mid = null;
            }
            sb.append(mid);
            StringBuilderCache.release(sb);
            SearchChooseMusicPlayer searchChooseMusicPlayer = this.a;
            Music music2 = searchChooseMusicPlayer.LIZ;
            if (music2 != null && (interfaceC900980ZGb = searchChooseMusicPlayer.LIZLLL) != null) {
                String mid2 = music2.getMid();
                if (mid2 == null) {
                    mid2 = "";
                }
                interfaceC900980ZGb.onPlayCompleted(mid2);
            }
            this.a.LIZJ();
        }

        @Override // X.InterfaceC2199061AvF
        public final void onRenderStart() {
            String mid;
            InterfaceC900980ZGb interfaceC900980ZGb;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayStart: ");
            Music music = this.a.LIZ;
            if (music != null) {
                mid = music.getMid();
            } else {
                mid = null;
            }
            sb.append(mid);
            StringBuilderCache.release(sb);
            SearchChooseMusicPlayer searchChooseMusicPlayer = this.a;
            Music music2 = searchChooseMusicPlayer.LIZ;
            if (music2 != null && (interfaceC900980ZGb = searchChooseMusicPlayer.LIZLLL) != null) {
                String mid2 = music2.getMid();
                if (mid2 == null) {
                    mid2 = "";
                }
                interfaceC900980ZGb.c0(mid2);
            }
        }

        @Override // X.InterfaceC2199061AvF
        public final void onLoadStateChanged(LoadingState loadingState) {
            Intrinsics.checkNotNullParameter(loadingState, "loadingState");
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

        @Override // X.InterfaceC2199061AvF
        public final void onPlaybackTimeChangedFast(long j) {
            SearchChooseMusicPlayer searchChooseMusicPlayer = this.a;
            Music music = searchChooseMusicPlayer.LIZ;
            if (music != null) {
                searchChooseMusicPlayer.LIZJ = Long.valueOf(j);
                String str = "";
                if (C0ZGJ.LIZ(music) < j) {
                    searchChooseMusicPlayer.LIZJ();
                    InterfaceC900980ZGb interfaceC900980ZGb = searchChooseMusicPlayer.LIZLLL;
                    if (interfaceC900980ZGb != null) {
                        String mid = music.getMid();
                        if (mid != null) {
                            str = mid;
                        }
                        interfaceC900980ZGb.onPlayCompleted(str);
                        return;
                    }
                    return;
                }
                InterfaceC900980ZGb interfaceC900980ZGb2 = searchChooseMusicPlayer.LIZLLL;
                if (interfaceC900980ZGb2 == null) {
                    return;
                }
                String mid2 = music.getMid();
                if (mid2 != null) {
                    str = mid2;
                }
                interfaceC900980ZGb2.LIZ(j, str);
            }
        }

        @Override // X.InterfaceC2199061AvF
        public final void onError(C2195581Apd errorCode) {
            String mid;
            InterfaceC900980ZGb interfaceC900980ZGb;
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayError: ");
            Music music = this.a.LIZ;
            if (music != null) {
                mid = music.getMid();
            } else {
                mid = null;
            }
            sb.append(mid);
            sb.append(' ');
            sb.append(errorCode.LIZJ);
            StringBuilderCache.release(sb);
            SearchChooseMusicPlayer searchChooseMusicPlayer = this.a;
            Music music2 = searchChooseMusicPlayer.LIZ;
            if (music2 != null && (interfaceC900980ZGb = searchChooseMusicPlayer.LIZLLL) != null) {
                String mid2 = music2.getMid();
                if (mid2 == null) {
                    mid2 = "";
                }
                interfaceC900980ZGb.onFailed(mid2, errorCode.LIZJ);
            }
        }
    };

    public final MusicServiceController LIZ() {
        return (MusicServiceController) this.LJ.getValue();
    }

    public final void LIZJ() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZIZ = null;
        LIZ().LJIIIIZZ();
    }

    public final boolean LIZIZ(Music music) {
        String mid;
        Intrinsics.checkNotNullParameter(music, "music");
        if (!Intrinsics.areEqual(this.LIZ, music)) {
            Music music2 = this.LIZ;
            if (music2 != null) {
                mid = music2.getMid();
            } else {
                mid = null;
            }
            if (!Intrinsics.areEqual(mid, music.getMid())) {
                return false;
            }
        }
        if (!Intrinsics.areEqual(this.LIZIZ, music.getMid())) {
            return true;
        }
        return false;
    }
}

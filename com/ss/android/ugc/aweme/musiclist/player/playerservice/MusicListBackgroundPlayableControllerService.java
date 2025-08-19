package com.ss.android.ugc.aweme.musiclist.player.playerservice;

import X.C18RH;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2194651Ao8;
import X.C2195071Aoo;
import X.C2195731Aps;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194751AoI;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC2195501ApV;
import X.InterfaceC2197421Asb;
import X.InterfaceC2199991Awk;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.PlayBackgroundRightStatus;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicListBackgroundPlayableControllerService extends C2195731Aps implements InterfaceC2197421Asb, IMusicQueueListener, InterfaceC2199991Awk, ActivityStack.OnAppBackGroundListener {
    public final Function0<Unit> a = new ALambdaS877S0100000_46(this, 935);

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) {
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
        InterfaceC2195501ApV interfaceC2195501ApV = (InterfaceC2195501ApV) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2195501ApV != null) {
            interfaceC2195501ApV.LJJ(this);
        }
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        C2194581Ao1 current;
        PlaybackState playbackStateLIZ;
        InterfaceC2194661Ao9 interfaceC2194661Ao9;
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI != null) {
            current = interfaceC2194751AoI.getCurrent();
        } else {
            current = null;
        }
        if (!LJJJLIIL(current)) {
            InterfaceC2194661Ao9 interfaceC2194661Ao92 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
            if (interfaceC2194661Ao92 != null && (playbackStateLIZ = interfaceC2194661Ao92.LIZ()) != null && playbackStateLIZ.isPlayingState()) {
                if (LJJJLL(this) && (interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class)) != null) {
                    interfaceC2194661Ao9.play(null);
                    return;
                }
                return;
            }
            LJJJLL(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199991Awk
    public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        return playable;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean resume(C18RH c18rh) {
        return play(null);
    }

    public final boolean LJJJLIIL(C2194581Ao1 c2194581Ao1) {
        if (c2194581Ao1 instanceof C2194651Ao8) {
            return ((C2194651Ao8) c2194581Ao1).LJIILIIL;
        }
        if (c2194581Ao1 instanceof C2194521Anv) {
            PlayBackgroundRightStatus playBackgroundRightStatus = ((C2194521Anv) c2194581Ao1).LJIJI;
            if (playBackgroundRightStatus != null) {
                return playBackgroundRightStatus.canPlayBackground();
            }
            return true;
        }
        if (c2194581Ao1 != null) {
            boolean z = Boolean.parseBoolean(c2194581Ao1.getExtras().get("can_background_play"));
            C2195071Aoo c2195071Aoo = PlayBackgroundRightStatus.Companion;
            Boolean boolValueOf = Boolean.valueOf(z);
            c2195071Aoo.getClass();
            PlayBackgroundRightStatus playBackgroundRightStatusLIZ = C2195071Aoo.LIZ(boolValueOf);
            if (playBackgroundRightStatusLIZ != null) {
                return playBackgroundRightStatusLIZ.canPlayBackground();
            }
            return true;
        }
        return true;
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespcae) {
        Intrinsics.checkNotNullParameter(namespcae, "namespcae");
        super.onRegister(namespcae);
        IMusicQueueListenerRegistry iMusicQueueListenerRegistry = (IMusicQueueListenerRegistry) getService(InterfaceC2194801AoN.class);
        if (iMusicQueueListenerRegistry != null) {
            iMusicQueueListenerRegistry.addMusicQueueListener(this);
        }
        InterfaceC2195501ApV interfaceC2195501ApV = (InterfaceC2195501ApV) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2195501ApV != null) {
            interfaceC2195501ApV.LJJJIL(this);
        }
        ActivityStack.addAppBackGroundListener(this);
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean play(C18RH c18rh) {
        C2194581Ao1 current;
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI != null) {
            current = interfaceC2194751AoI.getCurrent();
        } else {
            current = null;
        }
        if (ActivityStack.isAppBackGround() && (!LJJJLIIL(current))) {
            return true;
        }
        return false;
    }

    public static boolean LJJJLL(MusicListBackgroundPlayableControllerService musicListBackgroundPlayableControllerService) {
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        C2194581Ao1 c2194581Ao1;
        Function0<Unit> function0 = musicListBackgroundPlayableControllerService.a;
        musicListBackgroundPlayableControllerService.getClass();
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) musicListBackgroundPlayableControllerService.getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI != null && (interfaceC2195061AonLJIILIIL = interfaceC2194751AoI.LJIILIIL()) != null) {
            List<C2194581Ao1> listLIZIZ = interfaceC2195061AonLJIILIIL.LIZIZ();
            int currentIndex = interfaceC2195061AonLJIILIIL.getCurrentIndex();
            int size = listLIZIZ.size();
            int i = currentIndex;
            while (true) {
                if (i < size) {
                    c2194581Ao1 = (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, i);
                    if (musicListBackgroundPlayableControllerService.LJJJLIIL(c2194581Ao1)) {
                        break;
                    }
                    i++;
                } else {
                    for (int i2 = 0; i2 < currentIndex; i2++) {
                        c2194581Ao1 = (C2194581Ao1) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, i2);
                        if (!musicListBackgroundPlayableControllerService.LJJJLIIL(c2194581Ao1)) {
                        }
                    }
                }
            }
            if (c2194581Ao1 != null) {
                InterfaceC2194801AoN interfaceC2194801AoN = (InterfaceC2194801AoN) musicListBackgroundPlayableControllerService.getService(InterfaceC2194801AoN.class);
                if (interfaceC2194801AoN != null) {
                    interfaceC2194801AoN.LJJIJ(c2194581Ao1);
                    return true;
                }
                return true;
            }
        }
        function0.invoke();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        if (ActivityStack.isAppBackGround() && (!LJJJLIIL(c2194581Ao1))) {
            LJJJLL(this);
        }
    }
}

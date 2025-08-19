package com.ss.android.ugc.aweme.musiclist;

import X.C1337660knx;
import X.C2189241AfP;
import X.C2194581Ao1;
import X.InterfaceC2188361Adz;
import X.InterfaceC2195491ApU;
import X.InterfaceC2199161AvP;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public interface IMusicListPlayerController {
    void LIZIZ(long j, InterfaceC2199161AvP interfaceC2199161AvP);

    void LIZJ(Music music);

    void LJ();

    void LJFF(Collection<? extends Object> collection);

    void LJIIIIZZ(C1337660knx c1337660knx);

    void LJIIJ();

    void LJIIJJI(String str);

    void LJIIL();

    void LJIILJJIL(MDMediaStruct mDMediaStruct);

    PlaybackStatus LJIILL();

    boolean LJIILLIIL();

    void LJIIZILJ();

    void LJIJI();

    void LJIJJ(InterfaceC2188361Adz interfaceC2188361Adz);

    void LJIJJLI();

    void LJIL(PlayMode playMode, boolean z);

    void LJJ();

    void LJJIFFI(Collection<? extends Object> collection, C2189241AfP c2189241AfP, C2194581Ao1 c2194581Ao1, String str, Boolean bool);

    void LJJII(boolean z);

    void LJJIII(PlaybackStatus playbackStatus);

    void LJJIIJZLJL();

    void LJJIIZ(Music music, HashMap<String, String> map, Function1<? super C2194581Ao1, Unit> function1);

    void LJJIIZI(InterfaceC2195491ApU interfaceC2195491ApU);

    void detach();

    C2194581Ao1 getCurrent();

    long getCurrentPlaybackTime();

    String getNameSpace();

    void pause();

    void play();

    void resume();

    void stop();

    public static final class DefaultImpls {
        public static /* synthetic */ void attach$default(IMusicListPlayerController iMusicListPlayerController, C1337660knx c1337660knx, Boolean bool, int i, Object obj) {
            if (obj == null) {
                iMusicListPlayerController.LJIIIIZZ(c1337660knx);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attach");
        }

        public static /* synthetic */ void updatePlaylist$default(IMusicListPlayerController iMusicListPlayerController, Collection collection, C2189241AfP c2189241AfP, C2194581Ao1 c2194581Ao1, String str, Boolean bool, int i, Object obj) {
            String str2 = str;
            C2194581Ao1 c2194581Ao12 = c2194581Ao1;
            C2189241AfP c2189241AfP2 = c2189241AfP;
            if (obj == null) {
                Boolean bool2 = null;
                if ((i & 2) != 0) {
                    c2189241AfP2 = null;
                }
                if ((i & 4) != 0) {
                    c2194581Ao12 = null;
                }
                if ((i & 8) != 0) {
                    str2 = null;
                }
                if ((i & 16) == 0) {
                    bool2 = bool;
                }
                iMusicListPlayerController.LJJIFFI(collection, c2189241AfP2, c2194581Ao12, str2, bool2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePlaylist");
        }
    }
}

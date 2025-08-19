package com.ss.android.ugc.aweme.player;

import X.C2194441Ann;
import X.C2194481Anr;
import X.C2194501Ant;
import X.C2195541ApZ;
import X.C2195711Apq;
import X.InterfaceC2192231AkE;
import X.InterfaceC2195421ApN;
import android.content.Context;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.preload.PreloadService;
import com.ss.android.ugc.aweme.musiclist.player.playerservice.MusicListBackgroundPlayableControllerService;
import com.ss.android.ugc.aweme.player.player.MusicPlayerService;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.plugin.AudioFocusControllerService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPlayActionReportService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPreloadService;
import com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService;
import com.ss.android.ugc.aweme.player.plugin.mediasession.MusicMediaSessionService;
import com.ss.android.ugc.aweme.player.queue.MusicQueueService;
import java.util.HashMap;

/* loaded from: classes42.dex */
public interface IMusicPlayerServiceProvider {
    C2194501Ant LIZ();

    InterfaceC2195421ApN LIZIZ(boolean z);

    C2195711Apq LIZJ();

    AudioFocusControllerService LIZLLL(Context context);

    MusicPlayerService LJ(Context context);

    PreloadService LJFF();

    InterfaceC2192231AkE LJI(HashMap<String, String> map, boolean z, PageContext pageContext);

    C2194441Ann LJII();

    ILunaPreloadService LJIIIIZZ();

    ILunaPlayActionReportService LJIIIZ(PageContext pageContext);

    MusicQueueService LJIIJ();

    C2195541ApZ LJIIJJI(HashMap map, PageContext pageContext);

    MusicMediaSessionService LJIIL(Context context);

    AudioEventLoggerService LJIILIIL();

    C2194481Anr LJIILJJIL();

    MusicListBackgroundPlayableControllerService LJIILL();

    AudioFocusControllerService LJIILLIIL(Context context, boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ ILunaPlayActionReportService createLunaPlayActionReportService$default(IMusicPlayerServiceProvider iMusicPlayerServiceProvider, PageContext pageContext, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    pageContext = null;
                }
                return iMusicPlayerServiceProvider.LJIIIZ(pageContext);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLunaPlayActionReportService");
        }
    }
}

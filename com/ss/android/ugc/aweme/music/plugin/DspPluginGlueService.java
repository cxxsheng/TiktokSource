package com.ss.android.ugc.aweme.music.plugin;

import X.AbstractC2193511AmI;
import X.C2189241AfP;
import X.C2189291AfU;
import X.C2190661Ahh;
import X.C2192061Ajx;
import X.C2194111AnG;
import X.C2194151AnK;
import X.C2194221AnR;
import X.C2194451Ano;
import X.C2194521Anv;
import X.InterfaceC2192231AkE;
import X.InterfaceC2195421ApN;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.preload.luna.LunaPreloadService;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.miniluna.util.state.playable.MediaCollectService;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.plugin.ILunaPlayActionReportService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPreloadService;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspPluginGlueService implements IDspPluginGlueService {
    public static volatile DspPluginGlueService LIZ;

    public static DspPluginGlueService LJIIIZ() {
        if (LIZ == null) {
            synchronized (DspPluginGlueService.class) {
                if (LIZ == null) {
                    LIZ = new DspPluginGlueService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final ILunaPreloadService LIZLLL() {
        return new LunaPreloadService();
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final InterfaceC2195421ApN LJI() {
        return new C2194221AnR();
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final ILunaPlayActionReportService LIZJ(PageContext pageContext) {
        return new C2194151AnK(pageContext);
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final void LIZIZ(EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        MusicLoggerUtil.LIZIZ(builder);
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final void LIZ(String lunaSongId) {
        Intrinsics.checkNotNullParameter(lunaSongId, "lunaSongId");
        AbstractC2193511AmI abstractC2193511AmILIZ = C2194111AnG.LIZ.LIZ(MediaCollectService.class);
        if (abstractC2193511AmILIZ != null && abstractC2193511AmILIZ.LIZIZ.containsKey(lunaSongId)) {
            abstractC2193511AmILIZ.LIZIZ.remove(lunaSongId);
        }
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final InterfaceC2192231AkE LJFF(HashMap<String, String> map, PageContext pageContext) {
        return new C2194451Ano(map, pageContext);
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final EventMapBuilder LJ(EventMapBuilder eventMapBuilder, PageContext pageContext) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        MiniLunaLoggerUtil.LIZ(eventMapBuilder, C2189291AfU.LIZ(pageContext, null));
        return eventMapBuilder;
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final C2194521Anv LJII(NetMediaResource src, C2189241AfP playlistType, Integer num, String logId) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(playlistType, "playlistType");
        Intrinsics.checkNotNullParameter(logId, "logId");
        return C2190661Ahh.LIZJ(src, playlistType, num, logId);
    }

    @Override // com.ss.android.ugc.aweme.music.plugin.IDspPluginGlueService
    public final EventMapBuilder LJIIIIZZ(EventMapBuilder eventMapBuilder, MDLunaDataSource mdDataSource, PlayMode playMode, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(mdDataSource, "mdDataSource");
        if (playMode == null) {
            playMode = PlayMode.LIST_LOOP;
        }
        MiniLunaLoggerUtil.LJFF(eventMapBuilder, C2192061Ajx.LIZ(mdDataSource, playMode, "other", bool, str));
        return eventMapBuilder;
    }
}

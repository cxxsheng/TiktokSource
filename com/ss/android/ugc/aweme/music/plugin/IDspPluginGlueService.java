package com.ss.android.ugc.aweme.music.plugin;

import X.C2189241AfP;
import X.C2194521Anv;
import X.InterfaceC2192231AkE;
import X.InterfaceC2195421ApN;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.plugin.ILunaPlayActionReportService;
import com.ss.android.ugc.aweme.player.plugin.ILunaPreloadService;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.util.HashMap;

/* loaded from: classes42.dex */
public interface IDspPluginGlueService {
    void LIZ(String str);

    void LIZIZ(EventMapBuilder eventMapBuilder);

    ILunaPlayActionReportService LIZJ(PageContext pageContext);

    ILunaPreloadService LIZLLL();

    EventMapBuilder LJ(EventMapBuilder eventMapBuilder, PageContext pageContext);

    InterfaceC2192231AkE LJFF(HashMap<String, String> map, PageContext pageContext);

    InterfaceC2195421ApN LJI();

    C2194521Anv LJII(NetMediaResource netMediaResource, C2189241AfP c2189241AfP, Integer num, String str);

    EventMapBuilder LJIIIIZZ(EventMapBuilder eventMapBuilder, MDLunaDataSource mDLunaDataSource, PlayMode playMode, Boolean bool, String str);
}

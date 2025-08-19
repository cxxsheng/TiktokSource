package com.ss.android.ugc.aweme.video;

import X.C1653650t1c;
import X.C1ISL;
import X.C20073313Zg;
import X.C20090913cW;
import X.InterfaceC20045313Om;
import X.InterfaceC20065613Wh;
import android.os.Bundle;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.OnPlayerPreparedListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlayRequest {
    public OnPreRenderListener LIZ;
    public OnPlayerPreparedListener LIZIZ;
    public SimVideo LIZJ;
    public IResolution LJ;
    public SimVideoUrlModel LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public Surface LJIILIIL;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJII;
    public C20090913cW LJJIII;
    public boolean LJJIIJ;
    public long LJJIIJZLJL;
    public C1ISL LJJIIZ;
    public InterfaceC20065613Wh LJJIIZI;
    public List<? extends Surface> LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;
    public boolean LJJIZ;
    public boolean LJJJ;
    public boolean LJJJI;
    public boolean LJJJJJ;
    public HashMap<String, Object> LJJJJJL;
    public boolean LJJJJL;
    public boolean LJJJJLL;
    public boolean LJJJJZ;
    public boolean LJJJJZI;
    public boolean LJJJLZIJ;
    public String LJJJZ;
    public Bundle LJJL;
    public Bundle LJJLI;
    public boolean LJJLIIIIJ;
    public String LJJLIIIJ;
    public MetaInfo LJJLIIIJILLIZJL;
    public boolean LJJLIIIJJIZ;
    public boolean LJJLIIIJLLLLLLLZ;
    public SimUrlModel LJJLIIJ;
    public final int LIZLLL = -1;
    public ManualResolution LJFF = ManualResolution.Manual_Auto;
    public boolean LJIIIZ = true;
    public boolean LJIILJJIL = PlayerSettingCenter.INSTANCE.getOpenSrForAllScene();
    public boolean LJIILL = true;
    public String LJIILLIIL = "";
    public String LJIIZILJ = "";
    public boolean LJIJ = true;
    public boolean LJIJI = true;
    public PrepareConfig LJIJJ = PrepareConfig.getNormalConfig();
    public float LJJIFFI = 1.0f;
    public InterfaceC20045313Om<Long, Long> LJJIJ = new InterfaceC20045313Om() { // from class: X.13QF
        @Override // X.InterfaceC20045313Om
        public final Object apply(Object obj) {
            return obj;
        }
    };
    public boolean LJJJIL = true;
    public boolean LJJJJ = true;
    public int LJJJJI = -1;
    public int LJJJJIZL = -1;
    public boolean LJJJJLI = true;
    public int LJJJLIIL = -1;
    public String LJJJLL = "";
    public int LJJLIIIJJI = 1;
    public final int LJJLIIIJL = -1;
    public SimPlayOption LJJLIIIJLJLI = C1653650t1c.LIZ("PlayRequest-DEF");
    public long LJJLIL = -1;

    public final SimVideoUrlModel getVideoUrlModel() {
        return this.LJI;
    }

    public final void setInitialStartTimeMs(int i) {
        this.LJIIJ = i;
    }

    public final void setLoop(boolean z) {
        this.LJIILL = z;
    }

    public final void setNeedCookie(boolean z) {
        this.LJIJJLI = z;
    }

    public final void setRequireSurface(boolean z) {
        this.LJJJJLI = z;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILLIIL = str;
    }

    @JvmStatic
    public static final PlayRequest fromUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C20073313Zg c20073313Zg = new C20073313Zg();
        SimVideoUrlModel simVideoUrlModel = new SimVideoUrlModel();
        simVideoUrlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(url));
        c20073313Zg.LIZ.LJI = simVideoUrlModel;
        return c20073313Zg.LIZ();
    }
}

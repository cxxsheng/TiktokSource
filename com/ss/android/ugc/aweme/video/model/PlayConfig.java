package com.ss.android.ugc.aweme.video.model;

import X.C1653650t1c;
import X.C1ISL;
import X.InterfaceC20045313Om;
import X.InterfaceC20065613Wh;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlayConfig {
    public static final /* synthetic */ int LJIJI = 0;
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final boolean LIZLLL;
    public boolean LJ;
    public String LJFF;
    public String LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public C1ISL LJIIIZ;
    public InterfaceC20045313Om<Long, Long> LJIIJ;
    public List<? extends Surface> LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public InterfaceC20065613Wh LJIILJJIL;
    public final boolean LJIILL;
    public final String LJIILLIIL;
    public final SimPlayOption LJIIZILJ;
    public ManualResolution LJIJ;

    public PlayConfig() {
        this(null);
    }

    public final void setTag(String str) {
        this.LJFF = str;
    }

    public PlayConfig(Object obj) {
        boolean openSrForAllScene = PlayerSettingCenter.INSTANCE.getOpenSrForAllScene();
        InterfaceC20045313Om audioAddrUpdater = new InterfaceC20045313Om() { // from class: X.13QH
            @Override // X.InterfaceC20045313Om
            public final Object apply(Object obj2) {
                return obj2;
            }
        };
        SimPlayOption simPlayOption = C1653650t1c.LIZ("PlayConfig-DEF");
        Intrinsics.checkNotNullParameter(audioAddrUpdater, "audioAddrUpdater");
        Intrinsics.checkNotNullParameter(simPlayOption, "simPlayOption");
        this.LIZ = true;
        this.LIZIZ = true;
        this.LIZJ = true;
        this.LIZLLL = true;
        this.LJ = openSrForAllScene;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = false;
        this.LJIIIIZZ = -1L;
        this.LJIIIZ = null;
        this.LJIIJ = audioAddrUpdater;
        this.LJIIJJI = null;
        this.LJIIL = false;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = false;
        this.LJIILLIIL = null;
        this.LJIIZILJ = simPlayOption;
        this.LJIJ = null;
    }
}

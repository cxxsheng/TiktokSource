package com.ss.android.ugc.aweme.o.oseekbar.model;

import android.graphics.drawable.LayerDrawable;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.ranges.IntRange;

/* loaded from: classes28.dex */
public final class TotalSeekbarConfig {
    public final List<AbsSeekBarDrawer> LIZ;
    public Integer LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LJFF;
    public boolean LJI;
    public boolean LJII;
    public final boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final List<QIPresenter> LJIIJ;
    public final List<QUIModule> LJIIJJI;
    public boolean LJIIL;
    public IntRange LJIILIIL;
    public final boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public LayerDrawable LJIIZILJ;
    public SeekbarConfig LJIJ;
    public SeekbarConfig LJIJI;
    public SeekbarConfig LJIJJ;

    public final List<AbsSeekBarDrawer> getDrawers() {
        return this.LIZ;
    }

    public final SeekbarConfig getDefaultSeekbarStyle() {
        if (this.LJIJ == null) {
            Lazy lazy = OSeekbarConfigHolder.LIZ;
            this.LJIJ = new SeekbarConfig();
        }
        return this.LJIJ;
    }

    public final SeekbarConfig getActiveSeekbarStyle() {
        if (this.LIZLLL) {
            if (this.LJIJI == null) {
                this.LJIJI = OSeekbarConfigHolder.LIZIZ();
            }
            return this.LJIJI;
        }
        return null;
    }

    public final SeekbarConfig getDragSeekbarStyle() {
        if (this.LIZLLL) {
            if (this.LJIJJ == null) {
                this.LJIJJ = OSeekbarConfigHolder.LIZJ();
            }
            return this.LJIJJ;
        }
        return null;
    }

    public TotalSeekbarConfig() {
        Lazy lazy = OSeekbarConfigHolder.LIZ;
        this.LIZ = new ArrayList();
        this.LIZJ = true;
        this.LIZLLL = true;
        this.LJ = true;
        this.LJFF = 2000L;
        this.LJI = true;
        this.LJIIIIZZ = true;
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = new ArrayList();
        this.LJIILJJIL = true;
        this.LJIILL = true;
    }

    public final void setEnable(boolean z) {
        this.LJI = z;
    }

    public final void setEnableRange(IntRange intRange) {
        this.LJIILIIL = intRange;
    }

    public final void setEnableTimeOut(boolean z) {
        this.LJ = z;
    }

    public final void setResumePlayAfterDrag(boolean z) {
        this.LJIIIZ = z;
    }
}

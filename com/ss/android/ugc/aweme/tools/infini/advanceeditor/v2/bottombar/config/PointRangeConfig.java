package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.config;

import X.C1183304dI;
import X.C722920SHf;
import X.C724500SNh;
import Y.AObjectS287S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PointRangeConfig extends AbsBottomBarItemConfig {
    public final ObjectContainer n;
    public final LifecycleOwner o;
    public final Lazy p;
    public final AObjectS287S0100000_17 q;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "卡点区间";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825c9;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "卡点区间";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.POINT_RANGE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIIZ() {
        if (Boolean.parseBoolean(C722920SHf.LJIIJ(LJFF().f40()).getExtra("stick_point_on_off_key"))) {
            return 2;
        }
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        if (LJFF().o81() != 1) {
            return false;
        }
        if (EnableEditKitAudio.LIZ() && LJFF().f40().getMainTrack().LJJLIIJ().size() <= 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void LJI() {
        LJFF().Sf1().observe(this.o, this.q);
        C722920SHf.LIZIZ(LJFF().f40(), "main_track_slot_delete_event").observe(this.o, new C1183304dI(new ALambdaS901S0100000_17(this, 287)));
        C722920SHf.LIZIZ(LJFF().f40(), "main_track_slot_add_event").observe(this.o, new C1183304dI(new ALambdaS901S0100000_17(this, 288)));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) throws Exception {
        LIZJ().fB0().LIZIZ((C724500SNh) this.p.getValue());
        BottomBarMobHelper.LJ(LIZLLL());
    }

    public PointRangeConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.n = diContainer;
        this.o = lifecycleOwner;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(232));
        this.q = new AObjectS287S0100000_17(this, 61);
    }
}

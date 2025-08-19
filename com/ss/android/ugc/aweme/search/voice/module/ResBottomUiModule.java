package com.ss.android.ugc.aweme.search.voice.module;

import X.AbstractC1172890gWC;
import X.C1172820gW5;
import X.C1172950gWI;
import X.C1172980gWL;
import X.C511060JuH;
import X.InterfaceC1172770gW0;
import X.InterfaceC1172940gWH;
import X.InterfaceC873680Y9b;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.model.SearchScrollerViewModel;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCommand;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCommandManager;
import com.ss.android.ugc.aweme.search.voice.component.VosComponentImpl;
import com.ss.android.ugc.aweme.search.voice.constant.VosSignalEnum;
import com.ss.android.ugc.aweme.search.voice.entrance.ImageTextEntrance;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class ResBottomUiModule extends AbstractC1172890gWC {
    public final String LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final C1172950gWI LJJ;
    public boolean LJJI;
    public final Lazy LJJIFFI;
    public final Lazy LJJII;

    @Override // X.AbstractC1172890gWC
    public final String LJFF() {
        return this.LJIJJLI;
    }

    @Override // X.AbstractC1172890gWC
    public final String LJI() {
        return this.LJIJI;
    }

    @Override // X.AbstractC1172890gWC
    public final String LJIIIIZZ() {
        return this.LJIL;
    }

    @Override // X.AbstractC1172890gWC
    public final String LJIIJ() {
        return this.LJIJJ;
    }

    @Override // X.AbstractC1172890gWC
    public final InterfaceC1172770gW0 LJ() {
        return (ImageTextEntrance) this.LJJIFFI.getValue();
    }

    @Override // X.AbstractC1172890gWC
    public final InterfaceC1172940gWH LJII() {
        return (InterfaceC1172940gWH) this.LJJII.getValue();
    }

    @Override // X.AbstractC1172890gWC
    public final void LIZ() {
        super.LIZ();
        Lazy lazy = SearchMediaCommandManager.LIZ;
        SearchMediaCommandManager.LIZ("vos_panel_showing", SearchMediaCommand.PLAY.getValue());
    }

    @Override // X.AbstractC1172890gWC
    public final void LJIJI() {
        if (Intrinsics.areEqual(LJIIJJI().F.getValue(), Boolean.TRUE)) {
            this.LJJI = ((VosComponentImpl) this.LIZ).AD();
        }
        super.LJIJI();
    }

    @Override // X.AbstractC1172890gWC
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        if (Intrinsics.areEqual(LJIIJJI().F.getValue(), Boolean.TRUE) && this.LJJI) {
            ((VosComponentImpl) this.LIZ).LJJIFFI(false);
        } else {
            this.LJJ.LJI = 0;
        }
    }

    @Override // X.AbstractC1172890gWC
    public final void LJIIL() {
        super.LJIIL();
        ((SearchScrollerViewModel) ViewModelProviders.of(this.LIZ.a.LIZ).get(SearchScrollerViewModel.class)).Yk1().observe(this.LIZ.a.LIZIZ, new C511060JuH(new ALambdaS910S0100000_26(this, 652)));
        LJIIJJI().F.observe(this.LIZ.a.LIZIZ, new C511060JuH(new ALambdaS910S0100000_26(this, 653)));
        LJIIJJI().E.observe(this.LIZ.a.LIZIZ, new C511060JuH(new ALambdaS910S0100000_26(this, 654)));
    }

    @Override // X.AbstractC1172890gWC
    public final void LJIILL(VosSignalEnum signal) {
        InterfaceC873680Y9b interfaceC873680Y9b;
        Intrinsics.checkNotNullParameter(signal, "signal");
        int i = C1172980gWL.LIZ[signal.ordinal()];
        if (i != 1) {
            if (i == 2 && !((VosComponentImpl) this.LIZ).zR()) {
                SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
                SearchMediaCenter.LJIIZILJ();
            }
        } else {
            SearchMediaCenter searchMediaCenter2 = SearchMediaCenter.LIZ;
            WeakReference<InterfaceC873680Y9b> weakReference = SearchMediaCenter.LIZIZ;
            if (weakReference != null && (interfaceC873680Y9b = weakReference.get()) != null) {
                interfaceC873680Y9b.LJIIIZ();
            }
        }
        super.LJIILL(signal);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResBottomUiModule(VosComponentImpl component) {
        super(component);
        Intrinsics.checkNotNullParameter(component, "component");
        this.LJIJI = "ResBottomUiModule";
        this.LJIJJ = "search_res_bottom";
        this.LJIJJLI = "a1128.b9768.c17114.d0";
        this.LJIL = "a1128.b9768.c41820.d0";
        this.LJJ = new C1172950gWI(component, component.a.LIZ);
        this.LJJI = true;
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1082));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1083));
    }

    @Override // X.AbstractC1172890gWC
    public final void LJIILLIIL(int i, int i2) {
        if (!this.LJIIL) {
            return;
        }
        if (i == 0) {
            ((VosComponentImpl) this.LIZ).LJJIFFI(false);
        } else {
            ((VosComponentImpl) this.LIZ).LJIL(false);
        }
    }

    @Override // X.AbstractC1172890gWC
    public final void LJIJJ(String str, boolean z) {
        Lazy lazy = SearchMediaCommandManager.LIZ;
        SearchMediaCommandManager.LIZ("vos_panel_showing", SearchMediaCommand.PAUSE.getValue());
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            C1172820gW5 c1172820gW5 = LJIIJJI().l;
            if (c1172820gW5 != null) {
                str = c1172820gW5.LJ;
            } else {
                str = null;
            }
        }
        super.LJIJJ(str, z);
    }
}

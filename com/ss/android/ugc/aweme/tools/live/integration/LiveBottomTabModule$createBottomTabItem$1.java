package com.ss.android.ugc.aweme.tools.live.integration;

import X.C2317371Fga;
import X.C686190Qp4;
import X.C687410Qr2;
import X.InterfaceC2322251FoS;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LiveBottomTabModule$createBottomTabItem$1 implements TabItemListener {
    @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
    public boolean blockSelected() {
        if (C2317371Fga.LJIIZILJ.disableLivePodcastApi() && !C2317371Fga.LJIIZILJ.hasPluginInstalled()) {
            C2317371Fga.LJIIZILJ.LIZLLL(new InterfaceC2322251FoS() { // from class: X.0Qsj
                @Override // X.InterfaceC2322251FoS
                public final void LIZ() {
                }

                @Override // X.InterfaceC2322251FoS
                public final void LIZIZ() {
                    throw null;
                }
            });
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
    public final boolean LIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        throw null;
    }

    @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
    public final boolean LIZIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        throw null;
    }
}

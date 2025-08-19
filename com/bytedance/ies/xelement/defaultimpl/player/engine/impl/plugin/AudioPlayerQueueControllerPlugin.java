package com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin;

import X.AbstractC2200471AxW;
import X.C2200371AxM;
import X.C2200481AxX;
import X.C2200511Axa;
import X.C2349611GrU;
import X.InterfaceC2200311AxG;
import X.InterfaceC2200331AxI;
import X.InterfaceC2200461AxV;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2200561Axf;
import X.InterfaceC2349761Grj;
import X.InterfaceC2349811Gro;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.common.ITransformer;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AudioPlayerQueueControllerPlugin extends AbstractC2200471AxW implements InterfaceC2200311AxG, InterfaceC2349811Gro {
    public ITransformer<InterfaceC2200501AxZ, C2349611GrU> b = new C2200511Axa();

    @Override // X.InterfaceC2349911Gry
    public final void onDetach() {
        InterfaceC2200561Axf interfaceC2200561Axf;
        this.b = null;
        C2200481AxX c2200481AxX = this.a;
        if (c2200481AxX != null && (interfaceC2200561Axf = c2200481AxX.LIZJ) != null) {
            interfaceC2200561Axf.LJIIIZ(this);
        }
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349921Grz
    public final void onCompletion() {
        PlayMode playMode;
        InterfaceC2200461AxV interfaceC2200461AxV;
        InterfaceC2200461AxV interfaceC2200461AxV2;
        InterfaceC2200461AxV interfaceC2200461AxV3;
        InterfaceC2200461AxV interfaceC2200461AxV4;
        C2200481AxX c2200481AxX = this.a;
        InterfaceC2200501AxZ current = null;
        if (c2200481AxX != null && (interfaceC2200461AxV4 = c2200481AxX.LJFF) != null) {
            playMode = interfaceC2200461AxV4.getPlayMode();
        } else {
            playMode = null;
        }
        if (playMode == PlayMode.SINGLE_LOOP) {
            C2200481AxX c2200481AxX2 = this.a;
            if (c2200481AxX2 != null && (interfaceC2200461AxV2 = c2200481AxX2.LJFF) != null && interfaceC2200461AxV2.LJIIL()) {
                C2200481AxX c2200481AxX3 = this.a;
                if (c2200481AxX3 != null && (interfaceC2200461AxV3 = c2200481AxX3.LJFF) != null) {
                    current = interfaceC2200461AxV3.getCurrent();
                }
                LJIIZILJ(current, new C2200371AxM("FROM_AUTO_SINGLE_LOOP"));
                return;
            }
            return;
        }
        C2200481AxX c2200481AxX4 = this.a;
        if (c2200481AxX4 == null || (interfaceC2200461AxV = c2200481AxX4.LJFF) == null || !interfaceC2200461AxV.LJIILL()) {
            return;
        }
        LJII(new C2200371AxM("FROM_AUTO_PLAY_NEXT"));
    }

    @Override // X.InterfaceC2349811Gro
    public final PlayMode LJIIIIZZ(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        return playMode;
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349861Grt
    public final void LJI(InterfaceC2200501AxZ interfaceC2200501AxZ) {
        ITransformer<InterfaceC2200501AxZ, C2349611GrU> iTransformer = this.b;
        if (iTransformer != null) {
            iTransformer.transformAsync(interfaceC2200501AxZ, new ALambdaS930S0100000_46(this, 69));
        }
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349911Gry
    public final void LJIILLIIL(C2200481AxX attachInfo) {
        Intrinsics.checkNotNullParameter(attachInfo, "attachInfo");
        this.a = attachInfo;
        InterfaceC2200561Axf interfaceC2200561Axf = attachInfo.LIZJ;
        if (interfaceC2200561Axf != null) {
            interfaceC2200561Axf.LJIJI(this);
        }
    }

    @Override // X.InterfaceC2349811Gro
    public final InterfaceC2349761Grj LIZ(InterfaceC2349761Grj interfaceC2349761Grj) {
        InterfaceC2200331AxI interfaceC2200331AxI;
        C2200481AxX c2200481AxX = this.a;
        if (c2200481AxX != null && (interfaceC2200331AxI = c2200481AxX.LJ) != null) {
            interfaceC2200331AxI.LIZIZ(new C2200371AxM("STOP_FROM_PLAYLIST_CHANGED"));
        }
        return interfaceC2349761Grj;
    }

    @Override // X.InterfaceC2200311AxG
    public final void LJII(C2200371AxM c2200371AxM) {
        InterfaceC2200501AxZ next;
        InterfaceC2200461AxV interfaceC2200461AxV;
        C2200481AxX c2200481AxX = this.a;
        if (c2200481AxX != null && (interfaceC2200461AxV = c2200481AxX.LJFF) != null) {
            next = interfaceC2200461AxV.getNext();
        } else {
            next = null;
        }
        LJIIZILJ(next, c2200371AxM);
    }

    @Override // X.InterfaceC2200311AxG
    public final void LJIL(C2200371AxM c2200371AxM) {
        InterfaceC2200501AxZ interfaceC2200501AxZLJIJJLI;
        InterfaceC2200461AxV interfaceC2200461AxV;
        C2200481AxX c2200481AxX = this.a;
        if (c2200481AxX != null && (interfaceC2200461AxV = c2200481AxX.LJFF) != null) {
            interfaceC2200501AxZLJIJJLI = interfaceC2200461AxV.LJIJJLI();
        } else {
            interfaceC2200501AxZLJIJJLI = null;
        }
        LJIIZILJ(interfaceC2200501AxZLJIJJLI, c2200371AxM);
    }

    @Override // X.InterfaceC2349811Gro
    public final InterfaceC2200501AxZ LJIILL(InterfaceC2200501AxZ interfaceC2200501AxZ, C2200371AxM c2200371AxM) {
        InterfaceC2200331AxI interfaceC2200331AxI;
        C2200481AxX c2200481AxX = this.a;
        if (c2200481AxX != null && (interfaceC2200331AxI = c2200481AxX.LJ) != null) {
            if (c2200371AxM == null) {
                c2200371AxM = new C2200371AxM("STOP_FROM_DATA_SOURCE_CHANGED");
            }
            interfaceC2200331AxI.LIZIZ(c2200371AxM);
        }
        return interfaceC2200501AxZ;
    }

    public final void LJIIZILJ(InterfaceC2200501AxZ interfaceC2200501AxZ, C2200371AxM c2200371AxM) {
        InterfaceC2200331AxI interfaceC2200331AxI;
        InterfaceC2200461AxV interfaceC2200461AxV;
        C2200481AxX c2200481AxX = this.a;
        if (c2200481AxX != null && (interfaceC2200461AxV = c2200481AxX.LJFF) != null) {
            interfaceC2200461AxV.LJIILLIIL(interfaceC2200501AxZ, c2200371AxM);
        }
        C2200481AxX c2200481AxX2 = this.a;
        if (c2200481AxX2 != null && (interfaceC2200331AxI = c2200481AxX2.LJ) != null) {
            interfaceC2200331AxI.LJFF(c2200371AxM);
        }
    }
}

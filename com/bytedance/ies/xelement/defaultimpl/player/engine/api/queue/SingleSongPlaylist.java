package com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue;

import X.InterfaceC2200501AxZ;
import X.InterfaceC2349761Grj;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;

/* loaded from: classes48.dex */
public final class SingleSongPlaylist implements InterfaceC2349761Grj {
    public final InterfaceC2200501AxZ LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 179));
    public int LIZJ;

    @Override // X.InterfaceC2349761Grj
    public final int getCurrentIndex() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2349761Grj
    public final List<InterfaceC2200501AxZ> LIZIZ() {
        return (List) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC2349761Grj
    public final String getId() {
        String id;
        InterfaceC2200501AxZ interfaceC2200501AxZ = this.LIZ;
        if (interfaceC2200501AxZ == null || (id = interfaceC2200501AxZ.getId()) == null) {
            return "";
        }
        return id;
    }

    @Override // X.InterfaceC2349761Grj
    public final void LIZ(int i) {
        this.LIZJ = i;
    }

    public SingleSongPlaylist(InterfaceC2200501AxZ interfaceC2200501AxZ) {
        this.LIZ = interfaceC2200501AxZ;
    }
}

package com.ss.android.ugc.aweme.tools.infini.subtitle.ui;

import X.C513040JxT;
import X.C715290Ruu;
import X.InterfaceC717640Ryh;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniSubtitleViewComponent$subtitlePlayStatusApi$2$1 implements InterfaceC717640Ryh {
    public InfiniWindowsPreviewApi.LoopMode LIZ;
    public final /* synthetic */ InfiniSubtitleViewComponent LIZIZ;

    @Override // X.InterfaceC717640Ryh
    public final void LIZJ() {
        this.LIZIZ.z0().LJIIIZ();
    }

    @Override // X.InterfaceC717640Ryh
    public final boolean LIZLLL() {
        return this.LIZIZ.z0().LJFF();
    }

    @Override // X.InterfaceC717640Ryh
    public final void LLIL() {
        this.LIZIZ.z0().LJII();
    }

    @Override // X.InterfaceC717640Ryh
    public final int LLLLZLLIL() {
        return this.LIZIZ.z0().LIZIZ();
    }

    @Override // X.InterfaceC717640Ryh
    public final int duration() {
        return this.LIZIZ.z0().LIZJ();
    }

    @Override // X.InterfaceC717640Ryh
    public final boolean isPlaying() {
        return this.LIZIZ.z0().LJI();
    }

    @Override // X.InterfaceC717640Ryh
    public final void pause() {
        this.LIZIZ.z0().LIZLLL().jy().getEditor().pause();
    }

    @Override // X.InterfaceC717640Ryh
    public final void play() {
        this.LIZIZ.z0().LIZLLL().jy().getEditor().LIZ(100);
    }

    @Override // X.InterfaceC717640Ryh
    public final void LIZIZ(C715290Ruu op) {
        Intrinsics.checkNotNullParameter(op, "op");
        this.LIZIZ.z0().LJIIIIZZ(op);
    }

    public InfiniSubtitleViewComponent$subtitlePlayStatusApi$2$1(InfiniSubtitleViewComponent infiniSubtitleViewComponent) {
        this.LIZIZ = infiniSubtitleViewComponent;
        infiniSubtitleViewComponent.A0().Nm().observe(infiniSubtitleViewComponent, new C513040JxT(new ALambdaS901S0100000_17(this, 670)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC717640Ryh
    public final void LJIIL(boolean z) {
        InfiniWindowsPreviewApi.LoopMode loopMode = this.LIZ;
        if (z) {
            InfiniWindowsPreviewApi.LoopMode loopMode2 = null;
            if (loopMode != null) {
                this.LIZIZ.A0().Mc0(loopMode, "subtitle");
                this.LIZ = null;
                return;
            } else {
                Pair pair = (Pair) this.LIZIZ.A0().Nm().getValue();
                if (pair != null) {
                    loopMode2 = (InfiniWindowsPreviewApi.LoopMode) pair.getFirst();
                }
                this.LIZ = loopMode2;
                return;
            }
        }
        this.LIZ = this.LIZIZ.A0().Mc0(InfiniWindowsPreviewApi.LoopMode.LOOP_NONE_AND_PLAY_ONCE, "subtitlePanel");
    }

    @Override // X.InterfaceC717640Ryh
    public final void LIZ(long j, long j2) {
        INLEPlayer iNLEPlayerLIZLLL;
        InfiniMultiNLEHelper infiniMultiNLEHelperLJIL = this.LIZIZ.z0().LJ().x0().LJIL();
        if (infiniMultiNLEHelperLJIL != null && (iNLEPlayerLIZLLL = infiniMultiNLEHelperLJIL.LIZLLL()) != null) {
            iNLEPlayerLIZLLL.J0(j, j2);
        }
    }
}

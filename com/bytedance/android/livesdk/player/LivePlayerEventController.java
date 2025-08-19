package com.bytedance.android.livesdk.player;

import X.C0ZVB;
import X.C0ZYD;
import X.InterfaceC905580ZXt;
import android.hardware.HardwareBuffer;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.util.Iterator;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayerEventController implements C0ZVB, InterfaceC905580ZXt {
    public final ConcurrentSkipListSet<C0ZYD> a = new ConcurrentSkipListSet<>();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(520));

    @Override // X.InterfaceC905580ZXt
    public final void LIZ() {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.LIZ();
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final void LJ() {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.LJ();
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final void LJFF() {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.LJFF();
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final void LJII() {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.LJII();
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final void onFirstFrame() {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.onFirstFrame();
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final String onMuteIssueWarning() {
        Iterator<C0ZYD> it = this.a.iterator();
        String strOnMuteIssueWarning = null;
        while (it.hasNext()) {
            strOnMuteIssueWarning = it.next().a.onMuteIssueWarning();
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strOnMuteIssueWarning)) {
                break;
            }
        }
        return strOnMuteIssueWarning;
    }

    @Override // X.InterfaceC905580ZXt
    public final void onPlaying() {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.onPlaying();
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final void onPrepare() {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.onPrepare();
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final void onRelease() {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.onRelease();
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final void onStop() {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.onStop();
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final void LIZIZ(Pair<Integer, Integer> size) {
        Intrinsics.checkNotNullParameter(size, "size");
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.LIZIZ(size);
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final void LJIIJ(IRenderView iRenderView) {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.LJIIJ(iRenderView);
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final void onSei(String str) {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.onSei(str);
        }
    }

    @Override // X.InterfaceC905580ZXt
    public void onStallEvent(int i) {
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.onStallEvent(i);
        }
    }

    @Override // X.C0ZVB
    public final void addEventListener(InterfaceC905580ZXt listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((Boolean) this.b.getValue()).booleanValue()) {
            this.a.add(new C0ZYD(listener));
        }
    }

    @Override // X.InterfaceC905580ZXt
    public final void LIZJ(HardwareBuffer hardwareBuffer, int[] roi, int i) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        Intrinsics.checkNotNullParameter(roi, "roi");
        Iterator<C0ZYD> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a.LIZJ(hardwareBuffer, roi, i);
        }
    }
}

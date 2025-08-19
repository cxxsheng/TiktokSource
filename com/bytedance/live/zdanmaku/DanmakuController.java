package com.bytedance.live.zdanmaku;

import X.C1600910reY;
import X.C1601940rgD;
import X.C1602240rgh;
import X.InterfaceC1601310rfC;
import X.InterfaceC1601960rgF;
import X.InterfaceC1601970rgG;
import X.InterfaceC1602090rgS;
import com.GlobalProxyLancet;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.data.Danmaku;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DanmakuController<T extends Danmaku> implements InterfaceC1601970rgG<T> {
    public InterfaceC1602090rgS LIZ;
    public final TransmitHandler LIZIZ;
    public final Deque<Object> LIZJ;
    public final C1602240rgh LIZLLL;
    public final Deque<T> LJ;
    public final Function0<T> LJFF;
    public int LJI;
    public InterfaceC1601960rgF<T> LJII;
    public Function1<Object, RenderEntity> LJIIIIZZ;
    public boolean LJIIIZ;
    public final InterfaceC1601310rfC<T> LJIIJ;
    public final InterfaceC1601970rgG<T> LJIIJJI;

    @Override // X.InterfaceC1601970rgG
    public final void LJ(C1602240rgh c1602240rgh, float f, Function0 function0) {
        this.LJIIJJI.LJ(c1602240rgh, f, function0);
    }

    @Override // X.InterfaceC1601970rgG
    public final boolean LJFF() {
        return this.LJIIJJI.LJFF();
    }

    public final boolean LIZ() {
        if (this.LIZJ.isEmpty() && this.LIZLLL.isEmpty() && this.LJ.isEmpty() && !this.LJIIJJI.LJFF()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        while (((LinkedList) this.LJ).size() <= this.LJI && ((LinkedBlockingDeque) this.LIZJ).size() != 0) {
            Object danmakuData = ((LinkedBlockingDeque) this.LIZJ).removeFirst();
            Function1<Object, RenderEntity> function1 = this.LJIIIIZZ;
            if (function1 != null) {
                Intrinsics.checkExpressionValueIsNotNull(danmakuData, "danmakuData");
                RenderEntity renderEntityInvoke = function1.invoke(danmakuData);
                if (renderEntityInvoke != null) {
                    C1600910reY c1600910reYLIZ = this.LJIIJ.LIZ();
                    c1600910reYLIZ.LIZJ = renderEntityInvoke;
                    c1600910reYLIZ.LJFF(Danmaku.State.PREPARE);
                    ((LinkedList) this.LJ).add(c1600910reYLIZ);
                }
            }
        }
    }

    public DanmakuController(InterfaceC1601310rfC<T> interfaceC1601310rfC, InterfaceC1601970rgG<T> interfaceC1601970rgG) {
        this.LJIIJ = interfaceC1601310rfC;
        this.LJIIJJI = interfaceC1601970rgG;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DanmakuController_<init>_mainHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new LinkedBlockingDeque();
        this.LIZLLL = new C1602240rgh(new C1601940rgD(this), new LinkedList());
        this.LJ = new LinkedList();
        this.LJFF = new ALambdaS863S0100000_32(this, 379);
        this.LJI = 4;
    }
}

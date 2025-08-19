package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ETM;
import X.C0EUF;
import X.C0EUG;
import X.C0EUO;
import X.C0EUR;
import X.C0EUZ;
import X.C0EV2;
import X.C0EYJ;
import X.C0F8Z;
import X.C0FJY;
import X.C23614096z;
import X.C369360ETj;
import X.C369490ETw;
import X.C369500ETx;
import X.C369590EUg;
import X.InterfaceC369350ETi;
import X.InterfaceC369390ETm;
import X.InterfaceC369450ETs;
import X.InterfaceC388360F4l;
import Y.AObjectS17S0000000_8;
import Y.AObjectS490S0100000_8;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.helpers.StrokeDash;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes54.dex */
public abstract class BaseStrokeShape implements Shape, C0EUF {
    public RoundShape LJIIIZ;
    public C369500ETx LJIIJJI;
    public final List<C369360ETj> LIZ = new ArrayList();
    public final C0FJY LIZIZ = C0F8Z.LIZ();
    public final C0FJY LIZJ = C0F8Z.LIZ();
    public final C369590EUg LIZLLL = new C369590EUg();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 26));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(39));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 27));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 28));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new AObjectS490S0100000_8(this, 29));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(40));
    public final C23614096z LJIIL = new C23614096z();

    public abstract byte LJJ();

    public abstract byte LJJI();

    public abstract AnimatedNumber LJJIFFI();

    public abstract List<StrokeDash> LJJIIJ();

    public abstract float LJJIIJZLJL();

    public abstract AnimatedNumber LJJIIZ();

    public final float[] LIZLLL() {
        return (float[]) this.LJIIIIZZ.getValue();
    }

    public final InterfaceC369350ETi LJJII() {
        return (InterfaceC369350ETi) this.LJ.getValue();
    }

    public final InterfaceC369450ETs LJJIII() {
        return (InterfaceC369450ETs) this.LJFF.getValue();
    }

    @Override // io.github.alexzhirkevich.compottie.internal.shapes.Shape
    public final void LJ(String str, C0EUO c0euo) {
        C369500ETx c369500ETx;
        String name = getName();
        if (name != null) {
            if (c0euo != null) {
                c369500ETx = (C369500ETx) c0euo.LIZ(C0EUZ.LIZ(str, name), Reflection.getOrCreateKotlinClass(C369500ETx.class));
            } else {
                c369500ETx = null;
            }
            this.LJIIJJI = c369500ETx;
            if (c0euo != null) {
                c0euo.LIZ(C0EUZ.LIZ(str, name), Reflection.getOrCreateKotlinClass(C369490ETw.class));
            }
        }
    }

    @Override // X.C0EUG
    public final void setContents(List<? extends C0EUG> contentsBefore, List<? extends C0EUG> contentsAfter) {
        C369360ETj c369360ETj;
        Object obj;
        Intrinsics.checkNotNullParameter(contentsBefore, "contentsBefore");
        Intrinsics.checkNotNullParameter(contentsAfter, "contentsAfter");
        ArrayList arrayList = (ArrayList) contentsBefore;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            c369360ETj = null;
            if (i < size) {
                obj = arrayList.get(i);
                if (C0ETM.LIZ((C0EUG) obj)) {
                    break;
                } else {
                    i++;
                }
            } else {
                obj = null;
                break;
            }
        }
        TrimPathShape trimPathShape = (TrimPathShape) obj;
        int size2 = contentsAfter.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i2 = size2 - 1;
                C0EUG c0eug = contentsAfter.get(size2);
                if (C0ETM.LIZ(c0eug)) {
                    if (c369360ETj != null) {
                        ((ArrayList) this.LIZ).add(c369360ETj);
                    }
                    c369360ETj = new C369360ETj((TrimPathShape) c0eug);
                } else if (c0eug instanceof InterfaceC369390ETm) {
                    if (c369360ETj == null) {
                        c369360ETj = new C369360ETj(trimPathShape);
                    }
                    ((ArrayList) c369360ETj.LIZIZ).add(c0eug);
                } else if (c0eug instanceof RoundShape) {
                    this.LJIIIZ = (RoundShape) c0eug;
                }
                if (i2 < 0) {
                    break;
                } else {
                    size2 = i2;
                }
            }
            if (c369360ETj != null) {
                ((ArrayList) this.LIZ).add(c369360ETj);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0287  */
    @Override // X.C0EUF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIJJLI(X.InterfaceC388360F4l r20, float[] r21, float r22, X.C0EV2 r23) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.shapes.BaseStrokeShape.LJIJJLI(X.0F4l, float[], float, X.0EV2):void");
    }

    @Override // X.C0EUF
    public final void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        this.LIZJ.reset();
        ArrayList arrayList = (ArrayList) this.LIZ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((C369360ETj) arrayList.get(i)).LIZIZ;
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C0EYJ.LIZ(this.LIZJ, ((InterfaceC369390ETm) arrayList2.get(i2)).LIZJ(state), parentMatrix);
            }
        }
        C0EUR.LIZJ(outBounds, this.LIZJ.LJIIZILJ());
        C0EUR.LIZ(outBounds, LJJIIZ().LIZIZ(state).floatValue() + 1);
    }
}

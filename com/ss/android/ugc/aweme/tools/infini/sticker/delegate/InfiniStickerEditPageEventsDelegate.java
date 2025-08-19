package com.ss.android.ugc.aweme.tools.infini.sticker.delegate;

import X.C0S9R;
import X.C0SPT;
import X.C1FGI;
import X.InterfaceC680210QfQ;
import X.InterfaceC732710Shu;
import X.InterfaceC732900SiD;
import X.InterfaceC736620SoD;
import X.InterfaceC737490Spc;
import X.InterfaceC737610Spo;
import X.InterfaceC737880SqF;
import X.InterfaceC738070SqY;
import X.InterfaceC738250Sqq;
import X.InterfaceC740980SvF;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniStickerEditPageEventsDelegate implements InterfaceC680210QfQ, IEditPageEventsDelegate {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13474m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final InterfaceC740980SvF LIZIZ() {
        return (InterfaceC740980SvF) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final InterfaceC738250Sqq LIZJ() {
        return (InterfaceC738250Sqq) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final IEditDataDelegate LIZLLL() {
        return (IEditDataDelegate) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final C0S9R LJ() {
        return (C0S9R) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final InterfaceC736620SoD LJFF() {
        return (InterfaceC736620SoD) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final C1FGI LJI() {
        return (C1FGI) this.q.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final InterfaceC737610Spo LJII() {
        return (InterfaceC737610Spo) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final InterfaceC738070SqY LJIIIIZZ() {
        return (InterfaceC738070SqY) this.p.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final InterfaceC732710Shu LJIIIZ() {
        return (InterfaceC732710Shu) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final InterfaceC737490Spc LJIIJ() {
        return (InterfaceC737490Spc) this.o.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final IPreviewApiDelegate LJIIJJI() {
        return (IPreviewApiDelegate) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final InterfaceC737880SqF LJIIL() {
        return (InterfaceC737880SqF) this.f13474m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final InterfaceC732900SiD getEditor() {
        return (InterfaceC732900SiD) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate
    public final C0SPT getGestureService() {
        return (InfiniGestureServiceDelegate) this.e.getValue();
    }

    public InfiniStickerEditPageEventsDelegate(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 724));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 722));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 731));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 727));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 721));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 725));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 718));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 728));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 723));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 732));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
        this.f13474m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 729));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 726));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 730));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 719));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 733));
    }
}

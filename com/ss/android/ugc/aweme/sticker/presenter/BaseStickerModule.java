package com.ss.android.ugc.aweme.sticker.presenter;

import X.C0R8K;
import X.C0RBT;
import X.C0ROB;
import X.C0ROC;
import X.C0RSA;
import X.C700140RRp;
import X.C700180RRt;
import X.C700220RRx;
import X.HandlerC285110Azi;
import X.InterfaceC1826580xWX;
import X.InterfaceC699930RQu;
import X.InterfaceC700170RRs;
import Y.AComparatorS69S0000000_16;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public abstract class BaseStickerModule implements IStickerModule {
    public final LifecycleOwner a;
    public final InterfaceC699930RQu b;
    public final int c;
    public final boolean d;
    public volatile boolean e;
    public final List<InterfaceC700170RRs> f;
    public final List<StickerViewStateListener> g;
    public final List<InterfaceC1826580xWX> h;
    public final CopyOnWriteArrayList<C0ROB> i;
    public final Lazy j;
    public final Lazy k;
    public C0ROC l;

    /* renamed from: m, reason: collision with root package name */
    public final HandlerC285110Azi f12791m;

    public abstract C0RBT De();

    public C700220RRx LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final C0ROC A() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final HandlerC285110Azi C() {
        return this.f12791m;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public LifecycleOwner getLifecycleOwner() {
        return this.a;
    }

    public final void LIZLLL() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStickerModule#observerStickerSelectedStateChange1:isStickerHandlerLoaded:");
        sb.append(this.e);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (this.e) {
            return;
        }
        this.e = true;
        C0RSA c0rsa = new C0RSA() { // from class: X.0RRq
            @Override // X.C0RSA
            public final void LIZ(C700320RSh session) {
                String effectId;
                Intrinsics.checkNotNullParameter(session, "session");
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BaseStickerModule#onStickerCancel:listener:");
                sb2.append(this);
                sb2.append(";effectId:");
                Effect effect = session.LIZ;
                if (effect != null) {
                    effectId = effect.getEffectId();
                } else {
                    effectId = null;
                }
                sb2.append(effectId);
                interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                this.LIZ.LIZIZ(session);
            }

            @Override // X.C0RSA
            public final void LIZIZ(C700330RSi session) {
                Intrinsics.checkNotNullParameter(session, "session");
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BaseStickerModule#onStickerChosen:listener:");
                sb2.append(this);
                sb2.append(";effectId:");
                sb2.append(session.LIZ.getEffectId());
                interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                this.LIZ.LIZIZ(session);
            }
        };
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BaseStickerModule#observerStickerSelectedStateChange2:listener:");
        sb2.append(c0rsa);
        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
        z().LJ(c0rsa);
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final void D(C0ROC stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        this.l = stickerView;
        stickerView.ES(new StickerViewStateListener() { // from class: X.0RRr
            @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
            public final void LJIILLIIL() {
                Iterator<StickerViewStateListener> it = this.a.g.iterator();
                while (it.hasNext()) {
                    it.next().LJIILLIIL();
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
            public final void LIZIZ(View stickerView2) {
                Intrinsics.checkNotNullParameter(stickerView2, "stickerView");
                Iterator<StickerViewStateListener> it = this.a.g.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(stickerView2);
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
            public final void LJI(StickerViewStateListener.AnimateState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                Iterator<StickerViewStateListener> it = this.a.g.iterator();
                while (it.hasNext()) {
                    it.next().LJI(state);
                }
            }

            @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
            public final void LJII(StickerViewStateListener.AnimateState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                Iterator<StickerViewStateListener> it = this.a.g.iterator();
                while (it.hasNext()) {
                    it.next().LJII(state);
                }
            }
        });
    }

    @Override // X.InterfaceC692400Qz5
    public final void c(InterfaceC700170RRs handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        LIZ(handler, false);
    }

    @Override // X.InterfaceC692400Qz5
    public final void LLLLLJLJLL(InterfaceC700170RRs handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!((ArrayList) this.f).remove(handler)) {
            ((C700180RRt) this.k.getValue()).LLLLLJLJLL(handler);
        }
    }

    public final void LIZIZ(C0R8K c0r8k) {
        ArrayList arrayList = new ArrayList();
        C700220RRx c700220RRxLIZJ = LIZJ();
        if (c700220RRxLIZJ != null) {
            arrayList.add(c700220RRxLIZJ);
        }
        arrayList.add(this.k.getValue());
        arrayList.addAll(this.f);
        arrayList.add(this.j.getValue());
        new C700140RRp(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS69S0000000_16(20)), 0, this.b).LIZ(c0r8k);
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final InterfaceC700170RRs findStickerHandler(Function1<? super InterfaceC700170RRs, Boolean> predicate) {
        InterfaceC700170RRs interfaceC700170RRs;
        Object next;
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator it = ((ArrayList) this.f).iterator();
        while (true) {
            interfaceC700170RRs = null;
            if (it.hasNext()) {
                next = it.next();
                if (predicate.invoke(next).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC700170RRs interfaceC700170RRs2 = (InterfaceC700170RRs) next;
        if (interfaceC700170RRs2 == null) {
            C700180RRt c700180RRt = (C700180RRt) this.k.getValue();
            c700180RRt.getClass();
            Iterator<InterfaceC700170RRs> it2 = c700180RRt.c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                InterfaceC700170RRs next2 = it2.next();
                if (predicate.invoke(next2).booleanValue()) {
                    interfaceC700170RRs = next2;
                    break;
                }
            }
            return interfaceC700170RRs;
        }
        return interfaceC700170RRs2;
    }

    public final void LIZ(InterfaceC700170RRs handler, boolean z) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (z) {
            if (!((ArrayList) this.f).contains(handler)) {
                ((ArrayList) this.f).add(handler);
            }
        } else {
            ((C700180RRt) this.k.getValue()).c(handler);
        }
        if ((handler instanceof StickerViewStateListener) && !((ArrayList) this.g).contains(handler)) {
            ((ArrayList) this.g).add(handler);
        }
        if ((handler instanceof InterfaceC1826580xWX) && !((ArrayList) this.h).contains(handler)) {
            ((ArrayList) this.h).add(handler);
        }
        if ((handler instanceof C0ROB) && !this.i.contains(handler)) {
            this.i.add(handler);
        }
    }

    public BaseStickerModule(LifecycleOwner lifecycleOwner, InterfaceC699930RQu interfaceC699930RQu, int i, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = interfaceC699930RQu;
        this.c = i;
        this.d = z;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new CopyOnWriteArrayList<>();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 841));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 840));
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(getLifecycleOwner());
        QmiHandler.setName2(handlerC285110Azi, "BaseStickerModule_<init>_safeHandler");
        this.f12791m = handlerC285110Azi;
    }
}

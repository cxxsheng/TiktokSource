package com.ss.android.ugc.gamora.recorder.panelrecord;

import X.AbstractC2274651Dts;
import X.C0R0T;
import X.C0R56;
import X.C0RBW;
import X.C0RHL;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C690790QwU;
import X.C704130Rcu;
import X.InterfaceC2311391FSs;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC685820QoT;
import X.InterfaceC687550QrG;
import X.InterfaceC688390Qsc;
import X.InterfaceC690730QwO;
import X.InterfaceC692890Qzs;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordOnStickerPanelComponent extends LogicComponent<InterfaceC688390Qsc> implements InterfaceC688390Qsc, InterfaceC680210QfQ, InterfaceC2311391FSs {

    /* renamed from: m, reason: collision with root package name */
    public static final C690790QwU f14016m;
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final RecordOnStickerPanelComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final Lazy h;
    public final CompositeDisposable i;
    public boolean j;
    public boolean k;
    public C0RHL l;

    @Override // X.InterfaceC688390Qsc
    public final void KU0() {
        this.j = true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.e.getValue(this, n[2]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.c.getValue(this, n[0]);
    }

    public final InterfaceC690730QwO t0() {
        return (InterfaceC690730QwO) this.f.getValue(this, n[3]);
    }

    @Override // X.InterfaceC2311391FSs
    public final void LLLLIL() {
        InterfaceC685820QoT interfaceC685820QoTHj1;
        x0();
        z0();
        InterfaceC690730QwO interfaceC690730QwOT0 = t0();
        if (interfaceC690730QwOT0 != null && (interfaceC685820QoTHj1 = interfaceC690730QwOT0.Hj1()) != null) {
            interfaceC685820QoTHj1.LIZIZ();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (!this.i.isDisposed()) {
            this.i.dispose();
        }
    }

    public final InterfaceC690730QwO s0() {
        if (t0() == null) {
            Intrinsics.areEqual(t0(), findReadyComponent(this, InterfaceC690730QwO.class));
        }
        return t0();
    }

    public final C0RHL u0() {
        if (this.l == null) {
            this.l = (C0RHL) findReadyComponent(this, C0RHL.class);
        }
        return (C0RHL) this.g.getValue(this, n[4]);
    }

    @Override // X.InterfaceC2311391FSs
    public final void T() {
        x0();
        ((InterfaceC692890Qzs) this.d.getValue(this, n[1])).Wj(false);
        getCameraApiComponent().gR(new C704130Rcu(true, false, false));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(C0RHL.class)) {
            whenReadyOrThrowInternal(this.a, C0RHL.class, new ALambdaS900S0100000_16(this, 1301));
        }
        if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1302));
        }
    }

    public final void x0() {
        ((ICaptureSessionProtoService) this.h.getValue()).getEffectController().LJJIJIIJIL(false);
        ((ICaptureSessionProtoService) this.h.getValue()).getEffectController().pauseEffectAudio(false);
        if (this.k) {
            getCameraApiComponent().l0().getMediaController().LJJIIJ();
            getShortVideoContext().b.q = true;
            this.k = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0QwU] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordOnStickerPanelComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordOnStickerPanelComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordOnStickerPanelComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordOnStickerPanelComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordOnStickerPanelComponent.class, "stickerApiComponent", "getStickerApiComponent()Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        f14016m = new Object() { // from class: X.0QwU
        };
    }

    @Override // X.InterfaceC2311391FSs
    public final void LLLFF() {
        ((ICaptureSessionProtoService) this.h.getValue()).getEffectController().LJJIJIIJIL(true);
        ((ICaptureSessionProtoService) this.h.getValue()).getEffectController().pauseEffectAudio(true);
        if (getShortVideoContext().b.q) {
            IMediaController.DefaultImpls.stopPrePlay$default(((ICaptureSessionProtoService) this.h.getValue()).getMediaController(), null, 1, null);
            this.k = getShortVideoContext().b.q;
            getShortVideoContext().b.q = false;
        }
        getCameraApiComponent().gR(new C704130Rcu(false, false, false));
        InterfaceC690730QwO interfaceC690730QwOT0 = t0();
        if (interfaceC690730QwOT0 != null) {
            interfaceC690730QwOT0.Tv0(false);
        }
        InterfaceC690730QwO interfaceC690730QwOT02 = t0();
        if (interfaceC690730QwOT02 != null) {
            interfaceC690730QwOT02.Qb(false);
        }
        ((InterfaceC692890Qzs) this.d.getValue(this, n[1])).Wj(true);
    }

    public final void z0() {
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0RBW c0rbw = (C0RBW) ((InterfaceC419010GOi) objLJII).B41(C0RBW.class);
        if (c0rbw == null || !c0rbw.p10("sticker panel")) {
            getCameraApiComponent().gR(new C704130Rcu(true, false, false));
        }
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) this.d.getValue(this, n[1]);
        interfaceC692890Qzs.E20(new C0R0T(1, 0, "prop_panel", "", false));
        if (getShortVideoContext().x2 != 2 && getShortVideoContext().x2 != 26 && getShortVideoContext().x2 != 27) {
            C0R56 c0r56 = new C0R56(getCameraApiComponent().getSpeed());
            c0r56.LIZLLL.putString("record_location", "prop_panel");
            interfaceC692890Qzs.Bl(c0r56);
        }
        interfaceC692890Qzs.Wj(false);
        InterfaceC690730QwO interfaceC690730QwOT0 = t0();
        if (interfaceC690730QwOT0 != null) {
            interfaceC690730QwOT0.Tv0(true);
            interfaceC690730QwOT0.Pi(1);
            interfaceC690730QwOT0.eD(true);
            int i = getShortVideoContext().x2;
            if (i != 2 && i != 26 && i != 27) {
                interfaceC690730QwOT0.fb();
            } else {
                interfaceC690730QwOT0.fa("prop_panel");
            }
        }
    }

    public RecordOnStickerPanelComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0RHL.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1253));
        this.i = new CompositeDisposable();
    }
}

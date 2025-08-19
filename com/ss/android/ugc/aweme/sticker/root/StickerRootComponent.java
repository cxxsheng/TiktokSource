package com.ss.android.ugc.aweme.sticker.root;

import X.C0R6N;
import X.C0R6O;
import X.C0R8K;
import X.C0RBT;
import X.C0RGB;
import X.C0RGI;
import X.C0RHL;
import X.C0RHM;
import X.C0RHN;
import X.C0RHO;
import X.C0RHY;
import X.C0ROC;
import X.C1339120kqJ;
import X.C431470GpC;
import X.C533890Kq0;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C700060RRh;
import X.HandlerC285110Azi;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC683220QkH;
import X.InterfaceC688580Qsv;
import X.InterfaceC688630Qt0;
import X.InterfaceC688670Qt4;
import X.InterfaceC691960QyN;
import X.InterfaceC696300RCv;
import X.InterfaceC697230RGk;
import X.InterfaceC699540RPh;
import X.InterfaceC700130RRo;
import X.InterfaceC700170RRs;
import X.InterfaceC706950RhS;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.recorder.sticker.core.StickerCoreApiExtensionsKt;
import com.bytedance.creativex.recorder.sticker.panel.RecordStickerPanelUiComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.effect.EnableRecordSlideComponentRefactor;
import com.ss.android.ugc.aweme.property.AutoTestImageEffectMock;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.panel.AwemeStickerPanelUiComponent;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.aweme.sticker.presenter.handler.FetchUserStickerHandler;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerComponentKt;
import com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipFetchStatus;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class StickerRootComponent extends LogicComponent<InterfaceC688630Qt0> implements InterfaceC688630Qt0, IStickerModule, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] x;
    public final ObjectContainer a;
    public final StickerRootComponent b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C431470GpC<Boolean> i;
    public final C694510R5y<String> j;
    public final C694510R5y<C0R8K> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12806m;
    public final Lazy n;
    public final C694510R5y<Boolean> o;
    public final C694510R5y<Boolean> p;
    public final C694510R5y<Boolean> q;
    public final C694510R5y<C0RGI> r;
    public final C694510R5y<C0RGB> s;

    /* renamed from: t, reason: collision with root package name */
    public final C694510R5y<Effect> f12807t;
    public final MutableLiveData<Effect> u;
    public final C694510R5y<Unit> v;
    public final C692300Qyv<SlipBottomStatus> w;

    @Override // X.InterfaceC688630Qt0
    public final C431470GpC Eb() {
        return this.i;
    }

    @Override // X.InterfaceC688630Qt0
    public final C694510R5y Hd() {
        return this.j;
    }

    @Override // X.InterfaceC688630Qt0
    public final C694510R5y Kf() {
        return this.o;
    }

    @Override // X.InterfaceC688630Qt0
    public final C692300Qyv LLLLZLLLI() {
        return this.w;
    }

    @Override // X.InterfaceC688630Qt0
    public final C694510R5y O8() {
        return this.s;
    }

    @Override // X.InterfaceC688630Qt0
    public final C694510R5y U7() {
        return this.p;
    }

    @Override // X.InterfaceC688630Qt0
    public final C694510R5y U80() {
        return this.r;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC688630Qt0
    public final C694510R5y i8() {
        return this.f12807t;
    }

    @Override // X.InterfaceC688630Qt0
    public final C694510R5y kd() {
        return this.v;
    }

    @Override // X.InterfaceC688630Qt0
    public final C694510R5y n3() {
        return this.q;
    }

    @Override // X.InterfaceC688630Qt0
    public final C694510R5y uh() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final C0ROC A() {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            return interfaceC697230RGkU0.A();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final InterfaceC700130RRo B() {
        s0();
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        Intrinsics.checkNotNull(interfaceC697230RGkU0);
        return interfaceC697230RGkU0.B();
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final HandlerC285110Azi C() {
        s0();
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        Intrinsics.checkNotNull(interfaceC697230RGkU0);
        return interfaceC697230RGkU0.C();
    }

    @Override // X.InterfaceC688630Qt0
    public final void C3() {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            c0rhlT0.C3();
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void Dc() {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            c0rhlT0.Dc();
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final C0RBT De() {
        s0();
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        Intrinsics.checkNotNull(interfaceC697230RGkU0);
        return interfaceC697230RGkU0.De();
    }

    @Override // X.InterfaceC688630Qt0
    public final void Dg() {
        InterfaceC699540RPh interfaceC699540RPhZd0;
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null && (interfaceC699540RPhZd0 = c0rhlT0.zd0()) != null) {
            interfaceC699540RPhZd0.Dg();
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void Ii() {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            c0rhlT0.Ii();
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final Observable<Pair<Effect, C533890Kq0>> J5() {
        s0();
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        Intrinsics.checkNotNull(interfaceC697230RGkU0);
        return interfaceC697230RGkU0.J5();
    }

    @Override // X.InterfaceC688630Qt0
    public final InterfaceC696300RCv K6() {
        return (InterfaceC696300RCv) this.f12806m.getValue();
    }

    @Override // X.InterfaceC688630Qt0
    public final void M9() {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            c0rhlT0.M9();
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final boolean Ph1() {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            return SlideSlipBottomStickerComponentKt.LIZ(c0rhlT0);
        }
        return false;
    }

    @Override // X.InterfaceC688630Qt0
    public final void Ue() {
        InterfaceC699540RPh interfaceC699540RPhZd0;
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null && (interfaceC699540RPhZd0 = c0rhlT0.zd0()) != null) {
            interfaceC699540RPhZd0.Ue();
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final InterfaceC688670Qt4 Xb() {
        return (InterfaceC688670Qt4) this.n.getValue();
    }

    @Override // X.InterfaceC688630Qt0
    public final void Z6() {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            c0rhlT0.Z6();
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final boolean Zm0() {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            return C700060RRh.LJ(interfaceC697230RGkU0);
        }
        return false;
    }

    @Override // X.InterfaceC688630Qt0
    public final void d9() {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            interfaceC697230RGkU0.d9();
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final InterfaceC688580Qsv du0() {
        return (InterfaceC688580Qsv) this.l.getValue();
    }

    @Override // X.InterfaceC688630Qt0
    public final List<AVChallenge> dw() {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            return StickerCoreApiExtensionsKt.LIZ(interfaceC697230RGkU0);
        }
        return null;
    }

    @Override // X.InterfaceC688630Qt0
    public final Effect getCurrentEffect() {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            return C700060RRh.LIZLLL(interfaceC697230RGkU0);
        }
        return null;
    }

    @Override // X.InterfaceC688630Qt0
    public final FaceStickerBean getCurrentSticker() {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            return interfaceC697230RGkU0.getCurrentSticker();
        }
        return null;
    }

    @Override // X.InterfaceC688630Qt0
    public final void kh() {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            interfaceC697230RGkU0.kh();
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void p7() {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            interfaceC697230RGkU0.p7();
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final Effect qc() {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            return interfaceC697230RGkU0.qc();
        }
        return null;
    }

    public final C0RHL t0() {
        return (C0RHL) this.d.getValue(this, x[1]);
    }

    @Override // X.InterfaceC688630Qt0
    public final void te() {
        InterfaceC699540RPh interfaceC699540RPhZd0;
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null && (interfaceC699540RPhZd0 = c0rhlT0.zd0()) != null) {
            interfaceC699540RPhZd0.te();
        }
    }

    public final InterfaceC697230RGk u0() {
        return (InterfaceC697230RGk) this.c.getValue(this, x[0]);
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final InterfaceC691960QyN z() {
        s0();
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        Intrinsics.checkNotNull(interfaceC697230RGkU0);
        return interfaceC697230RGkU0.z();
    }

    @Override // X.InterfaceC688630Qt0
    public final String M0() {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 == null) {
            return null;
        }
        InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = interfaceC697230RGkU0.findStickerHandler(AFLambdaS371S0000000_16.get$arr$(11));
        if (!(interfaceC700170RRsFindStickerHandler instanceof FetchUserStickerHandler)) {
            interfaceC700170RRsFindStickerHandler = null;
        }
        FetchUserStickerHandler fetchUserStickerHandler = (FetchUserStickerHandler) interfaceC700170RRsFindStickerHandler;
        if (fetchUserStickerHandler == null) {
            return null;
        }
        return fetchUserStickerHandler.c;
    }

    @Override // X.InterfaceC688630Qt0
    public final void XH0() {
        RecordStickerPanelUiComponent recordStickerPanelUiComponent = (RecordStickerPanelUiComponent) getDiContainer().LJIILIIL(null, AwemeStickerPanelUiComponent.class);
        if (recordStickerPanelUiComponent != null) {
            recordStickerPanelUiComponent.XH0();
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void dH0() {
        C694510R5y<String> c694510R5yYG0;
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null && (c694510R5yYG0 = c0rhlT0.YG0()) != null) {
            c694510R5yYG0.LJI("click_record_album_view");
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void rg1() {
        C694510R5y<Boolean> c694510R5yFk0;
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null && (c694510R5yFk0 = c0rhlT0.fk0()) != null) {
            c694510R5yFk0.LJI(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final boolean x9() {
        C0RHO c0rho = (C0RHO) findReadyComponent(this, C0RHO.class);
        if (c0rho != null) {
            return c0rho.x9();
        }
        return false;
    }

    @Override // X.InterfaceC688630Qt0
    public final boolean H2() {
        if (EnableRecordSlideComponentRefactor.LIZ()) {
            C0RHN c0rhn = (C0RHN) findReadyComponent(this, C0RHN.class);
            if (c0rhn != null) {
                return c0rhn.H2();
            }
            return false;
        }
        C0RHM c0rhm = (C0RHM) findReadyComponent(this, C0RHM.class);
        if (c0rhm != null) {
            return c0rhm.H2();
        }
        return true;
    }

    @Override // X.InterfaceC688630Qt0
    public final boolean LJIILJJIL() {
        if (EnableRecordSlideComponentRefactor.LIZ()) {
            C0RHN c0rhn = (C0RHN) findReadyComponent(this, C0RHN.class);
            if (c0rhn == null) {
                return false;
            }
            return c0rhn.LJIILJJIL();
        }
        C0RHM c0rhm = (C0RHM) findReadyComponent(this, C0RHM.class);
        if (c0rhm == null) {
            return false;
        }
        return c0rhm.LJIILJJIL();
    }

    @Override // X.InterfaceC688630Qt0
    public final boolean Z() {
        if (EnableRecordSlideComponentRefactor.LIZ()) {
            C0RHN c0rhn = (C0RHN) findReadyComponent(this, C0RHN.class);
            if (c0rhn == null) {
                return false;
            }
            return c0rhn.Z();
        }
        C0RHM c0rhm = (C0RHM) findReadyComponent(this, C0RHM.class);
        if (c0rhm == null) {
            return false;
        }
        return c0rhm.Z();
    }

    @Override // X.InterfaceC688630Qt0
    public final boolean m2() {
        if (EnableRecordSlideComponentRefactor.LIZ()) {
            C0RHN c0rhn = (C0RHN) findReadyComponent(this, C0RHN.class);
            if (c0rhn == null) {
                return false;
            }
            return c0rhn.m2();
        }
        C0RHM c0rhm = (C0RHM) findReadyComponent(this, C0RHM.class);
        if (c0rhm == null) {
            return false;
        }
        return c0rhm.m2();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerRootComponent.class, "stickerCoreApi", "getStickerCoreApi()Lcom/bytedance/creativex/recorder/sticker/api/StickerCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StickerRootComponent.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StickerRootComponent.class, "slideSlipBottomStickerApi", "getSlideSlipBottomStickerApi()Lcom/ss/android/ugc/aweme/sticker/slideslip/SlideSlipBottomStickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StickerRootComponent.class, "recordSlideEffectApi", "getRecordSlideEffectApi()Lcom/ss/android/ugc/aweme/sticker/slideslip/refactor/RecordSlideEffectApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(StickerRootComponent.class, "multiSegmentPropApi", "getMultiSegmentPropApi()Lcom/ss/android/ugc/aweme/sticker/type/multisegment/MultiSegmentPropApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(StickerRootComponent.class, "stickerSupportApi", "getStickerSupportApi()Lcom/ss/android/ugc/gamora/recorder/sticker/support/StickerSupportApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(StickerRootComponent.class, "awemeStickerPanelUiComponent", "getAwemeStickerPanelUiComponent()Lcom/ss/android/ugc/aweme/sticker/panel/AwemeStickerPanelUiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC697230RGk.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC697230RGk.class, new ALambdaS900S0100000_16(this, 850));
        }
        if (this.a.LIZLLL(C0RHL.class)) {
            whenReadyOrThrowInternal(this.a, C0RHL.class, new ALambdaS900S0100000_16(this, 851));
        }
        if (this.a.LIZLLL(C0RHO.class)) {
            whenReadyOrThrowInternal(this.a, C0RHO.class, new ALambdaS900S0100000_16(this, 852));
        }
        if (this.a.LIZLLL(C0RHM.class)) {
            whenReadyOrThrowInternal(this.a, C0RHM.class, new ALambdaS900S0100000_16(this, 853));
        }
        if (this.a.LIZLLL(C0RHN.class)) {
            whenReadyOrThrowInternal(this.a, C0RHN.class, new ALambdaS900S0100000_16(this, 854));
        }
        AutoTestImageEffectMock.LIZ();
    }

    public final void s0() {
        if (u0() == null) {
            try {
                throw new IllegalStateException("StickerRootApi Ready but StickerCoreApi don't ready");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.roo.sti44", "ch", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = new StringBuilder();
                sb.append(th.getMessage());
                sb.append(" \n ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                sb.append(Unit.INSTANCE);
                ToolsLogUtil.e(c1339120kqJ, "StickerRootComponent", sb.toString());
            }
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void Ch(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            interfaceC697230RGkU0.Ch(effect);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void Dd(boolean z) {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            c0rhlT0.Dd(true);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void G9(boolean z) {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            c0rhlT0.G9(true);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void LLLLIIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            c0rhlT0.LLLLIIL(path);
        }
    }

    @Override // X.InterfaceC692400Qz5
    public final void LLLLLJLJLL(InterfaceC700170RRs handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            interfaceC697230RGkU0.LLLLLJLJLL(handler);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void Q9(boolean z) {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            interfaceC697230RGkU0.Q9(true);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void YD0(Effect effect) {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            C700060RRh.LJIIIIZZ(interfaceC697230RGkU0, null);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void b7(boolean z) {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            c0rhlT0.b7(z);
        }
    }

    @Override // X.InterfaceC692400Qz5
    public final void c(InterfaceC700170RRs handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            interfaceC697230RGkU0.c(handler);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void ga(int i) {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            c0rhlT0.ga(i);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final boolean graySticker(Effect effect) {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            return c0rhlT0.graySticker(effect);
        }
        return false;
    }

    @Override // X.InterfaceC688630Qt0
    public final void jV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            SlideSlipBottomStickerComponentKt.LIZIZ(interfaceC697230RGkU0, context);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void je(Effect effect) {
        C0RHL c0rhlT0 = t0();
        if (c0rhlT0 != null) {
            c0rhlT0.je(effect);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void nb(boolean z) {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            interfaceC697230RGkU0.nb(z);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void wB(Observable<PanelInfoModel> observable) {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            interfaceC697230RGkU0.Fw0(observable, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final InterfaceC700170RRs findStickerHandler(Function1<? super InterfaceC700170RRs, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            return interfaceC697230RGkU0.findStickerHandler(predicate);
        }
        return null;
    }

    @Override // X.InterfaceC688630Qt0
    public final void r3(String splitShootTabName) {
        Intrinsics.checkNotNullParameter(splitShootTabName, "splitShootTabName");
        C0RHO c0rho = (C0RHO) this.g.getValue(this, x[4]);
        if (c0rho != null) {
            c0rho.r3(splitShootTabName);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void A21(boolean z) {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = interfaceC697230RGkU0.findStickerHandler(AFLambdaS371S0000000_16.get$arr$(561));
            if (!(interfaceC700170RRsFindStickerHandler instanceof C0RHY)) {
                interfaceC700170RRsFindStickerHandler = null;
            }
            C0RHY c0rhy = (C0RHY) interfaceC700170RRsFindStickerHandler;
            if (c0rhy != null) {
                if (z) {
                    if (c0rhy.d == 1) {
                        c0rhy.b.start();
                        return;
                    }
                    return;
                }
                c0rhy.b.pause();
            }
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void Cv(C0R6O c0r6o) {
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = interfaceC697230RGkU0.findStickerHandler(AFLambdaS371S0000000_16.get$arr$(563));
            if (!(interfaceC700170RRsFindStickerHandler instanceof C0R6N)) {
                interfaceC700170RRsFindStickerHandler = null;
            }
            C0R6N c0r6n = (C0R6N) interfaceC700170RRsFindStickerHandler;
            if (c0r6n != null) {
                c0r6n.b.LIZLLL(c0r6o);
            }
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void LJLIIL(String str) {
        if (EnableRecordSlideComponentRefactor.LIZ()) {
            InterfaceC706950RhS interfaceC706950RhS = (InterfaceC706950RhS) findReadyComponent(this, InterfaceC706950RhS.class);
            if (interfaceC706950RhS != null) {
                interfaceC706950RhS.LJLIIL("left");
                return;
            }
            return;
        }
        C0RHM c0rhm = (C0RHM) findReadyComponent(this, C0RHM.class);
        if (c0rhm == null) {
            return;
        }
        c0rhm.LJLIIL("left");
    }

    @Override // X.InterfaceC688630Qt0
    public final void LLLLLLL(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (EnableRecordSlideComponentRefactor.LIZ()) {
            C0RHN c0rhn = (C0RHN) findReadyComponent(this, C0RHN.class);
            if (c0rhn != null) {
                c0rhn.LLLLLLL(enterMethod);
                return;
            }
            return;
        }
        C0RHM c0rhm = (C0RHM) findReadyComponent(this, C0RHM.class);
        if (c0rhm == null) {
            return;
        }
        c0rhm.LLLLLLL(enterMethod);
    }

    @Override // X.InterfaceC686280QpD
    public final void provideRotateViews(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (this.a.LIZLLL(C0RHM.class)) {
            whenReadyOrThrowInternal(this.a, C0RHM.class, new ALambdaS489S0200000_16(provider, this, 296));
        }
        if (this.a.LIZLLL(C0RHN.class)) {
            whenReadyOrThrowInternal(this.a, C0RHN.class, new ALambdaS489S0200000_16(provider, this, 297));
        }
    }

    public StickerRootComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC697230RGk.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0RHL.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0RHM.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0RHN.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0RHO.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC683220QkH.class);
        this.h = C680170QfM.LIZIZ(diContainer, AwemeStickerPanelUiComponent.class);
        this.i = new C431470GpC<>();
        this.j = new C694510R5y<>();
        this.k = new C694510R5y<>();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 845));
        this.f12806m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 846));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 847));
        this.o = new C694510R5y<>();
        this.p = new C694510R5y<>();
        this.q = new C694510R5y<>();
        this.r = new C694510R5y<>();
        this.s = new C694510R5y<>();
        this.f12807t = new C694510R5y<>();
        this.u = new MutableLiveData<>();
        this.v = new C694510R5y<>();
        this.w = new C692300Qyv<>(SlipBottomStatus.GONE);
    }

    @Override // X.InterfaceC688630Qt0
    public final void Jc(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        InterfaceC697230RGk interfaceC697230RGkU0 = u0();
        if (interfaceC697230RGkU0 != null) {
            interfaceC697230RGkU0.Jc(enterMethod, z);
        }
    }

    @Override // X.InterfaceC688630Qt0
    public final void PL(PresetResource presetResource, SlipBottomStatus willStatus, SlipEffect slipEffect, SlipFetchStatus fetchStatus, String enterMethod, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(willStatus, "willStatus");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(fetchStatus, "fetchStatus");
        if (EnableRecordSlideComponentRefactor.LIZ()) {
            C0RHN c0rhn = (C0RHN) this.f.getValue(this, x[3]);
            if (c0rhn != null) {
                c0rhn.Bd(willStatus, z, z2, z3, enterMethod, fetchStatus, slipEffect, presetResource, false);
                return;
            }
            return;
        }
        C0RHM c0rhm = (C0RHM) this.e.getValue(this, x[2]);
        if (c0rhm == null) {
            return;
        }
        c0rhm.Bd(willStatus, z, z2, z3, enterMethod, fetchStatus, slipEffect, presetResource, false);
    }
}

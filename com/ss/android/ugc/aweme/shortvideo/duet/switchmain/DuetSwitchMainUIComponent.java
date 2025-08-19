package com.ss.android.ugc.aweme.shortvideo.duet.switchmain;

import X.AbstractC2274651Dts;
import X.C0R9S;
import X.C1339120kqJ;
import X.C1G59;
import X.C2274291DtI;
import X.C676690QZk;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C691610Qxo;
import X.C691620Qxp;
import X.C692300Qyv;
import X.C695360R9f;
import X.C695370R9g;
import X.C701690RXo;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC685240QnX;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC690560Qw7;
import X.InterfaceC691590Qxm;
import X.InterfaceC692890Qzs;
import X.InterfaceC693610R2m;
import X.InterfaceC695430R9m;
import X.InterfaceC700340RSj;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS286S0100000_16;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.DuetSwitchMainContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioUtils;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.vivo.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class DuetSwitchMainUIComponent extends UISlotComponent<InterfaceC691590Qxm, C691620Qxp, C676690QZk, C691610Qxo> implements InterfaceC680210QfQ, InterfaceC691590Qxm {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C692300Qyv<Boolean> c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Lazy f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f12398m;
    public final C680160QfL n;
    public final CompositeDisposable o;
    public final Lazy p;
    public final C680160QfL q;
    public boolean r;
    public C695370R9g s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12399t;
    public AVMusic u;
    public AVMusic v;
    public final Function0<C676690QZk> w;
    public final Function0<C691610Qxo> x;
    public final Function0<C691620Qxp> y;

    @Override // X.InterfaceC691590Qxm
    public final C692300Qyv Ey() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C676690QZk> getDefaultStates() {
        return this.w;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C691610Qxo> getSceneActions() {
        return this.x;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<C691620Qxp> getSceneInstance() {
        return this.y;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.b.getValue(this, z[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.o.dispose();
    }

    public final InterfaceC690560Qw7 s0() {
        return (InterfaceC690560Qw7) this.e.getValue(this, z[2]);
    }

    public final InterfaceC688630Qt0 t0() {
        return (InterfaceC688630Qt0) this.j.getValue(this, z[6]);
    }

    public final boolean u0() {
        InterfaceC688630Qt0 interfaceC688630Qt0T0;
        if (!x0() || ((interfaceC688630Qt0T0 = t0()) != null && interfaceC688630Qt0T0.Ph1())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean x0() {
        InterfaceC688630Qt0 interfaceC688630Qt0T0;
        C692300Qyv c692300QyvRu0;
        Integer num;
        if (getShortVideoContext().LJLLLL()) {
            C680160QfL c680160QfL = this.l;
            KProperty<?>[] kPropertyArr = z;
            InterfaceC685240QnX interfaceC685240QnX = (InterfaceC685240QnX) c680160QfL.getValue(this, kPropertyArr[8]);
            if ((interfaceC685240QnX == null || (c692300QyvRu0 = interfaceC685240QnX.ru0()) == null || (num = (Integer) c692300QyvRu0.getValue()) == null || num.intValue() != 0) && (((interfaceC688630Qt0T0 = t0()) == null || !interfaceC688630Qt0T0.Zm0()) && !Intrinsics.areEqual(((InterfaceC692890Qzs) this.k.getValue(this, kPropertyArr[7])).nA().getValue(), Boolean.TRUE))) {
                return true;
            }
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "recordUiApiComponent", "getRecordUiApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "newBottomTabRootApi", "getNewBottomTabRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "recordPageApi", "getRecordPageApi()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "speedApi", "getSpeedApi()Lcom/ss/android/ugc/gamora/recorder/speed/SpeedApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "recordSettingApi", "getRecordSettingApi()Lcom/ss/android/ugc/gamora/recorder/setting/RecordSettingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "musicRootApi", "getMusicRootApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(DuetSwitchMainUIComponent.class, "recordRatioComponentV2", "getRecordRatioComponentV2()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl12);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.i;
        KProperty<?>[] kPropertyArr = z;
        ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[5])).RP().observe(this, new AObjectS286S0100000_16(this, 184));
        ((InterfaceC692890Qzs) this.k.getValue(this, kPropertyArr[7])).nA().observe(this, new AObjectS286S0100000_16(this, 185));
        whenReady(this, InterfaceC685240QnX.class, new ALambdaS900S0100000_16(this, 456));
        if (this.a.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 455));
        }
        ((InterfaceC684500QmL) this.d.getValue(this, kPropertyArr[1])).J40().observe(this, new AObjectS286S0100000_16(this, 186));
        Observable<SessionContextChangeEvent> observableObserveSessionContextChangeEvent = ((ICaptureSessionService) this.f.getValue()).observeSessionContextChangeEvent();
        final AFLambdaS371S0000000_16 aFLambdaS371S0000000_16 = AFLambdaS371S0000000_16.get$arr$(193);
        Disposable disposableSubscribe = observableObserveSessionContextChangeEvent.filter(new Predicate(aFLambdaS371S0000000_16) { // from class: X.0R9V
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS371S0000000_16, "function");
                this.a = aFLambdaS371S0000000_16;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 457), 23));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.o.add(disposableSubscribe);
        this.v = C701690RXo.LJ().LIZ;
    }

    @Override // X.InterfaceC691590Qxm
    public final void rb1(boolean z2) {
        String str;
        boolean zAreEqual;
        float ratio;
        boolean z3;
        C695360R9f c695360R9f;
        C695360R9f c695360R9fLIZ;
        C695360R9f c695360R9f2;
        C695360R9f c695360R9fLIZ2;
        InterfaceC700340RSj session;
        ICaptureSessionContext sessionContext;
        PreviewRatio previewRatio;
        DuetContext duetContext;
        C695360R9f c695360R9f3;
        C695360R9f c695360R9f4;
        if (z2) {
            z3 = this.f12399t;
            zAreEqual = Intrinsics.areEqual(getShortVideoContext().b.s.o, "horizontal");
            C695370R9g c695370R9g = this.s;
            if (zAreEqual) {
                c695360R9f3 = c695370R9g.LJ;
            } else {
                c695360R9f3 = c695370R9g.LIZJ;
            }
            c695360R9fLIZ = C695360R9f.LIZ(c695360R9f3, 0, 0, 27);
            C695370R9g c695370R9g2 = this.s;
            if (z3) {
                c695360R9f4 = c695370R9g2.LIZ;
            } else {
                c695360R9f4 = c695370R9g2.LIZJ;
            }
            c695360R9fLIZ2 = C695360R9f.LIZ(c695360R9f4, 0, 0, 27);
        } else {
            DuetSwitchMainContext duetSwitchMainContext = getShortVideoContext().p4;
            if (duetSwitchMainContext != null && (duetContext = duetSwitchMainContext.b) != null) {
                str = duetContext.o;
            } else {
                str = null;
            }
            zAreEqual = Intrinsics.areEqual(str, "horizontal");
            ICaptureSessionService iCaptureSessionService = (ICaptureSessionService) this.f.getValue();
            if (iCaptureSessionService != null && (session = iCaptureSessionService.getSession()) != null && (sessionContext = session.getSessionContext()) != null && (previewRatio = sessionContext.LJ) != null) {
                ratio = previewRatio.getRatio();
            } else {
                ratio = PreviewRatio.RATIO_9_TO_16.getRatio();
            }
            if (ratio == PreviewRatio.RATIO_3_TO_4.getRatio()) {
                z3 = true;
            } else {
                z3 = false;
            }
            C695370R9g c695370R9g3 = this.s;
            if (z3) {
                c695360R9f = c695370R9g3.LIZ;
            } else {
                c695360R9f = c695370R9g3.LIZJ;
            }
            c695360R9fLIZ = C695360R9f.LIZ(c695360R9f, 0, 0, 27);
            C695370R9g c695370R9g4 = this.s;
            if (zAreEqual) {
                c695360R9f2 = c695370R9g4.LJ;
            } else {
                c695360R9f2 = c695370R9g4.LIZJ;
            }
            c695360R9fLIZ2 = C695360R9f.LIZ(c695360R9f2, 0, 0, 27);
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toMain=");
        sb.append(z2);
        sb.append(", isMainCamera3To4=");
        sb.append(z3);
        sb.append(", isDuetLeftRightLayout=");
        sb.append(zAreEqual);
        C1G59.LJIILJJIL(c1339120kqJ, "DuetSwitchMain", StringBuilderCache.release(sb));
        RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) this.q.getValue(this, z[11]);
        if (recordRatioApiComponent != null) {
            recordRatioApiComponent.bb0(true);
        }
        InterfaceC695430R9m interfaceC695430R9m = (InterfaceC695430R9m) this.p.getValue();
        if (interfaceC695430R9m != null) {
            interfaceC695430R9m.show();
            interfaceC695430R9m.LJIILLIIL(true, new DuetSwitchMainUIComponent$switchWithBlur$1$1(this), c695360R9fLIZ, c695360R9fLIZ2, AFLambdaS371S0000000_16.get$arr$(195), new ALambdaS86S0110000_16(this, z2, 14));
        } else {
            z0(z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z0(boolean r24) {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.duet.switchmain.DuetSwitchMainUIComponent.z0(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuetSwitchMainUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.c = new C692300Qyv<>(Boolean.valueOf(getShortVideoContext().LJLLLL()));
        this.d = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 458));
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC685240QnX.class);
        this.f12398m = C680170QfM.LIZIZ(diContainer, InterfaceC693610R2m.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC685810QoS.class);
        this.o = new CompositeDisposable();
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 459));
        this.q = C680170QfM.LIZIZ(diContainer, RecordRatioApiComponent.class);
        this.r = true;
        this.s = RecordRatioUtils.LIZLLL(C2274291DtI.LJ(this), getShortVideoContext(), AFLambdaS429S0000000_16.get$arr$(6));
        this.f12399t = C0R9S.LIZLLL(AwemeCaptureSessionKey.QUICK_SHOOT.toString(), Ratio.RATIO_9_TO_16, false, null);
        this.w = AFLambdaS314S0000000_16.get$arr$(BuildConfig.VERSION_CODE);
        this.x = new ALambdaS847S0100000_16(this, 461);
        this.y = new ALambdaS847S0100000_16(this, 462);
    }
}

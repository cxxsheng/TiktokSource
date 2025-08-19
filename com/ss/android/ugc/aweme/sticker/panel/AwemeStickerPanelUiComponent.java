package com.ss.android.ugc.aweme.sticker.panel;

import X.AbstractC2274651Dts;
import X.AbstractC707570RiS;
import X.C0R03;
import X.C0R68;
import X.C0R69;
import X.C0R6D;
import X.C0R6E;
import X.C0R6G;
import X.C0R6N;
import X.C0R6S;
import X.C0RCT;
import X.C0RHL;
import X.C0RTF;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C683790QlC;
import X.C689040Qtf;
import X.C694510R5y;
import X.C706150RgA;
import X.C706170RgC;
import X.C706180RgD;
import X.InterfaceC680500Qft;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import X.InterfaceC690560Qw7;
import X.InterfaceC692890Qzs;
import X.InterfaceC697230RGk;
import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionService;
import com.bytedance.creativex.recorder.sticker.panel.RecordStickerPanelUiComponent;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ttve.model.VEAudioDeviceType;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ar.gesture.StickerGesture;
import com.ss.android.ugc.aweme.shortvideo.ar.gesture.StickerGestureOptimizeConfig;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.sticker.presenter.handler.AudioGraphStickerHandler;
import com.ss.android.ugc.aweme.sticker.presenter.handler.MicStickerAudioController;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class AwemeStickerPanelUiComponent extends RecordStickerPanelUiComponent {
    public static final /* synthetic */ KProperty<Object>[] K;
    public final Lazy A;
    public boolean B;
    public boolean C;
    public final C694510R5y<C689040Qtf<Boolean>> D;
    public MicStickerAudioController E;
    public C0R6E F;
    public AudioGraphStickerHandler G;
    public boolean H;
    public final C0R68 I;

    /* renamed from: J, reason: collision with root package name */
    public final C0R69 f12788J;

    /* renamed from: t, reason: collision with root package name */
    public final FragmentActivity f12789t;
    public final InterfaceC690560Qw7 u;
    public final C680160QfL v;
    public final C680160QfL w;
    public final C683790QlC x;
    public final ShortVideoContext y;
    public final C680150QfK z;

    public final InterfaceC689590QuY I0() {
        return (InterfaceC689590QuY) this.v.getValue(this, K[1]);
    }

    public final ICaptureSessionService<AwemeCaptureSessionKey> l0() {
        return (ICaptureSessionService) this.A.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AwemeStickerPanelUiComponent.class, "gestureApi", "getGestureApi()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AwemeStickerPanelUiComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AwemeStickerPanelUiComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AwemeStickerPanelUiComponent.class, "musicRootApi", "getMusicRootApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AwemeStickerPanelUiComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        K = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0R6R] */
    @Override // com.bytedance.creativex.recorder.sticker.panel.RecordStickerPanelUiComponent, com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AVPerformance.a.step("av_video_record_init", "StickerPanelUiComponent#onCreateStart");
        JediView.DefaultImpls.getLifecycleOwner(this);
        final IAudioController audioController = l0().getAudioController();
        MicStickerAudioController micStickerAudioController = new MicStickerAudioController(this, new C0R6S(audioController) { // from class: X.0R6R
            public final IAudioController LIZ;

            {
                Intrinsics.checkNotNullParameter(audioController, "audio");
                this.LIZ = audioController;
            }

            @Override // X.C0R6S
            public final void LIZ(C0R6O c0r6o) {
                TokenCert tokenCertLIZ;
                IAudioController iAudioController = this.LIZ;
                if (c0r6o != null) {
                    tokenCertLIZ = C0R6M.LIZ(c0r6o);
                } else {
                    tokenCertLIZ = null;
                }
                iAudioController.LJFF(tokenCertLIZ);
            }

            @Override // X.C0R6S
            public final void LIZIZ(C0R6O c0r6o) {
                TokenCert tokenCertLIZ;
                IAudioController iAudioController = this.LIZ;
                if (c0r6o != null) {
                    tokenCertLIZ = C0R6M.LIZ(c0r6o);
                } else {
                    tokenCertLIZ = null;
                }
                iAudioController.LJIIJJI(tokenCertLIZ);
            }
        }, this.D, new ALambdaS900S0100000_16(this, 832), new ALambdaS900S0100000_16(this, 833), new ALambdaS900S0100000_16(this, 834), new Function4<Boolean, Boolean, Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.panel.AwemeStickerPanelUiComponent.onCreate.4
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
                AwemeStickerPanelUiComponent.this.l0().getAudioController().LJIILJJIL(bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), bool4.booleanValue());
                return Unit.INSTANCE;
            }
        });
        C0R6N c0r6n = new C0R6N(micStickerAudioController);
        if (this.g.LIZLLL(C0RHL.class)) {
            whenReadyOrThrowInternal(this.g, C0RHL.class, new ALambdaS900S0100000_16(c0r6n, 841));
        }
        this.E = micStickerAudioController;
        C0R6E c0r6e = new C0R6E(new ALambdaS900S0100000_16(this, 836), new ALambdaS847S0100000_16(this, 831));
        if (this.g.LIZLLL(C0RHL.class)) {
            whenReadyOrThrowInternal(this.g, C0RHL.class, new ALambdaS900S0100000_16(c0r6e, 842));
        }
        MicStickerAudioController micStickerAudioController2 = this.E;
        if (micStickerAudioController2 != null) {
            JediView.DefaultImpls.getLifecycleOwner(this);
            AudioGraphStickerHandler audioGraphStickerHandler = new AudioGraphStickerHandler(this, micStickerAudioController2, c0r6e, new ALambdaS847S0100000_16(this, 832), new ALambdaS847S0100000_16(this, 833), new ALambdaS847S0100000_16(this, 834), new ALambdaS847S0100000_16(this, 835), new ALambdaS847S0100000_16(this, 836), new ALambdaS900S0100000_16(this, 838), new AwemeStickerPanelUiComponent$onCreate$8$2$7(this), new AwemeStickerPanelUiComponent$onCreate$8$2$8(this), new AwemeStickerPanelUiComponent$onCreate$8$2$9(this), this.y.S);
            if (this.g.LIZLLL(C0RHL.class)) {
                whenReadyOrThrowInternal(this.g, C0RHL.class, new ALambdaS900S0100000_16(audioGraphStickerHandler, 843));
            }
            this.G = audioGraphStickerHandler;
        }
        this.F = c0r6e;
        whenReady(this, InterfaceC697230RGk.class, new ALambdaS900S0100000_16(this, 840));
        whenReady(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 831));
        if (this.g.LIZLLL(InterfaceC685810QoS.class)) {
            whenReadyOrThrowInternal(this.g, InterfaceC685810QoS.class, new ALambdaS900S0100000_16(this, 830));
        }
    }

    public final void P0(boolean z, boolean z2) {
        VEAudioDeviceType vEAudioDeviceType;
        IAudioController audioController = l0().getAudioController();
        if (!z) {
            vEAudioDeviceType = VEAudioDeviceType.DEFAULT;
        } else if (z2) {
            vEAudioDeviceType = VEAudioDeviceType.BLUETOOTH;
        } else {
            vEAudioDeviceType = VEAudioDeviceType.WIRED;
        }
        audioController.LJIIJ(new C0R6G(vEAudioDeviceType));
    }

    public final void N0(C0R03 c0r03, Effect effect) {
        AbstractC707570RiS c0rct;
        if (effect != null && effect.getTypes().contains("TouchGes")) {
            c0rct = F0(l0().getEffectController(), this.u.lg(), effect);
        } else {
            c0rct = new C0RCT();
        }
        c0r03.AJ(c0rct);
    }

    public final void O0(InterfaceC697230RGk interfaceC697230RGk, C0R03 c0r03) {
        interfaceC697230RGk.U7().observe(this, new AObjectS286S0100000_16(c0r03, 391));
        interfaceC697230RGk.uh().observe(this, new AObjectS350S0200000_16(c0r03, this, 47));
        c0r03.p3(this.I);
        if (this.g.LIZLLL(InterfaceC680500Qft.class)) {
            whenReadyOrThrowInternal(this.g, InterfaceC680500Qft.class, new ALambdaS489S0200000_16(this, c0r03, 295));
        }
    }

    public static C706150RgA F0(IEffectController iEffectController, Point point, Effect effect) {
        List<StickerGesture> listLJI;
        if (StickerGestureOptimizeConfig.LIZ() && !C706180RgD.LIZ(effect)) {
            if (effect != null) {
                listLJI = C706180RgD.LJI(effect);
            } else {
                listLJI = null;
            }
            C706170RgC c706170RgC = new C706170RgC(iEffectController, listLJI);
            int i = point.x;
            int i2 = point.y;
            if (i != 0 && i2 != 0) {
                c706170RgC.i = i;
                c706170RgC.j = i2;
            }
            Intrinsics.checkNotNull(c706170RgC);
            return c706170RgC;
        }
        C706150RgA c706150RgA = new C706150RgA(iEffectController);
        int i3 = point.x;
        int i4 = point.y;
        if (i3 != 0 && i4 != 0) {
            c706150RgA.i = i3;
            c706150RgA.j = i4;
        }
        Intrinsics.checkNotNull(c706150RgA);
        return c706150RgA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0R68] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0R69] */
    public AwemeStickerPanelUiComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z, Function1 function1) {
        String strT8;
        super(diContainer, parentScene, z, function1);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        String strP1 = null;
        this.f12789t = (FragmentActivity) this.g.LJII(null, FragmentActivity.class);
        this.u = (InterfaceC690560Qw7) this.g.LJII(null, InterfaceC690560Qw7.class);
        this.v = C680170QfM.LIZIZ(this.g, InterfaceC689590QuY.class);
        C680160QfL c680160QfLLIZIZ = C680170QfM.LIZIZ(this.g, InterfaceC687510QrC.class);
        this.w = c680160QfLLIZIZ;
        ObjectContainer objectContainer = this.g;
        this.x = new C683790QlC(objectContainer);
        this.y = (ShortVideoContext) objectContainer.LJII(null, ShortVideoContext.class);
        this.z = C680170QfM.LIZ(this.g, InterfaceC692890Qzs.class);
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 830));
        this.B = true;
        this.C = true;
        this.D = new C694510R5y<>();
        boolean zF00 = false;
        if (I0() != null) {
            InterfaceC689590QuY interfaceC689590QuYI0 = I0();
            if (interfaceC689590QuYI0 != null && (strT8 = interfaceC689590QuYI0.t8()) != null && strT8.length() > 0) {
                strP1 = strT8;
            } else {
                InterfaceC689590QuY interfaceC689590QuYI02 = I0();
                if (interfaceC689590QuYI02 != null) {
                    strP1 = interfaceC689590QuYI02.P1();
                }
            }
            zF00 = FamiliarRecordPageUtil.LJIILIIL(strP1);
        } else {
            InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) c680160QfLLIZIZ.getValue(this, K[2]);
            if (interfaceC687510QrC != null) {
                zF00 = interfaceC687510QrC.F00();
            }
        }
        this.H = zF00;
        this.I = new C0R6D() { // from class: X.0R68
            @Override // X.C0R6D
            public final boolean LJFF(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return !this.LIZ.B;
            }
        };
        this.f12788J = new C0RTF() { // from class: X.0R69
            @Override // X.C0RTF
            public final void LIZ(boolean z2) {
                this.LIZ.P0(false, z2);
            }

            @Override // X.C0RTF
            public final void LIZIZ(boolean z2) {
                this.LIZ.P0(true, z2);
            }
        };
    }
}

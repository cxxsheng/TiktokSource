package com.ss.android.ugc.aweme.toolbar.optimize.config;

import X.C0R5H;
import X.C0RDW;
import X.C0RQX;
import X.C1339120kqJ;
import X.C1473905j4;
import X.C1496380ovx;
import X.C1DSH;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680660Qg9;
import X.C683820QlF;
import X.C685110QnK;
import X.C685550Qo2;
import X.C690140QvR;
import X.C690170QvU;
import X.C690470Qvy;
import X.C691360QxP;
import X.C691370QxQ;
import X.C692300Qyv;
import X.C692310Qyw;
import X.C694510R5y;
import X.C701590RXe;
import X.InterfaceC419010GOi;
import X.InterfaceC685810QoS;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688730QtA;
import X.InterfaceC688810QtI;
import X.InterfaceC689590QuY;
import X.InterfaceC691380QxR;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.os.Handler;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.optimize.config.MicrophoneConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class MicrophoneConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] S;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public Boolean E;
    public boolean F;
    public boolean G;
    public final AObjectS286S0100000_16 H;
    public final AObjectS286S0100000_16 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS286S0100000_16 f13051J;
    public final AObjectS286S0100000_16 K;
    public final AObjectS286S0100000_16 L;
    public final AObjectS286S0100000_16 M;
    public final AObjectS286S0100000_16 N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS286S0100000_16 f13052O;
    public final AObjectS286S0100000_16 P;
    public final AObjectS286S0100000_16 Q;
    public final C691370QxQ R;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13053m;
    public final ObjectContainer n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C683820QlF s;

    /* renamed from: t, reason: collision with root package name */
    public final C680660Qg9 f13054t;
    public final C691360QxP u;
    public final C680160QfL v;
    public final Lazy w;
    public final LifecycleOwner x;
    public final Lazy y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f115b90;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizedRecordToolbarLocalPosition.MICROPHONE_POSITION;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJIJLIJ() {
        return this.A;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    public final InterfaceC689590QuY LJJJJJL() {
        return (InterfaceC689590QuY) this.q.getValue(this, S[3]);
    }

    public final InterfaceC687550QrG LJJJJL() {
        return (InterfaceC687550QrG) this.p.getValue(this, S[1]);
    }

    public final InterfaceC687510QrC LJJJJLI() {
        return (InterfaceC687510QrC) this.r.getValue(this, S[4]);
    }

    public final ShortVideoContext LJJJJLL() {
        return (ShortVideoContext) this.o.getValue(this, S[0]);
    }

    public final InterfaceC688630Qt0 LJJJJZ() {
        return (InterfaceC688630Qt0) this.f13054t.getValue(this, S[6]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJIILJJIL() {
        if (RecordMicrophoneOpt.LIZ()) {
            return false;
        }
        return LJJJJLL().LJLLLL();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        if (LJJJJLL().isMuted() || LJJJJJ()) {
            return R.string.__res_0x7f112367;
        }
        return R.string.__res_0x7f11236f;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (LJJJJLL().isMuted() || LJJJJJ()) {
            return R.drawable.__res_0x7f083321;
        }
        return R.drawable.__res_0x7f08329a;
    }

    public final boolean LJJJJJ() {
        if (C692310Qyw.LIZ(LJJJJLL()) && !CreativePermissionManager.LIZLLL(37, LJI())) {
            return true;
        }
        return false;
    }

    public final void LJJJJ() {
        InterfaceC688810QtI interfaceC688810QtIIH0;
        C690470Qvy c690470QvyU1;
        C692300Qyv<AVMusic> c692300Qyv;
        if (this.D) {
            Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) ((InterfaceC419010GOi) objLJII).B41(InterfaceC685810QoS.class);
            if (interfaceC685810QoS != null && (interfaceC688810QtIIH0 = interfaceC685810QoS.IH0()) != null && (c690470QvyU1 = interfaceC688810QtIIH0.u1()) != null && (c692300Qyv = c690470QvyU1.LJI) != null && c692300Qyv.getValue() != null) {
                LJJJJZI();
            }
        }
    }

    public final void LJJJJIZL() {
        LJJJJL().zW0(new C0R5H(2));
        LJJJJL().fo(C1496380ovx.LIZ("bpea-audio_tools_first_add_music_with_control_release"), false);
        Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC691380QxR interfaceC691380QxR = (InterfaceC691380QxR) ((InterfaceC419010GOi) objLJII).B41(InterfaceC691380QxR.class);
        if (interfaceC691380QxR != null) {
            interfaceC691380QxR.uw(true, !LJJJJLL().isMuted());
        } else {
            ((Handler) this.w.getValue()).post(new Runnable() { // from class: X.0QxN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.LJJJJLL().v6 && this.a.LJJJJLL().isMuted()) {
                        if (this.a.f13053m.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                            MicrophoneConfig microphoneConfig = this.a;
                            InterfaceC691380QxR interfaceC691380QxR2 = (InterfaceC691380QxR) microphoneConfig.u.getValue(microphoneConfig, MicrophoneConfig.S[7]);
                            if (interfaceC691380QxR2 != null) {
                                interfaceC691380QxR2.uw(true, !this.a.LJJJJLL().isMuted());
                                return;
                            }
                            return;
                        }
                        Object objLJII2 = this.a.n.LJII(null, InterfaceC419010GOi.class);
                        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                        InterfaceC691380QxR interfaceC691380QxR3 = (InterfaceC691380QxR) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC691380QxR.class);
                        if (interfaceC691380QxR3 == null) {
                            return;
                        }
                        interfaceC691380QxR3.uw(true, !this.a.LJJJJLL().isMuted());
                    }
                }
            });
        }
    }

    public final void LJJJJZI() {
        Effect currentEffect;
        InterfaceC687510QrC interfaceC687510QrCLJJJJLI;
        InterfaceC689590QuY interfaceC689590QuYLJJJJJL;
        this.D = false;
        if (!RecordMicrophoneOpt.LIZ() || !C701590RXe.LIZ) {
            InterfaceC688630Qt0 interfaceC688630Qt0LJJJJZ = LJJJJZ();
            if (interfaceC688630Qt0LJJJJZ != null) {
                currentEffect = interfaceC688630Qt0LJJJJZ.getCurrentEffect();
            } else {
                currentEffect = null;
            }
            if (C0RQX.LJJJI(currentEffect) && LJJJJLL().isMuted() && (((interfaceC687510QrCLJJJJLI = LJJJJLI()) != null && interfaceC687510QrCLJJJJLI.ob()) || ((interfaceC689590QuYLJJJJJL = LJJJJJL()) != null && interfaceC689590QuYLJJJJJL.ob()))) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b435, CukaieManifest.LIZ());
            }
        }
        if (LJJJJLL().b.g.size() <= 0 && this.B) {
            this.B = false;
            LJJJJIZL();
        }
        LJJJJLL().v6 = true;
        LJIILLIIL(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJLIIL() {
        InterfaceC685810QoS interfaceC685810QoS;
        InterfaceC688810QtI interfaceC688810QtIIH0;
        C690470Qvy c690470QvyU1;
        C692300Qyv<AVMusic> c692300Qyv;
        Integer num;
        if (RecordMicrophoneOpt.LIZ()) {
            LJJJJLL().k7 = true;
            return;
        }
        if (this.G && (interfaceC685810QoS = (InterfaceC685810QoS) this.s.getValue(this, S[5])) != null && (interfaceC688810QtIIH0 = interfaceC685810QoS.IH0()) != null && (c690470QvyU1 = interfaceC688810QtIIH0.u1()) != null && (c692300Qyv = c690470QvyU1.LJI) != null && c692300Qyv.getValue() != null && (num = (Integer) this.b.getValue()) != null && num.intValue() == 3) {
            LJJJJLL().k7 = false;
        }
    }

    public final void LJJJLL() {
        if (CreativePermissionManager.LIZLLL(37, LJI())) {
            this.B = false;
        }
        LJJJJL().zW0(new C0R5H(1));
        Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC691380QxR interfaceC691380QxR = (InterfaceC691380QxR) ((InterfaceC419010GOi) objLJII).B41(InterfaceC691380QxR.class);
        if (interfaceC691380QxR != null) {
            interfaceC691380QxR.uw(true, !LJJJJLL().isMuted());
        } else {
            ((Handler) this.w.getValue()).post(new Runnable() { // from class: X.0QxO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.LJJJJLL().v6 && !this.a.LJJJJLL().isMuted()) {
                        if (this.a.f13053m.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                            MicrophoneConfig microphoneConfig = this.a;
                            InterfaceC691380QxR interfaceC691380QxR2 = (InterfaceC691380QxR) microphoneConfig.u.getValue(microphoneConfig, MicrophoneConfig.S[7]);
                            if (interfaceC691380QxR2 != null) {
                                interfaceC691380QxR2.uw(true, !this.a.LJJJJLL().isMuted());
                                return;
                            }
                            return;
                        }
                        Object objLJII2 = this.a.n.LJII(null, InterfaceC419010GOi.class);
                        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                        InterfaceC691380QxR interfaceC691380QxR3 = (InterfaceC691380QxR) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC691380QxR.class);
                        if (interfaceC691380QxR3 == null) {
                            return;
                        }
                        interfaceC691380QxR3.uw(true, !this.a.LJJJJLL().isMuted());
                    }
                }
            });
        }
    }

    public final boolean LJJJLZIJ() {
        if ((!C685550Qo2.LIZ(LJJJJLL()) || LJJJJLL().b.s.s) && !LJJJJLL().v6) {
            Effect currentEffect = null;
            Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688630Qt0.class);
            if (interfaceC688630Qt0 != null) {
                currentEffect = interfaceC688630Qt0.getCurrentEffect();
            }
            if (!C0RQX.LJIILLIIL(currentEffect)) {
                return false;
            }
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MicrophoneConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MicrophoneConfig.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MicrophoneConfig.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MicrophoneConfig.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MicrophoneConfig.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MicrophoneConfig.class, "musicRootApi", "getMusicRootApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(MicrophoneConfig.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(MicrophoneConfig.class, "recordAudioAlgorithmApi", "getRecordAudioAlgorithmApi()Lcom/ss/android/ugc/aweme/shortvideo/audio/RecordAudioAlgorithmApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(MicrophoneConfig.class, "recordPermissionComponent", "getRecordPermissionComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        S = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        DistinctMutableLiveState distinctMutableLiveState;
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        if (LJJJJLL().LJLLLL() || LJJJJJ()) {
            LJJJJI(LJJIII(), true);
        }
        LJJJJL().VX0().observe(this.f13053m, this.H);
        InterfaceC689590QuY interfaceC689590QuYLJJJJJL = LJJJJJL();
        if (interfaceC689590QuYLJJJJJL != null && (c694510R5yR0 = interfaceC689590QuYLJJJJJL.R0()) != null) {
            c694510R5yR0.observe(this.f13053m, this.I);
        }
        InterfaceC687510QrC interfaceC687510QrCLJJJJLI = LJJJJLI();
        if (interfaceC687510QrCLJJJJLI != null && (c692300QyvD11 = interfaceC687510QrCLJJJJLI.D11()) != null) {
            c692300QyvD11.observe(this.f13053m, this.f13051J);
        }
        C690170QvU.LJ(this, InterfaceC685810QoS.class, new ALambdaS900S0100000_16(this, 972));
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 973));
        C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 974));
        if (C692310Qyw.LIZ(LJJJJLL())) {
            this.x.getLifecycle().addObserver(this.R);
            RecordPermissionComponent recordPermissionComponent = (RecordPermissionComponent) this.v.getValue(this, S[8]);
            if (recordPermissionComponent != null && (distinctMutableLiveState = recordPermissionComponent.l) != null) {
                distinctMutableLiveState.observe(this.f13053m, this.K);
            }
        }
        Object objLJII = this.n.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC688730QtA.class, new ALambdaS900S0100000_16(this, 971));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIII() {
        /*
            r6 = this;
            int r2 = X.C3159014g.LIZ()
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r6.LJJJJLL()
            boolean r0 = r0.u1
            r5 = 0
            if (r0 != 0) goto L31
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r6.LJJJJLL()
            boolean r0 = r0.LJLLLL()
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r6.LJJJJLL()
            boolean r0 = r0.g5
            if (r0 != 0) goto L23
            boolean r0 = X.C700720RTv.LJFF
            if (r0 == 0) goto L31
        L23:
            X.0kqJ r1 = X.C1339120kqJ.LIZIZ
            java.lang.String r0 = "MicrophoneConfig#initState setMuted"
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r6.LJJJJLL()
            r0.setMuted(r5)
        L31:
            boolean r0 = r6.LJJJLZIJ()
            r4 = 1
            if (r0 != 0) goto L74
            boolean r0 = r6.LJJJJJ()
            if (r0 != 0) goto L74
            r3 = 1
        L3f:
            if (r2 == r4) goto L4e
            X.0QrG r1 = r6.LJJJJL()
            java.lang.String r0 = "bpea-audio_tools_default_mic_off_release"
            com.bytedance.bpea.cert.token.TokenCert r0 = X.C1496380ovx.LIZ(r0)
            r1.fo(r0, r5)
        L4e:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            java.lang.Object r0 = r1.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r4) goto Lb5
            r5 = 2
        L73:
            return r5
        L74:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r6.LJJJJLL()
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r0.b
            com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments r0 = r0.g
            int r0 = r0.size()
            if (r0 <= 0) goto Lb1
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r6.LJJJJLL()
            boolean r0 = r0.LJLLLL()
            if (r0 != 0) goto La4
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r2 = r6.LJJJJLL()
            int r1 = r2.x2
            r0 = 15
            if (r1 == r0) goto L9a
            boolean r0 = r2.a5
            if (r0 == 0) goto La4
        L9a:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r6.LJJJJLL()
            boolean r0 = r0.LJJIJIL()
            if (r0 != 0) goto Lb1
        La4:
            r3 = 0
        La5:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r6.LJJJJLL()
            boolean r0 = r0.isMuted()
            if (r0 == 0) goto Lb3
            r2 = 2
            goto L3f
        Lb1:
            r3 = 1
            goto La5
        Lb3:
            r2 = 1
            goto L3f
        Lb5:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.optimize.config.MicrophoneConfig.LJJIII():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0109  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJI() {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.optimize.config.MicrophoneConfig.LJJJI():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJLI(View view) {
        Integer num;
        if (!this.A || !CreativePermissionManager.LIZLLL(37, LJI())) {
            return;
        }
        if (this.b.getValue() != 0 && (((num = (Integer) this.b.getValue()) == null || num.intValue() != 0) && !LJJJJLL().u1)) {
            if (!LJJJJLL().isMuted()) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11586b, CukaieManifest.LIZ());
            }
        } else if (LJJJJLL().b.s.s && !LJJJJLL().u1) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11586b, CukaieManifest.LIZ());
        }
        this.A = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2;
        InterfaceC687510QrC interfaceC687510QrCLJJJJLI;
        InterfaceC689590QuY interfaceC689590QuYLJJJJJL;
        super.onClick(view);
        if (C685110QnK.LIZ) {
            return;
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        if (LJJJJJ()) {
            CreativePermissionManager.LJJI(LJI(), new String[]{"android.permission.RECORD_AUDIO"}, 1, new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.toolbar.optimize.config.MicrophoneConfig.onClick.1
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> list2) {
                    if (!z) {
                        C1DSH.LJ(MicrophoneConfig.this.LJI(), AFLambdaS314S0000000_16.get$arr$(758), AFLambdaS314S0000000_16.get$arr$(759));
                    } else {
                        MicrophoneConfig.this.LJJJLIIL();
                    }
                }
            });
            CreativeMonitorExperiment.LJII("mute_microphone", new ALambdaS114S0101000_9(this, CreativePermissionManager.LIZLLL(37, LJI()) ? 1 : 0, 16));
            return;
        }
        LJJJLIIL();
        if (LJJJJLL().isMuted()) {
            i = 1;
        } else {
            i = 2;
        }
        LJJJJL().fo(C1496380ovx.LIZ("bpea-audio_tools_toolbar_mic_click"), LJJJJLL().isMuted());
        LJJJJL().zW0(new C0R5H(i));
        InterfaceC691380QxR interfaceC691380QxR = (InterfaceC691380QxR) this.u.getValue(this, S[7]);
        if (interfaceC691380QxR != null) {
            interfaceC691380QxR.uw(LJJJJLL().LJJJ(), !LJJJJLL().isMuted());
        }
        InterfaceC688630Qt0 interfaceC688630Qt0LJJJJZ = LJJJJZ();
        Effect currentEffect = null;
        if (interfaceC688630Qt0LJJJJZ != null) {
            currentEffect = interfaceC688630Qt0LJJJJZ.getCurrentEffect();
        }
        if (C0RQX.LJJJI(currentEffect) && LJJJJLL().isMuted() && (((interfaceC687510QrCLJJJJLI = LJJJJLI()) != null && interfaceC687510QrCLJJJJLI.ob()) || ((interfaceC689590QuYLJJJJJL = LJJJJJL()) != null && interfaceC689590QuYLJJJJJL.ob()))) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b435, CukaieManifest.LIZ());
        }
        if (!LJJJJLL().isMuted() && this.C && !LJJJJLL().LJLLLL()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f117351, CukaieManifest.LIZ());
            this.C = false;
        }
        Object systemService = LJI().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && accessibilityManager.isEnabled() && view != null) {
            FragmentActivity fragmentActivityLJI = LJI();
            if (i == 1) {
                i2 = R.string.__res_0x7f112379;
            } else {
                i2 = R.string.__res_0x7f112378;
            }
            C1473905j4.LIZ(view, fragmentActivityLJI.getString(i2));
        }
        LJJJJLL().b.p = false;
        CreativeMonitorExperiment.LJII("click_micro_phone", new ALambdaS114S0101000_9(this, i, 17));
    }

    public final void LJJJJI(int i, boolean z) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("microphone newState=");
        sb.append(i);
        sb.append(", notify=");
        sb.append(z);
        ToolsLogUtil.d(c1339120kqJ, StringBuilderCache.release(sb));
        LIZJ(i, z);
    }

    /* JADX WARN: Type inference failed for: r0v54, types: [X.0QxQ] */
    public MicrophoneConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13053m = lifecycleOwner;
        this.n = diContainer;
        this.o = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.s = new C683820QlF(diContainer);
        this.f13054t = new C680660Qg9(diContainer);
        this.u = new C691360QxP(diContainer);
        this.v = C680170QfM.LIZIZ(diContainer, RecordPermissionComponent.class);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 972));
        FragmentActivity fragmentActivityLJI = LJI();
        if ((fragmentActivityLJI instanceof SCreationPreventionActivity) && ((SCreationPreventionActivity) fragmentActivityLJI).Y3()) {
            z = true;
        } else {
            z = false;
        }
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZ() && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z2);
        if (singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(lifecycleOwner);
        }
        if (!singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(LJI());
        }
        Object value = singleCreativeCallScope.getCallResult().getValue();
        if (value != null) {
            this.x = (LifecycleOwner) value;
            this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 971));
            this.A = true;
            this.B = true;
            this.C = true;
            this.D = true;
            this.G = CreativePermissionManager.LIZLLL(37, LJI());
            C690140QvR.LIZIZ(this, new ALambdaS847S0100000_16(this, 970));
            LJJJJI(LJJIII(), false);
            if (LJJJJLL().b.k) {
                if (LJJJJLL().isMuted()) {
                    this.B = false;
                    LJJJJIZL();
                } else {
                    LJJJLL();
                }
                LJJJJL().Zj0(new C0R5H(4));
                LJIILLIIL(true);
            } else if (LJJJJLL().u1 && LJJJJLL().v6) {
                if (LJJJJLL().isMuted()) {
                    this.B = false;
                    LJJJJIZL();
                } else {
                    LJJJLL();
                }
            }
            this.H = new AObjectS286S0100000_16(this, 541);
            this.I = new AObjectS286S0100000_16(this, 538);
            this.f13051J = new AObjectS286S0100000_16(this, 545);
            this.K = new AObjectS286S0100000_16(this, 544);
            this.L = new AObjectS286S0100000_16(this, 540);
            this.M = new AObjectS286S0100000_16(this, 542);
            this.N = new AObjectS286S0100000_16(this, 543);
            this.f13052O = new AObjectS286S0100000_16(this, 546);
            this.P = new AObjectS286S0100000_16(this, 539);
            this.Q = new AObjectS286S0100000_16(this, 547);
            this.R = new ByteXGenericLifecycleObserver() { // from class: X.0QxQ
                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    C701590RXe.LIZ = false;
                }

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    boolean zLIZLLL = CreativePermissionManager.LIZLLL(37, this.a.LJI());
                    C701590RXe.LIZ = zLIZLLL;
                    MicrophoneConfig microphoneConfig = this.a;
                    if (microphoneConfig.G != zLIZLLL) {
                        microphoneConfig.G = zLIZLLL;
                        microphoneConfig.LJIILLIIL(true);
                    }
                }
            };
            return;
        }
        "single_creation , singleCreationActivityDecoupled call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationActivityDecoupled call value is null !!!");
    }
}

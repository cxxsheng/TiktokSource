package com.ss.android.ugc.aweme.shortvideo.recordcontrol;

import X.AbstractC694140R4n;
import X.AbstractC694370R5k;
import X.C01F9;
import X.C01J5;
import X.C0R0T;
import X.C0R50;
import X.C0R53;
import X.C0R56;
import X.C0R58;
import X.C0R5A;
import X.C0R5C;
import X.C0R5D;
import X.C0R5F;
import X.C0R5G;
import X.C0R5H;
import X.C0R5J;
import X.C0R5M;
import X.C0R5N;
import X.C0R5P;
import X.C0R5U;
import X.C0RJX;
import X.C1766030vws;
import X.C680150QfK;
import X.C680170QfM;
import X.C684430QmE;
import X.C689040Qtf;
import X.C690360Qvn;
import X.C692300Qyv;
import X.C692560QzL;
import X.C693820R3h;
import X.C694110R4k;
import X.C694160R4p;
import X.C694190R4s;
import X.C694280R5b;
import X.C694290R5c;
import X.C694380R5l;
import X.C694510R5y;
import X.C704300RdB;
import X.C705360Ret;
import X.HandlerC285110Azi;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC691920QyJ;
import X.InterfaceC692890Qzs;
import X.InterfaceC695020R7x;
import X.InterfaceC699930RQu;
import X.InterfaceC705590RfG;
import Y.AObjectS209S0300000_16;
import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import android.os.Looper;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.RxLiveEvent;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.creativex.recorder.camera.api.VideoForm;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.StopRecordCommandEventHandlerFactory;
import com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.RecordStickerCoreInfo;
import com.ss.android.ugc.aweme.sticker.SavePhotoStickerInfo;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public class RecordControlCoreComponent<T extends InterfaceC692890Qzs> extends LogicComponent<T> implements InterfaceC680210QfQ, InterfaceC692890Qzs {
    public static final /* synthetic */ KProperty<Object>[] m4;
    public final RxLiveEvent A;
    public final C694510R5y<C0R0T> B;
    public final C692300Qyv<Boolean> C;
    public final C692300Qyv<Boolean> C1;
    public final C694510R5y C2;
    public final RxLiveEvent C3;
    public final C692300Qyv<Boolean> D;
    public final C692300Qyv<Boolean> E;
    public final C692300Qyv<Boolean> F;
    public final C692300Qyv<Boolean> G;
    public final C694510R5y G2;
    public final C694510R5y G3;
    public final C692300Qyv<Boolean> H;
    public int H0;
    public final C692300Qyv H1;
    public final PublishSubject<AbstractC694370R5k> H2;
    public final C694510R5y H3;
    public final List<C692300Qyv<Boolean>> I;

    /* renamed from: J, reason: collision with root package name */
    public final C692300Qyv<Boolean> f12513J;
    public final C694510R5y<Unit> K;
    public final C694510R5y<Unit> L;
    public final Lazy L0;
    public final C692300Qyv L1;
    public final C694510R5y<C01F9> M;
    public final C692300Qyv<Long> N;

    /* renamed from: O, reason: collision with root package name */
    public final C692300Qyv<Boolean> f12514O;
    public final C694510R5y<C0RJX> P;
    public final RecordControlCoreComponent P0;
    public final C692300Qyv P1;
    public final C694510R5y P2;
    public final C692300Qyv P3;
    public final Map<Class<Object>, C0R5G> Q;
    public Class<Object> R;
    public String S;
    public final boolean T;
    public final C692300Qyv T1;
    public final RxLiveEvent T2;
    public final C0R5C U;
    public final Lazy V;
    public Function0<Boolean> V0;
    public final C692300Qyv V1;
    public final C694510R5y V2;
    public final C694510R5y V3;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f12515X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f12516Y;
    public final Lazy Z;
    public final ObjectContainer a;
    public final C0R5U b;
    public Function0<Boolean> b1;
    public final C694510R5y<Boolean> b2;
    public final C694510R5y b4;
    public final C680150QfK c;
    public final C680150QfK d;
    public final CameraComponentModel e;
    public final HandlerC285110Azi f;
    public final C694510R5y<Unit> g;
    public final PublishSubject<AbstractC694140R4n> g1;
    public InterfaceC695020R7x g2;
    public final C694510R5y<Unit> h;
    public final C694510R5y<C0R56> i;
    public final C694510R5y<C0R56> j;
    public final C694510R5y<C01J5> k;
    public final C694510R5y k4;
    public final Lazy l;
    public final C694510R5y l4;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<Long> f12517m;
    public final C694510R5y<Unit> n;
    public final C694510R5y<C693820R3h> o;
    public final C694510R5y o3;
    public final C694510R5y<HashMap<String, String>> p;
    public final C694510R5y p1;
    public final Lazy p2;
    public final C694510R5y<Unit> q;
    public final C694510R5y<C0R5A> r;
    public final C692300Qyv<C0R58> s;

    /* renamed from: t, reason: collision with root package name */
    public final C694510R5y<C0R50> f12518t;
    public final RxLiveEvent u;
    public final C694510R5y u1;
    public final C694510R5y u2;
    public final C694510R5y<C0R50> v;
    public final C694510R5y v1;
    public final C694510R5y v2;
    public final C694510R5y<Unit> w;
    public final C694510R5y<TimeSpeedModelExtension> x;
    public final C692300Qyv x1;
    public final C694510R5y x2;
    public final C694510R5y<Unit> y;
    public final C692300Qyv y1;
    public final C694510R5y y2;
    public final C694510R5y<Unit> z;

    @Override // X.InterfaceC692890Qzs
    public final void HL0() {
    }

    public boolean a1(C0R50 stopEvent) {
        Intrinsics.checkNotNullParameter(stopEvent, "stopEvent");
        return false;
    }

    public boolean b1(C0R50 stopEvent, boolean z) {
        Intrinsics.checkNotNullParameter(stopEvent, "stopEvent");
        return false;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y AC0() {
        return this.H3;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y AP0() {
        return this.K;
    }

    @Override // X.InterfaceC692890Qzs
    public final C692300Qyv CT0() {
        return this.T1;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y CV0() {
        return this.L;
    }

    @Override // X.InterfaceC692890Qzs
    public final boolean CY() {
        return this.T;
    }

    @Override // X.InterfaceC692890Qzs
    public final RxLiveEvent DK() {
        return this.C3;
    }

    @Override // X.InterfaceC692890Qzs
    public final C692300Qyv DS0() {
        return this.P3;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y Gp() {
        return this.o3;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y LH0() {
        return this.G2;
    }

    @Override // X.InterfaceC692890Qzs
    public final String Ll0() {
        return this.S;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y M90() {
        return this.l4;
    }

    @Override // X.InterfaceC692890Qzs
    public final C692300Qyv MC() {
        return this.V1;
    }

    @Override // X.InterfaceC692890Qzs
    public final C0R5C NT0() {
        return this.U;
    }

    @Override // com.bytedance.als.LogicComponent
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public T getApiComponent() {
        return this.P0;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y Wv() {
        return this.v2;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y XG() {
        return this.u1;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y Xq() {
        return this.u2;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y Y81() {
        return this.p1;
    }

    @Override // X.InterfaceC692890Qzs
    public final RxLiveEvent ac0() {
        return this.T2;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y ct0() {
        return this.M;
    }

    @Override // X.InterfaceC692890Qzs
    public final C692300Qyv d81() {
        return this.L1;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y ff1() {
        return this.C2;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC692890Qzs
    public final C692300Qyv he0() {
        return this.x1;
    }

    @Override // X.InterfaceC692890Qzs
    public final C692300Qyv isLoading() {
        return this.H1;
    }

    @Override // X.InterfaceC692890Qzs
    public final C692300Qyv isRecording() {
        return this.y1;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y m31() {
        return this.G3;
    }

    @Override // X.InterfaceC692890Qzs
    public final C692300Qyv nA() {
        return this.C1;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y oj0() {
        return this.V3;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y rY() {
        return this.b2;
    }

    @Override // X.InterfaceC692890Qzs
    public final InterfaceC695020R7x ro() {
        return this.g2;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y s6() {
        return this.y2;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y sg0() {
        return this.v1;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y tJ() {
        return this.k4;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y wH() {
        return this.x2;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y wP0() {
        return this.P2;
    }

    @Override // X.InterfaceC692890Qzs
    public final C692300Qyv xb0() {
        return this.P1;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y yj1() {
        return this.V2;
    }

    @Override // X.InterfaceC692890Qzs
    public final C694510R5y zH0() {
        return this.b4;
    }

    @Override // X.InterfaceC692890Qzs
    public final void Tz0() {
        this.q.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC692890Qzs
    public final void iO() {
        this.L.LJI(Unit.INSTANCE);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        N0();
    }

    @Override // X.InterfaceC692890Qzs
    public final C689040Qtf<Boolean> Es() {
        return (C689040Qtf) this.p2.getValue();
    }

    @Override // X.InterfaceC692890Qzs
    public final Observable<AbstractC694140R4n> KC0() {
        Observable<AbstractC694140R4n> observableHide = this.g1.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final InterfaceC687550QrG P0() {
        return (InterfaceC687550QrG) this.d.getValue(this, m4[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC692890Qzs
    public final void closeRecording() {
        h01(true);
        this.k.LJI(new Object() { // from class: X.01J5
            public final boolean LIZ = false;

            public final Object[] LIZ() {
                return new Object[]{Boolean.valueOf(this.LIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C01J5) {
                    return CheckNpe.checkEqual(((C01J5) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("CloseRecordingEvent:%s", LIZ());
            }
        });
    }

    public final InterfaceC691920QyJ g1() {
        return P0().Ep();
    }

    @Override // X.InterfaceC692890Qzs
    public final void nP0() {
        Gd1(false, true);
        this.K.LJI(Unit.INSTANCE);
    }

    @Override // com.bytedance.als.LogicComponent
    public void onResume() {
        super.onResume();
        this.E.LJFF(Boolean.FALSE);
    }

    public final ICaptureSessionProtoService s0() {
        return P0().l0();
    }

    @Override // X.InterfaceC692890Qzs
    public final Observable<AbstractC694370R5k> xj1() {
        Observable<AbstractC694370R5k> observableHide = this.H2.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final void A0() {
        C0R5N c0r5n;
        if (this.V0.invoke().booleanValue() && (c0r5n = this.b.LJI) != null) {
            c0r5n.run();
        }
    }

    @Override // X.InterfaceC692890Qzs
    public final void Fd1() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RecordControlCoreComponent$removeConcatIntermediateFile$1(this, null), 2, null);
    }

    @Override // X.InterfaceC692890Qzs
    public final void dr0() {
        this.y.LJI(Unit.INSTANCE);
        P0().l0().getCameraController().LLJJIJIIJIL();
    }

    @Override // X.InterfaceC692890Qzs
    public final void hJ() {
        C0R56 c0r56 = new C0R56(P0().getSpeed());
        c0r56.LIZIZ = 0;
        Bl(c0r56);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordControlCoreComponent.class, "activity", "getActivity()Landroidx/appcompat/app/AppCompatActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordControlCoreComponent.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        m4 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0() {
        CukaieManifest.LJFF().d("forceStopRecord() called");
        if ((!((Boolean) this.x1.getValue()).booleanValue() || ((Boolean) this.T1.getValue()).booleanValue()) && !this.b1.invoke().booleanValue()) {
            CukaieManifest.LJFF().d("real forceStopRecord() called");
            C0R50 c0r50 = new C0R50("forceStopRecord");
            c0r50.LIZJ = true;
            Intrinsics.checkNotNull(c0r50);
            a81(c0r50);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        P0().gh1().observe((LifecycleOwner) this.L0.getValue(), new AObjectS286S0100000_16(this, 213));
        this.C.observe(this, new AObjectS286S0100000_16(this, 214));
        this.f12514O.observe(this, new AObjectS286S0100000_16(this, 215));
        P0().BC0().observe((LifecycleOwner) this.L0.getValue(), new AObjectS286S0100000_16(this, 216));
        P0().O21().observe((LifecycleOwner) this.L0.getValue(), new AObjectS286S0100000_16(this, 217));
        s0().getRecordCallbackRegistry().LJIIJ(new ALambdaS900S0100000_16(this, 542));
        this.E.LJFF(Boolean.FALSE);
        C0R5U c0r5u = this.b;
        if (c0r5u.LJI == null) {
            final InterfaceC687550QrG interfaceC687550QrGP0 = P0();
            c0r5u.LJI = new C0R5N(interfaceC687550QrGP0) { // from class: X.0R55
                public final InterfaceC687550QrG LIZ;

                @Override // X.C0R5N
                public final void run() {
                    InterfaceC687550QrG cameraApiComponent = this.LIZ;
                    Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
                    cameraApiComponent.l0().getAudioController().LJI(C696210RCm.LJIIIZ, false);
                }

                {
                    Intrinsics.checkNotNullParameter(interfaceC687550QrGP0, "cameraApiComponent");
                    this.LIZ = interfaceC687550QrGP0;
                }
            };
        }
    }

    public void yE0() {
        InterfaceC691920QyJ interfaceC691920QyJG1 = g1();
        InterfaceC705590RfG interfaceC705590RfGLIZ = ((C1766030vws) C704300RdB.LIZJ()).LIZ();
        String stackTraceString = Log.getStackTraceString(new Throwable());
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        interfaceC705590RfGLIZ.logE(stackTraceString);
        int size = this.e.LIZIZ().size();
        for (int i = 0; i < size; i++) {
            IMediaController.DefaultImpls.deleteLastFrag$default(s0().getMediaController(), AFLambdaS365S0000000_12.get$arr$(697), null, 2, null);
        }
        FileUtils.LJIIZILJ(new File(this.e.j.cv().getPath()));
        CameraComponentModel cameraComponentModel = this.e;
        if (cameraComponentModel.a != 1 && !cameraComponentModel.k) {
            ((C705360Ret) interfaceC691920QyJG1).LJIIZILJ.removeFileAndResetData();
        }
        C705360Ret c705360Ret = (C705360Ret) interfaceC691920QyJG1;
        c705360Ret.LJIJ = false;
        c705360Ret.LJIIZILJ = new ExtractFramesModel(c705360Ret.LIZIZ);
        ((CopyOnWriteArrayList) c705360Ret.LJJIIJ.getValue()).clear();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c705360Ret.LJIJI = string;
        ScheduledExecutorService scheduledExecutorService = c705360Ret.LJJ;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    @Override // X.InterfaceC692890Qzs
    public final void bN0(C690360Qvn c690360Qvn) {
        this.g2 = c690360Qvn;
    }

    @Override // X.InterfaceC692890Qzs
    public final void A00(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.b1 = function0;
    }

    @Override // X.InterfaceC692890Qzs
    public final void MF0(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.S = value;
    }

    @Override // X.InterfaceC692890Qzs
    public final void UC(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.V0 = function0;
    }

    @Override // X.InterfaceC692890Qzs
    public final void tw0(Class<Object> actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.R = actionType;
    }

    @Override // X.InterfaceC692890Qzs
    public final void Dn(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Gd1(true, false);
        V0(scene);
    }

    @Override // X.InterfaceC692890Qzs
    public final void E20(C0R0T event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.B.LJI(event);
    }

    @Override // X.InterfaceC692890Qzs
    public final void LLZLI(boolean z) {
        ((C692300Qyv) this.l.getValue()).LJFF(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC692890Qzs
    public final void NF0(C0R58 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        z0(event);
    }

    @Override // X.InterfaceC692890Qzs
    public final void OY0(boolean z) {
        this.b2.LJI(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC692890Qzs
    public final void RK(boolean z) {
        this.H.LJFF(Boolean.valueOf(z));
    }

    public boolean U0(long j) {
        if (j >= this.e.LIZLLL()) {
            return true;
        }
        return false;
    }

    public final void W0(boolean z) {
        this.E.LJFF(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC692890Qzs
    public final void Wj(boolean z) {
        this.f12514O.LJFF(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC692890Qzs
    public final void hn(boolean z) {
        this.F.LJFF(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC692890Qzs
    public final void hv(long j) {
        this.N.LJFF(Long.valueOf(j));
    }

    @Override // X.InterfaceC692890Qzs
    public final void m71(C0RJX info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.P.LJFF(info);
    }

    @Override // X.InterfaceC692890Qzs
    public final void ng1(boolean z) {
        this.f12513J.LJFF(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC692890Qzs
    public final void xR0(HashMap<String, String> info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.p.LJFF(info);
    }

    @Override // X.InterfaceC692890Qzs
    public final void y11(boolean z) {
        this.G.LJFF(Boolean.valueOf(z));
    }

    public final void T0(final C0R5P c0r5p) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            f91(c0r5p);
        } else {
            this.f.post(new Runnable(this) { // from class: X.0R59
                public CallbackRunnable _d_p;
                public final /* synthetic */ RecordControlCoreComponent<T> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f91(c0r5p);
                }
            });
        }
    }

    public final void X0(boolean z) {
        this.D.LJFF(Boolean.valueOf(!z));
        P0().zm(!z);
    }

    public void a81(C0R50 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((StopRecordCommandEventHandlerFactory) this.f12516Y.getValue()).onEvent(event);
    }

    public void on0(C0R50 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((C694280R5b) this.Z.getValue()).onEvent(event);
    }

    public void x0(C0R56 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((C694190R4s) this.f12515X.getValue()).onEvent(event);
    }

    public final void z0(C0R58 c0r58) {
        this.s.LJFF(c0r58);
        if (c0r58.LIZIZ > 0 || this.e.k) {
            this.C1.LJFF(Boolean.TRUE);
        }
        C0R58.LIZLLL.release(c0r58);
    }

    @Override // X.InterfaceC692890Qzs
    public final void TL(boolean z) {
        if (z) {
            Gd1(false, false);
            return;
        }
        if (P0().UT0()) {
            P0().NM0(0);
        }
        P0().Kt0(true);
    }

    public final void Z0(C0R56 c0r56) {
        CukaieManifest.LJFF().i("startRecordingAfterPrePlayStopped");
        x0(c0r56);
        b71(this.e.x, true);
        P0().zW0(new C0R5H(4));
        this.j.LJI(c0r56);
        this.C1.LJFF(Boolean.TRUE);
    }

    public final void d1(long j) {
        long jCalculateRealTime;
        CameraComponentModel cameraComponentModel = this.e;
        if (cameraComponentModel.k) {
            jCalculateRealTime = cameraComponentModel.l;
        } else {
            jCalculateRealTime = cameraComponentModel.i;
        }
        if (j > 0) {
            jCalculateRealTime += TimeSpeedModelExtension.calculateRealTime(j, P0().getSpeed().value());
        }
        z0(C0R58.LIZ(jCalculateRealTime, this.e.LIZIZ(), false));
    }

    public void h01(boolean z) {
        C694380R5l event = C694380R5l.LIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        this.H2.onNext(event);
        this.e.j.a.O8();
        if (z) {
            yE0();
        }
        this.e.LIZIZ().clear();
        CameraComponentModel cameraComponentModel = this.e;
        if (cameraComponentModel.k) {
            cameraComponentModel.l = 0L;
        } else {
            cameraComponentModel.i = 0L;
        }
    }

    public final void u0(AbstractC694140R4n event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.g1.onNext(event);
        if (event instanceof C694110R4k) {
            P0().oS0().observe((LifecycleOwner) this.L0.getValue(), new AObjectS350S0200000_16(event, this, 25));
        }
    }

    public void uv0(C692560QzL event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMaxRecordDuration ");
        sb.append(event.LIZ);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.A.LJI(event);
    }

    public void Bl(C0R56 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Gd1(false, false);
        this.g.LJI(null);
        if (s0().getMediaController().LJJJJZ()) {
            CukaieManifest.LJFF().i("startRecording but is pre playing wait for preplay stop");
            s0().getMediaController().LJJLIIIJJIZ().observe(this, new AObjectS350S0200000_16(event, this, 26));
        } else {
            Z0(event);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void C80(String str) {
        if (((Boolean) this.x1.getValue()).booleanValue() && !this.D.getValue().booleanValue()) {
            f91(new C0R5P("click_next"));
            return;
        }
        if (((Boolean) this.x1.getValue()).booleanValue()) {
            return;
        }
        if (str == null) {
            str = "handleGoNext";
        }
        C0R50 c0r50 = new C0R50(str);
        c0r50.LIZ = 4;
        Intrinsics.checkNotNull(c0r50);
        a81(c0r50);
    }

    public void iE0(C0R50 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{5, 8, 10, 4, 6, 7}).contains(Integer.valueOf(event.LIZ))) {
            this.f12518t.LJI(event);
        }
    }

    public final void t0(C0R50 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        s0().getMediaController().LJJIJIIJIL(new ALambdaS541S0200000_16(event, (C0R50) this, 59), new ALambdaS489S0200000_16(event, (C0R50) this, 214));
        InterfaceC705590RfG interfaceC705590RfGLIZ = ((C1766030vws) C704300RdB.LIZJ()).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StopRecordingCommandEvent, recordState=");
        sb.append(event.LIZ);
        interfaceC705590RfGLIZ.logE(StringBuilderCache.release(sb));
        InterfaceC705590RfG interfaceC705590RfGLIZ2 = ((C1766030vws) C704300RdB.LIZJ()).LIZ();
        String stackTraceString = Log.getStackTraceString(new Throwable());
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        interfaceC705590RfGLIZ2.logE(stackTraceString);
    }

    public final void B0(C0R56 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.b.LJIIJ.invoke().booleanValue()) {
            new Runnable() { // from class: X.0R52
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jLJJIZ = this.a.s0().getMediaController().LJJIZ() / 1000;
                    RecordControlCoreComponent<T> recordControlCoreComponent = this.a;
                    HandlerC285110Azi handlerC285110Azi = recordControlCoreComponent.f;
                    if (recordControlCoreComponent.c1(jLJJIZ) && handlerC285110Azi != null) {
                        handlerC285110Azi.post(this);
                    }
                }
            }.run();
        } else {
            s0().getRecordCallbackRegistry().addOnProgressUpdateCallback((C0R5F) this.V.getValue());
        }
        P0().YR();
        event.LIZJ.putInt("cameraId", P0().getCameraFacing());
        event.LIZJ.putString("cameraLensInfo", P0().i9());
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set hasStopped to false, cur Speed: ");
        sb.append(event.LIZ);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        this.i.LJI(event);
        this.e.LIZIZ().begin(event.LIZ, event.LIZJ, event.LIZLLL);
    }

    public final void V0(String scene) {
        int iI0;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (P0().uK()) {
            iI0 = P0().JQ();
        } else {
            iI0 = P0().i0();
        }
        if (P0().getCameraFacing() == 1) {
            if (iI0 != 0) {
                if (iI0 != 1) {
                    if (iI0 == 2) {
                        this.o.LJI(new C693820R3h(scene, true));
                        return;
                    }
                    return;
                }
                this.o.LJI(new C693820R3h(scene, true));
                return;
            }
            this.o.LJI(new C693820R3h(scene, false));
            return;
        }
        if (iI0 != 0) {
            if (iI0 != 1) {
                if (iI0 != 2) {
                    return;
                }
                this.o.LJI(new C693820R3h(scene, P0().UT0()));
                return;
            }
            this.o.LJI(new C693820R3h(scene, P0().UT0()));
            return;
        }
        this.o.LJI(new C693820R3h(scene, false));
    }

    @Override // X.InterfaceC692890Qzs
    public final void f91(C0R5P event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Boolean value = this.E.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        System.currentTimeMillis();
        event.getClass();
        C0R5C c0r5c = this.U;
        String str = event.LIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getReason(...)");
        c0r5c.getClass();
        c0r5c.LIZ = C0R5D.LIZ(c0r5c.LIZ, 0L, 0L, str, 3);
        this.E.LJFF(bool);
        if (this.F.getValue().booleanValue() && this.G.getValue().booleanValue() && this.H.getValue().booleanValue()) {
            C0R5G c0r5g = (C0R5G) ((HashMap) this.Q).get(this.R);
            if (c0r5g != null) {
                c0r5g.LIZIZ(event);
                return;
            }
            return;
        }
        ((ArrayList) this.I).clear();
        F0(this.F, event, false);
        F0(this.G, event, true);
        F0(this.H, event, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long E0(C0R50 event) {
        List<String> list;
        List<String> list2;
        RecordStickerCoreInfo recordStickerCoreInfo;
        SavePhotoStickerInfo savePhotoStickerInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        System.currentTimeMillis();
        this.u.LJI(event);
        long jLJJIZ = s0().getMediaController().LJJIZ() / 1000;
        long jEnd = 0;
        if (jLJJIZ >= 0) {
            ShortVideoSegments shortVideoSegmentsLIZIZ = this.e.LIZIZ();
            C0R53 c0r53 = event.LJ;
            if (c0r53 != null) {
                list = c0r53.LIZ;
                list2 = c0r53.LIZIZ;
                recordStickerCoreInfo = c0r53.LIZLLL;
                savePhotoStickerInfo = c0r53.LIZJ;
            } else {
                list = null;
                list2 = null;
                recordStickerCoreInfo = null;
                savePhotoStickerInfo = null;
            }
            jEnd = shortVideoSegmentsLIZIZ.end(jLJJIZ, null, list, list2, recordStickerCoreInfo, savePhotoStickerInfo, this.e.u, ((C705360Ret) P0().Ep()).LJIL, event.LJFF);
            Float f = (Float) P0().jX0().getValue();
            if (f != null && f.floatValue() != -1.0f) {
                this.e.F = f.floatValue();
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopRecord: video: duration of this segment: ");
            sb.append(jEnd);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            CameraComponentModel cameraComponentModel = this.e;
            long jLIZJ = cameraComponentModel.LIZJ() + jEnd;
            if (cameraComponentModel.k) {
                cameraComponentModel.l = jLIZJ;
            } else {
                cameraComponentModel.i = jLIZJ;
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stopRecord: video: curShootingTotalTime: ");
            sb2.append(this.e.LIZJ());
            interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
            if (jEnd == -1) {
                try {
                    InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("deleteLastFrag for VE without changing segments for client.reason:");
                    sb3.append(event.LJI);
                    sb3.append(",recordState:");
                    sb3.append(event.LIZ);
                    sb3.append(", segments: ");
                    sb3.append(this.e.LIZIZ());
                    interfaceC699930RQuLJFF3.e(StringBuilderCache.release(sb3));
                    IMediaController.DefaultImpls.deleteLastFrag$default(s0().getMediaController(), AFLambdaS365S0000000_12.get$arr$(699), null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rec12.rec54", "dis2storecefodag", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        } else {
            u0(new C694160R4p(jLJJIZ));
        }
        event.LJII = false;
        this.v.LJI(event);
        iE0(event);
        return jEnd;
    }

    public final boolean c1(long j) {
        long jCalculateRealTime;
        long jLIZJ;
        boolean z;
        if (this.C.getValue().booleanValue()) {
            return false;
        }
        if (j <= 0) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoNewActivity UpdateProgressSegment duration = ");
            sb.append(j);
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }
        if (this.e.y == 1) {
            jCalculateRealTime = TimeSpeedModelExtension.calculateRealTime(j, RecordingSpeed.NORMAL.value());
            jLIZJ = this.e.LIZJ();
        } else {
            jCalculateRealTime = TimeSpeedModelExtension.calculateRealTime(j, P0().getSpeed().value());
            jLIZJ = this.e.LIZJ();
        }
        long j2 = jCalculateRealTime + jLIZJ;
        this.f12517m.LJI(Long.valueOf(j2));
        boolean zU0 = U0(j2);
        Long value = this.N.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        long jLongValue = value.longValue();
        if (jLongValue > 0 && jLongValue < this.e.LIZLLL() && j2 > jLongValue) {
            z = true;
        } else {
            z = false;
            if (!zU0) {
                if (j2 > this.e.LIZLLL() - 100) {
                    InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("near record_full: timeElapsed: video: ");
                    sb2.append(j2);
                    interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
                    InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("near record_full: maxDurationReached: video: time: ");
                    sb3.append(zU0);
                    interfaceC699930RQuLJFF3.d(StringBuilderCache.release(sb3));
                }
                d1(j);
                return true;
            }
        }
        this.U.LIZIZ();
        if (z) {
            C0R50 c0r50 = new C0R50("shouldAutoStop");
            c0r50.LIZJ = true;
            Intrinsics.checkNotNull(c0r50);
            if (!a1(c0r50)) {
                a81(c0r50);
            }
            hv(0L);
        }
        if (zU0) {
            InterfaceC691920QyJ interfaceC691920QyJG1 = g1();
            Intrinsics.checkNotNullParameter(interfaceC691920QyJG1, "<this>");
            ((C705360Ret) interfaceC691920QyJG1).LJII();
            this.z.LJI(Unit.INSTANCE);
            if (!this.e.k) {
                CukaieManifest.LJFF().d("stopRecord: video: goNext");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("should auto stop(");
                sb4.append(z);
                sb4.append(") or max duration reached(");
                sb4.append(zU0);
                sb4.append(')');
                C0R50 c0r502 = new C0R50(StringBuilderCache.release(sb4));
                c0r502.LIZ = 2;
                Intrinsics.checkNotNull(c0r502);
                if (!b1(c0r502, false)) {
                    a81(c0r502);
                }
                LLZLI(false);
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("should auto stop(");
                sb5.append(z);
                sb5.append(") or max duration reached(");
                sb5.append(zU0);
                sb5.append(") in retake mode");
                C0R50 c0r503 = new C0R50(StringBuilderCache.release(sb5));
                if (!b1(c0r503, true)) {
                    a81(c0r503);
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D0(C0R50 event) {
        List<String> list;
        List<String> list2;
        RecordStickerCoreInfo recordStickerCoreInfo;
        SavePhotoStickerInfo savePhotoStickerInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        if (P0().UT0()) {
            P0().NM0(0);
        }
        boolean z = true;
        P0().Kt0(true);
        this.u.LJI(event);
        long j = 1000;
        long jLJJIZ = s0().getMediaController().LJJIZ() / j;
        long jEnd = 0;
        if (jLJJIZ >= 0) {
            ShortVideoSegments shortVideoSegmentsLIZIZ = this.e.LIZIZ();
            C0R53 c0r53 = event.LJ;
            if (c0r53 != null) {
                list = c0r53.LIZ;
                list2 = c0r53.LIZIZ;
                recordStickerCoreInfo = c0r53.LIZLLL;
                savePhotoStickerInfo = c0r53.LIZJ;
            } else {
                list = null;
                list2 = null;
                recordStickerCoreInfo = null;
                savePhotoStickerInfo = null;
            }
            jEnd = shortVideoSegmentsLIZIZ.end(jLJJIZ, null, list, list2, recordStickerCoreInfo, savePhotoStickerInfo, this.e.u, ((C705360Ret) P0().Ep()).LJIL, event.LJFF);
            Float f = (Float) P0().jX0().getValue();
            if (f != null && f.floatValue() != -1.0f) {
                this.e.F = f.floatValue();
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopRecord: video: duration of this segment: ");
            sb.append(jEnd);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            CameraComponentModel cameraComponentModel = this.e;
            long jLIZJ = cameraComponentModel.LIZJ() + jEnd;
            if (cameraComponentModel.k) {
                cameraComponentModel.l = jLIZJ;
            } else {
                cameraComponentModel.i = jLIZJ;
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stopRecord: video: curShootingTotalTime: ");
            sb2.append(this.e.LIZJ());
            interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
        } else {
            u0(new C694160R4p(jLJJIZ));
        }
        if (jEnd == -1) {
            try {
                InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("deleteLastFrag for VE without changing segments for client.reason:");
                sb3.append(event.LJI);
                sb3.append(",recordState:");
                sb3.append(event.LIZ);
                sb3.append(", segments: ");
                sb3.append(this.e.LIZIZ());
                interfaceC699930RQuLJFF3.e(StringBuilderCache.release(sb3));
                IMediaController.DefaultImpls.deleteLastFrag$default(s0().getMediaController(), AFLambdaS365S0000000_12.get$arr$(698), null, 2, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rec12.rec54", "dis2storece", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        long jLJJIZ2 = s0().getMediaController().LJJIZ() / j;
        InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("handleEventRecordState,durationSDK:");
        sb4.append(jLJJIZ2);
        sb4.append(",eventState:");
        sb4.append(event.LIZ);
        sb4.append(",reason:");
        sb4.append(event.LJI);
        sb4.append(",lastRecordFrameNum:");
        sb4.append(s0().getMediaController().LJJLIIIJLLLLLLLZ());
        sb4.append(",enableNoLastRecordFrame:");
        sb4.append(this.b.LJIIJJI.invoke().booleanValue());
        interfaceC699930RQuLJFF4.i(StringBuilderCache.release(sb4));
        if (event.LIZ == 1 && jEnd != -1) {
            on0(event);
            CameraComponentModel cameraComponentModel2 = this.e;
            cameraComponentModel2.f = this.b.LIZLLL.invoke(cameraComponentModel2).intValue();
        } else {
            if (0 > jLJJIZ2 || jLJJIZ2 >= 11) {
                z = false;
            }
            if (z || (s0().getMediaController().LJJLIIIJLLLLLLLZ() <= 0 && !this.b.LJIIJJI.invoke().booleanValue())) {
                if (event.LIZ == 5) {
                    T0(new C0R5P("stop_record"));
                } else if (jEnd != -1) {
                    on0(event);
                }
            } else {
                z0(C0R58.LIZ(this.e.LIZJ(), this.e.LIZIZ(), false));
                int i = event.LIZ;
                if (i != 2) {
                    if (i != 7 && i != 10) {
                        if (i != 4) {
                            if (i == 5) {
                                T0(new C0R5P("stop_record"));
                            }
                        } else {
                            T0(new C0R5P("click_next"));
                        }
                    } else {
                        T0(new C0R5P("stop_record"));
                    }
                } else {
                    T0(new C0R5P("record_full"));
                }
            }
        }
        this.v.LJI(event);
        iE0(event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC692890Qzs
    public final void Pi1(VideoForm form, final boolean z) {
        final boolean z2;
        Intrinsics.checkNotNullParameter(form, "form");
        C694510R5y<C0R5A> c694510R5y = this.r;
        if (form == VideoForm.FORM_60S) {
            z2 = true;
        } else {
            z2 = false;
        }
        c694510R5y.LJI(new C0R5M(z2, z) { // from class: X.0R5A
            public final boolean LIZ;
            public final boolean LIZIZ;

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SwitchDurationDisableEvent{mCurrentMode=");
                sb.append(this.LIZIZ);
                sb.append("mToDisable=");
                sb.append(this.LIZ);
                sb.append('}');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZIZ = z2;
                this.LIZ = z;
            }
        });
    }

    @Override // X.InterfaceC692890Qzs
    public final void Rf1(Class<Object> type, C0R5G action) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(action, "action");
        ((HashMap) this.Q).put(type, action);
    }

    @Override // X.InterfaceC692890Qzs
    public final void b71(boolean z, boolean z2) {
        VideoForm videoForm;
        if (z) {
            videoForm = VideoForm.FORM_60S;
        } else {
            videoForm = VideoForm.FORM_15S;
        }
        Pi1(videoForm, z2);
        this.e.w = !z2;
    }

    @Override // X.InterfaceC692890Qzs
    public final void nU(Class actionType, RecordDuetComponent.AnonymousClass8 interceptor) {
        C0R5G c0r5g;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (((HashMap) this.Q).containsKey(actionType) && (c0r5g = (C0R5G) ((HashMap) this.Q).get(actionType)) != null) {
            c0r5g.LIZ(interceptor);
        }
    }

    @Override // X.InterfaceC692890Qzs
    public final void uO(boolean z, boolean z2) {
        h01(z);
        if (this.b.LJII.invoke(this.e).booleanValue()) {
            P0().zW0(new C0R5H(3));
        }
        if (!z2) {
            ((C694290R5c) this.W.getValue()).onEvent();
        }
        z0(C0R58.LIZ(0L, CollectionsKt__CollectionsKt.emptyList(), true));
        b71(this.e.x, false);
        C692300Qyv<Boolean> c692300Qyv = this.E;
        Boolean bool = Boolean.FALSE;
        c692300Qyv.LJFF(bool);
        this.n.LJI(Unit.INSTANCE);
        if (!this.e.k) {
            this.C1.LJFF(bool);
        }
    }

    @Override // X.InterfaceC692890Qzs
    public final void Gd1(boolean z, boolean z2) {
        int iI0;
        if (P0().uK()) {
            iI0 = P0().JQ();
        } else {
            iI0 = P0().i0();
        }
        if (P0().getCameraFacing() != 1 && P0().UT0()) {
            if (iI0 == 3) {
                P0().O20(this.o, z);
                return;
            } else {
                P0().NM0(iI0);
                return;
            }
        }
        if (P0().getCameraFacing() == 1 && P0().WU0() && !z2) {
            if (iI0 != 1) {
                if (iI0 != 2) {
                    if (iI0 != 3) {
                        return;
                    }
                    P0().O20(this.o, z);
                    return;
                }
                P0().n8();
                return;
            }
            P0().n8();
            return;
        }
        if (P0().getCameraFacing() == 1 || P0().UT0() || iI0 != 3) {
            return;
        }
        P0().O20(this.o, z);
    }

    public final void Q0(C0R5P event, Function1<? super C0R5G, Unit> callback) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Boolean value = this.E.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            C0R5J c0r5j = event.LIZIZ;
            if (c0r5j != null) {
                c0r5j.LIZ(-8);
                return;
            }
            return;
        }
        System.currentTimeMillis();
        C0R5C c0r5c = this.U;
        String str = event.LIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getReason(...)");
        c0r5c.getClass();
        c0r5c.LIZ = C0R5D.LIZ(c0r5c.LIZ, 0L, 0L, str, 3);
        this.E.LJFF(bool);
        if (this.F.getValue().booleanValue() && this.G.getValue().booleanValue() && this.H.getValue().booleanValue()) {
            callback.invoke(((HashMap) this.Q).get(this.R));
        } else {
            ((ArrayList) this.I).clear();
            I0(this.F, false, callback);
            I0(this.G, true, callback);
            I0(this.H, true, callback);
        }
    }

    public RecordControlCoreComponent(Function1 function1, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C0R5U c0r5u = new C0R5U(null);
        this.b = c0r5u;
        if (function1 != null) {
            function1.invoke(c0r5u);
        }
        this.c = C680170QfM.LIZ(diContainer, AppCompatActivity.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = P0().vD0();
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(this);
        QmiHandler.setName2(handlerC285110Azi, "RecordControlCoreComponent_<init>_mSafeHandler");
        this.f = handlerC285110Azi;
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.g = c694510R5y;
        this.h = new C694510R5y<>();
        new C694510R5y();
        C694510R5y<C0R56> c694510R5y2 = new C694510R5y<>();
        this.i = c694510R5y2;
        C694510R5y<C0R56> c694510R5y3 = new C694510R5y<>();
        this.j = c694510R5y3;
        C694510R5y<C01J5> c694510R5y4 = new C694510R5y<>();
        this.k = c694510R5y4;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (RecordControlCoreComponent<InterfaceC692890Qzs>) 550));
        C694510R5y<Long> c694510R5y5 = new C694510R5y<>();
        this.f12517m = c694510R5y5;
        C694510R5y<Unit> c694510R5y6 = new C694510R5y<>();
        this.n = c694510R5y6;
        C694510R5y<C693820R3h> c694510R5y7 = new C694510R5y<>();
        this.o = c694510R5y7;
        C694510R5y<HashMap<String, String>> c694510R5y8 = new C694510R5y<>();
        this.p = c694510R5y8;
        C694510R5y<Unit> c694510R5y9 = new C694510R5y<>();
        this.q = c694510R5y9;
        C694510R5y c694510R5y10 = new C694510R5y();
        this.r = new C694510R5y<>();
        C692300Qyv<C0R58> c692300Qyv = new C692300Qyv<>(null);
        this.s = c692300Qyv;
        C694510R5y<C0R50> c694510R5y11 = new C694510R5y<>();
        this.f12518t = c694510R5y11;
        RxLiveEvent rxLiveEvent = new RxLiveEvent();
        this.u = rxLiveEvent;
        C694510R5y<C0R50> c694510R5y12 = new C694510R5y<>();
        this.v = c694510R5y12;
        C694510R5y<Unit> c694510R5y13 = new C694510R5y<>();
        this.w = c694510R5y13;
        C694510R5y<TimeSpeedModelExtension> c694510R5y14 = new C694510R5y<>();
        this.x = c694510R5y14;
        C694510R5y<Unit> c694510R5y15 = new C694510R5y<>();
        this.y = c694510R5y15;
        C694510R5y<Unit> c694510R5y16 = new C694510R5y<>();
        this.z = c694510R5y16;
        RxLiveEvent rxLiveEvent2 = new RxLiveEvent();
        this.A = rxLiveEvent2;
        C694510R5y<C0R0T> c694510R5y17 = new C694510R5y<>();
        this.B = c694510R5y17;
        Boolean bool = Boolean.TRUE;
        C692300Qyv<Boolean> c692300Qyv2 = new C692300Qyv<>(bool);
        this.C = c692300Qyv2;
        Boolean bool2 = Boolean.FALSE;
        C692300Qyv<Boolean> c692300Qyv3 = new C692300Qyv<>(bool2);
        this.D = c692300Qyv3;
        C692300Qyv<Boolean> c692300Qyv4 = new C692300Qyv<>(bool2);
        this.E = c692300Qyv4;
        this.F = new C692300Qyv<>(bool);
        C692300Qyv<Boolean> c692300Qyv5 = new C692300Qyv<>(bool);
        this.G = c692300Qyv5;
        C692300Qyv<Boolean> c692300Qyv6 = new C692300Qyv<>(bool);
        this.H = c692300Qyv6;
        this.I = new ArrayList();
        C692300Qyv<Boolean> c692300Qyv7 = new C692300Qyv<>(bool2);
        this.f12513J = c692300Qyv7;
        this.K = new C694510R5y<>();
        this.L = new C694510R5y<>();
        this.M = new C694510R5y<>();
        this.N = new C692300Qyv<>(0L);
        C692300Qyv<Boolean> c692300Qyv8 = new C692300Qyv<>(bool2);
        this.f12514O = c692300Qyv8;
        C694510R5y<C0RJX> c694510R5y18 = new C694510R5y<>();
        this.P = c694510R5y18;
        this.Q = new HashMap();
        this.R = C684430QmE.class;
        this.S = "general";
        this.T = true;
        this.U = new C0R5C();
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (RecordControlCoreComponent<InterfaceC692890Qzs>) 551));
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (RecordControlCoreComponent<InterfaceC692890Qzs>) 548));
        this.f12515X = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (RecordControlCoreComponent<InterfaceC692890Qzs>) 553));
        this.f12516Y = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (RecordControlCoreComponent<InterfaceC692890Qzs>) 554));
        this.Z = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (RecordControlCoreComponent<InterfaceC692890Qzs>) 549));
        this.L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (RecordControlCoreComponent<InterfaceC692890Qzs>) 547));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent");
        this.P0 = this;
        this.V0 = AFLambdaS314S0000000_16.get$arr$(561);
        this.b1 = AFLambdaS314S0000000_16.get$arr$(560);
        PublishSubject<AbstractC694140R4n> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.g1 = publishSubjectCreate;
        this.p1 = c694510R5y;
        this.u1 = c694510R5y3;
        this.v1 = c694510R5y2;
        this.x1 = c692300Qyv2;
        this.y1 = c692300Qyv3;
        this.C1 = new C692300Qyv<>(bool2);
        this.H1 = c692300Qyv7;
        this.L1 = c692300Qyv5;
        this.P1 = c692300Qyv6;
        this.T1 = c692300Qyv8;
        this.V1 = c692300Qyv4;
        this.b2 = new C694510R5y<>();
        this.p2 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (RecordControlCoreComponent<InterfaceC692890Qzs>) 552));
        this.u2 = c694510R5y5;
        this.v2 = c694510R5y6;
        this.x2 = c694510R5y7;
        this.y2 = c694510R5y8;
        this.C2 = c694510R5y9;
        this.G2 = c694510R5y10;
        PublishSubject<AbstractC694370R5k> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.H2 = publishSubjectCreate2;
        this.P2 = c694510R5y16;
        this.T2 = rxLiveEvent2;
        this.V2 = c694510R5y11;
        this.o3 = c694510R5y17;
        this.C3 = rxLiveEvent;
        this.G3 = c694510R5y12;
        this.H3 = c694510R5y13;
        this.P3 = c692300Qyv;
        this.V3 = c694510R5y14;
        this.b4 = c694510R5y4;
        this.k4 = c694510R5y15;
        this.l4 = c694510R5y18;
    }

    public final void F0(C692300Qyv<Boolean> c692300Qyv, C0R5P c0r5p, boolean z) {
        if (!c692300Qyv.getValue().booleanValue()) {
            if (z) {
                this.f12513J.LJFF(Boolean.TRUE);
            }
            c692300Qyv.LIZLLL(this);
            ((ArrayList) this.I).add(c692300Qyv);
            c692300Qyv.observe(this, new AObjectS209S0300000_16(c0r5p, c692300Qyv, this, 2));
        }
    }

    public final void I0(C692300Qyv<Boolean> c692300Qyv, boolean z, Function1<? super C0R5G, Unit> function1) {
        if (!c692300Qyv.getValue().booleanValue()) {
            if (z) {
                this.f12513J.LJFF(Boolean.TRUE);
            }
            c692300Qyv.LIZLLL(this);
            ((ArrayList) this.I).add(c692300Qyv);
            c692300Qyv.observe(this, new AObjectS209S0300000_16(function1, c692300Qyv, this, 3));
        }
    }
}

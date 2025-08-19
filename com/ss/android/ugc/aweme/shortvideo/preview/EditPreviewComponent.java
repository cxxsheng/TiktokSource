package com.ss.android.ugc.aweme.shortvideo.preview;

import X.C0R1K;
import X.C0S1H;
import X.C0S1J;
import X.C0S1K;
import X.C0S23;
import X.C0S24;
import X.C0S29;
import X.C0S2H;
import X.C0S6L;
import X.C0T5S;
import X.C2200071Aws;
import X.C635802Th;
import X.C693630R2o;
import X.C712410RqG;
import X.C713010RrE;
import X.C713310Rri;
import X.C714480Rtb;
import X.C714510Rte;
import X.C714970RuO;
import X.C715160Ruh;
import X.C715170Rui;
import X.C715190Ruk;
import X.C715290Ruu;
import X.C715310Ruw;
import X.C715330Ruy;
import X.C718700S0z;
import X.C719460S3x;
import X.C744800T3j;
import X.C908020Zcz;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC713140RrR;
import X.InterfaceC714950RuM;
import X.InterfaceC715100Rub;
import X.InterfaceC715110Ruc;
import X.InterfaceC715120Rud;
import X.InterfaceC716520Rwt;
import X.InterfaceC718980S2b;
import Y.AObjectS287S0100000_17;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.editor.preview.IAudioEffectParam;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.asve.editor.nlepro.operate.filter.NonComposerFilterParams;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.CukaieManifest;
import defpackage.v2;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VEVideoEditorDefaultImpl;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS7S0200001_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public class EditPreviewComponent<T extends InterfaceC716520Rwt> extends LogicComponent<T> implements InterfaceC716520Rwt, InterfaceC680210QfQ, BaseJediView {
    public final MutableLiveData<Unit> A;
    public final MutableLiveData<Pair<Unit, String>> B;
    public final MutableLiveData<Pair<Unit, String>> C;
    public boolean C1;
    public final MutableLiveData<Pair<Unit, String>> D;
    public final MutableLiveData<Pair<Boolean, Integer>> E;
    public final MutableLiveData<Pair<Boolean, Integer>> F;
    public final MutableLiveData<Pair<Boolean, Integer>> G;
    public final MutableLiveData<Pair<Unit, String>> H;
    public final ArrayList<EffectPointModel> H0;
    public final boolean H1;
    public final MutableLiveData<Unit> I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Pair<Boolean, Integer>> f12495J;
    public final MutableLiveData<Boolean> K;
    public final MutableLiveData<Integer> L;
    public final MutableLiveData<Boolean> L0;
    public SurfaceView L1;
    public final MutableLiveData<Integer> M;
    public final MutableLiveData<Boolean> N;

    /* renamed from: O, reason: collision with root package name */
    public final ConcurrentHashMap<Integer, MutableLiveData<String>> f12496O;
    public boolean P;
    public final MutableLiveData<C714970RuO> P0;
    public ImageView P1;
    public final MutableLiveData<Unit> Q;
    public final MutableLiveData<Unit> R;
    public final MutableLiveData<Unit> S;
    public final MutableLiveData<Boolean> T;
    public volatile boolean T1;
    public final Lazy U;
    public final Lazy V;
    public final MutableLiveData<Integer> V0;
    public FrameLayout V1;
    public final MutableLiveData W;

    /* renamed from: X, reason: collision with root package name */
    public final MutableLiveData<Boolean> f12497X;

    /* renamed from: Y, reason: collision with root package name */
    public final C908020Zcz<C713310Rri> f12498Y;
    public final C0S1J<C714970RuO> Z;
    public final ObjectContainer a;
    public final InterfaceC714950RuM b;
    public final MutableLiveData<IAudioEffectParam> b1;
    public boolean b2;
    public final Lazy c;
    public C715170Rui d;
    public final PreviewComponentConfigure e;
    public final C0S29 f;
    public final Lazy g;
    public final MutableLiveData<C715290Ruu> g1;
    public final Lazy h;
    public final Lazy i;
    public final MutableLiveData<C0T5S> j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C0S24> f12499m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final MutableLiveData<VEPreviewMusicParams> p1;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12500t;
    public final Lazy u;
    public final Lazy u1;
    public final MutableLiveData<Pair<Boolean, C744800T3j>> v;
    public final Lazy v1;
    public final MutableLiveData<Unit> w;
    public final MutableLiveData<Boolean> x;
    public final MutableLiveData<C719460S3x> x1;
    public final MutableLiveData<Unit> y;
    public final Lazy y1;
    public final MutableLiveData<Unit> z;

    public EditPreviewComponent() {
        throw null;
    }

    @Override // X.InterfaceC716520Rwt
    public void F81() {
    }

    public void V0() {
    }

    @Override // X.InterfaceC716520Rwt
    public final void iq0() {
        this.l = false;
    }

    @Override // X.InterfaceC716520Rwt
    public final void nf0() {
    }

    @Override // X.InterfaceC716520Rwt
    public final void pK0() {
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData Ax() {
        return this.L;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData Be() {
        return this.F;
    }

    public boolean D0() {
        return this.H1;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData<C719460S3x> E30() {
        return this.x1;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData JF() {
        return this.K;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData K31() {
        return this.w;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData<Integer> Oz() {
        return this.V0;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData PX() {
        return this.B;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData S() {
        return this.M;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData SH() {
        return this.N;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData Vi1() {
        return this.Q;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData X41() {
        return this.b1;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData Xf() {
        return this.f12495J;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData Xf1() {
        return this.H;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData<C715290Ruu> Z31() {
        return this.g1;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData aB() {
        return this.y;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData ao() {
        return this.p1;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData ax0() {
        return this.A;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData cJ0() {
        return this.G;
    }

    @Override // X.InterfaceC716520Rwt
    public final ArrayList<EffectPointModel> ci() {
        return this.H0;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData e5() {
        return this.x;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData f2() {
        return this.v;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData<C0T5S> getPerformanceInfo() {
        return this.j;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData hw() {
        return this.z;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData iU0() {
        return this.f12499m;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData k01() {
        return this.D;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData kD0() {
        return this.R;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData kM0() {
        return this.C;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData ke0() {
        return this.I;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData n4() {
        return this.P0;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData pQ0() {
        return this.L0;
    }

    @Override // X.InterfaceC716520Rwt
    public final InterfaceC714950RuM pY0() {
        return this.b;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData r4() {
        return this.E;
    }

    @Override // X.InterfaceC716520Rwt
    public final C908020Zcz<C713310Rri> s20() {
        return this.f12498Y;
    }

    @Override // X.InterfaceC716520Rwt
    public final C0S1J<C714970RuO> sg1() {
        return this.Z;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData tg1() {
        return this.T;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData ve0() {
        return this.S;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData wF0() {
        return this.W;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData H51() {
        return I0();
    }

    @Override // X.InterfaceC716520Rwt
    public MutableLiveData Ll() {
        return N0();
    }

    @Override // X.InterfaceC716520Rwt
    public final FrameLayout Qs() {
        return B0();
    }

    @Override // X.InterfaceC716520Rwt
    public final void XG0() {
        this.I.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716520Rwt
    public final void bg() {
        this.w.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716520Rwt
    public final void c11() {
        this.A.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC716520Rwt
    public final void finish() {
        this.z.setValue(Unit.INSTANCE);
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent");
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData jU() {
        return F0();
    }

    @Override // X.InterfaceC716520Rwt
    public final void lk1() {
        this.x.setValue(Boolean.FALSE);
    }

    public final ImageView A0() {
        ImageView imageView = this.P1;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("firstFrameView");
        return null;
    }

    public final FrameLayout B0() {
        FrameLayout frameLayout = this.V1;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("frameLayout");
        return null;
    }

    public final C0S1H E0() {
        VEVideoEditor vEVideoEditorSA = sA();
        if (vEVideoEditorSA != null) {
            return vEVideoEditorSA.LJJ();
        }
        return null;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData Ei1() {
        return (MutableLiveData) this.k.getValue();
    }

    public final MutableLiveData<InterfaceC718980S2b> F0() {
        return (MutableLiveData) this.i.getValue();
    }

    @Override // X.InterfaceC716520Rwt
    public final int G61() {
        return getSurfaceView().getWidth();
    }

    public final MutableLiveData<C714510Rte> I0() {
        return (MutableLiveData) this.p.getValue();
    }

    public final MutableLiveData<C0S1H> N0() {
        return (MutableLiveData) this.f12500t.getValue();
    }

    @Override // X.InterfaceC716520Rwt
    public final ViewGroup.MarginLayoutParams NQ() {
        ViewGroup.LayoutParams layoutParams = getSurfaceView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return (ViewGroup.MarginLayoutParams) layoutParams;
    }

    @Override // X.InterfaceC716520Rwt
    public final int RF() {
        return getSurfaceView().getHeight();
    }

    @Override // X.InterfaceC716520Rwt
    public MutableLiveData<Boolean> Sh() {
        return (MutableLiveData) this.U.getValue();
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.c.getValue();
    }

    @Override // X.InterfaceC716520Rwt
    public MutableLiveData<Bitmap> getFirstFrameBitmap() {
        return (MutableLiveData) this.V.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final SurfaceView getSurfaceView() {
        SurfaceView surfaceView = this.L1;
        if (surfaceView != null) {
            return surfaceView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
        return null;
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData gt() {
        return (MutableLiveData) this.u.getValue();
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData hZ() {
        return (MutableLiveData) this.r.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public void onResume() {
        T0(new ALambdaS848S0100000_17(this, (EditPreviewComponent<InterfaceC716520Rwt>) 193));
        super.onResume();
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData<C713010RrE> pN() {
        return (MutableLiveData) this.u1.getValue();
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData qO() {
        return (MutableLiveData) this.y1.getValue();
    }

    @Override // X.InterfaceC716520Rwt
    public final VEVideoEditor sA() {
        return (VEVideoEditor) this.h.getValue();
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData<Boolean> uq0() {
        return (MutableLiveData) this.v1.getValue();
    }

    public VEVideoEditor x0() {
        return new VEVideoEditorDefaultImpl(this.e.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor());
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData xa0() {
        return (MutableLiveData) this.n.getValue();
    }

    @Override // X.InterfaceC716520Rwt
    public final MutableLiveData xs0() {
        return (MutableLiveData) this.q.getValue();
    }

    public final C2200071Aws z0() {
        VEVideoEditor vEVideoEditorSA = sA();
        if (vEVideoEditorSA != null) {
            return vEVideoEditorSA.LJI;
        }
        return null;
    }

    public void O0() {
        I0().observe(this, new AObjectS287S0100000_17(this, 27));
        I0().observe(this, new C718700S0z());
    }

    @Override // com.bytedance.als.LogicComponent
    public void onDestroy() {
        this.e.LJIIJ.invoke(new C0S2H() { // from class: X.0S2G
        }, new Runnable(this) { // from class: X.0Ryj
            public CallbackRunnable _d_p;
            public final /* synthetic */ EditPreviewComponent<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.N0().setValue(null);
                this.a.e.getClass();
                C0S1H c0s1hE0 = this.a.E0();
                if (c0s1hE0 != null) {
                    c0s1hE0.destroy();
                }
                this.a.t0();
            }
        });
        super.onDestroy();
    }

    public int P0() {
        VEVideoEditor vEVideoEditorSA = sA();
        if (vEVideoEditorSA != null) {
            vEVideoEditorSA.LJIJJ = new InterfaceC715110Ruc(this) { // from class: X.0S1h
                public final /* synthetic */ EditPreviewComponent<T> LIZ;

                {
                    this.LIZ = this;
                }

                @Override // X.InterfaceC715110Ruc
                public final void LIZ() {
                    this.LIZ.getClass();
                    EditPreviewComponent<T> editPreviewComponent = this.LIZ;
                    if (!editPreviewComponent.C1) {
                        editPreviewComponent.C1 = true;
                        CukaieManifest.LJFF().d("receive prepare done event");
                        this.LIZ.e.LJFF.getClass();
                        this.LIZ.Q.postValue(Unit.INSTANCE);
                    }
                    if (this.LIZ.e.LIZIZ.invoke().booleanValue()) {
                        CukaieManifest.LJFF().d("receive prepare done event persist");
                        this.LIZ.R.postValue(Unit.INSTANCE);
                    }
                }
            };
        }
        VEVideoEditor vEVideoEditorSA2 = sA();
        if (vEVideoEditorSA2 != null) {
            vEVideoEditorSA2.LJIJJLI = new InterfaceC715100Rub(this) { // from class: X.0Ryi
                public final /* synthetic */ EditPreviewComponent<T> LIZ;

                {
                    this.LIZ = this;
                }

                @Override // X.InterfaceC715100Rub
                public final void LIZ(float f) {
                    C0T5S c0t5sLIZ;
                    MutableLiveData<C0T5S> mutableLiveData = this.LIZ.j;
                    C0T5S value = mutableLiveData.getValue();
                    if (value != null) {
                        c0t5sLIZ = C0T5S.LIZ(value, 0.0f, 0, 0, f, 7);
                    } else {
                        c0t5sLIZ = null;
                    }
                    mutableLiveData.postValue(c0t5sLIZ);
                }

                @Override // X.InterfaceC715100Rub
                public final void LIZIZ(float f) {
                    C0T5S c0t5sLIZ;
                    MutableLiveData<C0T5S> mutableLiveData = this.LIZ.j;
                    C0T5S value = mutableLiveData.getValue();
                    if (value != null) {
                        c0t5sLIZ = C0T5S.LIZ(value, f, 0, 0, 0.0f, 14);
                    } else {
                        c0t5sLIZ = null;
                    }
                    mutableLiveData.postValue(c0t5sLIZ);
                }

                @Override // X.InterfaceC715100Rub
                public final void LIZJ(int i) {
                    C0T5S c0t5sLIZ;
                    MutableLiveData<C0T5S> mutableLiveData = this.LIZ.j;
                    C0T5S value = mutableLiveData.getValue();
                    if (value != null) {
                        c0t5sLIZ = C0T5S.LIZ(value, 0.0f, 0, i, 0.0f, 11);
                    } else {
                        c0t5sLIZ = null;
                    }
                    mutableLiveData.postValue(c0t5sLIZ);
                }

                @Override // X.InterfaceC715100Rub
                public final void LIZLLL(int i) {
                    C0T5S c0t5sLIZ;
                    MutableLiveData<C0T5S> mutableLiveData = this.LIZ.j;
                    C0T5S value = mutableLiveData.getValue();
                    if (value != null) {
                        c0t5sLIZ = C0T5S.LIZ(value, 0.0f, i, 0, 0.0f, 13);
                    } else {
                        c0t5sLIZ = null;
                    }
                    mutableLiveData.postValue(c0t5sLIZ);
                }
            };
        }
        VEVideoEditor vEVideoEditorSA3 = sA();
        if (vEVideoEditorSA3 != null) {
            vEVideoEditorSA3.LJIL = new InterfaceC715120Rud(this) { // from class: X.0S27
                public final /* synthetic */ EditPreviewComponent<T> LIZ;

                {
                    this.LIZ = this;
                }

                @Override // X.InterfaceC715120Rud
                public final void LIZ(int i, int i2, int i3) {
                    ((LiveData) this.LIZ.k.getValue()).postValue(new C0S2M(i, i2, i3));
                }
            };
        }
        VEVideoEditor vEVideoEditorSA4 = sA();
        if (vEVideoEditorSA4 != null) {
            return vEVideoEditorSA4.LJJII(getActivity(), this.b, getSurfaceView(), this);
        }
        return -1;
    }

    public void U0() {
        VEVideoEditor vEVideoEditorSA = sA();
        if (vEVideoEditorSA != null) {
            vEVideoEditorSA.LJIJI().LJJJI(new C715330Ruy(vEVideoEditorSA));
        }
        VEVideoEditor vEVideoEditorSA2 = sA();
        if (vEVideoEditorSA2 != null) {
            vEVideoEditorSA2.LJJIJ(this.f12496O);
        }
        VEVideoEditor vEVideoEditorSA3 = sA();
        if (vEVideoEditorSA3 != null) {
            vEVideoEditorSA3.LJJIII(D0());
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public void onStart() {
        T0(new ALambdaS848S0100000_17(this, (EditPreviewComponent<InterfaceC716520Rwt>) 194));
        super.onStart();
        this.e.LJFF.getClass();
        if (this.b2) {
            V0();
            VEVideoEditor vEVideoEditorSA = sA();
            if (vEVideoEditorSA != null) {
                vEVideoEditorSA.LJJIII(true);
            }
            Q0(false);
            CukaieManifest.LJFF().i("AudioFadeout || EditPreviewComponent#onStart prepare");
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public void onStop() {
        this.P = true;
        ALambdaS542S0200000_17 aLambdaS542S0200000_17 = new ALambdaS542S0200000_17(this, new ALambdaS848S0100000_17(this, (EditPreviewComponent<InterfaceC716520Rwt>) 196), (Function0<Unit>) 21);
        ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(aLambdaS542S0200000_17, (Function0<Unit>) 195);
        PreviewComponentConfigure previewComponentConfigure = this.e;
        if (!previewComponentConfigure.LJII) {
            previewComponentConfigure.getClass();
            aLambdaS848S0100000_17.invoke();
        }
        T0(new ALambdaS542S0200000_17(this, aLambdaS542S0200000_17, (Function0<Unit>) 20));
        super.onStop();
    }

    public final void t0() {
        if (this.e.LJIIJJI && Ll().getValue() != 0) {
            T value = Ll().getValue();
            Intrinsics.checkNotNull(value);
            C715310Ruw.LIZLLL("clearBitmapRender", (C0S1H) value, AFLambdaS373S0000000_17.get$arr$(58));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        C0S1H c0s1hLJJ;
        super.onCreate();
        P0();
        U0();
        IAudioEffectParam veAudioEffectParam = this.b.getVeAudioEffectParam();
        if (veAudioEffectParam != null) {
            C715310Ruw.LJ("EditPreviewComponent#veAudioEffectParam", new ALambdaS542S0200000_17(veAudioEffectParam, (IAudioEffectParam) this, (EditPreviewComponent<InterfaceC716520Rwt>) 22));
        }
        MutableLiveData<C0S1H> mutableLiveDataN0 = N0();
        VEVideoEditor vEVideoEditorSA = sA();
        if (vEVideoEditorSA != null) {
            c0s1hLJJ = vEVideoEditorSA.LJJ();
        } else {
            c0s1hLJJ = null;
        }
        mutableLiveDataN0.setValue(c0s1hLJJ);
        C0S1H value = N0().getValue();
        if (value != null) {
            value.LLIIIL(new ALambdaS901S0100000_17(this, (EditPreviewComponent<InterfaceC716520Rwt>) 161));
        }
        ((LiveData) this.u.getValue()).setValue(z0());
        VEVideoEditor vEVideoEditorSA2 = sA();
        if (vEVideoEditorSA2 != null) {
            MutableLiveData<C715290Ruu> previewControlLiveData = this.g1;
            Intrinsics.checkNotNullParameter(previewControlLiveData, "previewControlLiveData");
            vEVideoEditorSA2.LJJIIJZLJL = previewControlLiveData;
        }
        F0().setValue(u0(this.e.LIZLLL.invoke()));
        VEVideoEditor vEVideoEditorSA3 = sA();
        if (vEVideoEditorSA3 != null) {
            vEVideoEditorSA3.LJIIJJI = F0().getValue();
        }
        ((LiveData) this.n.getValue()).setValue(new InterfaceC713140RrR(this) { // from class: X.0Rul
            public final /* synthetic */ EditPreviewComponent<InterfaceC716520Rwt> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC713140RrR
            public final float LIZ(FilterBean filterBean) {
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                float fLIZLLL = C1369560ldP.LIZLLL(filterBean);
                if (fLIZLLL == 0.0f) {
                    EditPreviewComponent<InterfaceC716520Rwt> editPreviewComponent = this.LIZ;
                    String filterFolder = filterBean.getFilterFolder();
                    Intrinsics.checkNotNullExpressionValue(filterFolder, "getFilterFolder(...)");
                    editPreviewComponent.getClass();
                    C0S1H value2 = editPreviewComponent.N0().getValue();
                    if (value2 != null) {
                        return value2.LIZ(filterFolder);
                    }
                    return 0.0f;
                }
                return fLIZLLL;
            }
        });
        this.f12499m.observe(this, new C718700S0z());
        this.f12499m.observe(this, new AObjectS287S0100000_17(this, 30));
        if (this.e.LJI) {
            this.f12499m.postValue(new C0S24(this.f.LIZ, (String) null, true, false, false));
        }
        VEVideoEditor vEVideoEditorSA4 = sA();
        if (vEVideoEditorSA4 != null) {
            vEVideoEditorSA4.LJ = this.b1;
        }
        this.f12498Y.observe(this, new AObjectS287S0100000_17(this, 36));
        this.f12498Y.observe(this, new C718700S0z());
        VEVideoEditor vEVideoEditorSA5 = sA();
        if (vEVideoEditorSA5 != null) {
            vEVideoEditorSA5.LJFF = this.H0;
        }
        this.Z.LIZ(this, new C0S1K(this) { // from class: X.0Rue
            public final /* synthetic */ EditPreviewComponent<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.C0S1K
            public final void LIZ(Object obj, Object obj2) {
                C714970RuO c714970RuO = (C714970RuO) obj;
                C714970RuO c714970RuO2 = (C714970RuO) obj2;
                C0S1H c0s1hE0 = this.LIZ.E0();
                if (c0s1hE0 != null) {
                    C715310Ruw.LIZLLL("EditPreviewComponent#changeTimeEffect", c0s1hE0, new ALambdaS240S0300000_17((EditPreviewComponent) this.LIZ, (EditPreviewComponent<Object>) c714970RuO, c714970RuO2, (C714970RuO) 23));
                }
            }
        });
        this.Z.observe(this, new C718700S0z());
        VEVideoEditor vEVideoEditorSA6 = sA();
        if (vEVideoEditorSA6 != null) {
            vEVideoEditorSA6.LIZJ = this.L0;
        }
        VEVideoEditor vEVideoEditorSA7 = sA();
        if (vEVideoEditorSA7 != null) {
            vEVideoEditorSA7.LIZLLL = this.P0;
        }
        this.g1.observe(this, new AObjectS287S0100000_17(this, 32));
        ((LiveData) this.o.getValue()).observe(this, new AObjectS287S0100000_17(this, 35));
        ((LiveData) this.o.getValue()).observe(this, new C718700S0z());
        O0();
        ((LiveData) this.r.getValue()).observe(this, new AObjectS287S0100000_17(this, 34));
        uq0().observe(this, new AObjectS287S0100000_17(this, 31));
        ((LiveData) this.s.getValue()).observe(this, new AObjectS287S0100000_17(this, 33));
        MutableLiveData mutableLiveData = this.W;
        Intrinsics.checkNotNull(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<android.view.SurfaceView>");
        mutableLiveData.setValue(getSurfaceView());
    }

    @Override // X.InterfaceC716520Rwt
    public final void Ap0(String str) {
        this.B.setValue(new Pair<>(Unit.INSTANCE, str));
    }

    @Override // X.InterfaceC716520Rwt
    public void CE0(C714510Rte musicStartChangeOp) {
        Intrinsics.checkNotNullParameter(musicStartChangeOp, "musicStartChangeOp");
        I0().setValue(musicStartChangeOp);
    }

    @Override // X.InterfaceC716520Rwt
    public final void HQ(String str) {
        this.C.setValue(new Pair<>(Unit.INSTANCE, str));
    }

    public final void Q0(boolean z) {
        CukaieManifest.LJFF().d("AudioFadeout || EditPreviewComponent#markEngineReleaseState");
        this.b2 = z;
    }

    public final void T0(Function0<Unit> function0) {
        PreviewComponentConfigure previewComponentConfigure = this.e;
        if (previewComponentConfigure.LJII) {
            previewComponentConfigure.getClass();
            function0.invoke();
        }
    }

    @Override // X.InterfaceC716520Rwt
    public final void TX0(int i) {
        this.L.setValue(Integer.valueOf(i));
    }

    @Override // X.InterfaceC716520Rwt
    public final void Uh1(boolean z) {
        this.x.setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC716520Rwt
    public final void WC(boolean z) {
        ((LiveData) this.q.getValue()).setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC716520Rwt
    public final void WF(boolean z) {
        this.N.setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC716520Rwt
    public final void fv(String str) {
        this.H.setValue(new Pair<>(Unit.INSTANCE, str));
    }

    @Override // X.InterfaceC716520Rwt
    public final void ib0(C719460S3x previewScaleOp) {
        Intrinsics.checkNotNullParameter(previewScaleOp, "previewScaleOp");
        this.x1.setValue(previewScaleOp);
    }

    @Override // X.InterfaceC716520Rwt
    public final void iy(int i) {
        this.M.setValue(Integer.valueOf(i));
    }

    @Override // X.InterfaceC716520Rwt
    public final void t3(boolean z) {
        C2200071Aws c2200071AwsZ0 = z0();
        if (c2200071AwsZ0 != null) {
            c2200071AwsZ0.LIZJ(z, false);
        }
    }

    public InterfaceC718980S2b u0(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return C0S23.LIZ(tag);
    }

    @Override // X.InterfaceC716520Rwt
    public final void vT0(String str) {
        this.D.setValue(new Pair<>(Unit.INSTANCE, str));
    }

    @Override // X.InterfaceC716520Rwt
    public final void Co(C715160Ruh effectOp) {
        Intrinsics.checkNotNullParameter(effectOp, "effectOp");
        VEVideoEditor vEVideoEditorSA = sA();
        if (vEVideoEditorSA != null) {
            this.e.LJ.invoke();
            vEVideoEditorSA.LJI(effectOp);
        }
    }

    public void XL0(VEVolumeChangeOp volumeChangeOp) {
        Intrinsics.checkNotNullParameter(volumeChangeOp, "volumeChangeOp");
        C635802Th.LIZ((MutableLiveData) this.o.getValue(), volumeChangeOp);
    }

    @Override // X.InterfaceC716520Rwt
    public final void Y61(C714480Rtb soundLoopChangeOp) {
        Intrinsics.checkNotNullParameter(soundLoopChangeOp, "soundLoopChangeOp");
        ((LiveData) this.r.getValue()).setValue(soundLoopChangeOp);
    }

    @Override // X.InterfaceC716520Rwt
    public final void YB(C0S24 op) {
        Intrinsics.checkNotNullParameter(op, "op");
        this.f12499m.setValue(op);
        FilterBean filterBean = op.LIZIZ;
        if (filterBean != null) {
            C0S29 c0s29 = this.f;
            c0s29.getClass();
            c0s29.LIZ = filterBean;
        }
    }

    @Override // X.InterfaceC716520Rwt
    public final void s00(C715170Rui param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.d = param;
        VEVideoEditor vEVideoEditorSA = sA();
        if (vEVideoEditorSA != null) {
            vEVideoEditorSA.LJJIJIIJIL(param);
        }
    }

    @Override // X.InterfaceC716520Rwt
    public final void vJ0(int i) {
        this.G.setValue(new Pair<>(Boolean.FALSE, Integer.valueOf(i)));
    }

    @Override // X.InterfaceC716520Rwt
    public final LiveData<String> cT0(int i) {
        if (this.f12496O.get(Integer.valueOf(i)) == null) {
            this.f12496O.put(Integer.valueOf(i), new MutableLiveData<>());
        }
        return this.f12496O.get(Integer.valueOf(i));
    }

    public void e9(boolean z) {
        FilterBean filterBean;
        VEVideoEditor vEVideoEditorSA = sA();
        if (vEVideoEditorSA != null) {
            C0S24 value = this.f12499m.getValue();
            if (value != null) {
                filterBean = value.LIZIZ;
            } else {
                filterBean = null;
            }
            vEVideoEditorSA.LJIILJJIL(filterBean);
        }
        C0S29 c0s29 = this.f;
        FilterBean filterBean2 = (FilterBean) DataFunctionsKt.LIZIZ.getValue();
        c0s29.getClass();
        Intrinsics.checkNotNullParameter(filterBean2, "<set-?>");
        c0s29.LIZ = filterBean2;
    }

    public boolean fG0(VEPreviewMusicParams params) {
        C0S1H c0s1hE0;
        Intrinsics.checkNotNullParameter(params, "params");
        C635802Th.LIZ(this.p1, params);
        C715170Rui c715170Rui = this.d;
        if (c715170Rui != null && (!Intrinsics.areEqual(c715170Rui.LJFF, params.f)) && (c0s1hE0 = E0()) != null) {
            C715310Ruw.LIZLLL("EditPreviewComponent#changeMusic", c0s1hE0, new ALambdaS901S0100000_17(c715170Rui, BalanceExecutionNormalLow.ID));
        }
        VEVideoEditor vEVideoEditorSA = sA();
        if (vEVideoEditorSA != null) {
            return vEVideoEditorSA.LJIIJ(params);
        }
        return false;
    }

    public void s0(C0S24 c0s24) {
        if (c0s24 != null) {
            if (!c0s24.LIZJ) {
                VEVideoEditor vEVideoEditorSA = sA();
                if (vEVideoEditorSA != null) {
                    vEVideoEditorSA.LJIIIZ(c0s24.LIZIZ, this.e.LIZ.invoke().booleanValue());
                    return;
                }
                return;
            }
            FilterBean filterBean = c0s24.LIZIZ;
            if (filterBean == null) {
                return;
            }
            String str = c0s24.LIZLLL;
            VEVideoEditor vEVideoEditorSA2 = sA();
            if (vEVideoEditorSA2 == null) {
                return;
            }
            vEVideoEditorSA2.LJII(filterBean, str);
        }
    }

    @Override // X.InterfaceC716520Rwt
    public final void Lq(boolean z, C744800T3j c744800T3j) {
        this.v.setValue(TuplesKt.to(Boolean.valueOf(z), c744800T3j));
    }

    @Override // X.InterfaceC716520Rwt
    public final void Cp0(int i, boolean z) {
        this.K.setValue(Boolean.valueOf(z));
        this.f12495J.setValue(new Pair<>(Boolean.valueOf(z), Integer.valueOf(i)));
    }

    @Override // X.InterfaceC716520Rwt
    public final void VF(int i, boolean z) {
        this.E.setValue(new Pair<>(Boolean.valueOf(z), Integer.valueOf(i)));
    }

    @Override // X.InterfaceC716520Rwt
    public final void kd0(int i, boolean z) {
        this.F.setValue(new Pair<>(Boolean.valueOf(z), Integer.valueOf(i)));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // X.InterfaceC716520Rwt
    public final void tc(boolean z, boolean z2, boolean z3) {
        ((LiveData) this.y1.getValue()).setValue(new Triple(Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)));
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Ruk] */
    public void sV0(final FilterBean filterBean, final FilterBean filterBean2, float f) {
        final float fAbs;
        if (filterBean != null && filterBean2 != null) {
            if (f < 0.0f) {
                fAbs = Math.abs(f);
            } else {
                fAbs = 1 - f;
            }
            C0S1H value = N0().getValue();
            if (value != null) {
                if (this.e.LIZ.invoke().booleanValue()) {
                    final ?? r8 = new InterfaceC713140RrR(this) { // from class: X.0Ruk
                        public final /* synthetic */ EditPreviewComponent<T> LIZ;

                        {
                            this.LIZ = this;
                        }

                        @Override // X.InterfaceC713140RrR
                        public final float LIZ(FilterBean filterBean3) {
                            Intrinsics.checkNotNullParameter(filterBean3, "filterBean");
                            float fLIZLLL = C1369560ldP.LIZLLL(filterBean3);
                            if (fLIZLLL == 0.0f) {
                                EditPreviewComponent<T> editPreviewComponent = this.LIZ;
                                String filterFolder = filterBean3.getFilterFolder();
                                Intrinsics.checkNotNullExpressionValue(filterFolder, "getFilterFolder(...)");
                                editPreviewComponent.getClass();
                                C0S1H value2 = editPreviewComponent.N0().getValue();
                                if (value2 != null) {
                                    return value2.LIZ(filterFolder);
                                }
                                return 0.0f;
                            }
                            return fLIZLLL;
                        }
                    };
                    C715310Ruw.LIZLLL("EditPreviewComponent.setFilterOnFling_new", value, new Function1<C712410RqG, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent$setFilterOnFling$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C712410RqG c712410RqG) {
                            C712410RqG editorPro = c712410RqG;
                            Intrinsics.checkNotNullParameter(editorPro, "editorPro");
                            NonComposerFilterParams nonComposerFilterParams = new NonComposerFilterParams(NonComposerFilterParams.Type.COLOR_NO_COMPOSER);
                            FilterBean filterBean3 = filterBean;
                            FilterBean filterBean4 = filterBean2;
                            float f2 = fAbs;
                            EditPreviewComponent<T> editPreviewComponent = this;
                            C715190Ruk c715190Ruk = r8;
                            nonComposerFilterParams.LIZIZ = filterBean3.getFilterFolder();
                            nonComposerFilterParams.LJ = filterBean4.getFilterFolder();
                            filterBean3.getResId();
                            nonComposerFilterParams.LJI = f2;
                            nonComposerFilterParams.LIZLLL = true;
                            InterfaceC718980S2b value2 = editPreviewComponent.F0().getValue();
                            Intrinsics.checkNotNull(value2);
                            nonComposerFilterParams.LIZJ = C0S6L.LIZLLL(filterBean3, value2, c715190Ruk);
                            InterfaceC718980S2b value3 = editPreviewComponent.F0().getValue();
                            Intrinsics.checkNotNull(value3);
                            nonComposerFilterParams.LJFF = C0S6L.LIZLLL(filterBean4, value3, c715190Ruk);
                            editorPro.LJI().LJJIII(nonComposerFilterParams);
                            return Unit.INSTANCE;
                        }
                    });
                } else {
                    C715310Ruw.LIZLLL("EditPreviewComponent.setFilterOnFling", value, new ALambdaS7S0200001_17(filterBean, filterBean2, fAbs, 0));
                }
            }
        }
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.0S2U, android.view.SurfaceView] */
    public EditPreviewComponent(ObjectContainer diContainer, InterfaceC714950RuM params, Function1 function1, int i) {
        function1 = (i & 4) != 0 ? null : function1;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = diContainer;
        this.b = params;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, (EditPreviewComponent<InterfaceC716520Rwt>) 187));
        PreviewComponentConfigure previewComponentConfigure = new PreviewComponentConfigure();
        this.e = previewComponentConfigure;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, (EditPreviewComponent<InterfaceC716520Rwt>) BuildConfig.VERSION_CODE));
        if (function1 != null) {
            function1.invoke(previewComponentConfigure);
        }
        this.V1 = new FrameLayout(getActivity());
        final FragmentActivity activity = getActivity();
        ?? r1 = new SurfaceView(activity) { // from class: X.0S2U
            public SurfaceHolderC1115160f15 a = new SurfaceHolderC1115160f15(super.getHolder());

            @Override // android.view.SurfaceView
            public SurfaceHolder getHolder() {
                return this.a;
            }

            public void setEditorOptimizer(InterfaceC1115180f17 interfaceC1115180f17) {
                SurfaceHolderC1115160f15 surfaceHolderC1115160f15 = this.a;
                if (surfaceHolderC1115160f15 != null) {
                    surfaceHolderC1115160f15.LJFF = interfaceC1115180f17;
                }
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pre2.sur11.StickyHolderSurfaceView", "com_ss_android_ugc_aweme_shortvideo_preview_surfaceview_StickyHolderSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        r1.setEditorOptimizer(previewComponentConfigure.LJIIIZ);
        this.L1 = r1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getSurfaceView(), new FrameLayout.LayoutParams(-1, -1));
        B0().addView(getSurfaceView());
        this.P1 = new ImageView(getActivity());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(A0(), new FrameLayout.LayoutParams(-1, -1));
        B0().addView(A0());
        A0().setScaleType(ImageView.ScaleType.FIT_XY);
        this.f = new C0S29();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, (EditPreviewComponent<InterfaceC716520Rwt>) 197));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(134));
        MutableLiveData<C0T5S> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new C0T5S(0));
        this.j = mutableLiveData;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(138));
        this.l = true;
        this.f12499m = new MutableLiveData<>();
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(133));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(139));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(135));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(912));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(136));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(913));
        this.f12500t = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(137));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(132));
        this.v = new MutableLiveData<>();
        new MutableLiveData();
        this.w = new MutableLiveData<>();
        this.x = new MutableLiveData<>();
        this.y = new MutableLiveData<>();
        this.z = new MutableLiveData<>();
        this.A = new MutableLiveData<>();
        this.B = new MutableLiveData<>();
        this.C = new MutableLiveData<>();
        this.D = new MutableLiveData<>();
        this.E = new MutableLiveData<>();
        this.F = new MutableLiveData<>();
        this.G = new MutableLiveData<>();
        this.H = new MutableLiveData<>();
        this.I = new MutableLiveData<>();
        this.f12495J = new MutableLiveData<>();
        this.K = new MutableLiveData<>();
        new MutableLiveData();
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.N = new MutableLiveData<>();
        this.f12496O = new ConcurrentHashMap<>();
        Intrinsics.checkNotNullExpressionValue(Task.forResult(null), "forResult(...)");
        new TaskCompletionSource();
        this.Q = new MutableLiveData<>();
        this.R = new MutableLiveData<>();
        this.S = new MutableLiveData<>();
        this.T = new MutableLiveData<>();
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, (EditPreviewComponent<InterfaceC716520Rwt>) 192));
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, (EditPreviewComponent<InterfaceC716520Rwt>) 191));
        this.W = new MutableLiveData();
        this.f12497X = new MutableLiveData<>();
        this.f12498Y = new C908020Zcz<>();
        this.Z = new C0S1J<>();
        this.H0 = new ArrayList<>();
        this.L0 = new MutableLiveData<>();
        this.P0 = new MutableLiveData<>();
        this.V0 = new MutableLiveData<>();
        this.b1 = new MutableLiveData<>();
        this.g1 = new MutableLiveData<>();
        this.p1 = new MutableLiveData<>();
        new MutableLiveData();
        this.u1 = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(140));
        this.v1 = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(914));
        this.x1 = new MutableLiveData<>();
        this.y1 = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(428));
        this.H1 = true;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}

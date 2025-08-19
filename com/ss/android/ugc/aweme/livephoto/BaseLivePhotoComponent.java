package com.ss.android.ugc.aweme.livephoto;

import O.O;
import X.AbstractC2274651Dts;
import X.AbstractC692230Qyo;
import X.C0MDL;
import X.C680150QfK;
import X.C680170QfM;
import X.C691830QyA;
import X.C692010QyS;
import X.C692100Qyb;
import X.C692160Qyh;
import X.C692220Qyn;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC691210QxA;
import X.InterfaceC699930RQu;
import Y.AObjectS286S0100000_16;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.livephoto.LivePhotoState;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEException;
import com.ss.android.vesdk.VERecordMode;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS1003S0100000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes9.dex */
public abstract class BaseLivePhotoComponent<T extends InterfaceC691210QxA> extends LogicComponent<T> implements InterfaceC691210QxA, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] y;
    public final ObjectContainer a;
    public final C691830QyA b;
    public final CoroutineScope c;
    public final C680150QfK d;
    public final C692010QyS e;
    public final CopyOnWriteArrayList<Function0<Unit>> f;
    public int g;
    public volatile boolean h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final Lazy k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11088m;
    public boolean n;
    public volatile boolean o;
    public volatile boolean p;
    public volatile boolean q;
    public final Lazy r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final List<LivePhotoState> f11089t;
    public final List<LivePhotoState> u;
    public final AObjectS286S0100000_16 v;
    public final AObjectS286S0100000_16 w;
    public final Function3<Integer, Integer, String, Unit> x;

    public void A0(int i, boolean z) {
    }

    public abstract void B0();

    public abstract void N0(boolean z);

    public abstract Object Q0(String str, Continuation<? super String> continuation);

    public abstract LivePhotoModel t0();

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
    }

    @Override // X.InterfaceC691210QxA
    public final boolean Cu() {
        if (this.e.LIZJ.getValue() == LivePhotoState.SWITCHING_TO_NORMAL) {
            return true;
        }
        return false;
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.d.getValue(this, y[0]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.i.getValue(this, y[1]);
    }

    @Override // X.InterfaceC691210QxA
    public final boolean jF() {
        return this.u.contains(this.e.LIZJ.getValue());
    }

    public final ICaptureSessionProtoService l0() {
        return (ICaptureSessionProtoService) this.r.getValue();
    }

    public final boolean x0() {
        if (this.e.LIZJ.getValue() == LivePhotoState.PRE_RECORDING) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC691210QxA
    public final boolean sF() {
        return !this.f11089t.contains(this.e.LIZJ.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BaseLivePhotoComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BaseLivePhotoComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(BaseLivePhotoComponent.class, "recordControlApi", "getRecordControlApi()Lcom/ss/android/ugc/aweme/shortvideo/recordcontrol/AwemeRecordControlComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0() {
        if (!this.b.LIZLLL) {
            E0(new ALambdaS900S0100000_16(this, 304));
            return;
        }
        F0();
        C692010QyS c692010QyS = this.e;
        T value = c692010QyS.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c692010QyS.LIZ(new C692100Qyb((LivePhotoState) value));
    }

    @Override // X.InterfaceC691210QxA
    public final boolean mE0() {
        if (this.e.LIZJ.getValue() != LivePhotoState.START && this.e.LIZJ.getValue() != LivePhotoState.END) {
            return false;
        }
        AwemeLivePhotoComponent awemeLivePhotoComponent = (AwemeLivePhotoComponent) this;
        if (!awemeLivePhotoComponent.c1() || !awemeLivePhotoComponent.vs()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.als.LogicComponent
    public void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.cancel$default(this.c, null, 1, null);
        this.e.LJ.LIZ(this.v);
        this.e.LIZJ.LIZ(this.w);
        l0().getRecordCallbackRegistry().unRegisterExternalOnInfoCallback(this.x);
        this.f.clear();
    }

    public void F0() {
        l0().getMediaController().changeRecordMode(VERecordMode.DEFAULT);
        l0().getMediaController().LJJJJLI(AFLambdaS371S0000000_16.get$arr$(110));
        try {
            CukaieManifest.LJFF().i("livephoto clear all frags");
            l0().getMediaController().clearAllFrags();
        } catch (VEException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv219.bas117", "res6recafpre30sto8", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
            CukaieManifest.LJFF().i(O.C("livephoto ", e.getMessage()));
        }
    }

    public int T0() {
        int currentMotionPhotoDuration = l0().getMediaController().getCurrentMotionPhotoDuration();
        int i = this.b.LIZJ;
        l0().getMediaController().LJJJJJ(true);
        l0().getMediaController().motionPhotoFlush(i);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto: updateRecordDuration, currentDuration:");
        sb.append(currentMotionPhotoDuration / 1000);
        sb.append(", targetDuration:");
        sb.append(i);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        return currentMotionPhotoDuration;
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        getCameraApiComponent().rK0().observe(this, new AObjectS286S0100000_16(this, 110));
        getCameraApiComponent().F71().observe(this, new AObjectS286S0100000_16(this, 111));
        getCameraApiComponent().O21().observe(this, new AObjectS286S0100000_16(this, 112));
        this.e.LJ.LJ(this.v);
        this.e.LIZJ.LIZIZ(this.w);
        l0().getRecordCallbackRegistry().registerExternalOnInfoCallback(this.x);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onFirstFrameEvent() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto on first frame, shouldStart: ");
        AwemeLivePhotoComponent awemeLivePhotoComponent = (AwemeLivePhotoComponent) this;
        sb.append(awemeLivePhotoComponent.c1());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        final boolean z = false;
        this.n = false;
        C692010QyS c692010QyS = this.e;
        T value = c692010QyS.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        final LivePhotoState livePhotoState = (LivePhotoState) value;
        if (awemeLivePhotoComponent.c1() && awemeLivePhotoComponent.vs()) {
            z = true;
        }
        c692010QyS.LIZ(new AbstractC692230Qyo(livePhotoState, z) { // from class: X.0Qym
            public final boolean LIZIZ;

            @Override // X.AbstractC692230Qyo
            public final LivePhotoState LIZ() {
                LivePhotoState livePhotoState2 = this.LIZ;
                LivePhotoState livePhotoState3 = LivePhotoState.START;
                if ((livePhotoState2 == livePhotoState3 || livePhotoState2 == LivePhotoState.END) && this.LIZIZ) {
                    return LivePhotoState.SWITCHING_TO_LIVE;
                }
                if ((livePhotoState2 != livePhotoState3 && livePhotoState2 != LivePhotoState.END) || this.LIZIZ) {
                    return livePhotoState2;
                }
                return LivePhotoState.NORMAL_SHOOT;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(livePhotoState);
                Intrinsics.checkNotNullParameter(livePhotoState, "originState");
                this.LIZIZ = z;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void z0() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto: close camera event status:");
        sb.append(this.e.LIZJ.getValue());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (this.e.LIZJ.getValue() != LivePhotoState.PRE_RECORDING && this.e.LIZJ.getValue() != LivePhotoState.FAKE_PRE_RECORDING) {
            if (this.e.LIZJ.getValue() != LivePhotoState.NORMAL_SHOOT && this.e.LIZJ.getValue() != LivePhotoState.SWITCHING_TO_NORMAL) {
                if (((AwemeLivePhotoComponent) this).aa1()) {
                    N0(true);
                    return;
                }
                return;
            } else {
                C692010QyS c692010QyS = this.e;
                T value = c692010QyS.LIZJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                c692010QyS.LIZ(new C692220Qyn((LivePhotoState) value));
                return;
            }
        }
        C692010QyS c692010QyS2 = this.e;
        T value2 = c692010QyS2.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        final LivePhotoState livePhotoState = (LivePhotoState) value2;
        c692010QyS2.LIZ(new AbstractC692230Qyo(livePhotoState) { // from class: X.0Qyg
            @Override // X.AbstractC692230Qyo
            public final LivePhotoState LIZ() {
                int i = C692050QyW.LIZ[this.LIZ.ordinal()];
                if (i != 1 && i != 2) {
                    return this.LIZ;
                }
                return LivePhotoState.EXITING_SHOOT_PAGE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(livePhotoState);
                Intrinsics.checkNotNullParameter(livePhotoState, "originState");
            }
        });
        C691830QyA c691830QyA = this.b;
        if (!c691830QyA.LIZLLL && c691830QyA.LJI) {
            E0(new ALambdaS900S0100000_16(this, 300));
            return;
        }
        F0();
        C692010QyS c692010QyS3 = this.e;
        T value3 = c692010QyS3.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        c692010QyS3.LIZ(new C692100Qyb((LivePhotoState) value3));
    }

    public void D0(float f) {
        this.o = false;
        IMediaController.DefaultImpls.startRecordAsyncVe$default(l0().getMediaController(), f, null, 2, null);
    }

    public void E0(Function1<? super Integer, Unit> onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        BuildersKt__Builders_commonKt.launch$default(this.c, null, null, new BaseLivePhotoComponent$realStopPreRecordLivePhoto$1(this, onDone, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object u0(Continuation<? super Unit> continuation) {
        C692010QyS c692010QyS = this.e;
        T value = c692010QyS.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c692010QyS.LIZ(new C692160Qyh((LivePhotoState) value));
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC691210QxA
    public final void vY0(Function0<Unit> actionAfter) {
        Intrinsics.checkNotNullParameter(actionAfter, "actionAfter");
        CukaieManifest.LJFF().i("livephoto stop prerecord");
        if (this.e.LIZJ.getValue() == LivePhotoState.PRE_RECORDING) {
            i51(false, false, true, true);
        }
        this.f.add(actionAfter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object O0(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$switchLive$1
            if (r0 == 0) goto L6e
            r4 = r6
            com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$switchLive$1 r4 = (com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$switchLive$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L35
            if (r0 != r2) goto L74
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent r0 = (com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent r0 = (com.ss.android.ugc.aweme.livephoto.AwemeLivePhotoComponent) r0
            X.0R5y<java.lang.Boolean> r1 = r0.G
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            r1.LJI(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L35:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0RQu r1 = com.ss.android.ugc.tools.CukaieManifest.LJFF()
            java.lang.String r0 = "livephoto switchLive"
            r1.i(r0)
            X.0QyA r0 = r5.b
            boolean r0 = r0.LIZLLL
            if (r0 != 0) goto L52
            r4.L$0 = r5
            r4.label = r2
            java.lang.Object r0 = r5.I0(r2, r4)
            if (r0 != r3) goto L6c
            return r3
        L52:
            r5.B0()
            X.0QyS r3 = r5.e
            X.0Qyi r2 = new X.0Qyi
            X.0Qyv r0 = r3.LIZJ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.livephoto.LivePhotoState r1 = (com.ss.android.ugc.aweme.livephoto.LivePhotoState) r1
            r2.<init>(r1)
            r3.LIZ(r2)
        L6c:
            r0 = r5
            goto L26
        L6e:
            com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$switchLive$1 r4 = new com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$switchLive$1
            r4.<init>(r5, r6)
            goto L12
        L74:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent.O0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(int i) {
        if (i < 0) {
            if (this.s == 0) {
                this.s = 3;
            }
            t0().setOpen(false);
        }
        long jLJJIZ = l0().getMediaController().LJJIZ();
        if (jLJJIZ < 500000) {
            if (this.s == 0) {
                this.s = 5;
            }
            t0().setOpen(false);
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto: duration ");
        sb.append(jLJJIZ);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        C692010QyS c692010QyS = this.e;
        T value = c692010QyS.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c692010QyS.LIZ(new C692100Qyb((LivePhotoState) value));
    }

    public Object I0(boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(C0MDL.LIZ, new BaseLivePhotoComponent$startRecordLivePhoto$2(this, z, 1.0f, null), continuation);
        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objWithContext;
    }

    public BaseLivePhotoComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, C691830QyA config) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = diContainer;
        this.b = config;
        CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        this.c = coroutineScopeMainScope;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = new C692010QyS(coroutineScopeMainScope);
        this.f = new CopyOnWriteArrayList<>();
        this.g = config.LJFF;
        this.i = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.j = C680170QfM.LIZ(diContainer, AwemeRecordControlComponent.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((BaseLivePhotoComponent) this, 331));
        this.l = "";
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((BaseLivePhotoComponent) this, 330));
        this.f11089t = CollectionsKt__CollectionsKt.listOf((Object[]) new LivePhotoState[]{LivePhotoState.START, LivePhotoState.NORMAL_SHOOT, LivePhotoState.SWITCHING_TO_NORMAL, LivePhotoState.END});
        this.u = CollectionsKt__CollectionsKt.listOf((Object[]) new LivePhotoState[]{LivePhotoState.PRE_RECORDING, LivePhotoState.SWITCHING_TO_LIVE});
        AwemeLivePhotoComponent awemeLivePhotoComponent = (AwemeLivePhotoComponent) this;
        this.v = new AObjectS286S0100000_16(awemeLivePhotoComponent, 109);
        this.w = new AObjectS286S0100000_16(awemeLivePhotoComponent, 113);
        this.x = new ALambdaS1003S0100000_16(this, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i51(final boolean z, boolean z2, boolean z3, boolean z4) {
        C692010QyS c692010QyS = this.e;
        T value = c692010QyS.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        final LivePhotoState livePhotoState = (LivePhotoState) value;
        c692010QyS.LIZ(new AbstractC692230Qyo(livePhotoState, z) { // from class: X.0Qyl
            public final boolean LIZIZ;

            @Override // X.AbstractC692230Qyo
            public final LivePhotoState LIZ() {
                LivePhotoState livePhotoState2 = this.LIZ;
                if (livePhotoState2 == LivePhotoState.NORMAL_SHOOT && this.LIZIZ) {
                    return LivePhotoState.SWITCHING_TO_LIVE;
                }
                if ((livePhotoState2 != LivePhotoState.PRE_RECORDING && livePhotoState2 != LivePhotoState.FAKE_PRE_RECORDING && livePhotoState2 != LivePhotoState.SWITCHING_TO_LIVE) || this.LIZIZ) {
                    return livePhotoState2;
                }
                return LivePhotoState.SWITCHING_TO_NORMAL;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(livePhotoState);
                Intrinsics.checkNotNullParameter(livePhotoState, "originState");
                this.LIZIZ = z;
            }
        });
    }
}

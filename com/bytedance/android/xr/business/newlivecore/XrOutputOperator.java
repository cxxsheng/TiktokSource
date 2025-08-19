package com.bytedance.android.xr.business.newlivecore;

import X.AbstractC1814050xCK;
import X.C08FW;
import X.C0P0B;
import X.C1814060xCL;
import X.C1814070xCM;
import X.C1814080xCN;
import X.C1814100xCP;
import X.C1817110xHG;
import X.C1817870xIU;
import X.C1824140xSb;
import X.C1824310xSs;
import X.InterfaceC1824020xSP;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.ab.SettingsAudioRouteANRFix;
import com.bytedance.android.xr.business.ab.XrKefuMediaModeExp;
import com.bytedance.android.xr.business.newlivecore.XrOutputOperator;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.type.AudioScenarioType;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONException;

/* loaded from: classes31.dex */
public final class XrOutputOperator implements InterfaceC1824020xSP {
    public boolean a;
    public Job c;
    public Job d;
    public IXRLiveCore g;
    public final StateFlow<List<AbstractC1814050xCK>> h;
    public final MutableStateFlow<AudioRoute> i;
    public final StateFlow<AbstractC1814050xCK> j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f7376m;
    public boolean n;
    public long o;
    public long p;
    public final MutableStateFlow<Boolean> b = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(99));
    public final CoroutineScope f = CoroutineScopeKt.MainScope();

    @Override // X.InterfaceC1824010xSO
    public final StateFlow<List<AbstractC1814050xCK>> getAvailableDevices() {
        return this.h;
    }

    @Override // X.InterfaceC1824010xSO
    public final StateFlow<AbstractC1814050xCK> getCurrentDevice() {
        return this.j;
    }

    public final AudioManager LJI() {
        return (AudioManager) this.e.getValue();
    }

    public final C0P0B LJIIIIZZ() {
        C1824140xSb c1824140xSb;
        IXRLiveCore iXRLiveCore = this.g;
        if (!(iXRLiveCore instanceof XrCallingCoreImpl) || (c1824140xSb = ((XrCallingCoreImpl) iXRLiveCore).f7374m) == null) {
            return null;
        }
        return c1824140xSb.LIZ;
    }

    public final XrRoomInfo LJII() {
        String str;
        IXRLiveCore iXRLiveCore = this.g;
        if (!(iXRLiveCore instanceof XrCallingCoreImpl) || (str = ((XrCallingCoreImpl) iXRLiveCore).B) == null) {
            return null;
        }
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        return C1817110xHG.LIZJ(str);
    }

    @Override // X.InterfaceC1824020xSP
    public final void LJIIL() {
        if (this.a) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.f, null, null, new XrOutputOperator$onRingStart$1(this, null), 3, null);
        this.a = true;
    }

    @Override // X.InterfaceC1824020xSP
    public final void LIZ() {
        if (SettingsAudioRouteANRFix.LIZ()) {
            AbstractC1814050xCK abstractC1814050xCK = (AbstractC1814050xCK) CollectionsKt___CollectionsKt.last((List) this.h.getValue());
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initAudioMode, ");
            sb.append(abstractC1814050xCK);
            xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
            LJIIIZ(abstractC1814050xCK);
        }
    }

    public final void LJFF() {
        AudioManager audioManagerLJI;
        C0P0B c0p0bLJIIIIZZ = LJIIIIZZ();
        if (c0p0bLJIIIIZZ != null) {
            c0p0bLJIIIIZZ.LJ(AudioScenarioType.CHATROOM);
        }
        AudioManager audioManagerLJI2 = LJI();
        if ((audioManagerLJI2 != null && audioManagerLJI2.getMode() == 3) || (audioManagerLJI = LJI()) == null) {
            return;
        }
        audioManagerLJI.setMode(3);
    }

    @Override // X.InterfaceC1824020xSP
    public final void LJIIJJI() {
        boolean z = this.j.getValue() instanceof C1814100xCP;
        boolean z2 = this.k;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.l;
        if (z2) {
            this.f7376m += j;
        }
        this.l = jElapsedRealtime;
        this.k = z;
        boolean z3 = this.j.getValue() instanceof C1814080xCN;
        boolean z4 = this.n;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        long j2 = jElapsedRealtime2 - this.o;
        if (z4) {
            this.p += j2;
        }
        this.o = jElapsedRealtime2;
        this.n = z3;
        BuildersKt__Builders_commonKt.launch$default(this.f, null, null, new XrOutputOperator$onSwitchOnCall$1(this, null), 3, null);
    }

    @Override // X.InterfaceC1824020xSP
    public final void LJIILIIL() {
        C1817870xIU c1817870xIU;
        XrRtcLogger.LIZ.LJI("XrOutputOperator", "releaseOutputOperator");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.k;
        long j = jElapsedRealtime - this.l;
        if (z) {
            this.f7376m += j;
        }
        this.l = jElapsedRealtime;
        boolean z2 = this.n;
        long j2 = jElapsedRealtime - this.o;
        if (z2) {
            this.p += j2;
        }
        this.o = jElapsedRealtime;
        XrRoomInfo xrRoomInfoLJII = LJII();
        if (xrRoomInfoLJII != null && (c1817870xIU = xrRoomInfoLJII.LJIJJ) != null) {
            c1817870xIU.x = this.f7376m;
            c1817870xIU.A = this.p;
        }
        C0P0B c0p0bLJIIIIZZ = LJIIIIZZ();
        if (c0p0bLJIIIIZZ != null) {
            c0p0bLJIIIIZZ.LJ(AudioScenarioType.GAMESTREAMING);
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), null, null, new XrOutputOperatorKt$changeToNormalMode$1(null), 3, null);
        CoroutineScopeKt.cancel$default(this.f, null, 1, null);
        this.g = null;
    }

    public XrOutputOperator() {
        AudioManager audioManager;
        boolean z;
        AbstractC1814050xCK abstractC1814050xCK;
        Flow flowFlowOf;
        Flow flowFlowOf2;
        AbstractC1814050xCK abstractC1814050xCK2;
        C1814080xCN c1814080xCN;
        AudioRoute audioRouteLJIILJJIL;
        AudioDeviceInfo[] devices;
        boolean z2;
        BluetoothManager bluetoothManager;
        BluetoothAdapter adapter;
        AudioManager audioManager2;
        Flow flowCallbackFlow;
        AudioManager audioManager3;
        AudioDeviceInfo[] devices2;
        Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
        Object systemService = contextSecurity.getSystemService("audio");
        C1814100xCP c1814100xCP = null;
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        } else {
            audioManager = null;
        }
        int i = 1;
        if (audioManager != null && (devices2 = audioManager.getDevices(2)) != null) {
            for (AudioDeviceInfo audioDeviceInfo : devices2) {
                if (audioDeviceInfo.getType() == 1) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEarpiece hasEarpiece = ");
        sb.append(z);
        xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
        if (z) {
            abstractC1814050xCK = new AbstractC1814050xCK() { // from class: X.0xCM
            };
        } else {
            abstractC1814050xCK = null;
        }
        Flow flowFlowOf3 = FlowKt.flowOf(abstractC1814050xCK);
        Object systemService2 = contextSecurity.getSystemService("audio");
        if ((systemService2 instanceof AudioManager) && (audioManager3 = (AudioManager) systemService2) != null) {
            flowFlowOf = FlowKt.callbackFlow(new XrOutputOperator$getWiredHeadset$1(audioManager3, this, null));
        } else {
            flowFlowOf = FlowKt.flowOf((Object) null);
        }
        Object systemService3 = contextSecurity.getSystemService("bluetooth");
        if ((systemService3 instanceof BluetoothManager) && (bluetoothManager = (BluetoothManager) systemService3) != null && (adapter = bluetoothManager.getAdapter()) != null) {
            Flow flowTransformLatest = FlowKt.transformLatest(FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new XrOutputOperator$getBluetoothHeadset$bluetoothProfileFlow$1(this, contextSecurity, null))), new XrOutputOperator$getBluetoothHeadset$$inlined$flatMapLatest$1(null, adapter, contextSecurity));
            Object systemService4 = contextSecurity.getSystemService("audio");
            flowFlowOf2 = FlowKt.combine(flowTransformLatest, (!(systemService4 instanceof AudioManager) || (audioManager2 = (AudioManager) systemService4) == null || (flowCallbackFlow = FlowKt.callbackFlow(new XrOutputOperator$getBluetoothHeadset$audioDeviceFlow$1$1(audioManager2, null))) == null) ? FlowKt.flowOf(CollectionsKt__CollectionsKt.emptyList()) : flowCallbackFlow, new XrOutputOperator$getBluetoothHeadset$1(null));
        } else {
            flowFlowOf2 = FlowKt.flowOf((Object) null);
        }
        Flow flowCombine = FlowKt.combine(flowFlowOf3, flowFlowOf, flowFlowOf2, new XrOutputOperator$getDevices$1(null));
        CoroutineScope coroutineScope = this.f;
        SharingStarted eagerly = SharingStarted.Companion.getEagerly();
        AudioManager audioManagerLJI = LJI();
        if (audioManagerLJI != null && (devices = audioManagerLJI.getDevices(2)) != null) {
            int length = devices.length;
            abstractC1814050xCK2 = null;
            c1814080xCN = null;
            int i2 = 0;
            while (i2 < length) {
                AudioDeviceInfo audioDeviceInfo2 = devices[i2];
                int type = audioDeviceInfo2.getType();
                if (type != i) {
                    if (type != 11 && type != 22 && type != 26 && type != 3 && type != 4) {
                        if (type == 7 || type == 8) {
                            c1814100xCP = new C1814100xCP("蓝牙");
                        }
                    } else {
                        if (Build.VERSION.SDK_INT >= 26 && (audioDeviceInfo2.getType() == 22 || audioDeviceInfo2.getType() == 11)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c1814080xCN = new C1814080xCN(z2);
                    }
                } else {
                    abstractC1814050xCK2 = new AbstractC1814050xCK() { // from class: X.0xCM
                    };
                }
                i2++;
                i = 1;
            }
        } else {
            c1814100xCP = null;
            abstractC1814050xCK2 = null;
            c1814080xCN = null;
        }
        AbstractC1814050xCK[] abstractC1814050xCKArr = new AbstractC1814050xCK[4];
        abstractC1814050xCKArr[0] = c1814080xCN != null ? null : abstractC1814050xCK2;
        Object obj = AbstractC1814050xCK.LIZJ;
        abstractC1814050xCKArr[i] = obj;
        abstractC1814050xCKArr[2] = c1814080xCN;
        abstractC1814050xCKArr[3] = c1814100xCP;
        StateFlow<List<AbstractC1814050xCK>> stateFlowStateIn = FlowKt.stateIn(flowCombine, coroutineScope, eagerly, CollectionsKt__CollectionsKt.listOfNotNull((Object[]) abstractC1814050xCKArr));
        this.h = stateFlowStateIn;
        AbstractC1814050xCK abstractC1814050xCK3 = (AbstractC1814050xCK) CollectionsKt___CollectionsKt.lastOrNull((List) stateFlowStateIn.getValue());
        MutableStateFlow<AudioRoute> MutableStateFlow = StateFlowKt.MutableStateFlow((abstractC1814050xCK3 == null || (audioRouteLJIILJJIL = LJIILJJIL(abstractC1814050xCK3)) == null) ? AudioRoute.AUDIO_ROUTE_SPEAKERPHONE : audioRouteLJIILJJIL);
        this.i = MutableStateFlow;
        Flow flowFilterNotNull = FlowKt.filterNotNull(FlowKt.combine(MutableStateFlow, stateFlowStateIn, new XrOutputOperator$currentDevice$1(null)));
        CoroutineScope coroutineScope2 = this.f;
        SharingStarted eagerly2 = SharingStarted.Companion.getEagerly();
        Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) stateFlowStateIn.getValue());
        this.j = FlowKt.stateIn(flowFilterNotNull, coroutineScope2, eagerly2, objLastOrNull != null ? objLastOrNull : obj);
        BuildersKt__Builders_commonKt.launch$default(this.f, null, null, new AnonymousClass1(null), 3, null);
    }

    @DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$switchOutputDevice$1", f = "XrOutputOperator.kt", i = {}, l = {212}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.business.newlivecore.XrOutputOperator$switchOutputDevice$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2428171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ AbstractC1814050xCK $device;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2428171(AbstractC1814050xCK abstractC1814050xCK, Continuation<? super C2428171> continuation) {
            super(2, continuation);
            this.$device = abstractC1814050xCK;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XrOutputOperator.this.new C2428171(this.$device, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$switchOutputDevice$1$1", f = "XrOutputOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.android.xr.business.newlivecore.XrOutputOperator$switchOutputDevice$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00791 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            public /* synthetic */ boolean Z$0;
            public int label;

            public C00791(Continuation<? super C00791> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00791 c00791 = new C00791(continuation);
                c00791.Z$0 = ((Boolean) obj).booleanValue();
                return c00791;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(this.Z$0);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<Boolean> mutableStateFlow = XrOutputOperator.this.b;
                C00791 c00791 = new C00791(null);
                this.label = 1;
                if (FlowKt.first(mutableStateFlow, c00791, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchOutputDevice from user: ");
            sb.append(this.$device);
            xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
            XrOutputOperator.this.LJ(this.$device);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.08FW, androidx.lifecycle.LifecycleObserver] */
    public static C08FW LIZJ(final Function0 function0) {
        ?? r1 = new ByteXGenericLifecycleObserver() { // from class: X.08FW
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                function0.invoke();
            }
        };
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(r1);
        return r1;
    }

    @Override // X.InterfaceC1824010xSO
    public final void switchOutputDevice(AbstractC1814050xCK device) {
        Intrinsics.checkNotNullParameter(device, "device");
        Job job = this.c;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.c = BuildersKt__Builders_commonKt.launch$default(this.f, null, null, new C2428171(device, null), 3, null);
    }

    @DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1", f = "XrOutputOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = XrOutputOperator.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$2", f = "XrOutputOperator.kt", i = {}, l = {721}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ XrOutputOperator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(XrOutputOperator xrOutputOperator, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = xrOutputOperator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    final XrOutputOperator xrOutputOperator = this.this$0;
                    StateFlow<AbstractC1814050xCK> stateFlow = xrOutputOperator.j;
                    FlowCollector<? super AbstractC1814050xCK> flowCollector = new FlowCollector() { // from class: X.0xSv
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("current device changed: ");
                            sb.append(obj2);
                            xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
                            XrRoomInfo xrRoomInfoLJII = xrOutputOperator.LJII();
                            if (xrRoomInfoLJII != null && xrRoomInfoLJII.LJJIIZI()) {
                                XrOutputOperator xrOutputOperator2 = xrOutputOperator;
                                boolean z = xrOutputOperator2.j.getValue() instanceof C1814100xCP;
                                boolean z2 = xrOutputOperator2.k;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                long j = jElapsedRealtime - xrOutputOperator2.l;
                                if (z2) {
                                    xrOutputOperator2.f7376m += j;
                                }
                                xrOutputOperator2.l = jElapsedRealtime;
                                xrOutputOperator2.k = z;
                                XrOutputOperator xrOutputOperator3 = xrOutputOperator;
                                boolean z3 = xrOutputOperator3.j.getValue() instanceof C1814080xCN;
                                boolean z4 = xrOutputOperator3.n;
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                long j2 = jElapsedRealtime2 - xrOutputOperator3.o;
                                if (z4) {
                                    xrOutputOperator3.p += j2;
                                }
                                xrOutputOperator3.o = jElapsedRealtime2;
                                xrOutputOperator3.n = z3;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                throw new KotlinNothingValueException();
            }
        }

        @DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$3", f = "XrOutputOperator.kt", i = {}, l = {731}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ XrOutputOperator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(XrOutputOperator xrOutputOperator, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = xrOutputOperator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    MutableStateFlow<AudioRoute> mutableStateFlow = this.this$0.i;
                    FlowCollector<? super AudioRoute> flowCollector = new FlowCollector() { // from class: X.0954
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("current audio route changed: ");
                            sb.append(obj2);
                            xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                throw new KotlinNothingValueException();
            }
        }

        @DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$4", f = "XrOutputOperator.kt", i = {}, l = {737}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$4, reason: invalid class name */
        public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ XrOutputOperator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(XrOutputOperator xrOutputOperator, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = xrOutputOperator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.debounce(this.this$0.j, 1000L));
                    final XrOutputOperator xrOutputOperator = this.this$0;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0xMm
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) throws JSONException {
                            String str;
                            if (obj2 instanceof C1814100xCP) {
                                str = "call_bluetooth_connect";
                            } else {
                                if (obj2 instanceof C1814080xCN) {
                                    str = "call_wired_headphone_connect";
                                }
                                return Unit.INSTANCE;
                            }
                            XrOutputOperator xrOutputOperator2 = xrOutputOperator;
                            String str2 = C1817500xHt.LIZ;
                            C1817500xHt.LJIILIIL(xrOutputOperator2.LJII(), str);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        @DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$1", f = "XrOutputOperator.kt", i = {}, l = {713, 714}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ XrOutputOperator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00771(XrOutputOperator xrOutputOperator, Continuation<? super C00771> continuation) {
                super(2, continuation);
                this.this$0 = xrOutputOperator;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00771(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        throw new KotlinNothingValueException();
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                XrOutputOperator xrOutputOperator = this.this$0;
                StateFlow<List<AbstractC1814050xCK>> stateFlow = xrOutputOperator.h;
                C00781 c00781 = new C00781(xrOutputOperator);
                this.label = 2;
                if (stateFlow.collect(c00781, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw new KotlinNothingValueException();
            }

            /* renamed from: com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C00781<T> implements FlowCollector {
                public final /* synthetic */ XrOutputOperator a;

                public C00781(XrOutputOperator xrOutputOperator) {
                    this.a = xrOutputOperator;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.util.List<? extends X.AbstractC1814050xCK> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$1$1$emit$1
                        if (r0 == 0) goto L4e
                        r4 = r7
                        com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$1$1$emit$1 r4 = (com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$1$1$emit$1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L4e
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r3 = r4.result
                        java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r1 = 1
                        if (r0 == 0) goto L3e
                        if (r0 != r1) goto L54
                        java.lang.Object r6 = r4.L$0
                        kotlin.ResultKt.throwOnFailure(r3)
                    L24:
                        com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "available devices changed: "
                        r1.append(r0)
                        r1.append(r6)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "XrOutputOperator"
                        r2.LJI(r0, r1)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L3e:
                        kotlin.ResultKt.throwOnFailure(r3)
                        com.bytedance.android.xr.business.newlivecore.XrOutputOperator r0 = r5.a
                        r4.L$0 = r6
                        r4.label = r1
                        java.lang.Object r0 = r0.LIZLLL(r4)
                        if (r0 != r2) goto L24
                        return r2
                    L4e:
                        com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$1$1$emit$1 r4 = new com.bytedance.android.xr.business.newlivecore.XrOutputOperator$1$1$1$emit$1
                        r4.<init>(r5, r7)
                        goto L12
                    L54:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.newlivecore.XrOutputOperator.AnonymousClass1.C00771.C00781.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C00771(XrOutputOperator.this, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(XrOutputOperator.this, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass3(XrOutputOperator.this, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass4(XrOutputOperator.this, null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static AudioRoute LJIILJJIL(AbstractC1814050xCK abstractC1814050xCK) {
        if (abstractC1814050xCK instanceof C1814100xCP) {
            return AudioRoute.AUDIO_ROUTE_HEADSET_BLUETOOTH;
        }
        if (abstractC1814050xCK instanceof C1814070xCM) {
            return AudioRoute.AUDIO_ROUTE_EARPIECE;
        }
        if (abstractC1814050xCK instanceof C1814060xCL) {
            return AudioRoute.AUDIO_ROUTE_SPEAKERPHONE;
        }
        if (abstractC1814050xCK instanceof C1814080xCN) {
            if (((C1814080xCN) abstractC1814050xCK).LIZLLL) {
                return AudioRoute.AUDIO_ROUTE_HEADSET_USB;
            }
            return AudioRoute.AUDIO_ROUTE_HEADSET;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.InterfaceC1824020xSP
    public final void LIZIZ(IXRLiveCore xrLiveCore) {
        Intrinsics.checkNotNullParameter(xrLiveCore, "xrLiveCore");
        this.g = xrLiveCore;
        AbstractC1814050xCK abstractC1814050xCK = (AbstractC1814050xCK) CollectionsKt___CollectionsKt.last((List) this.h.getValue());
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initOutputOperator, ");
        sb.append(xrLiveCore);
        sb.append(", ");
        sb.append(abstractC1814050xCK);
        xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
        this.i.setValue(LJIILJJIL(abstractC1814050xCK));
        Lazy lazy = XrKefuMediaModeExp.LIZ;
        boolean zLIZ = XrKefuMediaModeExp.LIZ(LJII());
        if (!zLIZ) {
            LJFF();
            if (!SettingsAudioRouteANRFix.LIZ()) {
                LJIIIZ(abstractC1814050xCK);
            }
        }
        C0P0B c0p0bLJIIIIZZ = LJIIIIZZ();
        if (c0p0bLJIIIIZZ != null) {
            c0p0bLJIIIIZZ.LIZLLL(LJIILJJIL(abstractC1814050xCK), zLIZ);
        }
    }

    @Override // X.InterfaceC1824020xSP
    public final void LJIIJ(AudioRoute audioRoute) {
        Boolean boolValueOf;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOutputOperatorAudioRouteChange, audioRoute: ");
        sb.append(audioRoute);
        sb.append(", isOnCall: ");
        XrRoomInfo xrRoomInfoLJII = LJII();
        if (xrRoomInfoLJII != null) {
            boolValueOf = Boolean.valueOf(xrRoomInfoLJII.LJJIIZI());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
        Lazy lazy = XrKefuMediaModeExp.LIZ;
        if (!XrKefuMediaModeExp.LIZ(LJII())) {
            LJFF();
            if (audioRoute != null) {
                this.i.setValue(audioRoute);
            } else {
                return;
            }
        } else if (audioRoute == null) {
            return;
        }
        switch (C1824310xSs.LIZ[audioRoute.ordinal()]) {
            case 1:
            case 2:
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                audioRoute = AudioRoute.AUDIO_ROUTE_EARPIECE;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        C0P0B c0p0bLJIIIIZZ = LJIIIIZZ();
        if (c0p0bLJIIIIZZ != null) {
            c0p0bLJIIIIZZ.LIZLLL(audioRoute, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.bytedance.android.xr.business.newlivecore.XrOutputOperator$checkAudioRoute$1
            if (r0 == 0) goto L91
            r7 = r9
            com.bytedance.android.xr.business.newlivecore.XrOutputOperator$checkAudioRoute$1 r7 = (com.bytedance.android.xr.business.newlivecore.XrOutputOperator$checkAudioRoute$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L91
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r6 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r4 = 2
            r0 = 1
            if (r1 == 0) goto L5a
            if (r1 == r0) goto L52
            if (r1 != r4) goto L98
            java.lang.Object r3 = r7.L$0
            com.bytedance.android.xr.business.newlivecore.XrOutputOperator r3 = (com.bytedance.android.xr.business.newlivecore.XrOutputOperator) r3
            kotlin.ResultKt.throwOnFailure(r6)
        L29:
            if (r6 == 0) goto L4f
            kotlinx.coroutines.flow.MutableStateFlow<com.ss.bytertc.engine.data.AudioRoute> r0 = r3.i
            java.lang.Object r0 = r0.getValue()
            if (r0 == r6) goto L4f
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkOutputOperatorAudioRoute:  "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "XrOutputOperator"
            r2.LJI(r0, r1)
            kotlinx.coroutines.flow.MutableStateFlow<com.ss.bytertc.engine.data.AudioRoute> r0 = r3.i
            r0.setValue(r6)
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            java.lang.Object r3 = r7.L$0
            com.bytedance.android.xr.business.newlivecore.XrOutputOperator r3 = (com.bytedance.android.xr.business.newlivecore.XrOutputOperator) r3
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6b
        L5a:
            kotlin.ResultKt.throwOnFailure(r6)
            r7.L$0 = r8
            r7.label = r0
            r0 = 200(0xc8, double:9.9E-322)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r7)
            if (r0 != r5) goto L6a
            return r5
        L6a:
            r3 = r8
        L6b:
            boolean r0 = com.bytedance.android.xr.business.ab.SettingsAudioRouteANRFix.LIZ()
            r2 = 0
            if (r0 == 0) goto L86
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.bytedance.android.xr.business.newlivecore.XrOutputOperator$checkAudioRoute$audioRoute$1 r0 = new com.bytedance.android.xr.business.newlivecore.XrOutputOperator$checkAudioRoute$audioRoute$1
            r0.<init>(r3, r2)
            r7.L$0 = r3
            r7.label = r4
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)
            if (r6 != r5) goto L29
            return r5
        L86:
            X.0P0B r0 = r3.LJIIIIZZ()
            if (r0 == 0) goto L4f
            com.ss.bytertc.engine.data.AudioRoute r6 = r0.LIZIZ()
            goto L29
        L91:
            com.bytedance.android.xr.business.newlivecore.XrOutputOperator$checkAudioRoute$1 r7 = new com.bytedance.android.xr.business.newlivecore.XrOutputOperator$checkAudioRoute$1
            r7.<init>(r8, r9)
            goto L12
        L98:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.newlivecore.XrOutputOperator.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJ(AbstractC1814050xCK abstractC1814050xCK) {
        AudioRoute audioRouteLIZIZ;
        CoroutineContext main;
        Lazy lazy = XrKefuMediaModeExp.LIZ;
        if (XrKefuMediaModeExp.LIZ(LJII())) {
            return;
        }
        LJFF();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchOutputDevice: ");
        sb.append(abstractC1814050xCK);
        xrRtcLogger.LJI("XrOutputOperator", StringBuilderCache.release(sb));
        if (!SettingsAudioRouteANRFix.LIZ()) {
            AudioRoute audioRouteLJIILJJIL = LJIILJJIL(abstractC1814050xCK);
            C0P0B c0p0bLJIIIIZZ = LJIIIIZZ();
            if (c0p0bLJIIIIZZ != null) {
                audioRouteLIZIZ = c0p0bLJIIIIZZ.LIZIZ();
            } else {
                audioRouteLIZIZ = null;
            }
            if (audioRouteLJIILJJIL == audioRouteLIZIZ) {
                this.i.setValue(LJIILJJIL(abstractC1814050xCK));
            }
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new XrOutputOperator$doSwitchOutputDevice$1(this, abstractC1814050xCK, null), 2, null);
        }
        C0P0B c0p0bLJIIIIZZ2 = LJIIIIZZ();
        if (c0p0bLJIIIIZZ2 != null) {
            c0p0bLJIIIIZZ2.LIZLLL(LJIILJJIL(abstractC1814050xCK), false);
        }
        Job job = this.d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        CoroutineScope coroutineScope = this.f;
        if (SettingsAudioRouteANRFix.LIZ()) {
            main = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        } else {
            main = Dispatchers.getMain();
        }
        this.d = BuildersKt__Builders_commonKt.launch$default(coroutineScope, main, null, new XrOutputOperator$doSwitchOutputDevice$2(this, abstractC1814050xCK, null), 2, null);
    }

    public final void LJIIIZ(AbstractC1814050xCK abstractC1814050xCK) {
        if (abstractC1814050xCK instanceof C1814100xCP) {
            AudioManager audioManagerLJI = LJI();
            if (audioManagerLJI != null) {
                audioManagerLJI.setSpeakerphoneOn(false);
            }
            AudioManager audioManagerLJI2 = LJI();
            if (audioManagerLJI2 != null) {
                audioManagerLJI2.startBluetoothSco();
            }
            AudioManager audioManagerLJI3 = LJI();
            if (audioManagerLJI3 != null) {
                audioManagerLJI3.setBluetoothScoOn(true);
                return;
            }
            return;
        }
        if (abstractC1814050xCK instanceof C1814070xCM) {
            AudioManager audioManagerLJI4 = LJI();
            if (audioManagerLJI4 != null) {
                audioManagerLJI4.stopBluetoothSco();
            }
            AudioManager audioManagerLJI5 = LJI();
            if (audioManagerLJI5 != null) {
                audioManagerLJI5.setSpeakerphoneOn(false);
            }
            AudioManager audioManagerLJI6 = LJI();
            if (audioManagerLJI6 == null) {
                return;
            }
            audioManagerLJI6.setBluetoothScoOn(false);
            return;
        }
        if (abstractC1814050xCK instanceof C1814060xCL) {
            AudioManager audioManagerLJI7 = LJI();
            if (audioManagerLJI7 != null) {
                audioManagerLJI7.stopBluetoothSco();
            }
            AudioManager audioManagerLJI8 = LJI();
            if (audioManagerLJI8 != null) {
                audioManagerLJI8.setSpeakerphoneOn(true);
            }
            AudioManager audioManagerLJI9 = LJI();
            if (audioManagerLJI9 == null) {
                return;
            }
            audioManagerLJI9.setBluetoothScoOn(false);
            return;
        }
        if (abstractC1814050xCK instanceof C1814080xCN) {
            AudioManager audioManagerLJI10 = LJI();
            if (audioManagerLJI10 != null) {
                audioManagerLJI10.stopBluetoothSco();
            }
            AudioManager audioManagerLJI11 = LJI();
            if (audioManagerLJI11 != null) {
                audioManagerLJI11.setWiredHeadsetOn(true);
            }
            AudioManager audioManagerLJI12 = LJI();
            if (audioManagerLJI12 != null) {
                audioManagerLJI12.setSpeakerphoneOn(false);
            }
            AudioManager audioManagerLJI13 = LJI();
            if (audioManagerLJI13 == null) {
                return;
            }
            audioManagerLJI13.setBluetoothScoOn(false);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}

package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C124W;
import X.C197347123a;
import X.C197349123c;
import X.C197513129k;
import X.C19758012Bz;
import X.InterfaceC197421125w;
import Y.AConsumerS126S0100000_39;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLynxDialogProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.InitFailType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS38S1201000_39;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public final class CloudGamePlayEventHelper extends AbstractC197420125v {
    public static final /* synthetic */ int n = 0;
    public final Lazy c;
    public final Lazy d;
    public Function0<Unit> e;
    public Function1<? super String, Unit> f;
    public boolean g;
    public final BehaviorSubject<Boolean> h;
    public boolean i;
    public boolean j;
    public int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7538m;

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        this.i = false;
        this.h.onNext(Boolean.FALSE);
    }

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        this.f = null;
        C197513129k c197513129k = (C197513129k) this.c.getValue();
        c197513129k.LIZ = null;
        c197513129k.LIZIZ = null;
        this.h.onComplete();
    }

    public final void LJIILIIL() {
        C124W c124wLIZJ;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            CloudGameInternalDataProvider cloudGameInternalDataProvider = c124wLIZJ.d;
            IXPlayApiForLive.CloudGameState cloudGameState = null;
            if (cloudGameInternalDataProvider != null) {
                CloudGameInternalDataProvider.LJIJJLI(cloudGameInternalDataProvider, null, null, this.a, 3);
            }
            InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
            if (interfaceC197421125w2 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w2.LJFF()) != null) {
                cloudGameState = iXPlayApiForLiveLJFF.getCloudGameState();
            }
            c124wLIZJ.LJJLI(cloudGameState);
        }
    }

    public final void LJIIJ() {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        IXPlayApiForLive.CloudGameState cloudGameState;
        C197347123a.LIZLLL("PlayEvent", "clientLaunchAuthIfNeed");
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null && (cloudGameState = iXPlayApiForLiveLJFF.getCloudGameState()) != null && cloudGameState.LJIIJ) {
            C197347123a.LIZLLL("PlayEvent", "needClientLaunchAuth == true");
            final ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, 226);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CloudGamePlayEventHelper_clientLaunchAuthIfNeed");
            transmitHandler.post(new Runnable() { // from class: X.01PZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Result.m1866constructorimpl(aLambdaS870S0100000_39.invoke());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.g.cl.h.CloudGamePlayEventHelper$clientLaunchAuthIfNeed$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGamePlayEventHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(middleWire, 229));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(middleWire, 228));
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.h = behaviorSubjectCreateDefault;
        this.l = 2;
        this.f7538m = LazyKt__LazyJVMKt.lazy(new ALambdaS564S0200000_39(middleWire, this, 66));
    }

    public final void LJIILJJIL(Function0<Unit> function0) {
        C19758012Bz c19758012BzLJJJJLI;
        CGLynxDialogProvider cGLynxDialogProvider;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI()) != null && (cGLynxDialogProvider = (CGLynxDialogProvider) c19758012BzLJJJJLI.LIZIZ(Reflection.getOrCreateKotlinClass(CGLynxDialogProvider.class))) != null) {
            cGLynxDialogProvider.LJJJLL(true, true, function0, null);
        } else {
            function0.invoke();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, io.reactivex.disposables.Disposable] */
    public final void LJIIJJI(Function0<Unit> function0, Function0<Unit> function02) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.h.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS479S0200000_6(function0, (Function0<Unit>) objectRef, (Ref.ObjectRef<Disposable>) 81), 106), new AConsumerS126S0100000_39((Function1) new ALambdaS479S0200000_6(function02, (Function0<Unit>) objectRef, (Ref.ObjectRef<Disposable>) 82), 106));
    }

    public final void LJIIL(int i, String str, InitFailType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS38S1201000_39(i, str, this, type, 1));
    }
}

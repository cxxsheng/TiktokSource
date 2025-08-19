package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel;

import X.C03WC;
import X.C1001030c30;
import X.C1003150c6Q;
import X.C1008460cEz;
import X.C1009660cGv;
import X.C635702Tg;
import X.C972830bJW;
import X.C976530bPU;
import X.C980510bVu;
import X.C980590bW2;
import X.C980660bW9;
import X.C980850bWS;
import X.C984020bbZ;
import X.C988470bik;
import X.C988640bj1;
import X.C988930bjU;
import X.C988940bjV;
import X.C990370blo;
import X.C993740brF;
import X.C993750brG;
import X.C994360bsF;
import X.InterfaceC973680bKt;
import X.InterfaceC978770bT6;
import X.InterfaceC989220bjx;
import Y.AActionS586S0100000_23;
import Y.AConsumerS110S0100000_23;
import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.DiamondPositionComponent;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyRxSettingRequest;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingRequestCallable;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.DiamondCardOperateInfo;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class NearbyDiamondVM extends ViewModel implements InterfaceC989220bjx, WeakHandler.IHandler {
    public static final /* synthetic */ int T = 0;
    public final MutableLiveData<C1001030c30> A;
    public final MutableLiveData<C988640bj1> B;
    public final MutableLiveData<Boolean> C;
    public final MutableLiveData<DiamondCardOperateInfo> D;
    public final MutableLiveData<DiamondCardOperateInfo> E;
    public final MutableLiveData<Triple<NearbyBottomDialogStruct, JSONObject, String>> F;
    public final MutableLiveData<InterfaceC978770bT6> G;
    public final MutableLiveData<Pair<Integer, InterfaceC978770bT6>> H;
    public final MutableLiveData<C988940bjV> I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Pair<JSONObject, Integer>> f7927J;
    public final MutableLiveData<List<Pair<JSONObject, Integer>>> K;
    public final MutableLiveData<Pair<JSONObject, Integer>> L;
    public final MutableLiveData<JSONObject> M;
    public final MutableLiveData<Pair<Integer, Integer>> N;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<C980850bWS> f7928O;
    public final MutableLiveData<DiamondPositionComponent> P;
    public final MutableLiveData<C993750brG> Q;
    public InterfaceC973680bKt R;
    public final CompositeDisposable S;
    public final List<InterfaceC989220bjx> a = new ArrayList();
    public C993740brF b;
    public final WeakHandler c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<NearbySettingResponse> f;
    public final MutableLiveData<NearbySettingResponse> g;
    public boolean h;
    public final MutableLiveData<Boolean> i;
    public long j;
    public final MutableLiveData<Integer> k;
    public final MutableLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C984020bbZ> f7929m;
    public final MutableLiveData<Boolean> n;
    public final MutableLiveData<C984020bbZ> o;
    public final MutableLiveData<Float> p;
    public C980510bVu q;
    public final MutableLiveData<Pair<Integer, C994360bsF>> r;
    public final MutableLiveData<List<Pair<Integer, C994360bsF>>> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<C980590bW2> f7930t;
    public final MutableLiveData<C988930bjU> u;
    public final MutableLiveData<C988470bik> v;
    public final MutableLiveData<String> w;
    public final MutableLiveData<Boolean> x;
    public final MutableLiveData<Object> y;
    public final MutableLiveData<C980660bW9> z;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.S.clear();
    }

    public final void Zk1() {
        Iterator<InterfaceC989220bjx> it = this.a.iterator();
        while (it.hasNext()) {
            C1009660cGv.LIZJ(it.next());
        }
        ((ArrayList) this.a).clear();
    }

    public final boolean Y7() {
        Integer value = this.k.getValue();
        if (value == null || value.intValue() != 5) {
            Integer value2 = this.k.getValue();
            if (value2 != null && value2.intValue() == 8) {
                return true;
            }
            return false;
        }
        return true;
    }

    public NearbyDiamondVM() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "NearbyDiamondVM_<init>_handler");
        this.c = weakHandler;
        Boolean bool = Boolean.FALSE;
        this.d = new MutableLiveData<>(bool);
        this.e = new MutableLiveData<>(bool);
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        this.f7929m = new MutableLiveData<>();
        this.n = new MutableLiveData<>(bool);
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.f7930t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = new MutableLiveData<>();
        this.w = new MutableLiveData<>();
        this.x = new MutableLiveData<>();
        this.y = new MutableLiveData<>();
        this.z = new MutableLiveData<>();
        this.A = new MutableLiveData<>();
        this.B = new MutableLiveData<>();
        this.C = new MutableLiveData<>(bool);
        this.D = new MutableLiveData<>();
        this.E = new MutableLiveData<>();
        this.F = new MutableLiveData<>();
        this.G = new MutableLiveData<>();
        this.H = new MutableLiveData<>();
        this.I = new MutableLiveData<>();
        this.f7927J = new MutableLiveData<>();
        this.K = new MutableLiveData<>();
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.N = new MutableLiveData<>();
        new MutableLiveData();
        this.f7928O = new MutableLiveData<>();
        this.P = new MutableLiveData<>();
        this.Q = new MutableLiveData<>();
        this.S = new CompositeDisposable();
    }

    public final void Yk1(InterfaceC989220bjx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.a).contains(listener)) {
            ((ArrayList) this.a).add(listener);
        }
        C1009660cGv.LIZIZ(listener);
    }

    public void Ls0(NearbySettingResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        C635702Tg.LIZ(this.d, Boolean.TRUE);
        C635702Tg.LIZ(this.e, Boolean.FALSE);
        C635702Tg.LIZ(this.f, response);
        C993740brF c993740brF = this.b;
        if (c993740brF != null) {
            c993740brF.LIZJ(response);
        }
        Iterator<InterfaceC989220bjx> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().Ls0(response);
        }
    }

    @Override // X.InterfaceC989220bjx
    public final void U10(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C635702Tg.LIZ(this.d, Boolean.TRUE);
        C635702Tg.LIZ(this.e, Boolean.FALSE);
        C635702Tg.LIZ(this.f, null);
        C993740brF c993740brF = this.b;
        if (c993740brF != null) {
            c993740brF.LIZ(e);
        }
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC989220bjx) it.next()).U10(e);
        }
    }

    @Override // X.InterfaceC989220bjx
    public final void er0(C993750brG requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        C635702Tg.LIZ(this.d, Boolean.FALSE);
        C635702Tg.LIZ(this.e, Boolean.TRUE);
        C635702Tg.LIZ(this.Q, requestModel);
        C993740brF c993740brF = new C993740brF(System.currentTimeMillis());
        this.b = c993740brF;
        c993740brF.LIZIZ(requestModel);
        Iterator<InterfaceC989220bjx> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().er0(requestModel);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message == null) {
            return;
        }
        Object obj = message.obj;
        if (obj == null) {
            CrashlyticsWrapper.logException(new IllegalStateException("unknown message type"));
        } else {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.reactivex.Observable<com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse>");
            C03WC.LIZ(((Observable) obj).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnDispose(new AActionS586S0100000_23(this, 2)).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 41), 6), new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 42), 6)), this.S);
        }
    }

    public final void bl1(C993750brG requestModel, InterfaceC973680bKt pageContext) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        if (!Intrinsics.areEqual(this.R, pageContext)) {
            this.R = pageContext;
        }
        er0(requestModel);
        Disposable disposableSubscribe = new NearbyRxSettingRequest(requestModel, pageContext.getPageType()).LIZ().subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 43), 6), new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 44), 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C03WC.LIZIZ(disposableSubscribe, pageContext.getLifecycleOwner());
        if (C1003150c6Q.LIZJ) {
            C972830bJW<NearbyFeedColdCacheManager> c972830bJW = NearbyFeedColdCacheManager.LJIIJJI;
            NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(NearbyPageType.TAB_NEARBY);
            if (nearbyFeedColdCacheManagerLIZ != null) {
                nearbyFeedColdCacheManagerLIZ.LJ(NearbyFeedStyle.FULL);
            }
        }
        C990370blo.LIZJ(2, pageContext.getFragment().getContext());
        C990370blo.LIZIZ(2, pageContext.getFragment().getContext());
    }

    public final NearbySettingResponse al1(C993750brG requestModel, InterfaceC973680bKt pageContext, boolean z) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        if (!Intrinsics.areEqual(this.R, pageContext)) {
            this.R = pageContext;
        }
        er0(requestModel);
        NearbySettingRequestCallable nearbySettingRequestCallable = new NearbySettingRequestCallable(requestModel, pageContext.getPageType());
        if (z) {
            try {
                NearbySettingResponse nearbySettingResponseBlockingFirst = nearbySettingRequestCallable.call().blockingFirst();
                NearbySettingResponse nearbySettingResponse = nearbySettingResponseBlockingFirst;
                Intrinsics.checkNotNull(nearbySettingResponse);
                Ls0(nearbySettingResponse);
                return nearbySettingResponseBlockingFirst;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.vie1.nea145", "trreneaset", "java/lang/Exception", ProfileManager.VERSION);
                U10(e);
                return null;
            }
        }
        C1008460cEz.LIZIZ().LIZ(this.c, nearbySettingRequestCallable, 0);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cl1(X.C993750brG r6, X.InterfaceC973680bKt r7, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM$tryRequestNearbySettingDataByRx$1
            if (r0 == 0) goto L56
            r4 = r8
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM$tryRequestNearbySettingDataByRx$1 r4 = (com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM$tryRequestNearbySettingDataByRx$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L56
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L2c
            if (r0 != r2) goto L5c
            java.lang.Object r0 = r4.L$0
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM r0 = (com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse r1 = (com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse) r1
            r0.Ls0(r1)
            return r1
        L2c:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0bKt r0 = r5.R
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 != 0) goto L39
            r5.R = r7
        L39:
            r5.er0(r6)
            com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyRxSettingRequest r1 = new com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyRxSettingRequest
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r7.getPageType()
            r1.<init>(r6, r0)
            X.0blx r0 = r7.getLifecycleOwner()
            r4.L$0 = r5
            r4.label = r2
            java.lang.Object r1 = r1.LIZIZ(r0, r4)
            if (r1 != r3) goto L54
            return r3
        L54:
            r0 = r5
            goto L26
        L56:
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM$tryRequestNearbySettingDataByRx$1 r4 = new com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM$tryRequestNearbySettingDataByRx$1
            r4.<init>(r5, r8)
            goto L12
        L5c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM.cl1(X.0brG, X.0bKt, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

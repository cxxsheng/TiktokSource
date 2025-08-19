package com.bytedance.ies.security.network;

import O.O;
import X.C021R;
import X.C039B;
import X.C1237280iC3;
import X.C1239070iEw;
import X.C1241080iIB;
import X.C1241330iIa;
import X.C1241810iJM;
import X.C1241820iJN;
import X.C1241860iJR;
import X.C1242220iK1;
import X.C1242280iK7;
import X.C721202kx;
import X.InterfaceC1239080iEx;
import X.InterfaceC1241830iJO;
import Y.AConsumerS114S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.settings.NetTrafficEnable;
import com.bytedance.ies.security.settings.TTNetAlertReportSettings;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.bytedance.squirtle.security.logbook.BoolConfigQuery;
import com.bytedance.squirtle.security.logbook.ILogbookService;
import com.bytedance.squirtle.security.network.config.NetBaseOptions;
import com.bytedance.squirtle.security.network.workflow.CacheCenter;
import com.bytedance.squirtle.security.network.workflow.InspectorHolder;
import com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit;
import com.bytedance.squirtle.security.network.workflow.data.NetTrafficEvent;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class NetTrafficReceiver implements InterfaceC1241830iJO {
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static final NetTrafficReceiver LIZ = new NetTrafficReceiver();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(43));

    public static void LIZJ() throws Throwable {
        File fileLIZ;
        JSONObject jSONObjectOptJSONObject;
        if (((Boolean) NetTrafficEnable.LIZ.getValue()).booleanValue() && !LIZIZ && (fileLIZ = C1237280iC3.LIZ("net_base_options.json")) != null) {
            if (C1241810iJM.LIZLLL.compareAndSet(false, true)) {
                try {
                    C1241810iJM.LIZ = AccountProxyService.userService().getCurUserId();
                    C1241810iJM.LIZIZ = DeviceidManager.INSTANCE.tryGetDeviceId();
                    String sessionKey = AccountProxyService.userService().getSessionKey();
                    C1241810iJM.LIZJ = sessionKey;
                    String str = C1241810iJM.LIZ;
                    String str2 = C1241810iJM.LIZIZ;
                    if (str != null) {
                        C1239070iEw.LJ(str, "#local_uid#");
                    }
                    if (str2 != null) {
                        C1239070iEw.LJ(str2, "#local_did#");
                    }
                    if (sessionKey != null) {
                        C1239070iEw.LJ(sessionKey, "#local_session_id#");
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.sec.n.spe7", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                try {
                    Result.m1866constructorimpl(DeviceidManager.INSTANCE.getDiviceIdChangedOb().subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS377S0000000_19.get$arr$(107), 80)));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.sec.n.spe7", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0Vx9
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final /* synthetic */ AccountListenerParam getListenerParam() {
                        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final String getListenerTag() {
                        return "SpecialInfoHolder";
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserLogout(User user) {
                        Intrinsics.checkNotNullParameter(user, "user");
                        C1241810iJM.LIZ = null;
                        C1241810iJM.LIZJ = null;
                        C1241810iJM.LIZ("", null, "", 2);
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserLogin(User user) {
                        try {
                            C1241810iJM.LIZ = AccountProxyService.userService().getCurUserId();
                            C1241810iJM.LIZJ = AccountProxyService.userService().getSessionKey();
                            C1241810iJM.LIZ(C1241810iJM.LIZ, null, C1241810iJM.LIZJ, 2);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.ie.sec.n.SpecialInfoHolder$init$3", "ouslog", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th3));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserInfoUpdate(User user, User newUser) {
                        Intrinsics.checkNotNullParameter(newUser, "newUser");
                        try {
                            C1241810iJM.LIZ = AccountProxyService.userService().getCurUserId();
                            C1241810iJM.LIZJ = AccountProxyService.userService().getSessionKey();
                            C1241810iJM.LIZ(C1241810iJM.LIZ, null, C1241810iJM.LIZJ, 2);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.ie.sec.n.SpecialInfoHolder$init$3", "onUserInfoUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th3));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                    public final void onUserSwitched(User oldUser, User newUser) {
                        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                        Intrinsics.checkNotNullParameter(newUser, "newUser");
                        try {
                            C1241810iJM.LIZ = AccountProxyService.userService().getCurUserId();
                            C1241810iJM.LIZJ = AccountProxyService.userService().getSessionKey();
                            C1241810iJM.LIZ(C1241810iJM.LIZ, null, C1241810iJM.LIZJ, 2);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.ie.sec.n.SpecialInfoHolder$init$3", "onUserSwitched", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th3));
                        }
                    }
                });
            }
            InterfaceC1239080iEx interfaceC1239080iEx = C1239070iEw.LIZ;
            C1239070iEw.LJ(Integer.valueOf(((C039B) TTNetAlertReportSettings.LIZIZ.getValue()).LIZ()), "#performance_sample_rate#");
            if (C1241860iJR.LIZ.compareAndSet(false, true)) {
                for (Func func : CollectionsKt__CollectionsJVMKt.listOf(new Func() { // from class: com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1
                    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
                    
                        if (r1 != null) goto L15;
                     */
                    @Override // com.bytedance.ruler.base.interfaces.Func
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object execute(java.util.List<? extends java.lang.Object> r7) {
                        /*
                            r6 = this;
                            r5 = 0
                            if (r7 == 0) goto Laa
                            int r1 = r7.size()
                            r0 = 2
                            if (r1 == r0) goto Lb
                            return r5
                        Lb:
                            r3 = 0
                            java.lang.Object r2 = r7.get(r3)
                            if (r2 == 0) goto Laa
                            r0 = 1
                            java.lang.Object r1 = r7.get(r0)
                            boolean r0 = r1 instanceof java.lang.String
                            if (r0 == 0) goto L7a
                            java.lang.String r0 = "all"
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto L5e
                            X.021d r1 = X.C5628021f.LIZ(r2)
                            if (r1 == 0) goto Laa
                        L29:
                            kotlin.Lazy r0 = com.bytedance.squirtle.security.network.KeyPathClassifierHolder.LIZ
                            java.lang.Object r0 = r0.getValue()
                            com.bytedance.squirtle.security.classify.KeyPathClassifier r0 = (com.bytedance.squirtle.security.classify.KeyPathClassifier) r0
                            java.util.Map r0 = r0.LIZIZ(r1)
                            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                            java.util.Collection r0 = r0.values()
                            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
                            kotlin.sequences.Sequence r1 = kotlin.collections.CollectionsKt.asSequence(r0)
                            com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$1$dataTypes$1 r0 = new com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$1$dataTypes$1
                            r0.<init>()
                            com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$1$dataTypes$1 r0 = (com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$1$dataTypes$1) r0
                            kotlin.sequences.Sequence r1 = kotlin.sequences.SequencesKt.filter(r1, r0)
                            com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$1$dataTypes$2 r0 = new com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$1$dataTypes$2
                            r0.<init>()
                            com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$1$dataTypes$2 r0 = (com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$1$dataTypes$2) r0
                            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.map(r1, r0)
                            java.util.List r0 = kotlin.sequences.SequencesKt.toList(r0)
                            return r0
                        L5e:
                            java.util.Map<java.lang.String, java.lang.Integer> r0 = X.C5627021e.LIZ
                            java.lang.Object r0 = r0.get(r1)
                            java.lang.Integer r0 = (java.lang.Integer) r0
                            if (r0 == 0) goto Laa
                            int r0 = r0.intValue()
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                            java.util.Set r0 = kotlin.collections.SetsKt__SetsJVMKt.setOf(r0)
                            X.021d r1 = new X.021d
                            r1.<init>(r0, r2, r3)
                            goto L29
                        L7a:
                            boolean r0 = r1 instanceof java.util.List
                            if (r0 == 0) goto Laa
                            java.lang.Iterable r1 = (java.lang.Iterable) r1
                            kotlin.sequences.Sequence r1 = kotlin.collections.CollectionsKt.asSequence(r1)
                            com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$query$typeSet$1 r0 = new com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$query$typeSet$1
                            r0.<init>()
                            com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$query$typeSet$1 r0 = (com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$query$typeSet$1) r0
                            kotlin.sequences.Sequence r1 = kotlin.sequences.SequencesKt.filter(r1, r0)
                            com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$query$typeSet$2 r0 = new com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$query$typeSet$2
                            r0.<init>()
                            com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$query$typeSet$2 r0 = (com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1$execute$1$query$typeSet$2) r0
                            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.mapNotNull(r1, r0)
                            java.util.Set r4 = kotlin.sequences.SequencesKt.toSet(r0)
                            boolean r0 = r4.isEmpty()
                            if (r0 != 0) goto Laa
                            X.021d r1 = new X.021d
                            r1.<init>(r4, r2, r3)
                            goto L29
                        Laa:
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.network.ruler.NetworkRulerFunc$registerNetworkRulerFunc$funcs$1.execute(java.util.List):java.lang.Object");
                    }
                })) {
                    synchronized (SecRulerAdapter.LIZJ) {
                        C721202kx.LIZ(func);
                    }
                }
                C1241820iJN.LIZIZ.LIZ();
                CacheCenter.LIZLLL.LIZJ();
                String strLIZIZ = C1241080iIB.LIZIZ(fileLIZ);
                if (strLIZIZ != null) {
                    Gson gson = C1242220iK1.LIZ;
                    NetBaseOptions netBaseOptions = (NetBaseOptions) C1242220iK1.LIZ(strLIZIZ, NetBaseOptions.class);
                    C1241330iIa.LIZ = netBaseOptions;
                    if (netBaseOptions != null && (jSONObjectOptJSONObject = new JSONObject(strLIZIZ).optJSONObject("constant")) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                        C1241330iIa.LIZIZ = C021R.LIZJ(jSONObjectOptJSONObject);
                    }
                }
            }
            LIZIZ = true;
        }
    }

    @Override // X.InterfaceC1241830iJO
    public final void LIZ(C1242280iK7 traffic) {
        String str;
        Intrinsics.checkNotNullParameter(traffic, "traffic");
        if (LIZIZ && LIZJ) {
            try {
                final NetTrafficEvent netTrafficEventLIZ = TransformTrafficContentKt.LIZ(traffic);
                AtomicInteger atomicInteger = ThreadUtils.LIZ;
                ThreadUtils.LIZLLL(new Runnable() { // from class: X.0iJS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            NetTrafficEvent netTrafficEvent = netTrafficEventLIZ;
                            C1242330iKC c1242330iKC = InspectorHolder.LIZ;
                            if (c1242330iKC == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("detector");
                            }
                            NetTrafficWorkUnit netTrafficWorkUnit = new NetTrafficWorkUnit(c1242330iKC, netTrafficEvent, "detection");
                            Iterator<C1242330iKC> it = c1242330iKC.LIZ.iterator();
                            while (it.hasNext() && !netTrafficWorkUnit.LIZLLL(it.next())) {
                            }
                            netTrafficWorkUnit.LIZ();
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.n.NetworkTrafficManager$detectEvent$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                });
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sec.n.net31", "det1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            Lazy lazy = LJ;
            if (((ILogbookService) lazy.getValue()).LIZLLL(BoolConfigQuery.Tessa) && (str = traffic.LIZIZ) != null) {
                new StringBuilder();
                ((ILogbookService) lazy.getValue()).LJ(O.C(str, "://", traffic.LIZJ, traffic.LIZLLL));
            }
        }
    }

    @Override // X.InterfaceC1241830iJO
    public final Map<String, String> LIZIZ(C1242280iK7 traffic) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(traffic, "traffic");
        if (LIZIZ && LIZLLL) {
            try {
                objCreateFailure = C1241860iJR.LIZ(TransformTrafficContentKt.LIZ(traffic));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sec.n.net31", "pro14", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                return (Map) objCreateFailure;
            }
            return MapsKt__MapsKt.emptyMap();
        }
        return MapsKt__MapsKt.emptyMap();
    }
}

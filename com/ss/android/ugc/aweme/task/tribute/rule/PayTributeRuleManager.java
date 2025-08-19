package com.ss.android.ugc.aweme.task.tribute.rule;

import X.C1101980efp;
import X.C1102220egD;
import X.C1102740eh3;
import X.C1102960ehP;
import X.C1127390fKo;
import X.C1127400fKp;
import X.C1127440fKt;
import X.C1127460fKv;
import X.C1127740fLN;
import X.CallableC1139600feV;
import X.InterfaceC1101970efo;
import X.InterfaceC1102270egI;
import X.InterfaceC1102510egg;
import X.InterfaceC1102540egj;
import X.InterfaceC1126160fIp;
import X.InterfaceC1126520fJP;
import X.InterfaceC1128020fLp;
import X.InterfaceC1128070fLu;
import Y.ACallableS412S0100000_25;
import android.app.Activity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.task.tribute.IPayTributeRuleInit;
import com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager;
import com.ss.android.ugc.aweme.task.tribute.task.PayTributeTask;
import com.ss.android.ugc.aweme.task.tribute.task.PayTributeTaskManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS120S1000000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public final class PayTributeRuleManager implements AppLifecycleCallback, IPayTributeRuleInit {

    /* renamed from: m, reason: collision with root package name */
    public static volatile PayTributeRuleManager f12891m;
    public boolean a;
    public C1127460fKv b;
    public long c;
    public C1102740eh3 d;
    public long e;
    public C1102960ehP f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final ArrayList<C1127460fKv> k = new ArrayList<>();
    public InterfaceC1102270egI l;

    public static PayTributeRuleManager LIZLLL() {
        if (f12891m == null) {
            synchronized (PayTributeRuleManager.class) {
                if (f12891m == null) {
                    f12891m = new PayTributeRuleManager();
                }
            }
        }
        return f12891m;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.task.tribute.IPayTributeRuleInit
    public final void LIZIZ() {
        C1102740eh3 c1102740eh3LIZLLL;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        C1127440fKt c1127440fKt = C1127440fKt.LIZ;
        c1127440fKt.LIZIZ("PayTributeRuleManager", "tryInitPendant() 为抖音");
        if (!this.a) {
            if (!C1127400fKp.LIZ()) {
                c1127440fKt.LIZIZ("PayTributeRuleManager", "initRulesActual but not enable pay tribute, return");
            } else {
                this.a = true;
                c1127440fKt.LIZIZ("PayTributeRuleManager", "initRulesActual() 执行初始化");
                ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
                Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
                if (obj == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getService not found: ");
                    sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
                    C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
                }
                Object obj2 = null;
                if (!(obj instanceof InterfaceC1128070fLu)) {
                    obj = null;
                }
                InterfaceC1128070fLu interfaceC1128070fLu = (InterfaceC1128070fLu) obj;
                if (interfaceC1128070fLu != null) {
                    interfaceC1128070fLu.LIZ(new InterfaceC1128020fLp() { // from class: X.0fKr
                        @Override // X.InterfaceC1128020fLp
                        public final void onActivityDestroyed(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            C1127440fKt c1127440fKt2 = C1127440fKt.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onActivityDestroyed() called; activity = ");
                            sb2.append(activity.getLocalClassName());
                            c1127440fKt2.LIZIZ("PayTributeRuleManager", StringBuilderCache.release(sb2));
                        }

                        @Override // X.InterfaceC1128020fLp
                        public final void onActivityResume(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            C1127440fKt c1127440fKt2 = C1127440fKt.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onActivityResume() called; activity = ");
                            sb2.append(activity.getLocalClassName());
                            c1127440fKt2.LIZIZ("PayTributeRuleManager", StringBuilderCache.release(sb2));
                        }

                        @Override // X.InterfaceC1128020fLp
                        public final void onActivityStarted(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            C1127440fKt c1127440fKt2 = C1127440fKt.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onActivityStarted() called; activity = ");
                            sb2.append(activity.getLocalClassName());
                            c1127440fKt2.LIZIZ("PayTributeRuleManager", StringBuilderCache.release(sb2));
                        }

                        @Override // X.InterfaceC1128020fLp
                        public final void LIZ(C1127460fKv newScene, C1127460fKv c1127460fKv) {
                            Intrinsics.checkNotNullParameter(newScene, "newScene");
                            PayTributeRuleManager payTributeRuleManager = this.a;
                            payTributeRuleManager.getClass();
                            ThreadUtilsKt.runOnMainThread(new ALambdaS550S0200000_25(payTributeRuleManager, newScene, 67));
                        }
                    });
                    C1127460fKv currentScene = interfaceC1128070fLu.getCurrentScene();
                    this.b = currentScene;
                    if (currentScene != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initPendant() 获取当前场景值为:  ");
                        sb2.append(currentScene);
                        c1127440fKt.LIZIZ("PayTributeRuleManager", StringBuilderCache.release(sb2));
                        ThreadUtilsKt.runOnMainThread(new ALambdaS550S0200000_25(this, currentScene, 67));
                    } else {
                        c1127440fKt.LIZIZ("PayTributeRuleManager", "initPendant() 获取当前场景值为空了");
                    }
                }
                Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class));
                if (obj3 == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getService not found: ");
                    sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class).getQualifiedName());
                    C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb3));
                }
                if (!(obj3 instanceof InterfaceC1102270egI)) {
                    obj3 = null;
                }
                InterfaceC1102270egI interfaceC1102270egI = (InterfaceC1102270egI) obj3;
                if (interfaceC1102270egI != null) {
                    interfaceC1102270egI.LIZ(new InterfaceC1101970efo() { // from class: X.0fKs
                        @Override // X.InterfaceC1101970efo
                        public final void LIZ(C1102740eh3 c1102740eh3) {
                            if (c1102740eh3 != null) {
                                PayTributeRuleManager payTributeRuleManager = this.LIZ;
                                payTributeRuleManager.getClass();
                                ThreadUtilsKt.runOnMainThread(new ALambdaS550S0200000_25(payTributeRuleManager, c1102740eh3, 66));
                            }
                        }
                    });
                } else {
                    interfaceC1102270egI = null;
                }
                this.l = interfaceC1102270egI;
                if (interfaceC1102270egI != null && (c1102740eh3LIZLLL = interfaceC1102270egI.LIZLLL()) != null) {
                    c1127440fKt.LIZIZ("PayTributeRuleManager", "initPendant() 当前播放状态:  " + c1102740eh3LIZLLL.LIZ);
                    ThreadUtilsKt.runOnMainThread(new ALambdaS550S0200000_25(this, c1102740eh3LIZLLL, 66));
                } else {
                    c1127440fKt.LIZIZ("PayTributeRuleManager", "initPendant() 当前播放状态为空了");
                }
                Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class));
                if (obj4 == null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getService not found: ");
                    sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class).getQualifiedName());
                    C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb4));
                }
                if (!(obj4 instanceof InterfaceC1102510egg)) {
                    obj4 = null;
                }
                InterfaceC1102510egg interfaceC1102510egg = (InterfaceC1102510egg) obj4;
                if (interfaceC1102510egg != null) {
                    interfaceC1102510egg.LIZ(new InterfaceC1102540egj() { // from class: com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager$initRulesActual$4$1
                        @Override // X.InterfaceC1102540egj
                        public final void LIZ(C1102960ehP c1102960ehP) {
                            String str;
                            Integer numValueOf;
                            String str2;
                            C1127440fKt c1127440fKt2 = C1127440fKt.LIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("curVideoInfo ={ curVideoInfo.id=");
                            C1102960ehP c1102960ehP2 = this.LIZ.f;
                            String str3 = null;
                            if (c1102960ehP2 != null) {
                                str = c1102960ehP2.LIZ;
                            } else {
                                str = null;
                            }
                            sb5.append(str);
                            sb5.append(",curVideoInfo.awemeType = ");
                            C1102960ehP c1102960ehP3 = this.LIZ.f;
                            if (c1102960ehP3 != null) {
                                numValueOf = Integer.valueOf(c1102960ehP3.LIZJ);
                            } else {
                                numValueOf = null;
                            }
                            sb5.append(numValueOf);
                            sb5.append("}, info = {info.id = ");
                            if (c1102960ehP != null) {
                                str2 = c1102960ehP.LIZ;
                            } else {
                                str2 = null;
                            }
                            sb5.append(str2);
                            sb5.append(", info.type = ");
                            if (c1102960ehP != null) {
                                str3 = c1102960ehP.LIZIZ;
                            }
                            sb5.append(str3);
                            sb5.append('}');
                            c1127440fKt2.LIZIZ("PayTributeRuleManager", StringBuilderCache.release(sb5));
                            ThreadUtilsKt.runOnMainThread(new ALambdaS550S0200000_25(c1102960ehP, this.LIZ, 63));
                        }
                    });
                    C1102960ehP currentVideoInfo = interfaceC1102510egg.getCurrentVideoInfo();
                    if (currentVideoInfo != null) {
                        ThreadUtilsKt.runOnMainThread(new ALambdaS550S0200000_25(this, currentVideoInfo, 64));
                    }
                }
                Object obj5 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class));
                if (obj5 == null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("getService not found: ");
                    sb5.append(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class).getQualifiedName());
                    C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb5));
                }
                if (obj5 instanceof InterfaceC1126520fJP) {
                    obj2 = obj5;
                }
                InterfaceC1126520fJP interfaceC1126520fJP = (InterfaceC1126520fJP) obj2;
                if (interfaceC1126520fJP != null) {
                    interfaceC1126520fJP.LIZIZ(CollectionsKt__CollectionsKt.arrayListOf("PinchMode"), new InterfaceC1126160fIp() { // from class: com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager$initRulesActual$5
                        @Override // X.InterfaceC1126160fIp
                        public void onEvent(C1127740fLN event) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            ThreadUtilsKt.runOnMainThread(new ALambdaS550S0200000_25(this.a, event, 65));
                        }
                    });
                }
                AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0fKq
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final /* synthetic */ AccountListenerParam getListenerParam() {
                        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final String getListenerTag() {
                        return "PayTributeRuleManager";
                    }

                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                    public final void onAccountResult(int i, boolean z, int i2, User user) {
                        if (i != 1) {
                            if (i == 3) {
                                PayTributeTaskManager.LIZ();
                                this.a.LIZJ();
                                return;
                            }
                            return;
                        }
                        if (!C1127400fKp.LIZ()) {
                            C1127440fKt.LIZ.LIZIZ("PayTributeTaskManager", "user logined but not enable pay tribute, return");
                        } else {
                            Task.callInBackground(new CallableC1139600feV(false));
                        }
                        this.a.LIZJ();
                    }
                });
                LifecycleSDK.registerAppLifecycleCallback(this);
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("douyin_pay_tribute_repo", 1);
                Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                this.j = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("debug_toast", false);
            }
        }
        ?? r2 = Unit.INSTANCE;
        callResult.value = r2;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            c1127440fKt.LIZIZ("PayTributeRuleManager", "只应该在抖音执行初始化逻辑，其他app不执行");
            callResult2.value = r2;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager.LIZJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<X.C1127460fKv> LJ() {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager.LJ():java.util.ArrayList");
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onActivityDestroyed(Activity activity) {
        C1127440fKt.LIZ.LIZIZ("PayTributeRuleManager", "onActivityDestroyed()");
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onEnterActivityBackground(Activity activity) {
        C1127440fKt.LIZ.LIZIZ("PayTributeRuleManager", "onEnterActivityBackground() 进入后台");
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onEnterActivityForeground(Activity activity) {
        C1127440fKt.LIZ.LIZIZ("PayTributeRuleManager", "onEnterActivityForeground() 进入前台");
    }

    @Override // com.ss.android.ugc.aweme.task.tribute.IPayTributeRuleInit
    public final void LIZ(String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (this.j) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS120S1000000_25(toast, 6));
        }
    }

    public final void LJFF(C1102960ehP c1102960ehP) {
        String[] strArrLIZ;
        boolean z;
        String str = c1102960ehP.LIZIZ;
        C1127390fKo c1127390fKo = C1127400fKp.LIZIZ;
        if (c1127390fKo == null || (strArrLIZ = c1127390fKo.LIZ()) == null) {
            strArrLIZ = C1127400fKp.LIZ.LIZ();
        }
        if (strArrLIZ != null) {
            C1127440fKt c1127440fKt = C1127440fKt.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isBlockVideoTypeArray() blockArray.size = ");
            sb.append(strArrLIZ.length);
            c1127440fKt.LIZIZ("PayTributeRuleManager", StringBuilderCache.release(sb));
            if (ArraysKt___ArraysKt.contains(strArrLIZ, str)) {
                c1127440fKt.LIZIZ("PayTributeRuleManager", "isBlockVideoTypeArray() 命中block类型");
                z = true;
            }
            this.f = c1102960ehP;
            this.h = z;
            LIZJ();
        }
        C1127440fKt.LIZ.LIZIZ("PayTributeRuleManager", "isBlockVideoTypeArray() blockVideoType配置为空了");
        z = false;
        this.f = c1102960ehP;
        this.h = z;
        LIZJ();
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        C1127440fKt.LIZ.LIZIZ("PayTributeRuleManager", "onEnterBackground() 进入后台，stopTimer 停止直播计时");
        try {
            Collection<PayTributeTask> collectionValues = PayTributeTaskManager.LIZIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (PayTributeTask payTributeTask : collectionValues) {
                payTributeTask.getClass();
                Task.callInBackground(new ACallableS412S0100000_25(payTributeTask, 19));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ta.tri.ta.pay28", "sil1bar", "java/lang/Throwable", ProfileManager.VERSION);
            C1127440fKt.LIZ.LIZ("PayTributeTaskManager", "silentBackgroundReport e:" + th);
        }
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        C1127440fKt c1127440fKt = C1127440fKt.LIZ;
        c1127440fKt.LIZIZ("PayTributeRuleManager", "onEnterBackground() 进入前台，stopTimer 停止直播计时");
        if (!C1127400fKp.LIZ()) {
            c1127440fKt.LIZIZ("PayTributeTaskManager", "enterForeground but not enable pay tribute, return");
            return;
        }
        if (!C1127400fKp.LIZ()) {
            c1127440fKt.LIZIZ("PayTributeTaskManager", "hotLaunchStart but not enable pay tribute, return");
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            c1127440fKt.LIZIZ("PayTributeTaskManager", "hotLaunchStart but not login, return");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - PayTributeTaskManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterForeground, intervalHot = ");
        sb.append(j);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("PayTributeTaskManager", msg);
        long j2 = j / 1000;
        C1127390fKo c1127390fKo = C1127400fKp.LIZIZ;
        if (c1127390fKo == null) {
            c1127390fKo = C1127400fKp.LIZ;
        }
        if (j2 <= c1127390fKo.LIZJ()) {
            return;
        }
        PayTributeTaskManager.LIZ = jCurrentTimeMillis;
        Task.callInBackground(new CallableC1139600feV(false));
    }
}

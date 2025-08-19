package com.ss.android.ugc.aweme.account.business.prefetchphone;

import X.C0V8Q;
import X.C146400aR;
import X.C778530UZc;
import X.C793650Uy0;
import X.C797780VBd;
import X.C800460VLl;
import X.C800480VLn;
import X.InterfaceC800550VLu;
import Y.ACallableS22S1200000_19;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.os.Looper;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.platform.onekey.NetworkTypeHelper;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.experiment.AccountOneKeyLoginConflictFixExp;
import com.ss.android.ugc.aweme.account.business.login.OneKeyLoginPhoneInfoKeva;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginUtils;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class PrefetchPhoneService implements InterfaceC800550VLu {
    public static final Lazy<PrefetchPhoneService> LJII = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS317S0000000_19.get$arr$(243));
    public final C800480VLn LIZ = new IAccountService.ILoginOrLogoutListener() { // from class: X.0VLn
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "PrefetchPhoneService";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            if (z && i == 1) {
                PrefetchPhoneService prefetchPhoneService = this.a;
                prefetchPhoneService.getClass();
                Context context = AppContextManager.INSTANCE.getApplicationContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.content.ContextWrapper");
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, prefetchPhoneService.LIZJ);
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pre73.pre74", "unr1sim1sta1rec4", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "Receiver not registered", false, 2, (Object) null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SimStateChangedReceiver not registered: ");
                        sb.append(e.getMessage());
                        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.pre73.pre74", "unr1sim1sta1rec4", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SimStateChangedReceiver catch exception: ");
                    sb2.append(th.getMessage());
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
                }
                Disposable disposable = prefetchPhoneService.LJFF;
                if (disposable != null) {
                    disposable.dispose();
                }
                AccountProxyService.get().removeLoginOrLogoutListener(prefetchPhoneService.LIZ);
            }
        }
    };
    public final IntentFilter LIZIZ;
    public final SimStateChangedReceiver LIZJ;
    public final C797780VBd LIZLLL;
    public int LJ;
    public Disposable LJFF;
    public final AtomicInteger LJI;

    @Override // X.InterfaceC800550VLu
    public final C800480VLn LIZJ() {
        return this.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0VLn] */
    public PrefetchPhoneService() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
        this.LIZIZ = intentFilter;
        this.LIZJ = new SimStateChangedReceiver();
        this.LIZLLL = new C797780VBd();
        this.LJ = -1;
        this.LJI = new AtomicInteger(0);
    }

    @Override // X.InterfaceC800550VLu
    public final void LIZLLL() {
        this.LJFF = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 275), 82), new AConsumerS106S0100000_19(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService$subscribeEnterBackgroundMonitor$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AppMonitor.getAppEnterBackgroundOb().subscribe catch some exception: ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                sb.append(Unit.INSTANCE);
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 82));
    }

    public final boolean LJ() {
        Boolean boolValueOf;
        String str;
        long j;
        OneLoginPhoneBean oneLoginPhoneBean;
        C778530UZc c778530UZc;
        C778530UZc c778530UZc2;
        if (!this.LIZLLL.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AccountIntegratedLoginUtils.getOneLoginPhoneBean(),isPrefetchingOneKeyLoginParam.get() is ");
            AtomicBoolean atomicBoolean = AccountIntegratedLoginUtils.LIZJ;
            sb.append(atomicBoolean.get());
            sb.append(",integratedLoginPhoneOneKeyParam?.isOneKeyAuthTokenValid() is ");
            C778530UZc c778530UZc3 = AccountIntegratedLoginUtils.LIZIZ;
            if (c778530UZc3 != null) {
                boolValueOf = Boolean.valueOf(c778530UZc3.LIZ());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            AccountLog.LIZJ("AccountIntegratedLoginUtils", StringBuilderCache.release(sb));
            String str2 = "";
            if (!atomicBoolean.get() && (c778530UZc = AccountIntegratedLoginUtils.LIZIZ) != null && c778530UZc.LIZ() && (c778530UZc2 = AccountIntegratedLoginUtils.LIZIZ) != null) {
                String str3 = c778530UZc2.LIZ;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = c778530UZc2.LJFF;
                if (str4 != null) {
                    str2 = str4;
                }
                oneLoginPhoneBean = new OneLoginPhoneBean(str3, str2, C0V8Q.LIZIZ(str4));
            } else {
                String string = OneKeyLoginPhoneInfoKeva.LIZIZ().getString("from", "");
                Intrinsics.checkNotNull(string);
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "telecom", false, 2, (Object) null)) {
                    str = "telecom";
                } else if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "unicom", false, 2, (Object) null)) {
                    str = "unicom";
                } else {
                    str = string;
                }
                if (!TextUtils.equals(str, C800460VLl.LJIIJJI().getCarrier())) {
                    oneLoginPhoneBean = new OneLoginPhoneBean("", "", "");
                } else {
                    if (TextUtils.equals(str, "telecom")) {
                        j = OneKeyLoginPhoneInfoKeva.LIZ;
                    } else if (!TextUtils.equals(str, "unicom") && !TextUtils.equals(str, "unicom_v2")) {
                        if (TextUtils.equals(str, "mobile")) {
                            j = OneKeyLoginPhoneInfoKeva.LIZJ;
                        } else {
                            j = 0;
                        }
                    } else {
                        j = OneKeyLoginPhoneInfoKeva.LIZIZ;
                    }
                    if (System.currentTimeMillis() - OneKeyLoginPhoneInfoKeva.LIZIZ().getLong("last_time", 0L) > j) {
                        if (!OneKeyLoginPhoneInfoKeva.LIZLLL) {
                            OneKeyLoginPhoneInfoKeva.LIZ();
                            OneKeyLoginPhoneInfoKeva.LIZLLL = true;
                        }
                        oneLoginPhoneBean = new OneLoginPhoneBean("", "", "");
                    } else {
                        String string2 = OneKeyLoginPhoneInfoKeva.LIZIZ().getString("mobile", "");
                        String string3 = OneKeyLoginPhoneInfoKeva.LIZIZ().getString("mob_label", "");
                        String string4 = OneKeyLoginPhoneInfoKeva.LIZIZ().getString("access_code", "");
                        oneLoginPhoneBean = new OneLoginPhoneBean(string2, string, string3);
                        oneLoginPhoneBean.setAccessCode(string4);
                    }
                }
            }
            if (StringUtilsKt.isNonNullOrEmpty(oneLoginPhoneBean.getMobile())) {
                C797780VBd c797780VBd = this.LIZLLL;
                c797780VBd.getClass();
                c797780VBd.LIZ = oneLoginPhoneBean;
                c797780VBd.LIZIZ = true;
                c797780VBd.LIZJ = "kevaCache";
            } else {
                AccountLog.LIZJ("PrefetchPhone", "PrefetchPhoneService invalidateMaskPhoneInfo");
                this.LIZLLL.LIZIZ = false;
            }
        }
        return this.LIZLLL.LIZIZ;
    }

    @Override // X.InterfaceC800550VLu
    public final void LIZ(ContextWrapper context) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.LIZJ, this.LIZIZ);
    }

    @Override // X.InterfaceC800550VLu
    public final void LIZIZ(String successFrom, Function1<? super C797780VBd, Unit> function1) {
        Intrinsics.checkNotNullParameter(successFrom, "successFrom");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && C146400aR.LIZ) {
            Task.callInBackground(new ACallableS22S1200000_19(function1, this, successFrom, 0));
        } else if (!LJ()) {
            SimStateChangedReceiver simStateChangedReceiver = this.LIZJ;
            Intrinsics.checkNotNull(simStateChangedReceiver, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.prefetchphone.SimStateChangedReceiver");
            simStateChangedReceiver.LIZIZ(successFrom, function1, true);
        }
    }

    @Override // X.InterfaceC800550VLu
    public final void onMultiNetworkStateChanged(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchPhoneService onMultiNetworkStateChanged,AccountProxyService.userService().isLogin is ");
        sb.append(AccountProxyService.userService().isLogin());
        sb.append(",previousState is ");
        sb.append(i);
        sb.append("，currentState is ");
        sb.append(i2);
        AccountLog.LIZJ("PrefetchPhone", StringBuilderCache.release(sb));
        if (AccountProxyService.userService().isLogin()) {
            return;
        }
        if (i != i2 && !CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i2), 3, 1}).contains(Integer.valueOf(this.LJI.get()))) {
            this.LJI.set(i2);
            if (i2 != 1 && i2 != 3) {
                return;
            }
            int iLIZIZ = NetworkTypeHelper.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
            if (this.LJ != iLIZIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("dataSubIdChanged: from ");
                sb2.append(this.LJ);
                sb2.append(" to ");
                sb2.append(iLIZIZ);
                AccountLog.LIZJ("PrefetchPhone", StringBuilderCache.release(sb2));
                this.LJ = iLIZIZ;
                if (((Number) AccountOneKeyLoginConflictFixExp.LIZ.getValue()).intValue() > 0) {
                    AccountLog.LIZJ("PrefetchPhone", "clear cache");
                    AccountLog.LIZJ("PrefetchPhone", "PrefetchPhoneService invalidateMaskPhoneInfo");
                    this.LIZLLL.LIZIZ = false;
                    OneKeyLoginPhoneInfoKeva.LIZ();
                    AccountIntegratedLoginUtils.LIZIZ = null;
                    OneKeyLoginUtils.LIZIZ = null;
                }
            }
            LIZIZ("network_changed", null);
            return;
        }
        this.LJI.set(i2);
    }

    public final void LJFF(OneLoginPhoneBean onekeyLoginPhoneBean, String successFrom, int i) {
        Intrinsics.checkNotNullParameter(onekeyLoginPhoneBean, "onekeyLoginPhoneBean");
        Intrinsics.checkNotNullParameter(successFrom, "successFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchPhoneService updateMaskPhoneInfo: ");
        sb.append(onekeyLoginPhoneBean.getMobile());
        sb.append(" from = ");
        sb.append(successFrom);
        sb.append(" alreadyRetryTimes = ");
        sb.append(i);
        AccountLog.LIZJ("PrefetchPhone", StringBuilderCache.release(sb));
        C797780VBd c797780VBd = this.LIZLLL;
        c797780VBd.getClass();
        c797780VBd.LIZ = onekeyLoginPhoneBean;
        c797780VBd.LIZIZ = true;
        c797780VBd.LIZJ = successFrom;
        boolean z = OneKeyLoginPhoneInfoKeva.LIZLLL;
        OneKeyLoginPhoneInfoKeva.LIZIZ().storeString("mobile", onekeyLoginPhoneBean.getMobile());
        OneKeyLoginPhoneInfoKeva.LIZIZ().storeString("from", onekeyLoginPhoneBean.getFrom());
        OneKeyLoginPhoneInfoKeva.LIZIZ().storeString("mob_label", onekeyLoginPhoneBean.getFromMobLabel());
        OneKeyLoginPhoneInfoKeva.LIZIZ().storeString("access_code", onekeyLoginPhoneBean.getAccessCode());
        OneKeyLoginPhoneInfoKeva.LIZIZ().storeLong("last_time", System.currentTimeMillis());
        OneKeyLoginPhoneInfoKeva.LIZLLL = false;
    }

    public static void LJI(int i, int i2, String scene, String message) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZ(i, "status");
        if (StringUtilsKt.isNonNullOrEmpty(scene)) {
            c793650Uy0.LIZLLL(Scene.SCENE_SERVICE, scene);
        }
        if (StringUtilsKt.isNonNullOrEmpty(message)) {
            c793650Uy0.LIZLLL("message", message);
        }
        c793650Uy0.LIZ(i2, "retry_time");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pre_request_mask_phone", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService", "com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService", "uploadEvent", "(ILjava/lang/String;Ljava/lang/String;I)V", "0");
    }
}

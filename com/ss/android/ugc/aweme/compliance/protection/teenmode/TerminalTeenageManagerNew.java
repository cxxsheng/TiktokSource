package com.ss.android.ugc.aweme.compliance.protection.teenmode;

import X.C0V36;
import X.C1305620jyH;
import X.C858660XfZ;
import X.InterfaceC1314730kCy;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TerminalTeenageManagerNew;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes22.dex */
public final class TerminalTeenageManagerNew {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile int LIZJ;
    public static volatile int LIZLLL;
    public static boolean LJFF;
    public static boolean LJIIIZ;
    public static final CopyOnWriteArrayList<InterfaceC1314730kCy> LJ = new CopyOnWriteArrayList<>();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(394));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(196));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(197));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(198));
    public static final TerminalTeenageManagerNew$listener$1 LJIIJJI = new InterfaceC1314730kCy() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TerminalTeenageManagerNew$listener$1
        @Override // X.InterfaceC1314730kCy
        public final void LIZ(boolean z) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new TerminalTeenageManagerNew$listener$1$onMinorModeChange$1(z, null), 3, null);
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            ComplianceManager.LIZ(new C858660XfZ(TokenEnum.TEENAGER_DEVICE_MINOR_MODE_STATE_CHANGED_AND_RESTART).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.TerminalTeenageManagerNew$listener$1$onMinorModeChange$2
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            });
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Authenticate {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Authenticate[] $VALUES;
        public static final Authenticate MESSAGE;
        public static final Authenticate MESSENGER;
        public static final Authenticate RESULT_CODE;
        public static final Authenticate TYPE;
        public final String key;

        public static EnumEntries<Authenticate> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public static Authenticate[] values() {
            return (Authenticate[]) $VALUES.clone();
        }

        static {
            Authenticate authenticate = new Authenticate("MESSAGE", 0, "key_authentication_message");
            MESSAGE = authenticate;
            Authenticate authenticate2 = new Authenticate("TYPE", 1, "key_authentication_type");
            TYPE = authenticate2;
            Authenticate authenticate3 = new Authenticate("RESULT_CODE", 2, "key_authentication_result_code");
            RESULT_CODE = authenticate3;
            Authenticate authenticate4 = new Authenticate("MESSENGER", 3, "key_authentication_messenger");
            MESSENGER = authenticate4;
            Authenticate[] authenticateArr = {authenticate, authenticate2, authenticate3, authenticate4};
            $VALUES = authenticateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(authenticateArr);
        }

        public static Authenticate valueOf(String str) {
            return (Authenticate) Enum.valueOf(Authenticate.class, str);
        }

        public Authenticate(String str, int i, String str2) {
            this.key = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Result {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Result[] $VALUES;
        public static final Result ERROR;
        public static final Result FAILED;
        public static final Result HELP;
        public static final Result SUCCESS;
        public final int code;

        public static EnumEntries<Result> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public static Result[] values() {
            return (Result[]) $VALUES.clone();
        }

        static {
            Result result = new Result("SUCCESS", 0, 100);
            SUCCESS = result;
            Result result2 = new Result("FAILED", 1, 101);
            FAILED = result2;
            Result result3 = new Result("ERROR", 2, 102);
            ERROR = result3;
            Result result4 = new Result("HELP", 3, 103);
            HELP = result4;
            Result[] resultArr = {result, result2, result3, result4};
            $VALUES = resultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resultArr);
        }

        public static Result valueOf(String str) {
            return (Result) Enum.valueOf(Result.class, str);
        }

        public Result(String str, int i, int i2) {
            this.code = i2;
        }
    }

    public static int LIZIZ() {
        int i = 0;
        try {
            i = Settings.Secure.getInt(((Context) LJII.getValue()).getContentResolver(), "minors_mode_age_range", 0);
            return i;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManagerNew", "getTerminalMinorModeAge", "java/lang/Throwable", ProfileManager.VERSION);
            return i;
        }
    }

    public static boolean LIZJ() {
        try {
            if (Settings.Secure.getInt(((Context) LJII.getValue()).getContentResolver(), "minors_mode_enabled", 0) != 1) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManagerNew", "getTerminalMinorModeState", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    public static void LJ() {
        if (LIZ && LIZLLL != LIZJ) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
                TeenUserSelf teenUserCopy = c1305620jyH.getTeenUserCopy();
                if (teenUserCopy != null) {
                    teenUserCopy.setAge(LIZJ);
                    c1305620jyH.updateCurrentUser(teenUserCopy);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            LIZLLL = LIZJ;
        }
    }

    public static void LJFF() {
        if (LIZIZ == LIZ) {
            return;
        }
        Iterator<InterfaceC1314730kCy> it = LJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(LIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyMinorModeStateChange: minorModeState=");
        sb.append(LIZ);
        C0V36.LIZ("DeviceTeenageManagerNew", StringBuilderCache.release(sb));
        LIZIZ = LIZ;
    }

    public static void LIZLLL(Activity activity, final Function1 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intent intent = new Intent("com.android.action.PARENTAL_CREDENTIAL_AUTHENTICATE");
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-teen-intent-terminal-check");
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0kD0
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                Bundle data = msg.getData();
                Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                int i = data.getInt(TerminalTeenageManagerNew.Authenticate.TYPE.getKey());
                int i2 = data.getInt(TerminalTeenageManagerNew.Authenticate.RESULT_CODE.getKey());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("launchCredentialConfirmController resultCode=");
                sb.append(i2);
                sb.append(", type=");
                sb.append(i);
                C0V36.LIZ("DeviceTeenageManagerNew", StringBuilderCache.release(sb));
                if (i2 == TerminalTeenageManagerNew.Result.SUCCESS.getCode()) {
                    callback.invoke(Boolean.TRUE);
                    return;
                }
                if (i2 == TerminalTeenageManagerNew.Result.FAILED.getCode()) {
                    callback.invoke(Boolean.FALSE);
                    return;
                }
                if (i2 == TerminalTeenageManagerNew.Result.ERROR.getCode()) {
                    callback.invoke(Boolean.FALSE);
                    String string = data.getString(TerminalTeenageManagerNew.Authenticate.MESSAGE.getKey());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("RESULT_ERROR error=");
                    sb2.append(string);
                    sb2.append(", resultCode=");
                    sb2.append(i2);
                    C0V36.LIZ("DeviceTeenageManagerNew", StringBuilderCache.release(sb2));
                    return;
                }
                if (i2 != TerminalTeenageManagerNew.Result.HELP.getCode()) {
                    return;
                }
                String string2 = data.getString(TerminalTeenageManagerNew.Authenticate.MESSAGE.getKey());
                callback.invoke(Boolean.FALSE);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("RESULT_HELP help=");
                sb3.append(string2);
                sb3.append(", resultCode=");
                sb3.append(i2);
                C0V36.LIZ("DeviceTeenageManagerNew", StringBuilderCache.release(sb3));
            }
        };
        QmiHandler.setName2(transmitHandler, "TerminalTeenageManagerNew_launchCredentialConfirmController");
        intent.putExtra(Authenticate.MESSENGER.getKey(), new Messenger(transmitHandler));
        AppJumpEntry.startActivityForResultByActCompat(activity, intent, 999, null, tokenCertWith);
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, ContentObserver contentObserver) {
        CallbackContextCarrier.captureAndSet(contentObserver);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.FALSE, contentObserver};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-1851008139);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, false, contentObserver);
    }
}

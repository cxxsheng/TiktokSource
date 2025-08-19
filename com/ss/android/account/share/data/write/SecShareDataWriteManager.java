package com.ss.android.account.share.data.write;

import X.C0HTQ;
import X.C0HTW;
import X.C0HTY;
import X.C443380HKb;
import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.lego.AccountSecShareSdkInitTask;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes3.dex */
public final class SecShareDataWriteManager {
    public static final /* synthetic */ KProperty[] LIZ;
    public static C0HTW LIZIZ;
    public static boolean LIZJ;
    public static Context LIZLLL;
    public static final Lazy LJ;
    public static final SecShareDataWriteManager LJFF;
    public static final AtomicBoolean LJI;
    public static final AtomicBoolean LJII;
    public static final AtomicBoolean LJIIIIZZ;

    public static boolean LIZIZ() {
        AtomicBoolean atomicBoolean = LJIIIIZZ;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    LIZJ = true;
                }
            }
        }
        return LIZJ;
    }

    public static C0HTW LIZJ() {
        AtomicBoolean atomicBoolean = LJI;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    C0HTW c0htw = new C0HTW();
                    c0htw.LIZ = new AccountSecShareSdkInitTask.MapWrapper();
                    LIZIZ = c0htw;
                }
            }
        }
        return LIZIZ;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SecShareDataWriteManager.class), "gson", "getGson()Lcom/google/gson/Gson;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LJFF = new SecShareDataWriteManager();
        LIZIZ = new C0HTW();
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(146));
        LJI = new AtomicBoolean(false);
        LJIIIIZZ = new AtomicBoolean(false);
        LJII = new AtomicBoolean(false);
    }

    public static boolean LIZ(String str) {
        if (!LIZIZ()) {
            C0HTY c0hty = new C0HTY();
            c0hty.LIZIZ("share_sdk_no_init");
            c0hty.LIZJ();
            return false;
        }
        String strLIZ = "";
        if (!TextUtils.isEmpty(str) && LIZIZ() && CollectionsKt___CollectionsKt.contains(LIZJ().LIZ.keySet(), str)) {
            AtomicBoolean atomicBoolean = LJII;
            if (!atomicBoolean.get()) {
                synchronized (atomicBoolean) {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        Application application = ApplicationHolder.getApplication();
                        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                        LIZLLL = application;
                    }
                }
            }
            Context context = LIZLLL;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            }
            if (str == null) {
                Intrinsics.throwNpe();
            }
            String lowerCase = null;
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 64);
                Intrinsics.checkExpressionValueIsNotNull(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo, "context.packageManager.g…geManager.GET_SIGNATURES)");
                Signature signature = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures[0];
                Intrinsics.checkExpressionValueIsNotNull(signature, "signatures[0]");
                strLIZ = C0HTQ.LIZ(signature);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ac.sha.dat.write.SecShareUtil", "getH256sign", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C0HTY c0hty2 = new C0HTY();
                c0hty2.LIZIZ("share_sdk_get_pkg_sign_failed");
                c0hty2.LIZ(e.getMessage(), "err_msg");
                c0hty2.LIZ(Log.getStackTraceString(e), "err_msg_stack");
                c0hty2.LIZJ();
            }
            if (strLIZ == null) {
                strLIZ = "";
            }
            if (!TextUtils.isEmpty(strLIZ) && !TextUtils.isEmpty(LIZJ().LIZ.get(str))) {
                String lowerCase2 = strLIZ.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "(this as java.lang.String).toLowerCase()");
                String str2 = LIZJ().LIZ.get(str);
                if (str2 != null) {
                    lowerCase = str2.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                }
                if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                    return true;
                }
            }
        }
        C0HTY c0hty3 = new C0HTY();
        c0hty3.LIZIZ("share_sdk_check_pkg_sign_failed");
        c0hty3.LIZ(str, "pkg_name");
        c0hty3.LIZ(strLIZ, "pkg_sign");
        c0hty3.LIZJ();
        return false;
    }

    public static void LIZLLL(SecShareDataWriteManager secShareDataWriteManager, final Context context, final String str) {
        secShareDataWriteManager.getClass();
        final String str2 = null;
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HTX
            public CallbackRunnable _d_p;
            public final /* synthetic */ String c = "key_account_info";

            public static Account[] LIZ(AccountManager accountManager, String str3) {
                if (HeliosOptimize.shouldSkip(102501, accountManager)) {
                    return accountManager.getAccountsByType(str3);
                }
                Object[] objArr = {str3};
                if (HeliosOptimize.shouldSkip(102501, accountManager, objArr)) {
                    return accountManager.getAccountsByType(str3);
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)[Landroid/accounts/Account;");
                extraInfo.setHashTokenValue(1234355430);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102501, "android/accounts/AccountManager", "getAccountsByType", accountManager, objArr, "android.accounts.Account[]", extraInfo);
                return resultPreInvoke.isIntercept() ? (Account[]) resultPreInvoke.getReturnValue() : accountManager.getAccountsByType(str3);
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    AccountManager accountManager = AccountManager.get(context);
                    String packageName = str2;
                    if (packageName == null) {
                        packageName = "";
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        packageName = context.getPackageName();
                        Intrinsics.checkExpressionValueIsNotNull(packageName, "context.packageName");
                    }
                    Account[] accountArrLIZ = LIZ(accountManager, packageName);
                    Intrinsics.checkExpressionValueIsNotNull(accountArrLIZ, "accountManager.getAccountsByType(realAccountType)");
                    for (Account account : accountArrLIZ) {
                        AccountManager.get(context).setUserData(account, this.c, str);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ac.sha.dat.write.SecShareDataWriteManager$save2AccountManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C0HTY c0hty = new C0HTY();
                    c0hty.LIZIZ("share_sdk_save_account_info_failed");
                    c0hty.LIZ(e.getMessage(), "err_msg");
                    c0hty.LIZ(Log.getStackTraceString(e), "err_msg_stack");
                    c0hty.LIZJ();
                }
            }
        });
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C443380HKb.LIZ(context).LIZ, "account_sec_share_data", 0).edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "context.getSharedPrefere…text.MODE_PRIVATE).edit()");
        editorEdit.putString("key_account_info", str).apply();
    }
}

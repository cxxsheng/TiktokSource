package com.ss.android.ugc.aweme.account.utils;

import X.C2250711CwM;
import X.SharedPreferencesOnSharedPreferenceChangeListenerC2250721CwN;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountDataMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.DateFormat;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes44.dex */
public final class AccountDataMonitor {
    public static final AccountDataMonitor LIZ;
    public static boolean LIZIZ;
    public static String LIZJ;
    public static final Lazy LIZLLL;

    static {
        AccountDataMonitor accountDataMonitor = new AccountDataMonitor();
        LIZ = accountDataMonitor;
        LIZJ = LIZ(accountDataMonitor).getString("current_foreground_uid", null);
        SharedPreferencesOnSharedPreferenceChangeListenerC2250721CwN sharedPreferencesOnSharedPreferenceChangeListenerC2250721CwN = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: X.1CwN
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                if (str != null && str.hashCode() == 644477658 && str.equals("current_foreground_uid")) {
                    String string = sharedPreferences.getString("current_foreground_uid", null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" changed: ");
                    sb.append(AccountDataMonitor.LIZJ);
                    sb.append(" -> ");
                    sb.append(string);
                    AccountLog.LIZJ("AccountDataMonitor", StringBuilderCache.release(sb));
                    AccountDataMonitor.LIZJ = string;
                }
            }
        };
        C2250711CwM c2250711CwM = new Keva.OnChangeListener() { // from class: X.1CwM
            @Override // com.bytedance.keva.Keva.OnChangeListener
            public final void onChanged(Keva keva, String str) {
                if (Intrinsics.areEqual(str, "multi_account_uids")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" changed: ");
                    AccountDataMonitor accountDataMonitor2 = AccountDataMonitor.LIZ;
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("multi_account_repo", 1).getString("multi_account_uids", null));
                    AccountLog.LIZJ("AccountDataMonitor", StringBuilderCache.release(sb));
                }
            }
        };
        LIZ(accountDataMonitor).registerOnSharedPreferenceChangeListener(sharedPreferencesOnSharedPreferenceChangeListenerC2250721CwN);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("multi_account_repo", 1).registerChangeListener(c2250711CwM);
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(35));
    }

    public static SharedPreferences LIZ(AccountDataMonitor accountDataMonitor) {
        return KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme_user", 4);
    }

    @JvmStatic
    public static final void LIZIZ(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    LIZJ(jCurrentTimeMillis, "RemoteLogout");
                    return;
                }
                return;
            }
            LIZJ(jCurrentTimeMillis, "FetchUser");
            return;
        }
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        LIZJ(jCurrentTimeMillis, "LoginFirst");
    }

    public static void LIZJ(final long j, final String str) {
        LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: X.1CwL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AccountDataMonitor accountDataMonitor = AccountDataMonitor.LIZ;
                boolean z = !AccountDataMonitor.LIZ(accountDataMonitor).contains("current_foreground_uid");
                String string = AccountDataMonitor.LIZ(accountDataMonitor).getString("current_foreground_uid", null);
                if (StringUtilsKt.isNonNullOrEmpty(string) && !Intrinsics.areEqual(string, "0")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("time: [");
                    sb.append(((DateFormat) AccountDataMonitor.LIZLLL.getValue()).format(new Date(j)));
                    sb.append("], stage: [");
                    sb.append(str);
                    sb.append("], User [");
                    sb.append(string);
                    sb.append("], isLogin: ");
                    sb.append(AccountProxyService.userService().isLogin());
                    AccountLog.LIZJ("AccountDataMonitor", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("\n            time: [");
                sb2.append(((DateFormat) AccountDataMonitor.LIZLLL.getValue()).format(new Date(j)));
                sb2.append("], \n            stage: [");
                sb2.append(str);
                sb2.append("], \n            curUid: [");
                sb2.append(string);
                sb2.append("]\n            spEmpty: [");
                sb2.append(z);
                sb2.append("], \n            process: [");
                sb2.append(C440180H7t.LIZIZ());
                sb2.append("]\n            ");
                AccountLog.LIZJ("AccountDataMonitor", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb2)));
            }
        });
    }
}

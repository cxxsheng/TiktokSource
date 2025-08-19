package com.bytedance.sdk.account.sync;

import O.O;
import X.C445910HTu;
import android.accounts.AbstractAccountAuthenticator;
import android.accounts.Account;
import android.accounts.AccountAuthenticatorResponse;
import android.accounts.AccountManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class AuthenticatorService extends Service {
    public C445910HTu a;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HTu] */
    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.a = new AbstractAccountAuthenticator(this) { // from class: X.0HTu
            public final Context LIZ;

            public static Account[] LIZ(AccountManager accountManager, String str) {
                if (HeliosOptimize.shouldSkip(102501, accountManager)) {
                    return accountManager.getAccountsByType(str);
                }
                Object[] objArr = {str};
                if (HeliosOptimize.shouldSkip(102501, accountManager, objArr)) {
                    return accountManager.getAccountsByType(str);
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)[Landroid/accounts/Account;");
                extraInfo.setHashTokenValue(-555712794);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102501, "android/accounts/AccountManager", "getAccountsByType", accountManager, objArr, "android.accounts.Account[]", extraInfo);
                return resultPreInvoke.isIntercept() ? (Account[]) resultPreInvoke.getReturnValue() : accountManager.getAccountsByType(str);
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle confirmCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, Bundle bundle) {
                return null;
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle editProperties(AccountAuthenticatorResponse accountAuthenticatorResponse, String str) {
                return null;
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final String getAuthTokenLabel(String str) {
                return null;
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle updateCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) {
                return null;
            }

            {
                super(this);
                this.LIZ = this;
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle hasFeatures(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String[] strArr) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("booleanResult", false);
                return bundle;
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle getAuthToken(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[getAuthToken]originResult:");
                sb.append((Object) null);
                C0HTH.LIZ("AccountAuthenticatorLancet", StringBuilderCache.release(sb));
                return ((C0HXE) C443700HLh.LIZ.LIZ()).LJJII();
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle addAccount(AccountAuthenticatorResponse accountAuthenticatorResponse, String str, String str2, String[] strArr, Bundle bundle) {
                Account[] accountArrLIZ;
                try {
                    C810020VjJ c810020VjJLJIILJJIL = C810020VjJ.LJIILJJIL(this.LIZ);
                    String strLJIILIIL = c810020VjJLJIILJJIL.LJIILIIL();
                    AccountManager accountManager = AccountManager.get(this.LIZ);
                    if (c810020VjJLJIILJJIL.isLogin() && !TextUtils.isEmpty(strLJIILIIL) && (accountArrLIZ = LIZ(accountManager, str)) != null) {
                        for (Account account : accountArrLIZ) {
                            if (strLJIILIIL.equals(account.name)) {
                                return null;
                            }
                        }
                    }
                    new StringBuilder();
                    Intent intent = new Intent(O.C(this.LIZ.getPackageName(), ".account.sync.add"));
                    intent.putExtra("accountAuthenticatorResponse", accountAuthenticatorResponse);
                    intent.putExtra("accountType", str);
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelable("intent", intent);
                    return bundle2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.ac.sy.AccountAuthenticator", "addAccount", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
        };
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return getIBinder();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}

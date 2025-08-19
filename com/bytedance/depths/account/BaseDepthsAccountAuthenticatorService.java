package com.bytedance.depths.account;

import X.C0HZA;
import X.C445920HTv;
import android.accounts.AbstractAccountAuthenticator;
import android.accounts.Account;
import android.accounts.AccountAuthenticatorResponse;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public abstract class BaseDepthsAccountAuthenticatorService extends Service {
    public C445920HTv a;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0HTv] */
    @Override // android.app.Service
    public final void onCreate() {
        C0HZA.LIZIZ("AuthenticatorService", "[onCreate]");
        this.a = new AbstractAccountAuthenticator(this) { // from class: X.0HTv
            @Override // android.accounts.AbstractAccountAuthenticator
            public final String getAuthTokenLabel(String str) {
                throw new UnsupportedOperationException();
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle editProperties(AccountAuthenticatorResponse accountAuthenticatorResponse, String str) {
                throw new UnsupportedOperationException();
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle confirmCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, Bundle bundle) {
                throw new UnsupportedOperationException();
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle hasFeatures(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String[] strArr) {
                throw new UnsupportedOperationException();
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle updateCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) {
                throw new UnsupportedOperationException();
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle getAuthToken(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) {
                return ((C0HXE) C443700HLh.LIZ.LIZ()).LJJII();
            }

            @Override // android.accounts.AbstractAccountAuthenticator
            public final Bundle addAccount(AccountAuthenticatorResponse accountAuthenticatorResponse, String str, String str2, String[] strArr, Bundle bundle) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        C0HZA.LIZIZ("AuthenticatorService", "[onBind]");
        return getIBinder();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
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
        return 2;
    }
}

package com.ttnet.org.chromium.net;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ttnet.org.chromium.base.ApplicationStatus;
import com.ttnet.org.chromium.base.ContextUtils;
import com.ttnet.org.chromium.base.Log;
import java.io.IOException;

/* loaded from: classes3.dex */
public class HttpNegotiateAuthenticator {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public final String mAccountType;
    public Bundle mSpnegoContext;

    public interface Natives {
        void setResult(long j, HttpNegotiateAuthenticator httpNegotiateAuthenticator, int i, String str);
    }

    public static class RequestData {
        public Account account;
        public AccountManager accountManager;
        public String authTokenType;
        public long nativeResultObject;
        public Bundle options;
    }

    public static int com_ttnet_org_chromium_net_HttpNegotiateAuthenticator_2081241053_android_content_Context_checkPermission(Context context, String str, int i, int i2) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(2081241053));
        extraInfo.setHashTokenValue(2081241053);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }

    private void requestTokenWithActivity(Context context, Activity activity, RequestData requestData, String[] strArr) {
    }

    private void requestTokenWithoutActivity(Context context, RequestData requestData, String[] strArr) {
    }

    public HttpNegotiateAuthenticator(String str) {
        this.mAccountType = str;
    }

    public static HttpNegotiateAuthenticator create(String str) {
        return new HttpNegotiateAuthenticator(str);
    }

    public class GetAccountsCallback implements AccountManagerCallback<Account[]> {
        public final RequestData mRequestData;

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Account[]> accountManagerFuture) throws OperationCanceledException, IOException, AuthenticatorException {
            try {
                Account[] result = accountManagerFuture.getResult();
                if (result.length == 0) {
                    Log.w("net_auth", "ERR_MISSING_AUTH_CREDENTIALS: No account provided for the kerberos authentication. Please verify the configuration policies and that the CONTACTS runtime permission is granted. ", new Object[0]);
                    HttpNegotiateAuthenticatorJni.get().setResult(this.mRequestData.nativeResultObject, HttpNegotiateAuthenticator.this, -341, null);
                } else if (result.length > 1) {
                    Log.w("net_auth", "ERR_MISSING_AUTH_CREDENTIALS: Found %d accounts eligible for the kerberos authentication. Please fix the configuration by providing a single account.", Integer.valueOf(result.length));
                    HttpNegotiateAuthenticatorJni.get().setResult(this.mRequestData.nativeResultObject, HttpNegotiateAuthenticator.this, -341, null);
                }
            } catch (AuthenticatorException | OperationCanceledException | IOException e) {
                Log.w("net_auth", "ERR_UNEXPECTED: Error while attempting to retrieve accounts.", e);
                HttpNegotiateAuthenticatorJni.get().setResult(this.mRequestData.nativeResultObject, HttpNegotiateAuthenticator.this, -9, null);
            }
        }

        public GetAccountsCallback(RequestData requestData) {
            this.mRequestData = requestData;
        }
    }

    public class GetTokenCallback implements AccountManagerCallback<Bundle> {
        public final RequestData mRequestData;

        @Override // android.accounts.AccountManagerCallback
        public void run(AccountManagerFuture<Bundle> accountManagerFuture) throws OperationCanceledException, IOException, AuthenticatorException {
            try {
                Bundle result = accountManagerFuture.getResult();
                if (result.containsKey("intent")) {
                    final Context applicationContext = ContextUtils.getApplicationContext();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationContext, new BroadcastReceiver() { // from class: com.ttnet.org.chromium.net.HttpNegotiateAuthenticator.GetTokenCallback.1
                        public AsyncContext _async_context;

                        /* renamed from: com_ttnet_org_chromium_net_HttpNegotiateAuthenticator$GetTokenCallback$1_-2099254448_android_accounts_AccountManager_getAuthToken, reason: not valid java name */
                        public static AccountManagerFuture m1088x5caab151(AccountManager accountManager, Account account, String str, Bundle bundle, boolean z, AccountManagerCallback accountManagerCallback, Handler handler) {
                            if (HeliosOptimize.shouldSkip(102509, accountManager)) {
                                return accountManager.getAuthToken(account, str, bundle, z, (AccountManagerCallback<Bundle>) accountManagerCallback, handler);
                            }
                            Object[] objArr = {account, str, bundle, Boolean.valueOf(z), accountManagerCallback, handler};
                            if (HeliosOptimize.shouldSkip(102509, accountManager, objArr)) {
                                return accountManager.getAuthToken(account, str, bundle, z, (AccountManagerCallback<Bundle>) accountManagerCallback, handler);
                            }
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/accounts/Account;Ljava/lang/String;Landroid/os/Bundle;ZLandroid/accounts/AccountManagerCallback;Landroid/os/Handler;)Landroid/accounts/AccountManagerFuture;");
                            extraInfo.setHashTokenValue(-2099254448);
                            extraInfo.psm = 0;
                            Result resultPreInvoke = heliosApiHook.preInvoke(102509, "android/accounts/AccountManager", "getAuthToken", accountManager, objArr, "android.accounts.AccountManagerFuture", extraInfo);
                            return resultPreInvoke.isIntercept() ? (AccountManagerFuture) resultPreInvoke.getReturnValue() : accountManager.getAuthToken(account, str, bundle, z, (AccountManagerCallback<Bundle>) accountManagerCallback, handler);
                        }

                        public void com_ttnet_org_chromium_net_HttpNegotiateAuthenticator$GetTokenCallback$1_fork_by_transmit_onReceive(Context context, Intent intent) {
                            com_ttnet_org_chromium_net_HttpNegotiateAuthenticator$GetTokenCallback$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
                        }

                        @Override // android.content.BroadcastReceiver
                        public void onReceive(Context context, Intent intent) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                com_ttnet_org_chromium_net_HttpNegotiateAuthenticator$GetTokenCallback$1_fork_by_transmit_onReceive(context, intent);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        public void com_ttnet_org_chromium_net_HttpNegotiateAuthenticator$GetTokenCallback$1__onReceive$___twin___(Context context, Intent intent) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(applicationContext, this);
                            GetTokenCallback getTokenCallback = GetTokenCallback.this;
                            RequestData requestData = getTokenCallback.mRequestData;
                            m1088x5caab151(requestData.accountManager, requestData.account, requestData.authTokenType, requestData.options, true, HttpNegotiateAuthenticator.this.new GetTokenCallback(requestData), null);
                        }

                        public static void com_ttnet_org_chromium_net_HttpNegotiateAuthenticator$GetTokenCallback$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
                            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                            LocationManagerLancet.dealWithLocationEnableChanged(intent);
                            com_ttnet_org_chromium_net_HttpNegotiateAuthenticator$GetTokenCallback$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context, intent);
                        }

                        public static void com_ttnet_org_chromium_net_HttpNegotiateAuthenticator$GetTokenCallback$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
                            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                            anonymousClass1.com_ttnet_org_chromium_net_HttpNegotiateAuthenticator$GetTokenCallback$1__onReceive$___twin___(context, intent);
                        }
                    }, new IntentFilter("android.accounts.LOGIN_ACCOUNTS_CHANGED"));
                } else {
                    HttpNegotiateAuthenticator.this.processResult(result, this.mRequestData);
                }
            } catch (AuthenticatorException | OperationCanceledException | IOException e) {
                Log.w("net_auth", "ERR_UNEXPECTED: Error while attempting to obtain a token.", e);
                HttpNegotiateAuthenticatorJni.get().setResult(this.mRequestData.nativeResultObject, HttpNegotiateAuthenticator.this, -9, null);
            }
        }

        public GetTokenCallback(RequestData requestData) {
            this.mRequestData = requestData;
        }
    }

    public void processResult(Bundle bundle, RequestData requestData) {
        this.mSpnegoContext = bundle.getBundle("spnegoContext");
        int i = -9;
        switch (bundle.getInt("spnegoResult", 1)) {
            case 0:
                i = 0;
                break;
            case 2:
                i = -3;
                break;
            case 3:
                i = -342;
                break;
            case 4:
                i = -320;
                break;
            case 5:
                i = -338;
                break;
            case 6:
                i = -339;
                break;
            case 7:
                i = -341;
                break;
            case 8:
                i = -344;
                break;
            case 9:
                i = -329;
                break;
        }
        HttpNegotiateAuthenticatorJni.get().setResult(requestData.nativeResultObject, this, i, bundle.getString("authtoken"));
    }

    public boolean lacksPermission(Context context, String str, boolean z) {
        if (z || com_ttnet_org_chromium_net_HttpNegotiateAuthenticator_2081241053_android_content_Context_checkPermission(context, str, Process.myPid(), Process.myUid()) == 0) {
            return false;
        }
        return true;
    }

    public void getNextAuthToken(long j, String str, String str2, boolean z) {
        Context applicationContext = ContextUtils.getApplicationContext();
        RequestData requestData = new RequestData();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPNEGO:HOSTBASED:");
        sb.append(str);
        requestData.authTokenType = StringBuilderCache.release(sb);
        requestData.accountManager = AccountManager.get(applicationContext);
        requestData.nativeResultObject = j;
        String[] strArr = {"SPNEGO"};
        Bundle bundle = new Bundle();
        requestData.options = bundle;
        if (str2 != null) {
            bundle.putString("incomingAuthToken", str2);
        }
        Bundle bundle2 = this.mSpnegoContext;
        if (bundle2 != null) {
            requestData.options.putBundle("spnegoContext", bundle2);
        }
        requestData.options.putBoolean("canDelegate", z);
        Activity lastTrackedFocusedActivity = ApplicationStatus.getLastTrackedFocusedActivity();
        if (lastTrackedFocusedActivity == null) {
            requestTokenWithoutActivity(applicationContext, requestData, strArr);
        } else {
            requestTokenWithActivity(applicationContext, lastTrackedFocusedActivity, requestData, strArr);
        }
    }
}

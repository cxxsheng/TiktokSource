package com.ss.android.ugc.aweme.sdk;

import X.C19857312fw;
import X.C19857412fx;
import X.C19857512fy;
import X.C19857612fz;
import X.C813790VpO;
import X.InterfaceC19857112fu;
import Y.AContinuationS684S0100000_39;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.sdk.IWalletMainProxy;
import com.ss.android.ugc.aweme.sdk.api.WalletApi;
import com.ss.android.ugc.aweme.sdk.bean.WalletResponse;
import com.ss.android.ugc.aweme.sdk.wallet.app.WalletSDKContext;
import com.ss.android.ugc.aweme.sdk.wallet.jsbridge.AuthJavaMethod;
import com.ss.android.ugc.aweme.sdk.wallet.jsbridge.ChargeJavaMethod;
import com.ss.android.ugc.aweme.sdk.wallet.module.pay.PayFactory;
import com.ss.android.ugc.aweme.sdk.wallet.module.pay.WXPay;
import com.ss.android.ugc.aweme.sdk.wallet.module.withdraw.AuthFactory;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.wallet.WalletMainProxy;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class WalletService implements IWalletService {
    public IWXAPIEventHandler iwxapiEventHandler = new IWXAPIEventHandler() { // from class: X.12fv
        @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
        public final void onReq(BaseReq baseReq) {
        }

        @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
        public final void onResp(BaseResp baseResp) {
            Logger.debug();
            if (WXPay.getWXPayResultCallback() != null) {
                WXPay.getWXPayResultCallback().onPayResult(baseResp.errCode, WalletSDKContext.getInstance().getCurrentOrderId());
            }
        }
    };

    public void setSetting(C813790VpO c813790VpO) {
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public void clearWallet() {
        C19857512fy c19857512fy = C19857612fz.LIZ().LIZ;
        if (c19857512fy != null) {
            c19857512fy.LIZIZ = 0L;
        }
    }

    public long getAvailableCurrency() {
        C19857512fy c19857512fy = C19857612fz.LIZ().LIZ;
        if (c19857512fy == null) {
            return 0L;
        }
        return c19857512fy.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public Task<Long> syncWallet() {
        C19857612fz c19857612fzLIZ = C19857612fz.LIZ();
        c19857612fzLIZ.getClass();
        return Task.callInBackground(new Callable<WalletResponse>() { // from class: X.12g2
            @Override // java.util.concurrent.Callable
            public final WalletResponse call() {
                WalletApi walletApi;
                if (C1352090lBE.LIZ.get() == null) {
                    IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
                    IWalletMainProxy iWalletMainProxyCreateIWalletMainProxybyMonsterPlugin = WalletMainProxy.createIWalletMainProxybyMonsterPlugin(false);
                    if (iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin != null) {
                        String host = iWalletMainProxyCreateIWalletMainProxybyMonsterPlugin.getHost();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("https://");
                        sb.append(host);
                        sb.append("/");
                        walletApi = (WalletApi) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb)).create(WalletApi.class);
                        C1352090lBE.LIZ = new WeakReference<>(walletApi);
                    } else {
                        walletApi = null;
                    }
                } else {
                    walletApi = C1352090lBE.LIZ.get();
                }
                return walletApi.getMyWallet(1).get();
            }
        }).continueWith(new AContinuationS684S0100000_39(c19857612fzLIZ, 3), Task.UI_THREAD_EXECUTOR);
    }

    public void syncWallet(long j) {
        C19857512fy c19857512fy = C19857612fz.LIZ().LIZ;
        if (c19857512fy != null) {
            c19857512fy.LIZIZ = j;
        }
    }

    public void openWallet(Activity activity) {
        IIapWalletProxy iIapWalletProxyCreateIIapWalletProxybyMonsterPlugin = IapWalletProxy.createIIapWalletProxybyMonsterPlugin(false);
        if (iIapWalletProxyCreateIIapWalletProxybyMonsterPlugin != null) {
            iIapWalletProxyCreateIIapWalletProxybyMonsterPlugin.openWallet(activity);
        }
    }

    public static IWalletService createIWalletServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IWalletService.class, z);
        if (serviceFromMap != null) {
            return (IWalletService) serviceFromMap;
        }
        if (MonsterSingleTon.com_ss_android_ugc_aweme_sdk_WalletService == null) {
            synchronized (IWalletService.class) {
                if (MonsterSingleTon.com_ss_android_ugc_aweme_sdk_WalletService == null) {
                    MonsterSingleTon.com_ss_android_ugc_aweme_sdk_WalletService = new WalletService();
                }
            }
        }
        return (WalletService) MonsterSingleTon.com_ss_android_ugc_aweme_sdk_WalletService;
    }

    public void cashOut(Context context, String str) {
        IIapWalletProxy iIapWalletProxyCreateIIapWalletProxybyMonsterPlugin = IapWalletProxy.createIIapWalletProxybyMonsterPlugin(false);
        if (iIapWalletProxyCreateIIapWalletProxybyMonsterPlugin != null) {
            iIapWalletProxyCreateIIapWalletProxybyMonsterPlugin.cashOut(context, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public void onWxIntent(Context context, Intent intent) {
        WalletSDKContext.getInstance().createWXAPI(context).handleIntent(intent, this.iwxapiEventHandler);
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public void openWallet(Activity activity, String str) {
        IIapWalletProxy iIapWalletProxyCreateIIapWalletProxybyMonsterPlugin = IapWalletProxy.createIIapWalletProxybyMonsterPlugin(false);
        if (iIapWalletProxyCreateIIapWalletProxybyMonsterPlugin != null) {
            iIapWalletProxyCreateIIapWalletProxybyMonsterPlugin.openWallet(activity, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public Map<String, IJavaMethod> buildJavaMethods(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        C19857312fw c19857312fw = new C19857312fw();
        c19857312fw.LIZ = iESJsBridge;
        c19857312fw.LIZJ = new AuthJavaMethod(weakReference, iESJsBridge);
        c19857312fw.LIZIZ = new ChargeJavaMethod(iESJsBridge);
        C19857412fx c19857412fxLIZ = c19857312fw.LIZ();
        HashMap map = new HashMap();
        Pair<String, IJavaMethod> pair = c19857412fxLIZ.LIZIZ;
        map.put(pair.first, pair.second);
        Pair<String, IJavaMethod> pair2 = c19857412fxLIZ.LIZJ;
        map.put(pair2.first, pair2.second);
        return map;
    }

    public void init(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        C19857312fw c19857312fw = new C19857312fw();
        c19857312fw.LIZ = iESJsBridge;
        c19857312fw.LIZJ = new AuthJavaMethod(weakReference, iESJsBridge);
        c19857312fw.LIZIZ = new ChargeJavaMethod(iESJsBridge);
        C19857412fx c19857412fxLIZ = c19857312fw.LIZ();
        IESJsBridge iESJsBridge2 = c19857412fxLIZ.LIZ;
        Pair<String, IJavaMethod> pair = c19857412fxLIZ.LIZIZ;
        iESJsBridge2.registerJavaMethod((String) pair.first, (IJavaMethod) pair.second);
        IESJsBridge iESJsBridge3 = c19857412fxLIZ.LIZ;
        Pair<String, IJavaMethod> pair2 = c19857412fxLIZ.LIZJ;
        iESJsBridge3.registerJavaMethod((String) pair2.first, (IJavaMethod) pair2.second);
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public boolean pay(String str, JSONObject jSONObject, InterfaceC19857112fu interfaceC19857112fu) {
        try {
            return PayFactory.createIPay(str).pay(jSONObject, interfaceC19857112fu);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sd.WalletService", "pay", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.sdk.IWalletService
    public void auth(Context context, String str, String str2, InterfaceC19857112fu interfaceC19857112fu) {
        AuthFactory.createIAuth(str).auth(context, str2, interfaceC19857112fu);
    }
}

package com.ss.android.ugc.aweme.sdk;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.wallet.WalletMainProxy;

/* loaded from: classes35.dex */
public class IapWalletProxy implements IIapWalletProxy {
    @Override // com.ss.android.ugc.aweme.sdk.IIapWalletProxy
    public void cashOut(Context context, String str) {
    }

    @Override // com.ss.android.ugc.aweme.sdk.IIapWalletProxy
    public void openWallet(Context context) {
        openWallet(context, "page_index");
    }

    public static IIapWalletProxy createIIapWalletProxybyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIapWalletProxy.class, z);
        if (serviceFromMap != null) {
            return (IIapWalletProxy) serviceFromMap;
        }
        if (MonsterSingleTon.com_ss_android_ugc_aweme_sdk_IapWalletProxy == null) {
            synchronized (IIapWalletProxy.class) {
                if (MonsterSingleTon.com_ss_android_ugc_aweme_sdk_IapWalletProxy == null) {
                    MonsterSingleTon.com_ss_android_ugc_aweme_sdk_IapWalletProxy = new IapWalletProxy();
                }
            }
        }
        return (IapWalletProxy) MonsterSingleTon.com_ss_android_ugc_aweme_sdk_IapWalletProxy;
    }

    @Override // com.ss.android.ugc.aweme.sdk.IIapWalletProxy
    public void openWallet(Context context, String str) {
        IWalletMainProxy iWalletMainProxyCreateIWalletMainProxybyMonsterPlugin = WalletMainProxy.createIWalletMainProxybyMonsterPlugin(false);
        iWalletMainProxyCreateIWalletMainProxybyMonsterPlugin.openSchema(context, iWalletMainProxyCreateIWalletMainProxybyMonsterPlugin.getSchema(str));
    }
}

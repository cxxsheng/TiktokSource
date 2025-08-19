package com.krypton.autogen.daggerproxy;

import X.InterfaceC343630DSk;
import com.ss.android.ugc.aweme.sdk.IWalletMainProxy;
import dagger.internal.Preconditions;

/* loaded from: classes50.dex */
public final class _Wallet_serviceModule_ProvideIWalletMainProxyFactory implements InterfaceC343630DSk<IWalletMainProxy> {
    public final _Wallet_serviceModule LIZ;

    @Override // X.InterfaceC343270DRa
    public IWalletMainProxy get() {
        return provideInstance(this.LIZ);
    }

    public _Wallet_serviceModule_ProvideIWalletMainProxyFactory(_Wallet_serviceModule _wallet_servicemodule) {
        this.LIZ = _wallet_servicemodule;
    }

    public static _Wallet_serviceModule_ProvideIWalletMainProxyFactory create(_Wallet_serviceModule _wallet_servicemodule) {
        return new _Wallet_serviceModule_ProvideIWalletMainProxyFactory(_wallet_servicemodule);
    }

    public static IWalletMainProxy provideInstance(_Wallet_serviceModule _wallet_servicemodule) {
        return proxyProvideIWalletMainProxy(_wallet_servicemodule);
    }

    public static IWalletMainProxy proxyProvideIWalletMainProxy(_Wallet_serviceModule _wallet_servicemodule) {
        IWalletMainProxy iWalletMainProxyProvideIWalletMainProxy = _wallet_servicemodule.provideIWalletMainProxy();
        Preconditions.LIZIZ(iWalletMainProxyProvideIWalletMainProxy, "Cannot return null from a non-@Nullable @Provides method");
        return iWalletMainProxyProvideIWalletMainProxy;
    }
}

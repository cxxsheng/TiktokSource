package com.krypton.autogen.daggerproxy;

import X.InterfaceC343630DSk;
import com.ss.android.ugc.aweme.sdk.IIapWalletProxy;
import dagger.internal.Preconditions;

/* loaded from: classes50.dex */
public final class _Wallet_serviceModule_ProvideIIapWalletProxyFactory implements InterfaceC343630DSk<IIapWalletProxy> {
    public final _Wallet_serviceModule LIZ;

    @Override // X.InterfaceC343270DRa
    public IIapWalletProxy get() {
        return provideInstance(this.LIZ);
    }

    public _Wallet_serviceModule_ProvideIIapWalletProxyFactory(_Wallet_serviceModule _wallet_servicemodule) {
        this.LIZ = _wallet_servicemodule;
    }

    public static _Wallet_serviceModule_ProvideIIapWalletProxyFactory create(_Wallet_serviceModule _wallet_servicemodule) {
        return new _Wallet_serviceModule_ProvideIIapWalletProxyFactory(_wallet_servicemodule);
    }

    public static IIapWalletProxy provideInstance(_Wallet_serviceModule _wallet_servicemodule) {
        return proxyProvideIIapWalletProxy(_wallet_servicemodule);
    }

    public static IIapWalletProxy proxyProvideIIapWalletProxy(_Wallet_serviceModule _wallet_servicemodule) {
        IIapWalletProxy iIapWalletProxyProvideIIapWalletProxy = _wallet_servicemodule.provideIIapWalletProxy();
        Preconditions.LIZIZ(iIapWalletProxyProvideIIapWalletProxy, "Cannot return null from a non-@Nullable @Provides method");
        return iIapWalletProxyProvideIIapWalletProxy;
    }
}

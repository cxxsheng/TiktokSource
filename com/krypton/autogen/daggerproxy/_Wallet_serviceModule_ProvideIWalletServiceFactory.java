package com.krypton.autogen.daggerproxy;

import X.InterfaceC343630DSk;
import com.ss.android.ugc.aweme.sdk.IWalletService;
import dagger.internal.Preconditions;

/* loaded from: classes50.dex */
public final class _Wallet_serviceModule_ProvideIWalletServiceFactory implements InterfaceC343630DSk<IWalletService> {
    public final _Wallet_serviceModule LIZ;

    @Override // X.InterfaceC343270DRa
    public IWalletService get() {
        return provideInstance(this.LIZ);
    }

    public _Wallet_serviceModule_ProvideIWalletServiceFactory(_Wallet_serviceModule _wallet_servicemodule) {
        this.LIZ = _wallet_servicemodule;
    }

    public static _Wallet_serviceModule_ProvideIWalletServiceFactory create(_Wallet_serviceModule _wallet_servicemodule) {
        return new _Wallet_serviceModule_ProvideIWalletServiceFactory(_wallet_servicemodule);
    }

    public static IWalletService provideInstance(_Wallet_serviceModule _wallet_servicemodule) {
        return proxyProvideIWalletService(_wallet_servicemodule);
    }

    public static IWalletService proxyProvideIWalletService(_Wallet_serviceModule _wallet_servicemodule) {
        IWalletService iWalletServiceProvideIWalletService = _wallet_servicemodule.provideIWalletService();
        Preconditions.LIZIZ(iWalletServiceProvideIWalletService, "Cannot return null from a non-@Nullable @Provides method");
        return iWalletServiceProvideIWalletService;
    }
}

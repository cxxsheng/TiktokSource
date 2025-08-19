package com.krypton.autogen.daggerproxy;

import X.InterfaceC343630DSk;
import com.ss.android.ugc.aweme.conan.IConanService;
import dagger.internal.Preconditions;

/* loaded from: classes50.dex */
public final class _Conan_baseModule_ProvideIConanServiceFactory implements InterfaceC343630DSk<IConanService> {
    public final _Conan_baseModule LIZ;

    @Override // X.InterfaceC343270DRa
    public IConanService get() {
        return provideInstance(this.LIZ);
    }

    public _Conan_baseModule_ProvideIConanServiceFactory(_Conan_baseModule _conan_basemodule) {
        this.LIZ = _conan_basemodule;
    }

    public static _Conan_baseModule_ProvideIConanServiceFactory create(_Conan_baseModule _conan_basemodule) {
        return new _Conan_baseModule_ProvideIConanServiceFactory(_conan_basemodule);
    }

    public static IConanService provideInstance(_Conan_baseModule _conan_basemodule) {
        return proxyProvideIConanService(_conan_basemodule);
    }

    public static IConanService proxyProvideIConanService(_Conan_baseModule _conan_basemodule) {
        IConanService iConanServiceProvideIConanService = _conan_basemodule.provideIConanService();
        Preconditions.LIZIZ(iConanServiceProvideIConanService, "Cannot return null from a non-@Nullable @Provides method");
        return iConanServiceProvideIConanService;
    }
}

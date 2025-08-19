package com.ss.android.ugc.aweme.commercialize.depend;

import X.C1556870qVW;
import X.C20162713o6;
import X.InterfaceC1556880qVX;
import X.InterfaceC1572150quA;
import Y.ACallableS408S0100000_21;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.google.gson.Gson;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import com.ss.android.ugc.aweme.power.thermal.ThermalMitigation;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CommonDependProviderImpl implements IDependProvider {
    public static CommonDependProviderImpl LIZJ() {
        return new CommonDependProviderImpl();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13o6] */
    @Override // com.ss.android.ugc.aweme.commercialize.depend.IDependProvider
    public final C20162713o6 LIZ() {
        return new InterfaceC1572150quA() { // from class: X.13o6
            @Override // X.InterfaceC1572150quA
            public final int LIZLLL() {
                return ThermalMitigation.LIZIZ().LJFF;
            }

            @Override // X.InterfaceC1572150quA
            public final boolean isNightMode() {
                return TiktokSkinHelper.isNightMode();
            }

            @Override // X.InterfaceC1572150quA
            public final long LIZJ() {
                return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
            }

            @Override // X.InterfaceC1572150quA
            public final int LJ() {
                PowerSavingMode.LIZ().getClass();
                return PowerSavingMode.LJIILJJIL;
            }

            @Override // X.InterfaceC1572150quA
            public final Gson getGson() {
                Gson gson = GsonHolder.LIZIZ().getGson();
                Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
                return gson;
            }

            @Override // X.InterfaceC1572150quA
            public final boolean isTeenModeON() {
                return ComplianceServiceProvider.teenModeService().isTeenModeON();
            }

            @Override // X.InterfaceC1572150quA
            public final String LIZIZ(String str) {
                if (BdpApiUtils.isAppBrandSchema(str)) {
                    return "open_url";
                }
                return "mp_url";
            }

            @Override // X.InterfaceC1572150quA
            public final void LJFF(List<? extends Aweme> list) {
                Task.callInBackground(new ACallableS408S0100000_21(list, 2));
            }

            @Override // X.InterfaceC1572150quA
            public final <T> T LIZ(Class<T> service) {
                IRetrofitFactory iRetrofitFactory;
                IRetrofit iRetrofitCreate;
                Intrinsics.checkNotNullParameter(service, "service");
                ServiceManager serviceManager = ServiceManager.get();
                if (serviceManager != null && (iRetrofitFactory = (IRetrofitFactory) serviceManager.getService(IRetrofitFactory.class)) != null && (iRetrofitCreate = iRetrofitFactory.create(CommonConstants.LIZIZ)) != null) {
                    return (T) iRetrofitCreate.create(service);
                }
                return null;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qVW] */
    @Override // com.ss.android.ugc.aweme.commercialize.depend.IDependProvider
    public final C1556870qVW LIZIZ() {
        return new InterfaceC1556880qVX() { // from class: X.0qVW
            @Override // X.InterfaceC1556880qVX
            public final C1556830qVS LIZ(FragmentActivity fragmentActivity, Bundle bundle, LifecycleOwner lifecycleOwner, C1557070qVq c1557070qVq, AnonymousClass1964 anonymousClass1964, AnonymousClass1961 anonymousClass1961) {
                if (fragmentActivity == null || bundle == null || lifecycleOwner == null) {
                    return null;
                }
                return new C1556830qVS(fragmentActivity, bundle, lifecycleOwner, c1557070qVq, anonymousClass1964, anonymousClass1961);
            }
        };
    }
}

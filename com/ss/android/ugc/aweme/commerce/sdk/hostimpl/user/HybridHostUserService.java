package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.user;

import X.InterfaceC618530O7s;
import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.api.user.IECHostUserService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HybridHostUserService implements IHybridHostUserService {
    public static final HybridHostUserService LIZ = new HybridHostUserService();
    public static final IECHostUserService LIZIZ;

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService
    public final void LIZIZ() {
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService
    public final Pair<MutableLiveData<Boolean>, Object> LIZJ() {
        return LIZIZ.observeCurrentUserLoginStatus();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService
    public final String getAccessToken() {
        return LIZIZ.getAccessToken();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService
    public final String getCurrentSecUserId() {
        return LIZIZ.getCurrentSecUserId();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService
    public final String getCurrentUserId() {
        return LIZIZ.getCurrentUserId();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService
    public final boolean isLogin() {
        return LIZIZ.isLogin();
    }

    static {
        Object service = ECSdk.INSTANCE.getService(IECHostService.class);
        Intrinsics.checkNotNull(service);
        LIZIZ = ((IECHostService) service).getIECHostUserService();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService
    public final void LIZ(Object obj) {
        LIZIZ.removeUserChangeLister(obj);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService
    public final Pair LIZLLL(final DataEngineMap.UserChangeListener userChangeListener) {
        return LIZIZ.observeUserStateChange(new InterfaceC618530O7s(userChangeListener) { // from class: X.0O7o
            public final InterfaceC618500O7p LIZ;

            @Override // X.InterfaceC618530O7s
            public final void LIZ(String str) {
                this.LIZ.LIZ(str);
            }

            @Override // X.InterfaceC618530O7s
            public final void LIZIZ(String str) {
                this.LIZ.LIZIZ(str);
            }

            @Override // X.InterfaceC618530O7s
            public final void LIZJ(String str) {
                this.LIZ.onLogout();
            }

            {
                Intrinsics.checkNotNullParameter(userChangeListener, "listener");
                this.LIZ = userChangeListener;
            }

            @Override // X.InterfaceC618530O7s
            public final void LIZLLL(String str, String str2) {
                this.LIZ.LIZJ(str2);
            }
        });
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService
    public final void LJ(Activity activity, String enterFrom, String enterMethod, Bundle bundle, Function0<Unit> function0, final Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LIZIZ.showLogin(activity, enterFrom, enterMethod, bundle, function0, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hostimpl.user.HybridHostUserService$showLogin$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(null);
                }
                return Unit.INSTANCE;
            }
        });
    }
}

package com.ss.android.ugc.aweme.homepage.miniapp_business.component;

import X.InterfaceC1145560fo7;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.services.MainPageRefactorService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MARequestPermissionsComponent extends BaseComponent<ViewModel> implements InterfaceC1145560fo7 {
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MARequestPermissionsComponent";
    }

    @Override // X.InterfaceC1145560fo7
    public final boolean onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        MainPageRefactorService.createIMainPageRefactorServicebyMonsterPlugin(false).bdpNotifyPermissionsChange(getActivity(), i, permissions, grantResults);
        GoldBoosterDowngradeImpl.LIZ().onRequestPermissionsResult(getActivity(), i, permissions, grantResults);
        for (int i2 : grantResults) {
            if (i2 == -1) {
                if (i == 2) {
                    MiniAppServiceProxy.inst().getService().onRequestPermissionsResult(getActivity(), permissions, grantResults);
                }
                return false;
            }
        }
        return true;
    }
}

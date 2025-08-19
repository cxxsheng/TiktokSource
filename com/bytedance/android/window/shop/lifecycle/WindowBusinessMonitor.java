package com.bytedance.android.window.shop.lifecycle;

import X.C358950DvW;
import X.InterfaceC607050Nki;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.window.base.utils.taskmanager.ECWindowTaskManager;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS106S0201000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowBusinessMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ECWindowViewModel viewModel, WindowTabInfoProvider dto) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(dto, "dto");
        Lazy<ECWindowTaskManager> lazy = ECWindowTaskManager.LIZ;
        ECWindowTaskManager eCWindowTaskManagerLIZ = C358950DvW.LIZ();
        ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(viewModel, dto, 133);
        eCWindowTaskManagerLIZ.getClass();
        ECWindowTaskManager.LIZ(aLambdaS539S0200000_14);
    }

    public static void LIZJ(ECWindowViewModel viewModel, int i, CommerceBaseResponse commerceBaseResponse) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Lazy<ECWindowTaskManager> lazy = ECWindowTaskManager.LIZ;
        ECWindowTaskManager eCWindowTaskManagerLIZ = C358950DvW.LIZ();
        ALambdaS106S0201000_14 aLambdaS106S0201000_14 = new ALambdaS106S0201000_14(viewModel, i, commerceBaseResponse, 2);
        eCWindowTaskManagerLIZ.getClass();
        ECWindowTaskManager.LIZ(aLambdaS106S0201000_14);
    }

    public static void LIZIZ(ECWindowViewModel viewModel, WindowTabInfoProvider dto, InterfaceC607050Nki reqParam) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(dto, "dto");
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Lazy<ECWindowTaskManager> lazy = ECWindowTaskManager.LIZ;
        ECWindowTaskManager eCWindowTaskManagerLIZ = C358950DvW.LIZ();
        ALambdaS288S0300000_14 aLambdaS288S0300000_14 = new ALambdaS288S0300000_14(viewModel, dto, reqParam, 36);
        eCWindowTaskManagerLIZ.getClass();
        ECWindowTaskManager.LIZ(aLambdaS288S0300000_14);
    }
}

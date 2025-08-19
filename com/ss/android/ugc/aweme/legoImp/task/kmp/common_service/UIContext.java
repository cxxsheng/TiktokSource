package com.ss.android.ugc.aweme.legoImp.task.kmp.common_service;

import X.C553640Lgl;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.kmp.common.context.IUIContext;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UIContext implements IUIContext {
    public static volatile UIContext LIZ;

    public static UIContext LJJLIIJ() {
        if (LIZ == null) {
            synchronized (UIContext.class) {
                if (LIZ == null) {
                    LIZ = new UIContext();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.common.context.IUIContext
    public final int getScreenHeight() {
        AhaUtil.Companion.getClass();
        return C553640Lgl.LIZ(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // com.bytedance.kmp.common.context.IUIContext
    public final int getScreenWidth() {
        AhaUtil.Companion.getClass();
        return C553640Lgl.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // com.bytedance.kmp.common.context.IUIContext
    public final int LJJIJIIJIL(int i) {
        return UnitUtils.px2dp(i);
    }

    @Override // com.bytedance.kmp.common.context.IUIContext
    public final void showToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), message, 0));
    }
}

package com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base;

import X.C1213670hZy;
import X.C1213760ha7;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class ScreenshotPopupItemModel {
    public final C1213760ha7 LIZ;
    public final Lazy LIZIZ;
    public ScreenshotPanelConfig.ItemConfig LIZJ;
    public final Context LIZLLL;
    public final Aweme LJ;

    public Drawable LIZIZ() {
        return null;
    }

    public Integer LIZJ() {
        return null;
    }

    public abstract void LIZLLL(C1213670hZy c1213670hZy);

    public ScreenshotPopupItemModel(C1213760ha7 sContext) {
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.LIZ = sContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 288));
        this.LIZLLL = sContext.LIZ;
        this.LJ = sContext.LJFF;
    }

    public final void LIZ(final Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (AccountProxyService.userService().isLogin()) {
            action.run();
            return;
        }
        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
        loginParamBuilder.setActivity(this.LIZ.LIZ);
        loginParamBuilder.setEnterFrom(this.LIZ.LIZLLL);
        loginParamBuilder.setEnterMethod(this.LIZ.LJ);
        loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0ha6
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
            public final void onResult(int i, int i2, Object obj) {
                if (i2 == 1) {
                    action.run();
                }
            }
        });
        iLoginServiceLoginService.LIZJ(loginParamBuilder.build());
    }
}

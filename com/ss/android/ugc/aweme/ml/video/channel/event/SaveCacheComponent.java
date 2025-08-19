package com.ss.android.ugc.aweme.ml.video.channel.event;

import X.C1688650tw4;
import X.C1B0J;
import X.C1B6Z;
import X.C1B7M;
import X.InterfaceC2203521B5v;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedList;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class SaveCacheComponent extends C1B6Z {
    public IAccountService b;
    public final C1B0J c;

    @Override // X.C1B6Z
    public final void onCreate() {
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        this.b = iAccountServiceLIZLLL;
        if (iAccountServiceLIZLLL != null) {
            iAccountServiceLIZLLL.addLoginOrLogoutListener(this.c);
        }
    }

    @Override // X.C1B6Z
    public final void onDestroy() {
        IAccountService iAccountService = this.b;
        if (iAccountService != null) {
            iAccountService.removeLoginOrLogoutListener(this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1B0J] */
    public SaveCacheComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new IAccountService.ILoginOrLogoutListener() { // from class: X.1B0J
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "SaveCacheEvent";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                ((LinkedList) C1B0L.LJ.LIZIZ).clear();
                C1B0L.LJI.set(false);
            }
        };
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1688650tw4.class), new ALambdaS917S0100000_33(this, 429));
    }
}

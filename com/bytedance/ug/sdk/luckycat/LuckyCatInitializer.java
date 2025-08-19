package com.bytedance.ug.sdk.luckycat;

import X.C780420Ucf;
import X.InterfaceC780430Ucg;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LuckyCatInitializer implements InterfaceC780430Ucg {
    public static final C780420Ucf Companion = new Object() { // from class: X.0Ucf
    };

    @Override // X.InterfaceC780430Ucg
    public void initSDK() {
        ALog.i("LuckyCatInitializer", "tryInitLuckyCatSDK start");
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
        if (iLuckyDogServiceProviderLJIILJJIL != null) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            iLuckyDogServiceProviderLJIILJJIL.LJIILIIL((Application) applicationContext, null, "tryInitLynx");
        }
        ALog.i("LuckyCatInitializer", "tryInitLuckyCatSDK end");
    }
}

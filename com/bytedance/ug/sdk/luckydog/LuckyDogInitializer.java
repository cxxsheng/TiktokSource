package com.bytedance.ug.sdk.luckydog;

import X.InterfaceC780400Ucd;
import android.app.Application;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LuckyDogInitializer implements InterfaceC780400Ucd {
    public final String TAG = "LuckyDogInitializer";

    @Override // X.InterfaceC780400Ucd
    public void initSDK() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
            if (iLuckyDogServiceProviderLJIILJJIL != null) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                iLuckyDogServiceProviderLJIILJJIL.LJIILIIL((Application) applicationContext, null, "LuckyDogInitializer");
            }
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("total cost time ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ALog.i(str, StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.luc60", "insdk", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception when init sdk ");
            sb2.append(e);
            ALog.e(str2, StringBuilderCache.release(sb2));
        }
    }
}

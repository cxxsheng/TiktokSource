package com.ss.android.ugc.aweme.user_export_impl;

import X.C12X6;
import X.C19806712Us;
import X.InterfaceC1270330j3M;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.user_export_api.ExportMethod;
import com.ss.android.ugc.aweme.user_export_api.ExportResult;
import com.ss.android.ugc.aweme.user_export_api.IUserExportService;
import com.ss.android.ugc.aweme.user_export_impl.UserExportService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UserExportService implements IUserExportService {
    public static final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public static volatile IZlinkRequestApi LIZIZ;
    public static volatile UserExportService LIZJ;

    public static UserExportService LIZJ() {
        if (LIZJ == null) {
            synchronized (UserExportService.class) {
                if (LIZJ == null) {
                    LIZJ = new UserExportService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.user_export_api.IUserExportService
    public final boolean LIZ(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (packageName.length() == 0) {
            return false;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), packageName, 0) != null) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use15.use16", "isins3app", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LIZLLL(C19806712Us c19806712Us, Function1 function1) {
        Context context = c19806712Us.LIZ;
        final String str = c19806712Us.LIZIZ;
        String str2 = c19806712Us.LIZLLL;
        if (str.length() == 0) {
            function1.invoke(new C12X6(ExportMethod.ZLINK, ExportResult.ZLINK_IS_NULL));
        }
        if (str2.length() == 0) {
            function1.invoke(new C12X6(ExportMethod.ZLINK, ExportResult.PACKAGE_NAME_IS_NULL));
        } else {
            LIZ.execute(new Runnable() { // from class: X.12Wp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        ExecutorService executorService = UserExportService.LIZ;
                        SsResponse<TypedInput> ssResponseExecute = C19811712Wq.LIZ(str).requestZlink(str).execute();
                        Intrinsics.checkNotNullExpressionValue(ssResponseExecute, "execute(...)");
                        ssResponseExecute.isSuccessful();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use15.UserExportService$requestZlink$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
            DeepLinkServiceImpl.LIZ().jumpMarketByZLink(context, str2, new InterfaceC1270330j3M() { // from class: X.12Ws
                @Override // X.InterfaceC1270330j3M
                public final void openMarketFail(String reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    new C12X6(ExportMethod.ZLINK, ExportResult.APP_MARKET_OPEN_ERROR);
                }

                @Override // X.InterfaceC1270330j3M
                public final void startActivity(Context context2, Intent intent) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    AppJumpEntry.startActivity(context2, intent, TokenCert.Companion.with("bpea-user_export_zlink_startactivity"));
                    new C12X6(ExportMethod.ZLINK, ExportResult.SUCCEED);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.user_export_api.IUserExportService
    public final void LIZIZ(C19806712Us params, Function1<? super C12X6, Unit> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LIZ(params.LIZ, params.LIZLLL)) {
            try {
                Context context = params.LIZ;
                Intent intent = params.LIZJ;
                if (intent == null) {
                    callback.invoke(new C12X6(ExportMethod.DEEPLINK, ExportResult.DEEPLINK_INTENT_IS_NULL));
                    return;
                }
                if (context.getPackageManager().resolveActivity(intent, 0) == null) {
                    LIZLLL(params, callback);
                    return;
                }
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                AppJumpEntry.startActivityUnsafe(context, intent, TokenCert.Companion.with("bpea-ug_export_other_app"));
                callback.invoke(new C12X6(ExportMethod.DEEPLINK, ExportResult.SUCCEED));
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use15.use16", "trdee1op", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                callback.invoke(new C12X6(ExportMethod.DEEPLINK, ExportResult.BPEA_EXCEPTION));
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use15.use16", "trdee1op", "java/lang/Throwable", ProfileManager.VERSION);
                callback.invoke(new C12X6(ExportMethod.DEEPLINK, ExportResult.DEEPLINK_ACTIVITY_NOT_FOUND));
                return;
            }
        }
        LIZLLL(params, callback);
    }
}

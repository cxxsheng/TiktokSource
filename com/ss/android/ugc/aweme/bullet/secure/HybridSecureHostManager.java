package com.ss.android.ugc.aweme.bullet.secure;

import X.C0WNA;
import X.C1524760pfj;
import X.C2323708wq;
import android.app.Application;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.depend.INetworkDepend;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.secure.HybridSecureConfig;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.xbridge.depend.BDXPermissionConfig$getConfig$1;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS469S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class HybridSecureHostManager {
    public static boolean LIZ;

    public static HybridSecureConfig LIZ() {
        boolean zBooleanValue;
        if (C0WNA.LIZ().LIZIZ()) {
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    String processName = Application.getProcessName();
                    Intrinsics.checkNotNull(processName);
                    if (StringsKt__StringsKt.contains$default((CharSequence) processName, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null)) {
                        HybridLogger hybridLogger = HybridLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("force close argus in process=");
                        sb.append(processName);
                        hybridLogger.i("HybridSecureHostManager", StringBuilderCache.release(sb), null, null);
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.sec10.HybridSecureHostManager", "checkShouldEnableMiniapp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (!LIZ) {
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                transaction.add((LegoTask) new HybridSecureInitTask());
                transaction.commit();
                LIZ = true;
            }
            C2323708wq c2323708wqLIZ = C0WNA.LIZ().LIZ();
            Boolean boolLIZJ = C0WNA.LIZ().LIZJ();
            if (boolLIZJ != null) {
                zBooleanValue = boolLIZJ.booleanValue();
            } else {
                zBooleanValue = true;
            }
            C1524760pfj c1524760pfj = new C1524760pfj(c2323708wqLIZ, zBooleanValue, 2);
            HybridSecureConfig.Builder builder = new HybridSecureConfig.Builder();
            builder.createDenyView(AFLambdaS469S0000000_4.get$arr$(7));
            builder.createNoticeView(AFLambdaS469S0000000_4.get$arr$(8));
            builder.networkDepend(new INetworkDepend() { // from class: X.0hlN
                @Override // com.bytedance.ies.bullet.base.depend.INetworkDepend
                public final <T> T create(String baseUrl, Class<T> api) {
                    Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                    Intrinsics.checkNotNullParameter(api, "api");
                    return (T) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(baseUrl).create(api);
                }
            });
            builder.enableArgus(true);
            builder.setArgusInitHostConfig(c1524760pfj);
            builder.permissionConfigProvider(new BDXPermissionConfig$getConfig$1());
            return builder.build();
        }
        return new HybridSecureConfig.Builder().build();
    }
}

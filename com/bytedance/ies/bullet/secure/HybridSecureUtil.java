package com.bytedance.ies.bullet.secure;

import X.C1526430piQ;
import android.net.Uri;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class HybridSecureUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(92));

    public static boolean LIZ(Uri originUrl) {
        C1526430piQ c1526430piQ;
        IBulletSettingsService iBulletSettingsService;
        C1526430piQ c1526430piQ2;
        List<String> listLIZIZ;
        Uri uri;
        String host;
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        StandardServiceManager standardServiceManager = StandardServiceManager.INSTANCE;
        IBulletSettingsService iBulletSettingsService2 = (IBulletSettingsService) standardServiceManager.get(IBulletSettingsService.class);
        if (iBulletSettingsService2 == null || (c1526430piQ = (C1526430piQ) iBulletSettingsService2.obtainSettings(C1526430piQ.class)) == null || !c1526430piQ.LIZ() || (iBulletSettingsService = (IBulletSettingsService) standardServiceManager.get(IBulletSettingsService.class)) == null || (c1526430piQ2 = (C1526430piQ) iBulletSettingsService.obtainSettings(C1526430piQ.class)) == null || (listLIZIZ = c1526430piQ2.LIZIZ()) == null || listLIZIZ.isEmpty()) {
            return true;
        }
        String cdn = ExtKt.getCDN(originUrl, "default_bid");
        if (cdn != null && (uri = Uri.parse(cdn)) != null && (host = uri.getHost()) != null) {
            for (String str : listLIZIZ) {
                if (StringsKt__StringsJVMKt.startsWith$default(str, ".", false, 2, null)) {
                    if (StringsKt__StringsJVMKt.endsWith$default(host, str, false, 2, null)) {
                        return true;
                    }
                } else {
                    if (!Intrinsics.areEqual(host, str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('.');
                        sb.append(str);
                        if (StringsKt__StringsJVMKt.endsWith$default(host, StringBuilderCache.release(sb), false, 2, null)) {
                        }
                    }
                    return true;
                }
            }
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("host ");
            sb2.append(host);
            sb2.append(" not in append common params allow list, origin url is ");
            sb2.append(originUrl);
            hybridLogger.e("HybridSecureUtil", StringBuilderCache.release(sb2), null, null);
        }
        return false;
    }
}

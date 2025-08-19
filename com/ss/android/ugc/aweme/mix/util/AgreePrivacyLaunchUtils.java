package com.ss.android.ugc.aweme.mix.util;

import X.C1252150ia2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AgreePrivacyLaunchUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(325));
    public static boolean LIZIZ;
    public static boolean LIZJ;

    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlin.Unit] */
    public static void LIZ() {
        if (LIZJ) {
            return;
        }
        C1252150ia2.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        boolean z = C1252150ia2.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNewUserOrReinstallUser is ");
        sb.append(z);
        sb.append('}');
        ALog.i("ColdLaunchUtils", StringBuilderCache.release(sb));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (z) {
            ALog.i("ColdLaunchUtils", "get new user client exp");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object value = LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Keva) value).storeString("ug_new_user_client_experiment", FormatExtensionKtKt.toJSONString(linkedHashMap));
        }
        ?? r2 = Unit.INSTANCE;
        callResult.value = r2;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r2;
        }
        callScope.getCallResult();
        LIZJ = true;
    }
}

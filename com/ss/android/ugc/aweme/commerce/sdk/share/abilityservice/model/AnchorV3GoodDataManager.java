package com.ss.android.ugc.aweme.commerce.sdk.share.abilityservice.model;

import X.C20658415lr;
import X.C20658515ls;
import X.C20658615lt;
import X.C20660015m7;
import android.os.Bundle;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AnchorV3GoodDataManager {
    public static final C20658415lr LIZ = new C20658415lr();

    public static String LIZ(C20658615lt requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        String strHexDigest = Md5Utils.hexDigest(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{String.valueOf(requestParam.LIZ), requestParam.LIZLLL, requestParam.LIZJ, requestParam.LJFF, requestParam.LJI, requestParam.LJ}), "_", "before_share", null, 0, null, AnchorV3GoodDataManager$genCacheKey$1.INSTANCE, 28, null));
        Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
        return strHexDigest;
    }

    public static void LIZIZ(C20658615lt requestParam, Function3 callBack, boolean z, Bundle logBundle) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(logBundle, "logBundle");
        if (!z) {
            C20658515ls.LIZ(requestParam, logBundle, new ALambdaS961S0100000_24(callBack, (Function3<? super Boolean, ? super C20660015m7, ? super Boolean, Unit>) 44));
            return;
        }
        String strLIZ = LIZ(requestParam);
        if (strLIZ.length() == 0) {
            return;
        }
        C20658415lr c20658415lr = LIZ;
        if (Intrinsics.areEqual(c20658415lr.LIZ, LIZ(requestParam)) && c20658415lr.LIZIZ == 0 && c20658415lr.LIZJ != null) {
            if (System.currentTimeMillis() - c20658415lr.LIZLLL < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                Boolean bool = Boolean.TRUE;
                callBack.invoke(bool, c20658415lr.LIZJ, bool);
                return;
            }
        }
        if (Intrinsics.areEqual(c20658415lr.LIZ, strLIZ) && c20658415lr.LIZIZ == 1) {
            return;
        }
        c20658415lr.LIZ = strLIZ;
        c20658415lr.LIZIZ = 1;
        C20658515ls.LIZ(requestParam, logBundle, new ALambdaS979S0100000_42(callBack, (Function3<? super Boolean, ? super C20660015m7, ? super Boolean, Unit>) 34));
    }
}

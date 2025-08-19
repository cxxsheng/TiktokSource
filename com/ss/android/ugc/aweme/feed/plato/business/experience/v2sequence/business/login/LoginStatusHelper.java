package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.login;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.security.Sword.Sword;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes12.dex */
public final class LoginStatusHelper {
    public static long LIZJ;
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(478));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(477));

    public static String LIZ(String str) {
        boolean z;
        try {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strClientPackedBase64 = Sword.clientPackedBase64(bytes, bytes.length);
            Intrinsics.checkNotNull(strClientPackedBase64);
            if (strClientPackedBase64.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return strClientPackedBase64;
            }
            CrashlyticsWrapper.log(6, "login_status_feature", "encode uid is empty.");
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.log4.LoginStatusHelper", "encodeUid", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "login_status_feature", "encode uid error.");
            return "";
        }
    }
}

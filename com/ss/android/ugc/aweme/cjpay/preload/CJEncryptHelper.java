package com.ss.android.ugc.aweme.cjpay.preload;

import X.C12DU;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.sec.CJSecService;
import com.bytedance.caijing.sdk.infra.base.api.sec.EncryptVendor;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public final class CJEncryptHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(388));

    public static String LIZ(String rawData) {
        boolean z;
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        boolean z2 = true;
        if (rawData.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        try {
            C12DU.a.isBoe();
            byte[] bArrDecode = Base64.decode("BLGfAX+1hJstOC2J1wOzio2GIU3WliZKr1K1ssAju2bIKzx7QExY37EzG/LmEbDu2KSdwP7XgZBM1VkzVsYVWYk=", 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            if ("".length() != 0) {
                z2 = false;
            }
            if (!z2) {
                bArrDecode = Base64.decode("", 2);
            }
            CJSecService cJSecService = (CJSecService) LIZ.getValue();
            byte[] bytes = rawData.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            CJResult<String> cJResultMessageEncrypt = cJSecService.messageEncrypt(bArrDecode, bytes, EncryptVendor.ISEC);
            if (cJResultMessageEncrypt.isSuccess()) {
                return new Regex("=").replace(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(cJResultMessageEncrypt.getData(), '+', '-', false, 4, (Object) null), '/', '_', false, 4, (Object) null), "");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.pre1.cje", "genc1d", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return "";
    }
}

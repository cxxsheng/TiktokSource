package com.ss.ugc.effectplatform.util;

import X.C2315421FdR;
import X.C2317631Fh0;
import X.C2318031Fhe;
import X.C2318911Fj4;
import X.C444680HPb;
import X.C453830HkA;
import X.InterfaceC965670b7y;
import bytekn.foundation.encryption.Padding;
import bytekn.foundation.io.file.ContentEncoding;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class EffectPlatformAES {
    public static final String LIZ = "0.0.10.15";
    public static final C2317631Fh0<InterfaceC965670b7y> LIZIZ = new C2317631Fh0<>(null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(719));

    public static String LIZ(String str, byte[] cryptKey) {
        Intrinsics.checkNotNullParameter(cryptKey, "cryptKey");
        String strLIZ = null;
        if (str == null) {
            return null;
        }
        String str2 = "";
        if (StringsKt__StringsKt.isBlank(str)) {
            return "";
        }
        RuntimeException runtimeException = new RuntimeException();
        try {
            strLIZ = C2315421FdR.LIZ(C2318911Fj4.LIZ(C453830HkA.LIZ(str), cryptKey, cryptKey, Padding.PKCS7Padding), ContentEncoding.Utf8);
            return strLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.EffectPlatformAES", "dec1", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decrypt failed!, content: ");
            sb.append((Object) str);
            sb.append(", platformVersion: ");
            String str3 = LIZ;
            sb.append((Object) str3);
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("EffectPlatformAES", strRelease, e);
            boolean zAreEqual = Intrinsics.areEqual(str3, "0.0.10.15");
            InterfaceC965670b7y interfaceC965670b7y = LIZIZ.LIZ;
            if (interfaceC965670b7y != null) {
                String message = e.getMessage();
                String stackTrackString = C444680HPb.LIZIZ(runtimeException);
                int i = !Arrays.equals((byte[]) LIZJ.getValue(), cryptKey) ? 1 : 0;
                Intrinsics.checkNotNullParameter(stackTrackString, "stackTrackString");
                Pair[] pairArr = new Pair[6];
                pairArr[0] = TuplesKt.to(MiPushMessage.KEY_CONTENT, str);
                if (message == null) {
                    message = "";
                }
                pairArr[1] = TuplesKt.to("error_msg", message);
                pairArr[2] = TuplesKt.to("stack_trace", stackTrackString);
                pairArr[3] = TuplesKt.to("effect_platform_type", Integer.valueOf(zAreEqual ? 1 : 0));
                if (str3 != null) {
                    str2 = str3;
                }
                pairArr[4] = TuplesKt.to("platform_sdk_version", str2);
                pairArr[5] = TuplesKt.to("is_third_party_business", Integer.valueOf(i));
                interfaceC965670b7y.monitorStatusRate("effectplatform_decrypt_fail", 1, MapsKt__MapsKt.mutableMapOf(pairArr));
            }
            return strLIZ;
        }
    }
}

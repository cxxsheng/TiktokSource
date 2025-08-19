package com.bytedance.gamecp.cloudgame_impl.utils;

import android.os.Looper;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.ALambdaS115S1000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes21.dex */
public final class FileUtils {
    public static void LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            ALambdaS115S1000000_20 aLambdaS115S1000000_20 = new ALambdaS115S1000000_20(str, 1);
            if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                aLambdaS115S1000000_20.invoke();
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FileUtils$safeDeleteFileBackground$1(aLambdaS115S1000000_20, null), 2, null);
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x009d: MOVE (r17 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:34013341), block:B:37:0x009b */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0126: MOVE (r17 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:34013478), block:B:65:0x0124 */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012d A[Catch: IOException -> 0x0139, TryCatch #0 {IOException -> 0x0139, blocks: (B:66:0x0128, B:68:0x012d, B:69:0x0130, B:71:0x0135), top: B:79:0x0128 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0135 A[Catch: IOException -> 0x0139, TRY_LEAVE, TryCatch #0 {IOException -> 0x0139, blocks: (B:66:0x0128, B:68:0x012d, B:69:0x0130, B:71:0x0135), top: B:79:0x0128 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.io.FileInputStream r16, java.io.FileOutputStream r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.utils.FileUtils.LIZ(java.io.FileInputStream, java.io.FileOutputStream):boolean");
    }
}

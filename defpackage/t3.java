package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class t3 {
    public static final String LIZ(int i, int i2, String coinCurrency) {
        Intrinsics.checkNotNullParameter(coinCurrency, "coinCurrency");
        if (i == 3) {
            return "";
        }
        if (i2 > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append(' ');
            sb.append(coinCurrency);
            return StringBuilderCache.release(sb);
        }
        return "免费";
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.InterfaceC21220717uM LIZIZ(com.bytedance.android.livesdk.gift.model.IGiftPage r14, java.util.List r15, java.lang.String r16, kotlin.jvm.functions.Function1 r17) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t3.LIZIZ(com.bytedance.android.livesdk.gift.model.IGiftPage, java.util.List, java.lang.String, kotlin.jvm.functions.Function1):X.17uM");
    }
}

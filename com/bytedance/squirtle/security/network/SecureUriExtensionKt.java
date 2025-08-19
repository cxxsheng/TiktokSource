package com.bytedance.squirtle.security.network;

import X.C02G4;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class SecureUriExtensionKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SecureUriExtensionKt$appid$2) new Function0<Integer>() { // from class: com.bytedance.squirtle.security.network.SecureUriExtensionKt$appid$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(AppContextManager.INSTANCE.getAppId());
        }
    });

    public static final String LIZIZ(C02G4 c02g4) {
        String strLIZIZ = c02g4.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        String strLIZ = LIZ(c02g4);
        if (strLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append("://");
            sb.append(strLIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        return strLIZIZ;
    }

    public static final String LIZ(C02G4 c02g4) {
        boolean z;
        String scheme;
        Uri uri = c02g4.LIZJ;
        String scheme2 = uri.getScheme();
        if (scheme2 != null && scheme2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (Intrinsics.areEqual(uri.getScheme(), "sslocal") || ((scheme = uri.getScheme()) != null && StringsKt__StringsJVMKt.startsWith$default(scheme, "snssdk", false, 2, null))) {
            return "aweme";
        }
        String scheme3 = uri.getScheme();
        if (scheme3 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(scheme3, "scheme!!");
        return scheme3;
    }
}

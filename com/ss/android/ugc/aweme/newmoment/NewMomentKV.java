package com.ss.android.ugc.aweme.newmoment;

import X.C1G59;
import X.C521030KOs;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NewMomentKV {
    public static final Keva LIZ = Keva.getRepo("now_camera_keva_repo");
    public static final Keva LIZIZ;
    public static final Lazy LIZJ;

    static {
        Keva.getRepo("moment_camera");
        LIZIZ = Keva.getRepo("now_camera_draft_keva_repo");
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(134));
    }

    public static void LIZ(String[] list) {
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("now_camera_draft_list-");
        sb.append((String) LIZJ.getValue());
        String strRelease = StringBuilderCache.release(sb);
        LIZIZ.storeStringArray(strRelease, list);
        C521030KOs c521030KOs = C521030KOs.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("keva saveMomentDraft ");
        sb2.append(strRelease);
        sb2.append(", size: ");
        sb2.append(list.length);
        C1G59.LJIILJJIL(c521030KOs, "moment_draft", StringBuilderCache.release(sb2));
    }
}

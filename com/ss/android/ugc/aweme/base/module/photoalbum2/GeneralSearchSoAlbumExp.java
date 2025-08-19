package com.ss.android.ugc.aweme.base.module.photoalbum2;

import X.C0YYD;
import X.C1181120gjT;
import X.C1IUN;
import X.C21629519e6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("general_search_so_album")
/* loaded from: classes15.dex */
public final class GeneralSearchSoAlbumExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(28));

    public static boolean LIZ() {
        Lazy lazy = LIZ;
        if ((((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) && GeneralSearchVideoPlayerNative.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(SearchCardParams searchCardParams) {
        String strRelease;
        Aweme aweme;
        String eventType;
        boolean z = false;
        Aweme aweme2 = null;
        if (LIZ()) {
            if (searchCardParams != null) {
                aweme = searchCardParams.f8617m;
            } else {
                aweme = null;
            }
            C1IUN c1iun = C1IUN.LIZJ;
            if (searchCardParams != null) {
                eventType = searchCardParams.getEventType();
            } else {
                eventType = null;
            }
            boolean zD = c1iun.d(eventType);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isEnterFromGeneralSearch:");
            sb.append(zD);
            sb.append(' ');
            strRelease = StringBuilderCache.release(sb);
            if (searchCardParams != null && aweme != null && zD && C21629519e6.LJJJIL(aweme) && !aweme.isAd()) {
                z = true;
            }
        } else {
            strRelease = "expDisabled";
        }
        if (searchCardParams != null) {
            aweme2 = searchCardParams.f8617m;
        }
        String strLIZ = C0YYD.LIZ(aweme2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[ok] r:");
        sb2.append(z);
        sb2.append(' ');
        sb2.append(strRelease);
        sb2.append(' ');
        sb2.append(strLIZ);
        C1181120gjT.LIZ("GeneralSearchSoAlbumExp", StringBuilderCache.release(sb2));
        return z;
    }
}

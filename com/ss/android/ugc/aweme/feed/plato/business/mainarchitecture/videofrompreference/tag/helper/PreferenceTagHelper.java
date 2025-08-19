package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.videofrompreference.tag.helper;

import X.C1322560kPb;
import X.C784120Uid;
import X.C967250bAW;
import X.C967260bAX;
import X.C967270bAY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.TagReverseType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.TagReverseConfig;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class PreferenceTagHelper {
    public static final PreferenceTagHelper LIZ = new PreferenceTagHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(317));
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final Set<String> LIZLLL = new LinkedHashSet();

    @JvmStatic
    public static final boolean LIZ(Aweme aweme, String str) {
        C967250bAW c967250bAWLIZIZ;
        C967250bAW c967250bAWLIZIZ2;
        if (!C967270bAY.LIZJ || !C1322560kPb.LIZIZ(aweme)) {
            return false;
        }
        C967260bAX c967260bAX = C967270bAY.LIZ;
        if (c967260bAX != null && (c967250bAWLIZIZ2 = c967260bAX.LIZIZ()) != null && c967250bAWLIZIZ2.LJ()) {
            C784120Uid c784120Uid = TagReverseConfig.LIZ;
            if (TagReverseConfig.LIZ(TagReverseType.TAG_REVERSE_ID, "addic_data", str, aweme)) {
                return false;
            }
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid tag config ");
        if (c967260bAX != null) {
            c967250bAWLIZIZ = c967260bAX.LIZIZ();
        } else {
            c967250bAWLIZIZ = null;
        }
        sb.append(c967250bAWLIZIZ);
        C1322560kPb.LIZJ(StringBuilderCache.release(sb), false);
        return false;
    }
}

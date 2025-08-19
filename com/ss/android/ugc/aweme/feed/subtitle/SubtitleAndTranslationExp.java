package com.ss.android.ugc.aweme.feed.subtitle;

import X.C841570Wt6;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("subtitle_and_translation_exp")
/* loaded from: classes14.dex */
public final class SubtitleAndTranslationExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C841570Wt6 LIZ = new C841570Wt6();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(394));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(392));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(393));

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static boolean LIZ(String str) {
        List<String> listLIZJ;
        Lazy lazy = LIZIZ;
        List<String> listLIZJ2 = ((C841570Wt6) lazy.getValue()).LIZJ();
        if ((listLIZJ2 == null || !listLIZJ2.contains("all")) && ((listLIZJ = ((C841570Wt6) lazy.getValue()).LIZJ()) == null || !CollectionsKt___CollectionsKt.contains(listLIZJ, str))) {
            return false;
        }
        return true;
    }
}

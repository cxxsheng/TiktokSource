package com.ss.android.ugc.aweme.emoji.experiment;

import X.C0USJ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("im_selfemoji_add_recommend_module_exp")
/* loaded from: classes13.dex */
public final class SelfEmojiAddRecommendModuleExp {

    @Group(isDefault = true, value = "线上")
    public static final C0USJ LIZ = new C0USJ(false, 10, 0);
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        return ((C0USJ) LIZIZ.getValue()).LIZ();
    }

    static {
        new C0USJ(true, 2, 30);
        new C0USJ(true, 5, 30);
        new C0USJ(true, 10, 30);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(469));
    }
}

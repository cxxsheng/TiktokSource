package com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui;

import X.C959030axG;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class SearchTagExitUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(820));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(821));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(822));

    public static boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        Lazy lazy = LIZJ;
        if (!((C959030axG) lazy.getValue()).LIZIZ()) {
            return true;
        }
        Lazy lazy2 = LIZIZ;
        if (((Keva) lazy2.getValue()).contains("visual_tag_exit_time_")) {
            if ((System.currentTimeMillis() / 1000) - ((Keva) lazy2.getValue()).getLong("visual_tag_exit_time_", 0L) <= ((C959030axG) lazy.getValue()).LIZLLL()) {
                return false;
            }
            ((Keva) LIZ.getValue()).clear();
            ((Keva) lazy2.getValue()).clear();
        }
        Lazy lazy3 = LIZ;
        ((Keva) lazy3.getValue()).storeString(str, GeckoXAdapter.INVALID_BUCKET_ID);
        if (((Keva) lazy3.getValue()).count() <= ((C959030axG) lazy.getValue()).LJ()) {
            return true;
        }
        ((Keva) lazy2.getValue()).storeLong("visual_tag_exit_time_", System.currentTimeMillis() / 1000);
        return false;
    }
}

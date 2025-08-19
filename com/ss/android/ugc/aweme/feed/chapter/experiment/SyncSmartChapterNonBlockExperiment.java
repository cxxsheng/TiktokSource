package com.ss.android.ugc.aweme.feed.chapter.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("sync_smart_chapter_non_block_style")
/* loaded from: classes32.dex */
public final class SyncSmartChapterNonBlockExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(468));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ() == 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZ() == 1 || LIZ() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if (LIZ() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ() {
        if (LIZ() == 2) {
            return true;
        }
        return false;
    }
}

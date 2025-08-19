package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("publish_smart_chapter_enable")
/* loaded from: classes32.dex */
public final class SmartChapterExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(659));

    public static boolean LIZ() {
        if (SmartChapterConfigSettings.LIZ() && ((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}

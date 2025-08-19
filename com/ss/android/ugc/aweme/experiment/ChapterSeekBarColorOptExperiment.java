package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("publish_chapter_bar_color_type")
/* loaded from: classes40.dex */
public final class ChapterSeekBarColorOptExperiment {
    public static final ChapterSeekBarColorOptExperiment INSTANCE = new ChapterSeekBarColorOptExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(393));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(396));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(394));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(395));

    public static int LIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public final boolean getEnableCoverColour() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }
}

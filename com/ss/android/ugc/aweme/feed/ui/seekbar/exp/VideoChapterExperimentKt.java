package com.ss.android.ugc.aweme.feed.ui.seekbar.exp;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoChapterInternalAB;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class VideoChapterExperimentKt {
    public static final Set<String> LIZ;
    public static final Lazy LIZIZ;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Lazy lazy = SearchVideoChapterInternalAB.LIZ;
        if (((Number) SearchVideoChapterInternalAB.LIZ.getValue()).intValue() != 0) {
            linkedHashSet.add("general_search");
        }
        LIZ = linkedHashSet;
        LIZIZ = LazyKt__LazyJVMKt.lazy((VideoChapterExperimentKt$enableVideoChapterHaptic$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.ui.seekbar.exp.VideoChapterExperimentKt$enableVideoChapterHaptic$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "is_video_chapter_function_shock_open", 31744, 0) != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
    }
}

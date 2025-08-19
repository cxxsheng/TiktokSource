package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_video_internal_add_section")
/* loaded from: classes.dex */
public final class SearchVideoChapterInternalAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchVideoChapterInternalAB$sectionValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoChapterInternalAB$sectionValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_video_internal_add_section", 31744, 0));
        }
    });
}

package com.ss.android.ugc.aweme.feed.search_picture.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("vision_search_video_longpress_text")
/* loaded from: classes.dex */
public final class VisionSearchVideoLongpressTextExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((VisionSearchVideoLongpressTextExperiment$text$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongpressTextExperiment$text$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "vision_search_video_longpress_text", 31744, "识别画面");
        }
    });
}

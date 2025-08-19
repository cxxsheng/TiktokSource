package com.ss.android.ugc.aweme.story;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("creative_share_story_edit_caption_title")
/* loaded from: classes.dex */
public final class CreativeShareStoryEditCaptionTitle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CreativeShareStoryEditCaptionTitle$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.story.CreativeShareStoryEditCaptionTitle$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "creative_share_story_edit_caption_title", 31744, "分享想法");
        }
    });
}

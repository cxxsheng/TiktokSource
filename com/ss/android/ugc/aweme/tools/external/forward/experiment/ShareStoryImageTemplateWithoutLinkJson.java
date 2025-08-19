package com.ss.android.ugc.aweme.tools.external.forward.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("creative_share_to_story_no_link_template_json")
/* loaded from: classes.dex */
public final class ShareStoryImageTemplateWithoutLinkJson {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ShareStoryImageTemplateWithoutLinkJson$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.tools.external.forward.experiment.ShareStoryImageTemplateWithoutLinkJson$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "creative_share_to_story_no_link_template_json", 31744, "{\"messageIDArray\":[\"outerContainer\",\"mainShareContent\"],\"version\":\"2.0\",\"uiVersion\":\"non_postscript\",\"pageID\":\"thirdShareWithoutLink\",\"container\":{\"id\":\"canvas\",\"type\":\"container\",\"subviews\":[{\"id\":\"outerContainer\",\"type\":\"container\",\"constraints\":{\"centerX\":{\"baselineID\":\"canvas\",\"attribute\":\"centerX\",\"offset\":0},\"centerY\":{\"baselineID\":\"canvas\",\"attribute\":\"centerY\",\"offset\":0},\"width\":1},\"subviews\":[{\"id\":\"mainShareContent\",\"type\":\"shareContent\",\"style\":{\"enableCornerRadius\":true,\"cornerRadiusValue\":0.0623,\"originalWidth\":1,\"originalHeight\":1},\"constraints\":{\"top\":{\"baselineID\":\"outerContainer\",\"attribute\":\"top\",\"offset\":0},\"left\":{\"baselineID\":\"outerContainer\",\"attribute\":\"left\",\"offset\":0},\"width\":1,\"height\":0}},{\"id\":\"sourceFromText\",\"type\":\"text\",\"style\":{\"maxLines\":1,\"fontSize\":0.05058,\"textColor\":\"#99ffffff\",\"enableShadow\":true,\"shadowColor\":\"#0e000000\"},\"constraints\":{\"top\":{\"baselineID\":\"mainShareContent\",\"attribute\":\"bottom\",\"offset\":0.0219},\"left\":{\"baselineID\":\"mainShareContent\",\"attribute\":\"left\",\"offset\":0},\"width\":1}}]}]}}");
        }
    });
}

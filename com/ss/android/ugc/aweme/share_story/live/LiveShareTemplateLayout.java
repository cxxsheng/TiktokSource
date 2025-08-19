package com.ss.android.ugc.aweme.share_story.live;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("creative_live_share_template_json")
/* loaded from: classes.dex */
public final class LiveShareTemplateLayout {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveShareTemplateLayout$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.share_story.live.LiveShareTemplateLayout$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "creative_live_share_template_json", 31744, "{\"messageIDArray\":[\"outerContainer\",\"mainShareContent\",\"originalUserName\",\"atPrefix\"],\"version\":\"2.0\",\"uiVersion\":\"non_postscript\",\"pageID\":\"liveSharePostscriptEnhanced\",\"container\":{\"id\":\"canvas\",\"type\":\"container\",\"subviews\":[{\"id\":\"outerContainer\",\"type\":\"container\",\"constraints\":{\"centerX\":{\"baselineID\":\"canvas\",\"attribute\":\"centerX\",\"offset\":0},\"centerY\":{\"baselineID\":\"canvas\",\"attribute\":\"centerY\",\"offset\":0},\"width\":1},\"subviews\":[{\"id\":\"mainShareContent\",\"type\":\"shareContent\",\"style\":{\"enableCornerRadius\":true,\"cornerRadiusValue\":0.0623},\"constraints\":{\"width\":1,\"height\":1,\"left\":{\"baselineID\":\"outerContainer\",\"attribute\":\"left\",\"offset\":0},\"top\":{\"baselineID\":\"outerContainer\",\"attribute\":\"top\",\"offset\":0}}},{\"id\":\"atPrefix\",\"type\":\"text\",\"content\":\"@\",\"style\":{\"maxLines\":1,\"fontSize\":0.0506,\"textColor\":\"#ffffffff\",\"enableShadow\":true,\"shadowColor\":\"#b4000000\"},\"constraints\":{\"left\":{\"baselineID\":\"mainShareContent\",\"attribute\":\"left\",\"offset\":0.0398},\"bottom\":{\"baselineID\":\"mainShareContent\",\"attribute\":\"bottom\",\"offset\":-0.02489},\"width\":0.7}},{\"id\":\"originalUserName\",\"type\":\"text\",\"content\":\"橙炸炸\",\"style\":{\"maxLines\":1,\"fontSize\":0.0506,\"textColor\":\"#ffffffff\",\"enableShadow\":true,\"shadowColor\":\"#b4000000\"},\"constraints\":{\"left\":{\"baselineID\":\"atPrefix\",\"attribute\":\"right\",\"offset\":0},\"bottom\":{\"baselineID\":\"mainShareContent\",\"attribute\":\"bottom\",\"offset\":-0.02189},\"width\":0.7}}]}]}}");
        }
    });
}

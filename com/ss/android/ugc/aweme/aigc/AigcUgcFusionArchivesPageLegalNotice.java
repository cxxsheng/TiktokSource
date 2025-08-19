package com.ss.android.ugc.aweme.aigc;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("tools_aigc_ugc_fusion_archives_page_legal_notice")
/* loaded from: classes.dex */
public final class AigcUgcFusionArchivesPageLegalNotice {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AigcUgcFusionArchivesPageLegalNotice$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.aigc.AigcUgcFusionArchivesPageLegalNotice$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "tools_aigc_ugc_fusion_archives_page_legal_notice", 31744, "https://sf3-cdn-tos.douyinstatic.com/obj/ies-hotsoon-draft/douyin_agreement/4663ccbf-ed58-47e2-b9d1-9d813ed9c878.html");
        }
    });

    @JvmStatic
    public static final String LIZ() {
        Lazy lazy = LIZ;
        String str = (String) lazy.getValue();
        if (str != null && str.length() != 0) {
            String str2 = (String) lazy.getValue();
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        return "https://sf3-cdn-tos.douyinstatic.com/obj/ies-hotsoon-draft/douyin_agreement/4663ccbf-ed58-47e2-b9d1-9d813ed9c878.html";
    }
}

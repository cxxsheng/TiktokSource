package com.ss.android.ugc.aweme.search.performance.async;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_general_prerender_comment_on_bind")
/* loaded from: classes15.dex */
public final class SearchGeneralPreRenderCommentOnBind {
    public static final SearchGeneralPreRenderCommentOnBind INSTANCE = new SearchGeneralPreRenderCommentOnBind();
    public static final boolean LIZ;

    public final boolean isEnable() {
        return LIZ;
    }

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_general_prerender_comment_on_bind", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}

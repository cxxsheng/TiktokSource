package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.sharecurcontent;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RecommendContentParseSlice extends AbstractC579130Mgm<BaseContent> {
    public static volatile RecommendContentParseSlice LIZIZ;

    public static RecommendContentParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (RecommendContentParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RecommendContentParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextContent.obtain(input.getExtras().getString("rec_share_content"));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (TextUtils.equals("text", input.getExtras().getString("rec_share_content_type")) && !TextUtils.isEmpty(input.getExtras().getString("rec_share_content"))) {
            return true;
        }
        return false;
    }
}

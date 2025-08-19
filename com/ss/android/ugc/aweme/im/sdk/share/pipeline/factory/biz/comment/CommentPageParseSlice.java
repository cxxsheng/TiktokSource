package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.comment;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentPageParseSlice extends AbstractC579130Mgm<CommentPageReplyContent> {
    public static volatile CommentPageParseSlice LIZIZ;

    public static CommentPageParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (CommentPageParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommentPageParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return CommentPageReplyContent.Companion.fromSharePackage(input);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("comment_page_share", input.getItemType());
    }
}

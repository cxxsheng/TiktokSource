package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.comment;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentParseSlice extends AbstractC579130Mgm<CommentShareContent> {
    public static volatile CommentParseSlice LIZIZ;

    public static CommentParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (CommentParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommentParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return CommentShareContent.Companion.fromSharePackage(input);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("comment_share", input.getItemType());
    }
}

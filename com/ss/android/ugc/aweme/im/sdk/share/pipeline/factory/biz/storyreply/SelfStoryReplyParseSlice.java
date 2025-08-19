package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.storyreply;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SelfStoryReplyParseSlice extends AbstractC579130Mgm<SelfStoryReplyContent> {
    public static volatile SelfStoryReplyParseSlice LIZIZ;

    public static SelfStoryReplyParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (SelfStoryReplyParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SelfStoryReplyParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("story_self_reply", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return SelfStoryReplyContent.Companion.fromSharePackage(input);
    }
}

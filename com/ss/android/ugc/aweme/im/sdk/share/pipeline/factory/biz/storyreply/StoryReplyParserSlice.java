package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.storyreply;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryReplyParserSlice extends AbstractC579130Mgm<StoryReplyContent> {
    public static volatile StoryReplyParserSlice LIZIZ;

    public static StoryReplyParserSlice LJI() {
        if (LIZIZ == null) {
            synchronized (StoryReplyParserSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new StoryReplyParserSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("story_reply", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return StoryReplyContent.Companion.fromSharePackage(input);
    }
}

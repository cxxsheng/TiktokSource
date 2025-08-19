package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.pic;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryPictureParserSlice extends AbstractC579130Mgm<StoryPictureContent> {
    public static volatile StoryPictureParserSlice LIZIZ;

    public static StoryPictureParserSlice LJI() {
        if (LIZIZ == null) {
            synchronized (StoryPictureParserSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new StoryPictureParserSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC579130Mgm
    public final String LJ() {
        return "story_pic_parser";
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return StoryPictureContent.fromSharePackage(input);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("pic", input.getItemType());
    }
}

package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.emojires;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareEmojiResourceContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EmojiResParserSlice extends AbstractC579130Mgm<ShareEmojiResourceContent> {
    public static volatile EmojiResParserSlice LIZIZ;

    public static EmojiResParserSlice LJI() {
        if (LIZIZ == null) {
            synchronized (EmojiResParserSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new EmojiResParserSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return Intrinsics.areEqual(input.getItemType(), "emoji_resource");
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return ShareEmojiResourceContent.Companion.fromSharePackage(input);
    }
}

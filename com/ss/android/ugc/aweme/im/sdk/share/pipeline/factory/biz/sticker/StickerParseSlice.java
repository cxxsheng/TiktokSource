package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.sticker;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareStickerContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StickerParseSlice extends AbstractC579130Mgm<ShareStickerContent> {
    public static volatile StickerParseSlice LIZIZ;

    public static StickerParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (StickerParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new StickerParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("sticker", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return ShareStickerContent.Companion.fromSharePackage(input);
    }
}

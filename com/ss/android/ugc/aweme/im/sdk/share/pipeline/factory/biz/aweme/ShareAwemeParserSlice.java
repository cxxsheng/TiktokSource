package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.aweme;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareAwemeParserSlice extends AbstractC579130Mgm<BaseContent> {
    public static volatile ShareAwemeParserSlice LIZIZ;

    public static ShareAwemeParserSlice LJI() {
        if (LIZIZ == null) {
            synchronized (ShareAwemeParserSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShareAwemeParserSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (!Intrinsics.areEqual(input.getItemType(), "aweme") && !Intrinsics.areEqual(input.getItemType(), "long_video")) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (input.getExtras().getInt("aweme_type") == 2) {
            return SharePictureContent.fromSharePackage(input);
        }
        if (input.getExtras().getInt("aweme_type") == 68) {
            return SharePhotosContent.Companion.fromSharePackage(input);
        }
        return ShareAwemeContent.fromSharePackage(input);
    }
}

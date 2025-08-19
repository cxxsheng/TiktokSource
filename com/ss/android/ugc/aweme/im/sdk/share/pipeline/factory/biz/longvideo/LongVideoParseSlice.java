package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.longvideo;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LongVideoParseSlice extends AbstractC579130Mgm<ShareLongVideoContent> {
    public static volatile LongVideoParseSlice LIZIZ;

    public static LongVideoParseSlice LJI() {
        if (LIZIZ == null) {
            synchronized (LongVideoParseSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LongVideoParseSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return false;
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return ShareLongVideoContent.Companion.fromSharePackage(input);
    }
}

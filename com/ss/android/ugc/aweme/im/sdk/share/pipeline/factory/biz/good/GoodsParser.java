package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.good;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GoodsParser extends AbstractC579130Mgm<ShareGoodContent> {
    public static volatile GoodsParser LIZIZ;

    public static GoodsParser LJI() {
        if (LIZIZ == null) {
            synchronized (GoodsParser.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GoodsParser();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return Intrinsics.areEqual(input.getItemType(), "good");
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        ShareGoodContent shareGoodContentFromSharePackage = ShareGoodContent.fromSharePackage(input);
        Intrinsics.checkNotNullExpressionValue(shareGoodContentFromSharePackage, "fromSharePackage(...)");
        return shareGoodContentFromSharePackage;
    }
}

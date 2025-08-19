package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.good;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowV3Content;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GoodsWindowV3Parser extends AbstractC579130Mgm<ShareGoodWindowV3Content> {
    public static volatile GoodsWindowV3Parser LIZIZ;

    public static GoodsWindowV3Parser LJI() {
        if (LIZIZ == null) {
            synchronized (GoodsWindowV3Parser.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GoodsWindowV3Parser();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return ShareGoodWindowV3Content.fromSharePackage(input);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("good_window_v3", input.getItemType());
    }
}

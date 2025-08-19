package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.poi;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiRankContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PoiRankFactory extends AbstractC579130Mgm<SharePoiRankContent> {
    public static volatile PoiRankFactory LIZIZ;

    public static PoiRankFactory LJI() {
        if (LIZIZ == null) {
            synchronized (PoiRankFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PoiRankFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("poi_rank", input.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return SharePoiRankContent.Companion.fromSharePackage(input);
    }
}

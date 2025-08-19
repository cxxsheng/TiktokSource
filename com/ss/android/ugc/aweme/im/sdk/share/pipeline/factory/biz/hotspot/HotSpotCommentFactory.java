package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.hotspot;

import X.AbstractC579130Mgm;
import X.C1847130y3g;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HotspotCommentShareContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HotSpotCommentFactory extends AbstractC579130Mgm<HotspotCommentShareContent> {
    public static volatile HotSpotCommentFactory LIZIZ;

    public static HotSpotCommentFactory LJI() {
        if (LIZIZ == null) {
            synchronized (HotSpotCommentFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HotSpotCommentFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return Intrinsics.areEqual("hotspot_comment_share", shareContext.LIZJ.getItemType());
    }

    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return HotspotCommentShareContent.Companion.fromSharePackage(input);
    }
}

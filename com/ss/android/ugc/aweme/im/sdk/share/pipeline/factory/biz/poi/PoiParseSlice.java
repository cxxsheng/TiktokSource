package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.poi;

import X.AbstractC579110Mgk;
import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PoiParseSlice implements ParserSliceFactory<SharePoiContent> {
    public static volatile PoiParseSlice LIZ;

    public static PoiParseSlice LJ() {
        if (LIZ == null) {
            synchronized (PoiParseSlice.class) {
                if (LIZ == null) {
                    LIZ = new PoiParseSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<SharePoiContent>> LIZLLL() {
        return new AbstractC579110Mgk<SharePoiContent>() { // from class: X.0Mgj
            @Override // X.AbstractC579110Mgk
            public final BaseContent LJ(SharePackage input, C1847130y3g shareContext) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                return SharePoiContent.fromSharePackage(input);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return Intrinsics.areEqual(input.getItemType(), "poi");
    }
}

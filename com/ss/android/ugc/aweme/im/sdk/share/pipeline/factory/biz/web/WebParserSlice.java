package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.web;

import X.AbstractC579110Mgk;
import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebFromThirdContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WebParserSlice implements ParserSliceFactory<BaseContent> {
    public static volatile WebParserSlice LIZ;

    public static WebParserSlice LJ() {
        if (LIZ == null) {
            synchronized (WebParserSlice.class) {
                if (LIZ == null) {
                    LIZ = new WebParserSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<BaseContent>> LIZLLL() {
        return new AbstractC579110Mgk<BaseContent>() { // from class: X.0Mgi
            @Override // X.AbstractC579110Mgk
            public final BaseContent LJ(SharePackage input, C1847130y3g shareContext) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                if (input.getExtras().getBoolean("from_third_part", false)) {
                    return ShareWebFromThirdContent.fromSharePackage(input);
                }
                return ShareWebContent.fromSharePackage(input);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return Intrinsics.areEqual(input.getItemType(), "web");
    }
}

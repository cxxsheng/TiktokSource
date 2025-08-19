package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.good;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowV3Content;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShopSliceFactory extends AbstractC1845090y0O<ShareGoodWindowV3Content> {
    public static volatile ShopSliceFactory LIZIZ;

    public static ShopSliceFactory LJFF() {
        if (LIZIZ == null) {
            synchronized (ShopSliceFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShopSliceFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return content.LIZ instanceof ShareGoodWindowV3Content;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<ShareGoodWindowV3Content> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        String string = shareContext.LIZJ.getExtras().getString("bcm");
        if (string != null) {
            input.LIZIZ.put("a:bcm", string);
        }
    }
}

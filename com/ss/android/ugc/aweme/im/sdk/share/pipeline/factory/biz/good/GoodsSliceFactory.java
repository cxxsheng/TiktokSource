package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.good;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GoodsSliceFactory extends AbstractC1845090y0O<ShareGoodContent> {
    public static volatile GoodsSliceFactory LIZIZ;

    public static GoodsSliceFactory LJFF() {
        if (LIZIZ == null) {
            synchronized (GoodsSliceFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new GoodsSliceFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return content.LIZ instanceof ShareGoodContent;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<ShareGoodContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        String string = shareContext.LIZJ.getExtras().getString("bcm");
        if (string != null) {
            input.LIZIZ.put("a:bcm", string);
        }
    }
}

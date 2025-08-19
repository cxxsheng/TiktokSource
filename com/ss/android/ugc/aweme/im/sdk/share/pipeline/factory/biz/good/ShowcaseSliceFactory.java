package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.good;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShowcaseSliceFactory extends AbstractC1845090y0O<ShareGoodWindowContent> {
    public static volatile ShowcaseSliceFactory LIZIZ;

    public static ShowcaseSliceFactory LJFF() {
        if (LIZIZ == null) {
            synchronized (ShowcaseSliceFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShowcaseSliceFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> content, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return content.LIZ instanceof ShareGoodWindowContent;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<ShareGoodWindowContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        String string = shareContext.LIZJ.getExtras().getString("bcm");
        if (string != null) {
            input.LIZIZ.put("a:bcm", string);
        }
    }
}

package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.exchange;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ExChangePicShareFactory extends AbstractC1845090y0O<BaseContent> {
    public static volatile ExChangePicShareFactory LIZIZ;

    public static ExChangePicShareFactory LJFF() {
        if (LIZIZ == null) {
            synchronized (ExChangePicShareFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ExChangePicShareFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        if (!(t2 instanceof ExchangePictureContent) && !(t2 instanceof ExchangeVideoContent)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        ExchangeMediaContent exchangeMediaContent;
        ExchangeMediaContent exchangeMediaContent2;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        if ((t2 instanceof ExchangePictureContent) && (exchangeMediaContent2 = (ExchangeMediaContent) t2) != null) {
            exchangeMediaContent2.setType(11100);
            exchangeMediaContent2.reset();
        }
        T t3 = input.LIZ;
        if ((t3 instanceof ExchangeVideoContent) && (exchangeMediaContent = (ExchangeMediaContent) t3) != null) {
            exchangeMediaContent.setType(11600);
            exchangeMediaContent.reset();
        }
    }
}

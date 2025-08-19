package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.poi;

import X.AbstractC1744010vNM;
import X.AbstractC580110MiM;
import X.C1847130y3g;
import X.C579520MhP;
import X.C580350Mik;
import X.InterfaceC2397151Ily;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SendPoiSlice extends AbstractC580110MiM<SharePoiContent> {
    public static volatile SendPoiSlice LIZ;

    public static SendPoiSlice LJII() {
        if (LIZ == null) {
            synchronized (SendPoiSlice.class) {
                if (LIZ == null) {
                    LIZ = new SendPoiSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.AbstractC580110MiM
    public final InterfaceC2397151Ily<C579520MhP<SharePoiContent>, C579520MhP<SharePoiContent>> LJI() {
        return new AbstractC1744010vNM<SharePoiContent>() { // from class: X.0Mig
            @Override // X.AbstractC1744010vNM
            public final void LJ(BaseContent baseContent, UrlModel urlModel) {
                SharePoiContent t2 = (SharePoiContent) baseContent;
                Intrinsics.checkNotNullParameter(t2, "t");
                Intrinsics.checkNotNullParameter(urlModel, "urlModel");
                t2.setMapUrl(urlModel);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        if ((t2 instanceof SharePoiContent) && C580350Mik.LIZ(t2)) {
            return true;
        }
        return false;
    }
}

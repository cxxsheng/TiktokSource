package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.shopguide;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GetShopGuideInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShopGuideMobSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile ShopGuideMobSlice LIZIZ;

    public static ShopGuideMobSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (ShopGuideMobSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShopGuideMobSlice();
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
        if (!(t2 instanceof ShareGoodContent) && !(t2 instanceof ShareLiveContent)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        GetShopGuideInfoResponse getShopGuideInfoResponse;
        GetShopGuideInfoResponse getShopGuideInfoResponse2;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        T t2 = input.LIZ;
        if ((t2 instanceof ShareGoodContent) && (getShopGuideInfoResponse2 = ShareGoodContent.shopGuideInfoRecord) != null) {
            Intrinsics.checkNotNull(getShopGuideInfoResponse2);
            if (Intrinsics.areEqual(getShopGuideInfoResponse2.isShopGuide(), Boolean.TRUE)) {
                GetShopGuideInfoResponse getShopGuideInfoResponse3 = ShareGoodContent.shopGuideInfoRecord;
                Intrinsics.checkNotNull(getShopGuideInfoResponse3);
                ((ShareGoodContent) t2).shopGuideId = getShopGuideInfoResponse3.getShopGuideId();
            }
        }
        if ((t2 instanceof ShareLiveContent) && (getShopGuideInfoResponse = ShareLiveContent.shopGuideInfoRecord) != null) {
            ShareLiveContent shareLiveContent = (ShareLiveContent) t2;
            shareLiveContent.setEcomShareTrackParams(shareLiveContent.overrideEcomSHareTrackParams(getShopGuideInfoResponse));
        }
    }
}

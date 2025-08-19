package com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage;

import com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.ss.android.ugc.aweme.basic.experiment.GrouponHalfPreOpenOpt;
import com.ss.android.ugc.aweme.basic.experiment.PreOpenConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class GoodsDetailSubpagePreprocessor implements ISubPagePreProcess {
    public static volatile GoodsDetailSubpagePreprocessor LIZ;

    public static GoodsDetailSubpagePreprocessor LIZLLL() {
        if (LIZ == null) {
            synchronized (GoodsDetailSubpagePreprocessor.class) {
                if (LIZ == null) {
                    LIZ = new GoodsDetailSubpagePreprocessor();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    public final void LIZ(NearbyPageType pageType, NearbyOpenSubPageStruct subPageStruct) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(subPageStruct, "subPageStruct");
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    public final NearbyHalfType nearbyHalfType() {
        return NearbyHalfType.GOODS_HALF;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    public final boolean LIZIZ(NearbyOpenSubPageStruct subPageStruct) {
        Intrinsics.checkNotNullParameter(subPageStruct, "subPageStruct");
        if (subPageStruct.getUiStyle() == 1 && ((PreOpenConfig) GrouponHalfPreOpenOpt.LIZIZ.getValue()).getEnableGoodsDetail()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    public final boolean isMatch(NearbyPageType pageType, String str) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        for (String str2 : ((SchemaConfig) NearbySubpagePrefetchSchema.LIZIZ.getValue()).getGoodsDetailSchemas()) {
            String str3 = "";
            if (str != null) {
                str3 = str;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) str2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r7, java.lang.String r8, java.lang.String r9, com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct r10) {
        /*
            r6 = this;
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "subPage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r5 = X.AnonymousClass0287.LIZ(r8)
            int r0 = r10.getUiStyle()
            if (r0 != 0) goto L1a
            return r5
        L1a:
            android.net.Uri r4 = android.net.Uri.parse(r5)
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            java.lang.String r3 = "element"
            if (r7 != r0) goto L2f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            java.util.Map r0 = X.C987290bgq.LIZ(r7)
            android.net.Uri r4 = X.C028P.LIZIZ(r4, r0)
        L2f:
            com.bytedance.locallife.aweme.groupon.api.NearbyHalfType r1 = com.bytedance.locallife.aweme.groupon.api.NearbyHalfType.GOODS_HALF
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0bhD r0 = X.C1002190c4s.LIZ(r10, r1)
            java.lang.Integer r0 = r0.LIZIZ()
            if (r0 == 0) goto L97
            int r2 = r0.intValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            java.lang.String r1 = "height_percent"
            android.net.Uri r0 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.removeQueryParameterSafely(r4, r1)
            android.net.Uri$Builder r3 = r0.buildUpon()
            if (r3 == 0) goto L97
            java.lang.String r0 = java.lang.String.valueOf(r2)
            r3.appendQueryParameter(r1, r0)
        L5a:
            java.lang.String r1 = X.C547560LSt.LJFF(r9)
            java.lang.String r0 = "life_mall_subpage_open_id"
            r3.appendQueryParameter(r0, r1)
        L63:
            java.lang.String r2 = "1"
            if (r3 == 0) goto L6c
            java.lang.String r0 = "pdp_dialog_stable_all_btn"
            r3.appendQueryParameter(r0, r2)
        L6c:
            int r1 = r10.getDisableSlideClose()
            r0 = 1
            if (r1 != r0) goto L94
            if (r3 == 0) goto L93
            java.lang.String r1 = "pdp_dialog_hide_able"
            java.lang.String r0 = "0"
            r3.appendQueryParameter(r1, r0)
        L7c:
            java.lang.String r0 = "pdp_dialog_transparent_bg"
            r3.appendQueryParameter(r0, r2)
            java.lang.String r0 = "hide_slide_anchor"
            r3.appendQueryParameter(r0, r2)
            java.lang.String r0 = "popup"
            r3.appendQueryParameter(r0, r2)
            android.net.Uri r0 = r3.build()
            java.lang.String r5 = java.lang.String.valueOf(r0)
        L93:
            return r5
        L94:
            if (r3 == 0) goto L93
            goto L7c
        L97:
            android.net.Uri$Builder r3 = r4.buildUpon()
            if (r3 == 0) goto L63
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.GoodsDetailSubpagePreprocessor.LIZJ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, java.lang.String, java.lang.String, com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct):java.lang.String");
    }
}

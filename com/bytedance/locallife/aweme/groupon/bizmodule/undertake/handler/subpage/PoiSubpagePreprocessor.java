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
public final class PoiSubpagePreprocessor implements ISubPagePreProcess {
    public static volatile PoiSubpagePreprocessor LIZ;

    public static PoiSubpagePreprocessor LIZLLL() {
        if (LIZ == null) {
            synchronized (PoiSubpagePreprocessor.class) {
                if (LIZ == null) {
                    LIZ = new PoiSubpagePreprocessor();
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
        return NearbyHalfType.POI_HALF;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    public final boolean LIZIZ(NearbyOpenSubPageStruct subPageStruct) {
        Intrinsics.checkNotNullParameter(subPageStruct, "subPageStruct");
        if (subPageStruct.getUiStyle() == 1 && ((PreOpenConfig) GrouponHalfPreOpenOpt.LIZIZ.getValue()).getEnablePoiDetail()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess
    public final boolean isMatch(NearbyPageType pageType, String str) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        for (String str2 : ((SchemaConfig) NearbySubpagePrefetchSchema.LIZIZ.getValue()).getPoiSchemas()) {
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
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
            java.lang.String r2 = "element"
            if (r7 != r0) goto L2f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            java.util.Map r0 = X.C987290bgq.LIZ(r7)
            android.net.Uri r4 = X.C028P.LIZIZ(r4, r0)
        L2f:
            com.bytedance.locallife.aweme.groupon.api.NearbyHalfType r1 = com.bytedance.locallife.aweme.groupon.api.NearbyHalfType.POI_HALF
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0bhD r0 = X.C1002190c4s.LIZ(r10, r1)
            java.lang.Float r0 = r0.LIZ()
            if (r0 == 0) goto L7d
            float r3 = r0.floatValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            java.lang.String r1 = "modal_view_ratio"
            android.net.Uri r0 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.removeQueryParameterSafely(r4, r1)
            android.net.Uri$Builder r2 = r0.buildUpon()
            if (r2 == 0) goto L7d
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r2.appendQueryParameter(r1, r0)
        L5a:
            java.lang.String r1 = "1"
            if (r2 == 0) goto L7c
            java.lang.String r0 = "modal_view_style"
            r2.appendQueryParameter(r0, r1)
            java.lang.String r0 = "page_layout_style"
            r2.appendQueryParameter(r0, r1)
            java.lang.String r0 = "life_mall_subpage_open_id"
            r2.appendQueryParameter(r0, r9)
            java.lang.String r1 = "hide_able"
            java.lang.String r0 = "0"
            r2.appendQueryParameter(r1, r0)
            android.net.Uri r0 = r2.build()
            java.lang.String r5 = java.lang.String.valueOf(r0)
        L7c:
            return r5
        L7d:
            android.net.Uri$Builder r2 = r4.buildUpon()
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.PoiSubpagePreprocessor.LIZJ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, java.lang.String, java.lang.String, com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct):java.lang.String");
    }
}

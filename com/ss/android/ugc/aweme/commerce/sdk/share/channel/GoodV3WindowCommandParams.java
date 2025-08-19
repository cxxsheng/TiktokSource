package com.ss.android.ugc.aweme.commerce.sdk.share.channel;

import X.C1027220cjF;
import X.C1094460eTh;
import X.C1440650nU4;
import X.C20652915ky;
import X.C20662215mT;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodV3WindowCommandParams extends ShareCommandParams {
    public static final GoodV3WindowCommandParams INSTANCE = new GoodV3WindowCommandParams();

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c A[PHI: r3
      0x003c: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v2 java.lang.String) binds: [B:5:0x0019, B:7:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> LJIIZILJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage r6) {
        /*
            r5 = this;
            java.lang.String r0 = "sharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.os.Bundle r1 = r6.getExtras()
            java.lang.String r0 = "name"
            java.lang.String r4 = ""
            java.lang.String r3 = r1.getString(r0, r4)
            if (r3 == 0) goto L37
            int r0 = r3.length()
            r1 = 8
            if (r0 <= r1) goto L3c
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 0
            java.lang.String r1 = r3.substring(r0, r1)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.append(r1)
            java.lang.String r0 = "..."
            r2.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r3 != 0) goto L3c
        L37:
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r4)
            return r0
        L3c:
            r4 = r3
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.channel.GoodV3WindowCommandParams.LJIIZILJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("sec_shop_id", "");
        C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://goods/store/");
        c1440650nU4.LIZLLL("sec_shop_id", string);
        c1440650nU4.LIZLLL("entrance_location", "token");
        c1440650nU4.LIZLLL("enter_from", "token");
        if (C1027220cjF.LIZIZ().getShareService().LJIIJ()) {
            c1440650nU4.LIZLLL("bcm", sharePackage.getExtras().getString("bcm"));
        }
        GoodV3WindowCommandParams goodV3WindowCommandParams = INSTANCE;
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType());
        goodV3WindowCommandParams.getClass();
        C1094460eTh.LIZ(c1440650nU4, mapLIZ);
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        String string2 = sharePackage.getExtras().getString("shop_id", "");
        Intrinsics.checkNotNull(string2);
        return new CommandMessageV1(string2, new HashMap(), strLJ);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("shop_id", "");
        C20652915ky c20652915ky = new C20652915ky();
        c20652915ky.LJIIJ = string;
        c20652915ky.LJI = "token";
        c20652915ky.LJII = "store_page";
        c20652915ky.LJIIIIZZ = "normal_share";
        c20652915ky.LJIIIZ = "shop";
        c20652915ky.LJI();
    }
}

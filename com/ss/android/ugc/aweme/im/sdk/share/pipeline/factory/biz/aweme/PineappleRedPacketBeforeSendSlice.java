package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.aweme;

import X.AbstractC1845090y0O;
import X.C1847130y3g;
import X.C579520MhP;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PineappleRedPacketBeforeSendSlice extends AbstractC1845090y0O<ShareAwemeContent> {
    public static volatile PineappleRedPacketBeforeSendSlice LIZIZ;

    public static PineappleRedPacketBeforeSendSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (PineappleRedPacketBeforeSendSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PineappleRedPacketBeforeSendSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return input.LIZ instanceof ShareAwemeContent;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034 A[PHI: r1
      0x0034: PHI (r1v1 com.ss.android.ugc.aweme.feed.model.Aweme) = (r1v0 com.ss.android.ugc.aweme.feed.model.Aweme), (r1v7 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:3:0x0018, B:9:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1845090y0O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C579520MhP<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent> r6, X.C1847130y3g r7) {
        /*
            r5 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "shareContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            T extends com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r4 = r6.LIZ
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r3 = r7.LIZJ
            com.im.platform.PlatformAbility r2 = com.im.platform.PlatformAbility.LIZIZ
            com.im.platform.aweme.ug.IShareAbility r0 = r2.getShare()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.extractAwemeFromSharePackage(r3)
            if (r1 != 0) goto L34
            if (r3 == 0) goto L5b
            android.os.Bundle r1 = r3.getExtras()
            if (r1 == 0) goto L5b
            java.lang.String r0 = "item_id_string"
            java.lang.Object r1 = r1.get(r0)
        L28:
            X.0vNQ r0 = r2.getAweme()
            java.lang.String r1 = (java.lang.String) r1
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAwemeById(r1)
            if (r1 == 0) goto L45
        L34:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent
            if (r0 == 0) goto L45
            boolean r0 = X.C1732620v4z.LIZ(r1)
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r4 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) r4
            java.lang.String r0 = "1"
            r4.setPineapple(r0)
        L45:
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r7.LIZJ
            android.os.Bundle r1 = r0.getExtras()
            java.lang.String r0 = "bcm"
            java.lang.String r2 = r1.getString(r0)
            if (r2 == 0) goto L5a
            java.util.Map<java.lang.String, java.lang.String> r1 = r6.LIZIZ
            java.lang.String r0 = "a:bcm"
            r1.put(r0, r2)
        L5a:
            return
        L5b:
            r1 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.aweme.PineappleRedPacketBeforeSendSlice.LJ(X.0MhP, X.0y3g):void");
    }
}

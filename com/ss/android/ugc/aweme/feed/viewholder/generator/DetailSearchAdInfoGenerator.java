package com.ss.android.ugc.aweme.feed.viewholder.generator;

import X.InterfaceC922420a0D;
import android.content.Context;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DetailSearchAdInfoGenerator implements InterfaceC922420a0D {
    public VideoViewHolderProducerParams LIZ;
    public VHPreviewContext LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 679));
    public boolean LIZLLL;

    public final Aweme LIZLLL() {
        return (Aweme) this.LIZJ.getValue();
    }

    public final boolean LJ() {
        Aweme awemeLIZLLL;
        Aweme awemeLIZLLL2;
        Aweme awemeLIZLLL3;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        Aweme awemeLIZLLL4 = LIZLLL();
        if (awemeLIZLLL4 == null || !awemeLIZLLL4.isAd()) {
            return false;
        }
        Aweme awemeLIZLLL5 = LIZLLL();
        if ((awemeLIZLLL5 == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL5)) == null || awemeRawAdLIZIZ4.getAdStyleType() != 8) && (((awemeLIZLLL = LIZLLL()) == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) == null || awemeRawAdLIZIZ3.getAdStyleType() != 10) && (((awemeLIZLLL2 = LIZLLL()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL2)) == null || awemeRawAdLIZIZ2.getAdStyleType() != 21) && ((awemeLIZLLL3 = LIZLLL()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL3)) == null || awemeRawAdLIZIZ.getAdStyleType() != 26)))) {
            VideoViewHolderProducerParams videoViewHolderProducerParams = this.LIZ;
            VideoViewHolderProducerParams videoViewHolderProducerParams2 = null;
            if (videoViewHolderProducerParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mParam");
                videoViewHolderProducerParams = null;
            }
            if (!Intrinsics.areEqual(videoViewHolderProducerParams.LJIIIIZZ, "search_order_center_tab_shop")) {
                VideoViewHolderProducerParams videoViewHolderProducerParams3 = this.LIZ;
                if (videoViewHolderProducerParams3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mParam");
                } else {
                    videoViewHolderProducerParams2 = videoViewHolderProducerParams3;
                }
                if (!Intrinsics.areEqual(videoViewHolderProducerParams2.LJIIIIZZ, "ecom_search_except_search_order_center_shop")) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZJ(java.util.Map r5) {
        /*
            if (r5 == 0) goto Ld
            boolean r1 = r5.isEmpty()
            r0 = 1
            if (r1 != r0) goto L11
        L9:
            r4 = 0
            if (r0 == 0) goto Lf
            return r4
        Ld:
            r0 = 0
            goto L9
        Lf:
            if (r5 == 0) goto L42
        L11:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r0 = r5.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L1e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r1 = r2.getKey()
            java.lang.String r0 = "search_id"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1e
            java.lang.Object r1 = r2.getKey()
            java.lang.Object r0 = r2.getValue()
            r4.put(r1, r0)
            goto L1e
        L42:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.viewholder.generator.DetailSearchAdInfoGenerator.LIZJ(java.util.Map):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:262:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0613 A[Catch: all -> 0x0676, TryCatch #3 {all -> 0x0676, blocks: (B:321:0x0609, B:323:0x0613, B:325:0x0626), top: B:387:0x0609 }] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0642 A[Catch: all -> 0x0678, TryCatch #4 {all -> 0x0678, blocks: (B:326:0x0636, B:328:0x0642, B:329:0x065e), top: B:390:0x0636 }] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x065e A[Catch: all -> 0x0678, TRY_LEAVE, TryCatch #4 {all -> 0x0678, blocks: (B:326:0x0636, B:328:0x0642, B:329:0x065e), top: B:390:0x0636 }] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0487 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:412:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
    @Override // X.InterfaceC922420a0D
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.os.Bundle r40, android.os.Bundle r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.viewholder.generator.DetailSearchAdInfoGenerator.LIZIZ(android.os.Bundle, android.os.Bundle):void");
    }

    @Override // X.InterfaceC922420a0D
    public final InterfaceC922420a0D LIZ(VideoViewHolderProducerParams param, VHPreviewContext vhContext, Context context) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = param;
        this.LIZIZ = vhContext;
        return this;
    }
}

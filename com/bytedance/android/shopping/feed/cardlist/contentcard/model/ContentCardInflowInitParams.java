package com.bytedance.android.shopping.feed.cardlist.contentcard.model;

import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowCardListResponse;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ContentCardInflowInitParams {

    @SerializedName("first_response")
    public InflowCardListResponse LIZ;

    @SerializedName("extra_request_params")
    public Map<String, String> LIZIZ;

    @SerializedName("background_color")
    public String LIZJ;

    @SerializedName("source_btm")
    public String LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.bytedance.android.shopping.feed.cardlist.contentcard.model.ContentCardInflowInitParams$backgroundColorInt$2
        {
            super(0);
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x0014  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Integer invoke() {
            /*
                r5 = this;
                com.bytedance.android.shopping.feed.cardlist.contentcard.model.ContentCardInflowInitParams r0 = r5.this$0
                java.lang.String r0 = r0.LIZ()
                if (r0 == 0) goto L14
                int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Throwable -> L16
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L16
                kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L16
                goto L29
            L14:
                r0 = -1
                goto L38
            L16:
                r4 = move-exception
                java.lang.String r3 = "java/lang/Throwable"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.b.a.sh.f.cardlist.contentcard.mo.ContentCardInflowInitParams$backgroundColorInt$2"
                java.lang.String r0 = "inv1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r1)
            L29:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                if (r0 == 0) goto L30
                r1 = 0
            L30:
                java.lang.Integer r1 = (java.lang.Integer) r1
                if (r1 == 0) goto L14
                int r0 = r1.intValue()
            L38:
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.cardlist.contentcard.model.ContentCardInflowInitParams$backgroundColorInt$2.invoke():java.lang.Object");
        }
    });

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZIZ;
    }

    public final InflowCardListResponse LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }
}

package com.ss.android.ugc.aweme.closefriends.widget.guide.experiment;

import X.C1120000f8t;
import X.C1120040f8x;
import X.C467270IDy;
import X.C8389039k;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@SettingsKey("close_widget_optimize_guide_config")
/* loaded from: classes19.dex */
public final class CloseWidgetOptimizeGuideConfigSettings {
    public static final CloseWidgetOptimizeGuideConfigSettings LIZ = new CloseWidgetOptimizeGuideConfigSettings();

    @Group(isDefault = true)
    public static final C1120040f8x[] LIZIZ;
    public static final Lazy LIZJ;

    public static C1120000f8t LIZ() {
        if (C8389039k.LIZ()) {
            return C467270IDy.LIZIZ(C467270IDy.LIZ());
        }
        return C1120000f8t.LJII;
    }

    static {
        String strLIZ = C467270IDy.LIZ();
        C1120040f8x c1120040f8x = new C1120040f8x();
        c1120040f8x.LJIIIIZZ(0);
        c1120040f8x.LJII();
        BrandService brandService = BrandService.INSTANCE;
        brandService.getClass();
        Map<String, String> map = BrandService.LIZIZ;
        c1120040f8x.LJI(brandService.getString("不错过 TA 的更新", map));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/familiar_close_friends_guide_video_v3/close_friends_widget_guide_v3_");
        sb.append(strLIZ);
        sb.append(".mp4");
        c1120040f8x.LJFF(StringBuilderCache.release(sb));
        c1120040f8x.LJ(C467270IDy.LIZIZ(strLIZ));
        c1120040f8x.LIZLLL();
        C1120040f8x c1120040f8x2 = new C1120040f8x();
        c1120040f8x2.LJIIIIZZ(1);
        c1120040f8x2.LJII();
        c1120040f8x2.LJI(brandService.getString("快捷拉起{social_brand}拍摄器，捕捉精彩瞬间", map));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/familiar_close_friends_guide_video_v3/close_friends_widget_guide_v3_");
        sb2.append(strLIZ);
        sb2.append(".mp4");
        c1120040f8x2.LJFF(StringBuilderCache.release(sb2));
        c1120040f8x2.LJ(C467270IDy.LIZIZ(strLIZ));
        c1120040f8x2.LIZLLL();
        LIZIZ = new C1120040f8x[]{c1120040f8x, c1120040f8x2};
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(184));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(int r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "field"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseWidgetOptimizeGuideConfigSettings.LIZJ
            java.lang.Object r4 = r0.getValue()
            X.0f8x[] r4 = (X.C1120040f8x[]) r4
            if (r4 == 0) goto L27
            int r3 = r4.length
            r2 = 0
        L11:
            if (r2 >= r3) goto L27
            r1 = r4[r2]
            java.lang.Integer r0 = r1.LIZJ()
            if (r0 == 0) goto L47
            int r0 = r0.intValue()
            if (r0 != r5) goto L47
            java.lang.String r0 = r1.LIZIZ(r6)
            if (r0 != 0) goto L4a
        L27:
            X.0f8x[] r4 = com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseWidgetOptimizeGuideConfigSettings.LIZIZ
            int r3 = r4.length
            r2 = 0
        L2b:
            if (r2 >= r3) goto L41
            r1 = r4[r2]
            java.lang.Integer r0 = r1.LIZJ()
            if (r0 == 0) goto L44
            int r0 = r0.intValue()
            if (r0 != r5) goto L44
            java.lang.String r0 = r1.LIZIZ(r6)
            if (r0 != 0) goto L4a
        L41:
            java.lang.String r0 = ""
            return r0
        L44:
            int r2 = r2 + 1
            goto L2b
        L47:
            int r2 = r2 + 1
            goto L11
        L4a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.widget.guide.experiment.CloseWidgetOptimizeGuideConfigSettings.LIZIZ(int, java.lang.String):java.lang.String");
    }
}

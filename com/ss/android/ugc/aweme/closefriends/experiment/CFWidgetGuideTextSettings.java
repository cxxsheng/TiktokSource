package com.ss.android.ugc.aweme.closefriends.experiment;

import X.C1120260f9J;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@SettingsKey("cf_widget_guide_config_text")
/* loaded from: classes19.dex */
public final class CFWidgetGuideTextSettings {

    @Group(isDefault = true)
    public static final C1120260f9J[] LIZ;
    public static final Lazy LIZIZ;

    static {
        C1120260f9J c1120260f9J = new C1120260f9J();
        c1120260f9J.LIZLLL(1);
        BrandService brandService = BrandService.INSTANCE;
        brandService.getClass();
        Map<String, String> map = BrandService.LIZIZ;
        c1120260f9J.LJFF(brandService.getString("添加桌面小组件", map));
        c1120260f9J.LJ(brandService.getString("把朋友放在桌面", map));
        c1120260f9J.LIZJ();
        C1120260f9J c1120260f9J2 = new C1120260f9J();
        c1120260f9J2.LIZLLL(2);
        c1120260f9J2.LJFF(brandService.getString("添加桌面小组件", map));
        c1120260f9J2.LJ(brandService.getString("把朋友放在桌面", map));
        c1120260f9J2.LIZJ();
        C1120260f9J c1120260f9J3 = new C1120260f9J();
        c1120260f9J3.LIZLLL(3);
        c1120260f9J3.LJFF(brandService.getString("添加桌面小组件", map));
        c1120260f9J3.LJ(brandService.getString("把朋友放在桌面", map));
        c1120260f9J3.LIZJ();
        C1120260f9J c1120260f9J4 = new C1120260f9J();
        c1120260f9J4.LIZLLL(4);
        c1120260f9J4.LJFF(brandService.getString("添加桌面小组件", map));
        c1120260f9J4.LJ(brandService.getString("把朋友放在桌面", map));
        c1120260f9J4.LIZJ();
        LIZ = new C1120260f9J[]{c1120260f9J, c1120260f9J2, c1120260f9J3, c1120260f9J4};
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(175));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(int r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "field"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.closefriends.experiment.CFWidgetGuideTextSettings.LIZIZ
            java.lang.Object r4 = r0.getValue()
            X.0f9J[] r4 = (X.C1120260f9J[]) r4
            if (r4 == 0) goto L27
            int r3 = r4.length
            r2 = 0
        L11:
            if (r2 >= r3) goto L27
            r1 = r4[r2]
            java.lang.Integer r0 = r1.LIZ()
            if (r0 == 0) goto L47
            int r0 = r0.intValue()
            if (r0 != r5) goto L47
            java.lang.String r0 = r1.LIZIZ(r6)
            if (r0 != 0) goto L4a
        L27:
            X.0f9J[] r4 = com.ss.android.ugc.aweme.closefriends.experiment.CFWidgetGuideTextSettings.LIZ
            int r3 = r4.length
            r2 = 0
        L2b:
            if (r2 >= r3) goto L41
            r1 = r4[r2]
            java.lang.Integer r0 = r1.LIZ()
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.experiment.CFWidgetGuideTextSettings.LIZ(int, java.lang.String):java.lang.String");
    }
}

package com.ss.android.ugc.aweme.search.dynamic.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_lynx_card_template_downgrade_conf")
/* loaded from: classes20.dex */
public final class SearchLynxCardTemplateDowngradeConfig {

    @Group(isDefault = true, value = "空配置")
    public static final Map<String, Object> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(523));

    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r6) {
        /*
            r3 = 0
            if (r6 != 0) goto L4
            return r3
        L4:
            boolean r0 = X.C893360YuR.LIZ()
            if (r0 != 0) goto Lb
            return r3
        Lb:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.dynamic.experiment.SearchLynxCardTemplateDowngradeConfig.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r6)
            X.07vS r0 = (X.C2060307vS) r0
            if (r0 == 0) goto L9b
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L9b
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r2 = r0.iterator()
        L2a:
            boolean r0 = r2.hasNext()
            r6 = 1
            if (r0 == 0) goto L49
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            int r0 = r1.length()
            if (r0 <= 0) goto L2a
            int[] r0 = X.C895420Yxl.LIZ
            boolean r0 = com.ss.android.ugc.aweme.utils.GeckoUtils.checkIsExists(r1)
            if (r0 != 0) goto L2a
            r5.add(r1)
            goto L2a
        L49:
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L50
            return r3
        L50:
            boolean r0 = com.ss.android.ugc.aweme.search.utils.SearchTool.LJIIJJI()
            java.lang.String r4 = "prod"
            if (r0 == 0) goto L95
            com.bytedance.env.api.EnvManager$Companion r0 = com.bytedance.env.api.EnvManager.Companion
            com.bytedance.env.api.EnvManagerApi r0 = r0.getService()
            com.bytedance.env.api.GeckoConfig r3 = r0.getGeckoConfig()
            X.0CbW r2 = new X.0CbW
            com.bytedance.env.api.AccessKeyType r0 = r3.getAccessKeyType()
            int[] r1 = X.C1223190hpK.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r6) goto L93
            r0 = 2
            if (r1 == r0) goto L90
            r0 = 3
            if (r1 != r0) goto L93
            java.lang.String r1 = "boe"
        L7a:
            java.lang.String r0 = r3.getEnvLane()
            int r0 = r0.length()
            if (r0 == 0) goto L88
            java.lang.String r4 = r3.getEnvLane()
        L88:
            r2.<init>(r5, r1, r4)
        L8b:
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r2)
            return r0
        L90:
            java.lang.String r1 = "inhouse"
            goto L7a
        L93:
            r1 = r4
            goto L7a
        L95:
            X.0CbW r2 = new X.0CbW
            r2.<init>(r5, r4, r4)
            goto L8b
        L9b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.dynamic.experiment.SearchLynxCardTemplateDowngradeConfig.LIZ(java.lang.String):java.lang.String");
    }
}

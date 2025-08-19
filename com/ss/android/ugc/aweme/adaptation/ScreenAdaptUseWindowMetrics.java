package com.ss.android.ugc.aweme.adaptation;

import X.C01O1;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("tools_screen_adapt_use_window_metrics")
/* loaded from: classes.dex */
public final class ScreenAdaptUseWindowMetrics {

    @Group(isDefault = true, value = "默认")
    public static final C01O1 LIZ = new C01O1(true, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ScreenAdaptUseWindowMetrics$config$2) new Function0<C01O1>() { // from class: com.ss.android.ugc.aweme.adaptation.ScreenAdaptUseWindowMetrics$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01O1 invoke() {
            return (C01O1) SettingsManager.getInstance().getValueSafely("tools_screen_adapt_use_window_metrics", C01O1.class, ScreenAdaptUseWindowMetrics.LIZ);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((ScreenAdaptUseWindowMetrics$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.adaptation.ScreenAdaptUseWindowMetrics$enable$2
        /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
            /*
                r5 = this;
                X.01O1 r0 = com.ss.android.ugc.aweme.adaptation.ScreenAdaptUseWindowMetrics.LIZ
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.ScreenAdaptUseWindowMetrics.LIZIZ
                java.lang.Object r1 = r0.getValue()
                X.01O1 r1 = (X.C01O1) r1
                r4 = 1
                if (r1 == 0) goto L44
                boolean r0 = r1.LIZIZ()
                if (r0 == 0) goto L43
                java.util.List r0 = r1.LIZ()
                if (r0 == 0) goto L44
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L44
                java.util.List r3 = r1.LIZ()
                java.lang.String r2 = android.os.Build.MODEL
                java.lang.String r0 = "MODEL"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                java.util.Locale r1 = java.util.Locale.getDefault()
                java.lang.String r0 = "getDefault(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                java.lang.String r1 = r2.toLowerCase(r1)
                java.lang.String r0 = "toLowerCase(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                boolean r0 = r3.contains(r1)
                if (r0 == 0) goto L44
            L43:
                r4 = 0
            L44:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.adaptation.ScreenAdaptUseWindowMetrics$enable$2.invoke():java.lang.Object");
        }
    });
}

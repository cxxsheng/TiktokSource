package com.bytedance.locallife.poi.poidetail.container.dito;

import X.C1911980zkH;
import X.InterfaceC1912040zkN;
import X.InterfaceC1912060zkP;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiDetailBizContainerActionProvider implements InterfaceC1912040zkN {
    public final Map<String, InterfaceC1912060zkP> LIZ;

    @Override // X.InterfaceC1912040zkN
    public final Map<String, InterfaceC1912060zkP> LIZ() {
        return this.LIZ;
    }

    public PoiDetailBizContainerActionProvider(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("frequency_show", new InterfaceC1912060zkP() { // from class: com.bytedance.locallife.poi.poidetail.container.dito.PoiDetailBizContainerActionProvider$actionMap$1$1
            @Override // X.InterfaceC1912060zkP
            public final String getName() {
                return C1911980zkH.LIZ(this);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[PHI: r1
              0x0034: PHI (r1v1 java.util.Map<java.lang.String, java.lang.Object>) = (r1v0 java.util.Map<java.lang.String, java.lang.Object>), (r1v20 java.util.Map<java.lang.String, java.lang.Object>) binds: [B:6:0x0024, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1912060zkP
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJJIFFI(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r13, X.C1911960zkF r14) {
                /*
                    r12 = this;
                    java.lang.String r0 = "viewModel"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r0 = "actionParams"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    com.bytedance.locallife.dito.data.DitoActionModel r0 = r14.LIZ
                    java.util.Map r1 = r0.getParams()
                    r11 = 0
                    java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
                    if (r1 != 0) goto L18
                    return r11
                L18:
                    java.util.ArrayList r7 = new java.util.ArrayList
                    r7.<init>()
                    com.bytedance.locallife.dito.data.DitoActionModel r0 = r14.LIZ
                    java.util.Map r0 = r0.getDitoParams()
                    r2 = 0
                    if (r0 != 0) goto L34
                    java.lang.String r0 = "biz_params"
                    java.lang.Object r1 = r1.get(r0)
                    boolean r0 = r1 instanceof java.util.Map
                    if (r0 == 0) goto La1
                    java.util.Map r1 = (java.util.Map) r1
                    if (r1 == 0) goto La1
                L34:
                    java.lang.String r0 = "freq_limit_info"
                    java.lang.Object r1 = r1.get(r0)
                L3a:
                    boolean r0 = r1 instanceof java.util.ArrayList
                    if (r0 == 0) goto L9f
                    java.util.ArrayList r1 = (java.util.ArrayList) r1
                L40:
                    java.lang.String r5 = ""
                    if (r1 == 0) goto La3
                    java.util.Iterator r9 = r1.iterator()
                L48:
                    boolean r0 = r9.hasNext()
                    if (r0 == 0) goto La3
                    java.lang.Object r2 = r9.next()
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Map<*, *>"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                    java.util.Map r2 = (java.util.Map) r2
                    java.lang.String r0 = "freq_action_type"
                    java.lang.Object r1 = r2.get(r0)
                    boolean r0 = r1 instanceof java.lang.Double
                    if (r0 == 0) goto L67
                    java.lang.Number r1 = (java.lang.Number) r1
                    if (r1 != 0) goto L68
                L67:
                    r1 = r10
                L68:
                    int r8 = r1.intValue()
                    java.lang.String r0 = "freq_action_name"
                    java.lang.Object r6 = r2.get(r0)
                    boolean r0 = r6 instanceof java.lang.String
                    if (r0 == 0) goto L7a
                    java.lang.String r6 = (java.lang.String) r6
                    if (r6 != 0) goto L7b
                L7a:
                    r6 = r5
                L7b:
                    java.lang.String r0 = "freq_limit_seconds"
                    java.lang.Object r1 = r2.get(r0)
                    boolean r0 = r1 instanceof java.lang.Double
                    if (r0 == 0) goto L89
                    java.lang.Number r1 = (java.lang.Number) r1
                    if (r1 != 0) goto L8a
                L89:
                    r1 = r10
                L8a:
                    long r3 = r1.longValue()
                    com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveyFreqLimitInfo r2 = new com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveyFreqLimitInfo
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
                    java.lang.Long r0 = java.lang.Long.valueOf(r3)
                    r2.<init>(r1, r6, r0)
                    r7.add(r2)
                    goto L48
                L9f:
                    r1 = r2
                    goto L40
                La1:
                    r1 = r2
                    goto L3a
                La3:
                    r3 = 1
                    kotlin.Pair[] r1 = new kotlin.Pair[r3]
                    java.lang.String r0 = "freqLimitInfo"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)
                    r1[r11] = r0
                    java.util.Map r2 = kotlin.collections.MapsKt.mutableMapOf(r1)
                    kotlin.jvm.functions.Function1<X.0ztL<java.lang.Object>, kotlin.Unit> r1 = r14.LJ
                    if (r1 == 0) goto Lc2
                    java.lang.String r0 = r14.LIZIZ
                    if (r0 == 0) goto Lbb
                    r5 = r0
                Lbb:
                    X.0ztL r0 = X.C1917460zt7.LIZIZ(r5, r2)
                    r1.invoke(r0)
                Lc2:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.poidetail.container.dito.PoiDetailBizContainerActionProvider$actionMap$1$1.LJJIFFI(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel, X.0zkF):boolean");
            }
        });
        this.LIZ = linkedHashMap;
    }
}

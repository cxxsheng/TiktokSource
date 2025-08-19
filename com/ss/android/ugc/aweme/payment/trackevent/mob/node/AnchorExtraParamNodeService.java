package com.ss.android.ugc.aweme.payment.trackevent.mob.node;

import X.C03O2;
import X.InterfaceC1697150u9m;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IMobNodeExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AnchorExtraParamNodeService implements IMobNodeExtension {
    public static volatile AnchorExtraParamNodeService LIZ;

    public static AnchorExtraParamNodeService LIZIZ() {
        if (LIZ == null) {
            synchronized (AnchorExtraParamNodeService.class) {
                if (LIZ == null) {
                    LIZ = new AnchorExtraParamNodeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IMobNodeExtension
    public final C03O2 LIZ(final String eventName, final InterfaceC1697150u9m interfaceC1697150u9m, final Aweme aweme, final Object obj) {
        final String strKey;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (interfaceC1697150u9m == null || (strKey = interfaceC1697150u9m.key()) == null) {
            strKey = "";
        }
        return new C03O2(eventName, aweme, interfaceC1697150u9m, strKey, obj) { // from class: X.032h
            public final Aweme LIZJ;
            public final InterfaceC1697150u9m LIZLLL;
            public final Object LJ;

            @Override // X.C03O2
            public final Map<String, String> LIZIZ() {
                InterfaceC1697150u9m interfaceC1697150u9m2;
                String extraParams;
                InterfaceC1697150u9m interfaceC1697150u9m3;
                String extraParams2;
                String extraParams3;
                boolean z;
                InterfaceC1697150u9m interfaceC1697150u9m4 = this.LIZLLL;
                String strLJJII = "";
                String extraParams4 = null;
                if ((interfaceC1697150u9m4 == null || (extraParams = interfaceC1697150u9m4.getParams("from_content_id")) == null) && ((interfaceC1697150u9m2 = this.LIZLLL) == null || (extraParams = interfaceC1697150u9m2.getExtraParams("from_content_id")) == null)) {
                    extraParams = "";
                }
                InterfaceC1697150u9m interfaceC1697150u9m5 = this.LIZLLL;
                if ((interfaceC1697150u9m5 == null || (extraParams2 = interfaceC1697150u9m5.getParams("from_content_type")) == null) && ((interfaceC1697150u9m3 = this.LIZLLL) == null || (extraParams2 = interfaceC1697150u9m3.getExtraParams("from_content_type")) == null)) {
                    extraParams2 = "";
                }
                InterfaceC1697150u9m interfaceC1697150u9m6 = this.LIZLLL;
                if (interfaceC1697150u9m6 != null) {
                    extraParams3 = interfaceC1697150u9m6.getExtraParams("__temp_from_playlet_id");
                } else {
                    extraParams3 = null;
                }
                InterfaceC1697150u9m interfaceC1697150u9m7 = this.LIZLLL;
                if (interfaceC1697150u9m7 != null) {
                    extraParams4 = interfaceC1697150u9m7.getExtraParams("__current_playlet_id");
                }
                if (extraParams2.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && extraParams.length() != 0 && (Intrinsics.areEqual(extraParams3, extraParams4) || extraParams3 == null || extraParams3.length() == 0)) {
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("from_content_id", extraParams), TuplesKt.to("from_content_type", extraParams2));
                }
                Pair[] pairArr = new Pair[2];
                Aweme aweme2 = this.LIZJ;
                if (aweme2 != null) {
                    strLJJII = C1694610u5g.LIZIZ.LJIILLIIL(aweme2);
                } else {
                    Object obj2 = this.LJ;
                    if (obj2 instanceof C1695330u6q) {
                        strLJJII = C1694610u5g.LIZIZ.LJJII((C1695330u6q) obj2);
                    }
                }
                pairArr[0] = TuplesKt.to("from_content_id", strLJJII);
                pairArr[1] = TuplesKt.to("from_content_type", "show_paidvideo");
                return MapsKt__MapsKt.mapOf(pairArr);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strKey, CollectionsKt__CollectionsJVMKt.listOf(new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"from_content_id", "from_content_type"}))));
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(strKey, "scene");
                this.LIZJ = aweme;
                this.LIZLLL = interfaceC1697150u9m;
                this.LJ = obj;
            }
        };
    }
}

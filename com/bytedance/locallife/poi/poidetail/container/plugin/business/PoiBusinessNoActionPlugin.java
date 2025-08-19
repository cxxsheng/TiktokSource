package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1906380zbF;
import X.C1907090zcO;
import X.C1907120zcR;
import X.C1908940zfN;
import X.C1913900znN;
import X.InterfaceC207658167p;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiBusinessNoActionPlugin extends PoiDetailBizContainerPlugin {
    public C1907120zcR d;

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1907120zcR c1907120zcR = this.d;
        if (c1907120zcR != null) {
            c1907120zcR.LIZ.setCallback(c1907120zcR.LJFF);
        }
        C1907120zcR c1907120zcR2 = this.d;
        if (c1907120zcR2 != null) {
            c1907120zcR2.LIZJ.LJI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(X.C1906380zbF r7) {
        /*
            r6 = this;
            java.lang.String r0 = "lifeData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.locallife.dito.core.DitoFragment r0 = r6.LJFF()
            if (r0 == 0) goto L4a
            android.view.Window r5 = r0.getWindow()
            if (r5 == 0) goto L4a
            X.0znN r0 = r6.LJIJJ()
            if (r0 == 0) goto L4b
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L4b
        L1e:
            java.lang.String r3 = "footer"
            java.lang.String r2 = "body"
            if (r0 == 0) goto L4d
            java.lang.String r1 = "background"
            java.lang.String r0 = "header"
            java.lang.String[] r4 = new java.lang.String[]{r2, r1, r0, r3}
            kotlin.jvm.internal.ALambdaS510S0200000_37 r3 = new kotlin.jvm.internal.ALambdaS510S0200000_37
            r0 = 46
            r3.<init>(r6, r5, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r6.LJI()
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r0 = r0.g
            X.0zqf r1 = r0.LJJIZ()
            com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessNoActionPlugin$getContainerList$1 r0 = new com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessNoActionPlugin$getContainerList$1
            r0.<init>()
            r1.setValue(r0)
        L4a:
            return
        L4b:
            r0 = 0
            goto L1e
        L4d:
            java.lang.String[] r4 = new java.lang.String[]{r2, r3}
            kotlin.jvm.internal.ALambdaS510S0200000_37 r3 = new kotlin.jvm.internal.ALambdaS510S0200000_37
            r0 = 47
            r3.<init>(r6, r5, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r6.LJI()
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r0 = r0.g
            X.0zqf r1 = r0.LJJIZ()
            com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessNoActionPlugin$getContainerList$1 r0 = new com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessNoActionPlugin$getContainerList$1
            r0.<init>()
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessNoActionPlugin.LJIJ(X.0zbF):void");
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJI(C1908940zfN data) {
        String str;
        String backendType;
        Object obj;
        String str2;
        String str3;
        PoiBundle poiBundleLJIJJLI;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Intrinsics.checkNotNullParameter(data, "data");
        C1907120zcR c1907120zcR = this.d;
        if (c1907120zcR != null) {
            Pair[] pairArr = new Pair[13];
            pairArr[0] = TuplesKt.to("enter_from", "poi_page");
            PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
            String cityCode = null;
            if (poiBundleLJIJJLI2 != null) {
                str = poiBundleLJIJJLI2.poiId;
            } else {
                str = null;
            }
            String str9 = "";
            if (str == null) {
                str = "";
            }
            pairArr[1] = TuplesKt.to("poi_id", str);
            PoiDetail poiDetailLJIL = LJIL();
            if (poiDetailLJIL == null || (backendType = poiDetailLJIL.getBackendType()) == null) {
                backendType = "";
            }
            pairArr[2] = TuplesKt.to("poi_backend_type", backendType);
            InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
            PoiDetail poiDetailLJIL2 = LJIL();
            if (poiDetailLJIL2 != null) {
                cityCode = poiDetailLJIL2.getCityCode();
            }
            String str10 = "0";
            if (!interfaceC207658167pLJIILL.LIZ(cityCode)) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[3] = TuplesKt.to("poi_device_samecity", obj);
            PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
            if (poiBundleLJIJJLI3 == null || (str2 = poiBundleLJIJJLI3.serviceType) == null) {
                str2 = "";
            }
            pairArr[4] = TuplesKt.to("service_type", str2);
            PoiBundle poiBundleLJIJJLI4 = LJIJJLI();
            if (poiBundleLJIJJLI4 == null || (str3 = poiBundleLJIJJLI4.from) == null) {
                str3 = "";
            }
            pairArr[5] = TuplesKt.to("poi_enter_page", str3);
            PoiBundle poiBundleLJIJJLI5 = LJIJJLI();
            if ((poiBundleLJIJJLI5 == null || (str4 = poiBundleLJIJJLI5.enterMethod) == null) && ((poiBundleLJIJJLI = LJIJJLI()) == null || (str4 = poiBundleLJIJJLI.clickMethod) == null)) {
                str4 = "";
            }
            pairArr[6] = TuplesKt.to("poi_enter_method", str4);
            PoiBundle poiBundleLJIJJLI6 = LJIJJLI();
            if (poiBundleLJIJJLI6 == null || (str5 = poiBundleLJIJJLI6.awemeid) == null) {
                str5 = "";
            }
            pairArr[7] = TuplesKt.to("group_id", str5);
            PoiBundle poiBundleLJIJJLI7 = LJIJJLI();
            if (poiBundleLJIJJLI7 == null || (str6 = poiBundleLJIJJLI7.authorId) == null) {
                str6 = "";
            }
            pairArr[8] = TuplesKt.to("author_id", str6);
            PoiBundle poiBundleLJIJJLI8 = LJIJJLI();
            if (poiBundleLJIJJLI8 != null && (str8 = poiBundleLJIJJLI8.enterId) != null) {
                str9 = str8;
            }
            pairArr[9] = TuplesKt.to("poi_enter_id", str9);
            PoiBundle poiBundleLJIJJLI9 = LJIJJLI();
            if (poiBundleLJIJJLI9 != null && poiBundleLJIJJLI9.enterBy75Page) {
                str7 = "75";
            } else {
                str7 = "full";
            }
            pairArr[10] = TuplesKt.to("75_full_flag", str7);
            pairArr[11] = TuplesKt.to("is_dito", ProfileManager.VERSION);
            C1913900znN c1913900znNLJIJJ = LJIJJ();
            if (c1913900znNLJIJJ == null || !c1913900znNLJIJJ.LIZ()) {
                str10 = ProfileManager.VERSION;
            }
            pairArr[12] = TuplesKt.to("style", str10);
            HashMap map = MapsKt__MapsKt.hashMapOf(pairArr);
            Intrinsics.checkNotNullParameter(map, "map");
            C1907090zcO c1907090zcO = c1907120zcR.LIZJ;
            c1907090zcO.getClass();
            c1907090zcO.LJ.putAll(map);
        }
        C1907120zcR c1907120zcR2 = this.d;
        if (c1907120zcR2 != null) {
            c1907120zcR2.LIZJ.LJI();
        }
    }
}

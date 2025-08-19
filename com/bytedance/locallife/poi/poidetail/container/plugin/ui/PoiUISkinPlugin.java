package com.bytedance.locallife.poi.poidetail.container.plugin.ui;

import X.C1015280cPz;
import X.C1906380zbF;
import X.C1908940zfN;
import X.C1909230zfq;
import X.C1913950znS;
import X.C1914320zo3;
import X.C1914440zoF;
import X.C1IWK;
import X.C1IWL;
import X.C2226608hB;
import X.C2250808l5;
import X.InterfaceC1914000znX;
import Y.AObserverS267S0100000_37;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUISkinPlugin extends PoiDetailBizContainerPlugin {
    public final C1914320zo3 d = new C1914320zo3();
    public final C2226608hB e = new C2226608hB();
    public boolean f;

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJIILJJIL().observeForever(new AObserverS267S0100000_37(this, 173));
    }

    public final void LJJIIJZLJL() {
        Context context;
        HashMap<String, JsonObject> pageSkinStyle;
        String str;
        String str2;
        String strLJ;
        String strLIZJ;
        C1IWK c1iwk;
        String strLJ2;
        Typeface typeface;
        String str3;
        PoiImageUrlModel poiImageUrlModelLIZIZ;
        List<String> urlList;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        JsonObject jsonObject3;
        String str4;
        C2226608hB c2226608hB = this.e;
        DitoFragment ditoFragmentLJFF = LJFF();
        String strLIZJ2 = null;
        if (ditoFragmentLJFF != null) {
            context = ditoFragmentLJFF.getContext();
        } else {
            context = null;
        }
        PoiDetail poiDetailLJIL = LJIL();
        if (poiDetailLJIL != null) {
            pageSkinStyle = poiDetailLJIL.getPageSkinStyle();
        } else {
            pageSkinStyle = null;
        }
        Pair[] pairArr = new Pair[4];
        boolean z = false;
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "poi_detail");
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        if (poiBundleLJIJJLI != null) {
            str = poiBundleLJIJJLI.poiId;
        } else {
            str = null;
        }
        String str5 = "";
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("poi_id", str);
        PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
        if (poiBundleLJIJJLI2 == null || (str2 = poiBundleLJIJJLI2.backendType) == null) {
            str2 = "";
        }
        pairArr[2] = TuplesKt.to("poi_backend_type", str2);
        PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
        if (poiBundleLJIJJLI3 != null && (str4 = poiBundleLJIJJLI3.from) != null) {
            str5 = str4;
        }
        pairArr[3] = TuplesKt.to("enter_from", str5);
        HashMap mobParams = MapsKt__MapsKt.hashMapOf(pairArr);
        c2226608hB.getClass();
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        c2226608hB.LIZIZ = pageSkinStyle;
        if (pageSkinStyle != null && (jsonObject3 = pageSkinStyle.get("page_skin_config")) != null) {
            c2226608hB.LIZJ = (C1IWK) GsonProtectorUtils.fromJson(c2226608hB.LIZ, (JsonElement) jsonObject3, C1IWK.class);
        }
        Map<String, JsonObject> map = c2226608hB.LIZIZ;
        if (map != null && (jsonObject2 = map.get("ugc_module_skin_config")) != null) {
            c2226608hB.LIZLLL = (C1IWL) GsonProtectorUtils.fromJson(c2226608hB.LIZ, (JsonElement) jsonObject2, C1IWL.class);
        }
        Map<String, JsonObject> map2 = c2226608hB.LIZIZ;
        if (map2 != null && (jsonObject = map2.get("coi_module")) != null) {
            c2226608hB.LJ = (C1914440zoF) GsonProtectorUtils.fromJson(c2226608hB.LIZ, (JsonElement) jsonObject, C1914440zoF.class);
        }
        C1IWK c1iwk2 = c2226608hB.LIZJ;
        if (c1iwk2 != null && (poiImageUrlModelLIZIZ = c1iwk2.LIZIZ()) != null && (urlList = poiImageUrlModelLIZIZ.getUrlList()) != null && (!urlList.isEmpty()) && !TextUtils.isEmpty(urlList.get(0))) {
            final C2250808l5 c2250808l5 = new C2250808l5(context);
            c2226608hB.LJFF = c2250808l5;
            String str6 = urlList.get(0);
            if (!TextUtils.isEmpty(str6)) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str6);
                lightenImageRequestBuilderLoad.with(context);
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08l7
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        if (bitmap != null) {
                            C2250808l5 c2250808l52 = c2250808l5;
                            c2250808l52.LIZ = bitmap;
                            Iterator<InterfaceC2250908l6> it = c2250808l52.LIZIZ.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ();
                            }
                        }
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        HostServiceUtilsKt.LIZ().LIZ(th);
                        Iterator<InterfaceC2250908l6> it = c2250808l5.LIZIZ.iterator();
                        while (it.hasNext()) {
                            it.next().LIZIZ();
                        }
                    }
                });
            }
        }
        C1IWK c1iwk3 = c2226608hB.LIZJ;
        if (c1iwk3 != null) {
            strLJ = c1iwk3.LJ();
        } else {
            strLJ = null;
        }
        if (!TextUtils.isEmpty(strLJ)) {
            InterfaceC1914000znX interfaceC1914000znX = C1913950znS.LIZ;
            C1IWK c1iwk4 = c2226608hB.LIZJ;
            if (c1iwk4 != null) {
                strLJ2 = c1iwk4.LJ();
            } else {
                strLJ2 = null;
            }
            if (TextUtils.isEmpty(strLJ2)) {
                typeface = null;
            } else {
                typeface = C1913950znS.LIZIZ.get(strLJ2);
            }
            c2226608hB.LJI = typeface;
            C1909230zfq c1909230zfq = new C1909230zfq();
            if (c2226608hB.LJI != null) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            c1909230zfq.LJ("success", str3);
            c1909230zfq.LJ("type", "custom_font");
            ((HashMap) c1909230zfq.LIZ).putAll(mobParams);
            Map<String, String> map3 = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(map3, "newBuilder()\n           …               .builder()");
            C1015280cPz.LIZJ("poi_detail_resource_monitor", map3);
        }
        C1IWK c1iwk5 = c2226608hB.LIZJ;
        if (c1iwk5 != null) {
            strLIZJ = c1iwk5.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (!TextUtils.isEmpty(strLIZJ)) {
            InterfaceC1914000znX interfaceC1914000znX2 = C1913950znS.LIZ;
            C1IWK c1iwk6 = c2226608hB.LIZJ;
            if (c1iwk6 != null) {
                strLIZJ2 = c1iwk6.LIZJ();
            }
            if (!TextUtils.isEmpty(strLIZJ2)) {
                C1913950znS.LIZIZ.get(strLIZJ2);
            }
        }
        C1914320zo3 c1914320zo3 = this.d;
        PoiDetail poiDetailLJIL2 = LJIL();
        if (poiDetailLJIL2 != null && poiDetailLJIL2.isNoMargin()) {
            z = true;
        }
        C2226608hB c2226608hB2 = this.e;
        c1914320zo3.getClass();
        if (z) {
            c1914320zo3.LIZ = new int[]{0, 8, 0, 0};
            c1914320zo3.LIZIZ = new int[]{16, 16, 16, 16};
            c1914320zo3.LIZJ = 12;
        } else {
            c1914320zo3.LIZ = new int[]{12, 8, 12, 0};
            c1914320zo3.LIZIZ = new int[]{12, 16, 12, 12};
            c1914320zo3.LIZJ = 8;
        }
        if (c2226608hB2 != null && (c1iwk = c2226608hB2.LIZJ) != null && c1iwk.LIZLLL() >= 0) {
            c1914320zo3.LIZJ = c1iwk.LIZLLL();
        }
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJI(C1908940zfN data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LJJIIJZLJL();
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJI().A.put("card_style", this.d);
        LJI().A.put("skin_style", this.e);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C2250808l5 c2250808l5 = this.e.LJFF;
        if (c2250808l5 != null) {
            c2250808l5.LIZIZ.clear();
            Bitmap bitmap = c2250808l5.LIZ;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}

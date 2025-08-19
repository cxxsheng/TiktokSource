package com.bytedance.android.shopping.store.hybridproduct.actionhandler;

import X.C337620D5h;
import X.C604960NhL;
import X.C605430Ni6;
import X.C605500NiD;
import X.C605550NiI;
import X.InterfaceC597130NNk;
import X.InterfaceC604800Nh5;
import X.InterfaceC605490NiC;
import X.InterfaceC605570NiK;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.slicecard.SliceActionType;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class AddProductActionHandler<T extends InterfaceC597130NNk> implements InterfaceC604800Nh5 {
    public final InterfaceC605490NiC LIZ;
    public final InterfaceC605570NiK<T> LIZIZ;
    public final Fragment LIZJ;
    public T LIZLLL;
    public C605500NiD LJ;

    public final String LJFF() throws JSONException {
        String str;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        C605550NiI c605550NiI;
        String str2;
        C604960NhL c604960NhL;
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(this.LIZ.LJI());
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[1];
        JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[12];
        jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("carrier_source", "store_page");
        jSONObjectEnvPairArr2[1] = JsonDslUtilKt.objto("source_method", "products");
        C605500NiD c605500NiD = this.LJ;
        if (c605500NiD != null && (c604960NhL = c605500NiD.LJFF) != null && c604960NhL.LIZLLL()) {
            str = "live";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        jSONObjectEnvPairArr2[2] = JsonDslUtilKt.objto("ecom_group_type", str);
        String strOptString7 = null;
        if (jSONObjectLJIJI != null) {
            strOptString7 = jSONObjectLJIJI.optString("enter_from");
        }
        if (strOptString7 == null) {
            strOptString7 = "";
        }
        jSONObjectEnvPairArr2[3] = JsonDslUtilKt.objto("product_source_page", strOptString7);
        jSONObjectEnvPairArr2[4] = JsonDslUtilKt.objto("store_type", "shop");
        if (jSONObjectLJIJI == null || (strOptString = jSONObjectLJIJI.optString("store_source_page")) == null) {
            strOptString = "";
        }
        jSONObjectEnvPairArr2[5] = JsonDslUtilKt.objto("store_source_page", strOptString);
        if (jSONObjectLJIJI == null || (strOptString2 = jSONObjectLJIJI.optString("store_source_method")) == null) {
            strOptString2 = "";
        }
        jSONObjectEnvPairArr2[6] = JsonDslUtilKt.objto("store_source_method", strOptString2);
        if (jSONObjectLJIJI == null || (strOptString3 = jSONObjectLJIJI.optString("store_group_type")) == null) {
            strOptString3 = "";
        }
        jSONObjectEnvPairArr2[7] = JsonDslUtilKt.objto("store_group_type", strOptString3);
        if (jSONObjectLJIJI == null || (strOptString4 = jSONObjectLJIJI.optString("product_form")) == null) {
            strOptString4 = "";
        }
        jSONObjectEnvPairArr2[8] = JsonDslUtilKt.objto("product_form", strOptString4);
        if (jSONObjectLJIJI == null || (strOptString5 = jSONObjectLJIJI.optString("temp_id")) == null) {
            strOptString5 = "";
        }
        jSONObjectEnvPairArr2[9] = JsonDslUtilKt.objto("temp_id", strOptString5);
        if (jSONObjectLJIJI == null || (strOptString6 = jSONObjectLJIJI.optString("customer_id")) == null) {
            strOptString6 = "";
        }
        jSONObjectEnvPairArr2[10] = JsonDslUtilKt.objto("customer_id", strOptString6);
        jSONObjectEnvPairArr2[11] = JsonDslUtilKt.objto("page_type", "");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("cart_track", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
        C605500NiD c605500NiD2 = this.LJ;
        if (c605500NiD2 != null && (c605550NiI = c605500NiD2.LJ) != null && (str2 = c605550NiI.LIZJ) != null) {
            StringExtensionsKt.putJSONString(jSONObjectJsonObj, str2);
        }
        jSONObjectJsonObj.accumulate("ecom_scene_id", "1003");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0375 A[PHI: r10
      0x0375: PHI (r10v3 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String) binds: [B:69:0x0165, B:67:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea A[PHI: r5
      0x00ea: PHI (r5v7 java.lang.String) = (r5v4 java.lang.String), (r5v8 java.lang.String) binds: [B:52:0x00e8, B:50:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ee A[PHI: r5
      0x00ee: PHI (r5v6 java.lang.String) = (r5v4 java.lang.String), (r5v7 java.lang.String) binds: [B:52:0x00e8, B:54:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.view.View r131) {
        /*
            Method dump skipped, instructions count: 890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.hybridproduct.actionhandler.AddProductActionHandler.LJ(android.view.View):void");
    }

    public AddProductActionHandler(InterfaceC605490NiC viewModelAdapter, InterfaceC605570NiK<T> behavior, Fragment fragment) {
        Intrinsics.checkNotNullParameter(viewModelAdapter, "viewModelAdapter");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = viewModelAdapter;
        this.LIZIZ = behavior;
        this.LIZJ = fragment;
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZJ(StoreV2ProductItemVO item, View target, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.LIZ.isClickable()) {
            return;
        }
        this.LIZLLL = item;
        C605500NiD c605500NiD = new C605500NiD();
        String str = item.a;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c605500NiD.LIZ = str;
        c605500NiD.LIZIZ = item.b;
        c605500NiD.LIZJ = item.s;
        c605500NiD.LJ = item.y;
        c605500NiD.LJFF = item.f5328t;
        c605500NiD.LIZLLL = item.c;
        this.LJ = c605500NiD;
        LJ(target);
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZIZ(SliceActionType sliceActionType, StoreV2ProductItemVO storeV2ProductItemVO, View view, Map<String, ? extends Object> map) {
        C605430Ni6.LIZ(sliceActionType, storeV2ProductItemVO, view);
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZLLL(SliceActionType sliceActionType, ShopSlcProductItemV2 shopSlcProductItemV2, View view, Map<String, ? extends Object> map) {
        C605430Ni6.LIZIZ(sliceActionType, shopSlcProductItemV2, view);
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZ(ShopSlcProductItemV2 item, View target, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.LIZ.isClickable()) {
            return;
        }
        this.LIZLLL = item;
        C605500NiD c605500NiD = new C605500NiD();
        String str = item.i;
        if (str == null) {
            str = "";
        }
        c605500NiD.LIZ = str;
        c605500NiD.LIZIZ = item.j;
        c605500NiD.LIZJ = item.k;
        c605500NiD.LJ = item.f5323m;
        c605500NiD.LIZLLL = item.l;
        this.LJ = c605500NiD;
        LJ(target);
    }
}

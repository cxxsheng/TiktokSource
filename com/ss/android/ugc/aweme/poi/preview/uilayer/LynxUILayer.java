package com.ss.android.ugc.aweme.poi.preview.uilayer;

import X.C1GFB;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.google.gson.JsonObject;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS51S2100000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class LynxUILayer {
    public Activity LIZ;
    public JsonObject LIZIZ;
    public JsonObject LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 356));

    public final IPoiLynxKitDelegate LIZLLL() {
        return (IPoiLynxKitDelegate) this.LIZLLL.getValue();
    }

    public final View LIZJ(ViewGroup parent) {
        Activity activity;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        this.LIZ = activity;
        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL = LIZLLL();
        if (iPoiLynxKitDelegateLIZLLL == null) {
            return null;
        }
        return iPoiLynxKitDelegateLIZLLL.realView();
    }

    public final Map<String, Object> LIZIZ(String str, String str2) {
        Set<String> setKeySet;
        Pair[] pairArr = new Pair[6];
        if (str == null) {
            str = "";
        }
        int i = 0;
        pairArr[0] = TuplesKt.to("raw_data", str);
        pairArr[1] = TuplesKt.to("font_scale", String.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
        pairArr[2] = TuplesKt.to("use_native_module", Integer.valueOf(ABManager.getInstance().getIntValue(true, "poi_lynx_method_type_android", 31744, 1)));
        pairArr[3] = TuplesKt.to("preload", Boolean.FALSE);
        pairArr[4] = TuplesKt.to("use_lepus_bridge", Integer.valueOf(ABManager.getInstance().getIntValue(true, "poi_use_lepus_bridge", 31744, 1)));
        JsonObject[] jsonObjectArr = {this.LIZIZ, this.LIZJ};
        JsonObject jsonObject = new JsonObject();
        do {
            JsonObject jsonObject2 = jsonObjectArr[i];
            if (jsonObject2 != null && (setKeySet = jsonObject2.keySet()) != null) {
                for (String str3 : setKeySet) {
                    jsonObject.add(str3, jsonObject2.get(str3));
                }
            }
            i++;
        } while (i < 2);
        pairArr[5] = TuplesKt.to("track_data", jsonObject.toString());
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str2 != null) {
            mapMutableMapOf.put("lynx_common_data", str2);
        }
        return mapMutableMapOf;
    }

    public final void LIZ(String str, String str2, String str3) {
        DelegateStatus delegateStatusLIZ;
        CubeContext cubeContext;
        if (LIZLLL() == null || str == null) {
            return;
        }
        C1GFB c1gfb = C1GFB.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1gfb.getClass();
        CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, str);
        if (StringsKt__StringsKt.isBlank(cubeInternalSchemaModelLIZLLL.getSchema())) {
            return;
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL = LIZLLL();
        if (iPoiLynxKitDelegateLIZLLL != null && (cubeContext = iPoiLynxKitDelegateLIZLLL.getCubeContext()) != null) {
            delegateStatusLIZ = cubeContext.LIZ();
        } else {
            delegateStatusLIZ = null;
        }
        if (delegateStatusLIZ == DelegateStatus.SUCCESS) {
            IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL2 = LIZLLL();
            if (iPoiLynxKitDelegateLIZLLL2 != null) {
                IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegateLIZLLL2, cubeInternalSchemaModelLIZLLL, LIZIZ(str2, str3), null, 4, null);
                return;
            }
            return;
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL3 = LIZLLL();
        if (iPoiLynxKitDelegateLIZLLL3 == null) {
            return;
        }
        iPoiLynxKitDelegateLIZLLL3.load(cubeInternalSchemaModelLIZLLL, new ALambdaS51S2100000_37(this, str2, str3, 6));
    }
}

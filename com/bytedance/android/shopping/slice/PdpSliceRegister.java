package com.bytedance.android.shopping.slice;

import X.C0DZ4;
import X.C335750CzC;
import X.C599240NVn;
import android.content.Context;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PdpSliceRegister {
    public static boolean LIZIZ;
    public static volatile JSONObject LIZJ;
    public static final PdpSliceRegister LIZ = new PdpSliceRegister();
    public static final Function0<JSONObject> LIZLLL = AFLambdaS303S0000000_7.get$arr$(700);
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((PdpSliceRegister$preloadInfo$2) new Function0<SlcGeckoChannelPreloadInfo>() { // from class: com.bytedance.android.shopping.slice.PdpSliceRegister$preloadInfo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ SlcGeckoChannelPreloadInfo invoke() {
            List<Map<String, Object>> ec_pdp_slice_template_config = ECSettingKeys.getEC_PDP_SLICE_TEMPLATE_CONFIG();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ec_pdp_slice_template_config, 10));
            Iterator<T> it = ec_pdp_slice_template_config.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                arrayList.add(new SlcTemplatePreloadInfo(C0DZ4.LJIILL(map.get("name")), C0DZ4.LJIILL(map.get("url")), C0DZ4.LJFF(map.get("num"), 0)));
            }
            return new SlcGeckoChannelPreloadInfo(arrayList, null, false);
        }
    });

    public static void LIZ(Context context) {
        AFLambdaS303S0000000_7 aFLambdaS303S0000000_7;
        JSONObject jSONObjectInvoke;
        Intrinsics.checkNotNullParameter(context, "context");
        C335750CzC.LIZ.getClass();
        if (C335750CzC.LIZIZ != 1 || ((jSONObjectInvoke = LIZLLL.invoke()) != null && jSONObjectInvoke.optBoolean("disable_preload_pdp_template", false))) {
            aFLambdaS303S0000000_7 = null;
        } else {
            aFLambdaS303S0000000_7 = AFLambdaS303S0000000_7.get$arr$(701);
        }
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "pdp", "ecom_pdp_card_template", C599240NVn.LIZIZ(context), aFLambdaS303S0000000_7, null, 16, null);
    }
}

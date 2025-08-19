package com.ss.android.ugc.aweme.trends.ab;

import X.C02JN;
import X.C02JP;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@ABKey("AWETrendsCollectEnhanceConfig")
/* loaded from: classes.dex */
public final class TrendsCollectEnhanceAB {

    @Group(isDefault = true, value = "对照组")
    public static final C02JP LIZ = new C02JP(null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((TrendsCollectEnhanceAB$config$2) new Function0<C02JP>() { // from class: com.ss.android.ugc.aweme.trends.ab.TrendsCollectEnhanceAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C02JP invoke() {
            ABManager aBManager = ABManager.getInstance();
            C02JP c02jp = TrendsCollectEnhanceAB.LIZ;
            C02JP c02jp2 = (C02JP) aBManager.getValueSafely(true, "AWETrendsCollectEnhanceConfig", 31744, C02JP.class, c02jp);
            if (c02jp2 != null) {
                return c02jp2;
            }
            return c02jp;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((TrendsCollectEnhanceAB$configString$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.trends.ab.TrendsCollectEnhanceAB$configString$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Pair pair;
            if (!TrendsCollectEnhanceAB.LIZ()) {
                return null;
            }
            JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(TrendsCollectEnhanceAB.LIZIZ.getValue());
            Intrinsics.checkNotNullParameter(jSONObject, "<this>");
            C02JN c02jn = new C02JN(jSONObject);
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = c02jn.iterator();
            while (it.hasNext()) {
                String next = it.next();
                int iOptInt = jSONObject.optInt(next);
                if (iOptInt != 0 && (pair = TuplesKt.to(next, String.valueOf(iOptInt))) != null) {
                    arrayList.add(pair);
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(CommonUtilsKt.LJJII(arrayList));
        }
    });

    public static boolean LIZ() {
        Integer numLIZJ = ((C02JP) LIZIZ.getValue()).LIZJ();
        if ((numLIZJ == null || numLIZJ.intValue() != 1) && !LIZIZ()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        Integer numLIZ;
        Lazy lazy = LIZIZ;
        Integer numLIZIZ = ((C02JP) lazy.getValue()).LIZIZ();
        if ((numLIZIZ != null && numLIZIZ.intValue() == 1) || ((numLIZ = ((C02JP) lazy.getValue()).LIZ()) != null && numLIZ.intValue() == 1)) {
            return true;
        }
        return false;
    }
}

package com.bytedance.android.window.shop.prefetch;

import X.C597630NPi;
import android.content.Context;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.card.cache.view.CreateKitViewCacheParams;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.window.shop.home.ECWindowActivity;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowPreCreate4AnnieX implements Runnable {
    public static final Lazy<String> c = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(489));
    public CallbackRunnable _d_p;
    public final Context a;
    public final ECWindowViewModel b;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Lazy<String> lazy = c;
        int i = 1;
        if (lazy.getValue().length() != 0 && C597630NPi.LJIIIIZZ() != 1) {
            String value = lazy.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONArray jSONArrayOrNull = StringExtensionsKt.toJSONArrayOrNull(value);
            if (jSONArrayOrNull != null) {
                int length = jSONArrayOrNull.length();
                int i2 = 0;
                while (i2 < length) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOrNull, i2);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    int iOptInt = jSONObject.optInt("item_type");
                    if (iOptInt != 0) {
                        String element = jSONObject.optString("schema");
                        if (!Intrinsics.areEqual(element, "")) {
                            if (C597630NPi.LJI() == i) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(element);
                                sb.append("&loader_name=forest");
                                element = StringBuilderCache.release(sb);
                            }
                            int iOptInt2 = jSONObject.optInt("count");
                            int i3 = 0;
                            while (i3 < iOptInt2) {
                                Lazy lazy2 = ECLynxAnnieXService.LIZ;
                                Intrinsics.checkNotNullExpressionValue(element, "element");
                                List list = (List) linkedHashMap.get(Integer.valueOf(iOptInt));
                                if (list != null) {
                                    str = (String) list.remove(0);
                                } else {
                                    str = null;
                                }
                                String str2 = element;
                                Pair pairLJII = ECLynxAnnieXService.LJII(new CreateKitViewCacheParams(this.a, str2, str, CollectionsKt__CollectionsKt.emptyList(), false, null, iOptInt, false, "ec_window_lynx_card", null, 688, null));
                                if (pairLJII != null) {
                                    ECLynxAnnieXService.LJIIIIZZ(this.a, "ec_window_lynx_card", pairLJII);
                                }
                                i3++;
                                element = str2;
                            }
                            this.b.doEventAction("ec_window_use_preload", TuplesKt.to("count", String.valueOf(jSONObject.optInt("count"))), TuplesKt.to("item_type", String.valueOf(iOptInt)), TuplesKt.to("schema", element));
                        }
                    }
                    i2++;
                    i = 1;
                }
            }
        }
    }

    public ECWindowPreCreate4AnnieX(ECWindowActivity context, ECWindowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = context;
        this.b = viewModel;
    }
}

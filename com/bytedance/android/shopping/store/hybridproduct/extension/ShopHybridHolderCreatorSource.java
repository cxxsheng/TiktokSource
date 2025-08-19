package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.C0NOI;
import X.C605070NhW;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShopHybridHolderCreatorSource {
    public static boolean LIZIZ;
    public static final ShopHybridHolderCreatorSource LIZ = new ShopHybridHolderCreatorSource();
    public static final Set<Integer> LIZJ = SetsKt__SetsKt.emptySet();

    public static Map LIZ(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            final Function5 function5 = (Function5) entry.getValue();
            linkedHashMap.put(Integer.valueOf(iIntValue), new Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C0NOI>() { // from class: com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridHolderCreatorSource$ensureLayoutParamsRight$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(5);
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ C0NOI invoke(Fragment fragment, ViewGroup viewGroup, C605070NhW c605070NhW, ECShopHybridProductViewModel eCShopHybridProductViewModel, ECStoreViewModel eCStoreViewModel) {
                    Fragment fragment2 = fragment;
                    ViewGroup parent = viewGroup;
                    C605070NhW cache = c605070NhW;
                    ECShopHybridProductViewModel tabVm = eCShopHybridProductViewModel;
                    ECStoreViewModel storeVm = eCStoreViewModel;
                    Intrinsics.checkNotNullParameter(fragment2, "fragment");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(cache, "cache");
                    Intrinsics.checkNotNullParameter(tabVm, "tabVm");
                    Intrinsics.checkNotNullParameter(storeVm, "storeVm");
                    C0NOI c0noiInvoke = function5.invoke(fragment2, parent, cache, tabVm, storeVm);
                    View itemView = c0noiInvoke.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = -1;
                        layoutParams.height = -2;
                    } else {
                        layoutParams = new RecyclerView.LayoutParams(-1, -2);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
                    return c0noiInvoke;
                }
            });
        }
        return linkedHashMap;
    }
}

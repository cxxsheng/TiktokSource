package com.bytedance.android.shopping.new_cart.widgets.gul;

import X.C359780Dwr;
import X.C360930Dyi;
import X.InterfaceC360590DyA;
import X.InterfaceC587300Mtx;
import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility;
import com.bytedance.android.shopping.new_cart.components.CartBodyComponent;
import com.bytedance.android.shopping.new_cart.container.CartSliceCustomWidgetAdapterComponent;
import com.bytedance.android.shopping.new_cart.params.CartParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class ECMallFeedContainerAbility implements IECMallFeedContainerAbility, InterfaceC360590DyA {
    public final Context a;
    public final C360930Dyi b;
    public final Lazy c;
    public Map<String, Object> d;
    public boolean e;

    @Override // X.InterfaceC360590DyA
    public final void LJFF() {
        this.e = true;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final boolean isDarkMode() {
        return false;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final /* bridge */ /* synthetic */ InterfaceC587300Mtx mB() {
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final boolean By() {
        boolean z = this.e;
        this.e = false;
        return z;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final LifecycleOwner lifecycleOwner() {
        ComponentCallbacks2 componentCallbacks2FindActivity = ECHybridExtensionsKt.findActivity(this.a);
        Intrinsics.checkNotNull(componentCallbacks2FindActivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        return (LifecycleOwner) componentCallbacks2FindActivity;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final Map<String, Object> getGlobalProps() {
        String str;
        Pair[] pairArr = new Pair[1];
        CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponent = (CartSliceCustomWidgetAdapterComponent) this.c.getValue();
        if (cartSliceCustomWidgetAdapterComponent == null || (str = cartSliceCustomWidgetAdapterComponent.LIZLLL) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("current_tab", str);
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(LIZ());
        return mapMutableMapOf;
    }

    public final Map<String, Object> LIZ() {
        C359780Dwr c359780Dwr;
        CartParams cartParams;
        String str;
        Set<Map.Entry<String, String>> setEntrySet;
        if (this.d == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C360930Dyi c360930Dyi = this.b;
            if (c360930Dyi != null && (c359780Dwr = c360930Dyi.LIZIZ) != null && (cartParams = c359780Dwr.LJIIL) != null) {
                HashMap<String, String> schemaParams = cartParams.getSchemaParams();
                boolean z = true;
                if (schemaParams != null && (setEntrySet = schemaParams.entrySet()) != null) {
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if ((!StringsKt__StringsKt.isBlank((CharSequence) entry.getKey())) && (!StringsKt__StringsKt.isBlank((CharSequence) entry.getValue()))) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                linkedHashMap.put("page_name", "product_cart_page");
                HashMap<String, String> schemaParams2 = cartParams.getSchemaParams();
                if (schemaParams2 != null) {
                    str = schemaParams2.get("ecom_scene_id");
                } else {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    z = false;
                }
                String strJoinToString$default = "1042";
                if (!z) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                    if (!mutableList.isEmpty()) {
                        mutableList.add("1042");
                        strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    }
                }
                linkedHashMap.put("ecom_scene_id", strJoinToString$default);
                String historyPath = cartParams.getHistoryPath();
                if (historyPath != null) {
                    linkedHashMap.put("enter_from", historyPath);
                }
                linkedHashMap.put("technology", "YATA_Android");
            }
            this.d = linkedHashMap;
        }
        Map<String, Object> map = this.d;
        if (map == null) {
            return new LinkedHashMap();
        }
        return map;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final Map Ft(int i, String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return null;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final Map Xq(int i, String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return null;
    }

    public ECMallFeedContainerAbility(Context context, C360930Dyi c360930Dyi) {
        CartBodyComponent cartBodyComponent;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = c360930Dyi;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 743));
        if (c360930Dyi != null && (cartBodyComponent = (CartBodyComponent) c360930Dyi.LIZ(Reflection.getOrCreateKotlinClass(CartBodyComponent.class))) != null) {
            ((ArrayList) cartBodyComponent.LIZLLL).add(this);
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility
    public final void updateGlobalProps(Map<String, ? extends Object> map, Set<String> set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LIZ());
        if (set != null) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                linkedHashMap.remove(it.next());
            }
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        this.d = linkedHashMap;
    }
}

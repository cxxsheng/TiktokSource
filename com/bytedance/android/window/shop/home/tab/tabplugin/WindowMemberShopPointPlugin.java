package com.bytedance.android.window.shop.home.tab.tabplugin;

import X.C612140Nsv;
import android.content.Context;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class WindowMemberShopPointPlugin extends ECWindowJsbPlugin {
    public final Context b;
    public final ECWindowViewModel c;
    public final Lazy d;
    public final List<String> e;
    public final Set<String> f;
    public final Set<String> g;

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C612140Nsv("IESLiveKit_ecom_pendant_close_event", new WindowMemberShopPointPlugin$createJsbActions$1(this)));
    }

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final void LJFF() {
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            IEShoppingService iEShoppingService = (IEShoppingService) this.d.getValue();
            if (iEShoppingService != null) {
                iEShoppingService.hideTaskBanner(str);
            }
        }
    }

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final void LJ() {
        IEShoppingService iEShoppingService;
        String str;
        JSONObject jSONObject;
        Map<String, Object> queryParams = this.c.i.getQueryParams();
        if (queryParams == null || (iEShoppingService = (IEShoppingService) this.d.getValue()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = this.f.iterator();
        while (true) {
            Object obj = "";
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Object obj2 = queryParams.get(next);
            if (obj2 != null) {
                obj = obj2;
            }
            linkedHashMap.put(next, obj);
        }
        for (Object obj3 : this.g) {
            Object obj4 = queryParams.get(obj3);
            if (!(obj4 instanceof String) || (str = (String) obj4) == null) {
                str = "";
            }
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.tab.tab27.win14", "strtjson", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            linkedHashMap.put(obj3, jSONObject);
        }
        linkedHashMap.put("log_extra", MapsKt__MapsKt.mapOf(TuplesKt.to("page_name", "store_page"), TuplesKt.to("source_page", this.c.i.getEntranceLocation()), TuplesKt.to("author_id", this.c.i.getAuthorId())));
        ((ArrayList) this.e).add(IEShoppingService.DefaultImpls.showTaskBanner$default(iEShoppingService, this.b, linkedHashMap, null, 4, null));
    }

    public WindowMemberShopPointPlugin(Context context, ECWindowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.b = context;
        this.c = viewModel;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(482));
        this.e = new ArrayList();
        this.f = SetsKt__SetsKt.setOf((Object[]) new String[]{"task_enter_from", "task_type"});
        this.g = SetsKt__SetsKt.setOf((Object[]) new String[]{"frame", "task_request_params", MiPushMessage.KEY_EXTRA});
    }
}

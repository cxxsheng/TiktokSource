package com.ss.android.ugc.aweme.bullet.bridge.commerce;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECGalleryMethod extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECGalleryMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "ecGallery";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        List<Object> list;
        List<Object> list2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int i = 0;
        int iOptInt = params.optInt("index", 0);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("images");
        if (jSONArrayOptJSONArray != null && (list2 = JsonExtKt.toList(jSONArrayOptJSONArray)) != null) {
            for (Object obj : list2) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = params.optJSONArray("titles");
        if (jSONArrayOptJSONArray2 != null && (list = JsonExtKt.toList(jSONArrayOptJSONArray2)) != null) {
            for (Object obj2 : list) {
                if (obj2 instanceof String) {
                    arrayList2.add(obj2);
                }
            }
        }
        boolean zOptBoolean = params.optBoolean("drag", true);
        boolean zOptBoolean2 = params.optBoolean("download", false);
        Context context = getContext();
        if (context != null && (!arrayList.isEmpty()) && context != null) {
            ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
            if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
                iCommerceServiceCreateICommerceServicebyMonsterPlugin.showGallery(context, iOptInt, arrayList2.size(), arrayList, arrayList, arrayList2, zOptBoolean, zOptBoolean2, new ALambdaS910S0100000_26(this, 13), new ALambdaS910S0100000_26(this, 14));
            }
            i = 1;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        iReturn.onRawSuccess(jSONObject);
    }
}

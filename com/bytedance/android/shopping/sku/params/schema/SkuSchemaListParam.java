package com.bytedance.android.shopping.sku.params.schema;

import X.C337620D5h;
import X.C5647021y;
import android.net.Uri;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes53.dex */
public abstract class SkuSchemaListParam implements Serializable {
    public final List<Object> list;

    @SerializedName("mutable_list")
    public final List<Object> mutableList;
    public final String paramKey;

    public final List<Object> getList() {
        return this.list;
    }

    public final String getParamKey() {
        return this.paramKey;
    }

    public SkuSchemaListParam(String paramKey) {
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        this.paramKey = paramKey;
        List<Object> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.mutableList = listSynchronizedList;
        this.list = listSynchronizedList;
    }

    public final void initData(Uri uri) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(uri, "uri");
        List<Object> list = this.mutableList;
        String queryParameter = uri.getQueryParameter(this.paramKey);
        if (queryParameter == null || !(!Intrinsics.areEqual(queryParameter, "null")) || (jSONArray = C337620D5h.LJIILLIIL(queryParameter)) == null) {
            jSONArray = new JSONArray();
        }
        list.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) C5647021y.LIZ(jSONArray)));
    }
}

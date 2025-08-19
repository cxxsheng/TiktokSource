package com.bytedance.android.shopping.store.hybrid.entity;

import X.C337620D5h;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ComponentsWrapper implements Serializable {

    @SerializedName("block")
    public final JsonObject block;

    @SerializedName("components")
    public final List<HashMap<String, Object>> components;
    public final Lazy moduleWrapperList$delegate;

    public final ComponentsWrapper copy(List<? extends HashMap<String, Object>> list, JsonObject jsonObject) {
        return new ComponentsWrapper(list, jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentsWrapper)) {
            return false;
        }
        ComponentsWrapper componentsWrapper = (ComponentsWrapper) obj;
        return Intrinsics.areEqual(this.components, componentsWrapper.components) && Intrinsics.areEqual(this.block, componentsWrapper.block);
    }

    public int hashCode() {
        List<HashMap<String, Object>> list = this.components;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        JsonObject jsonObject = this.block;
        return iHashCode + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentsWrapper(components=");
        sb.append(this.components);
        sb.append(", block=");
        sb.append(this.block);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject getBlock() {
        return this.block;
    }

    public final List<HashMap<String, Object>> getComponents() {
        return this.components;
    }

    public ComponentsWrapper() {
        this(null, null);
    }

    public final JSONObject blockJSONObject() {
        Object objCreateFailure;
        String string;
        Object obj = null;
        try {
            JsonObject jsonObject = this.block;
            if (jsonObject != null && (string = jsonObject.toString()) != null) {
                objCreateFailure = new JSONObject(string);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hy.ent1.com186", "bljsonob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JSONObject) obj;
    }

    public final boolean hasComponents() {
        Integer numValueOf;
        List<HashMap<String, Object>> list = this.components;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        JsonArray jsonArray = (JsonArray) this.moduleWrapperList$delegate.getValue();
        if (jsonArray != null) {
            numValueOf = Integer.valueOf(jsonArray.size());
        } else {
            numValueOf = null;
        }
        if (C337620D5h.LJFF(0, numValueOf) > 0) {
            return true;
        }
        return false;
    }

    public final boolean hasISVComponent() {
        boolean z;
        Number number;
        List list;
        Object objCreateFailure;
        boolean z2;
        JsonObject jsonObject;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        List<HashMap<String, Object>> list2 = this.components;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            JsonArray jsonArray = (JsonArray) this.moduleWrapperList$delegate.getValue();
            if (jsonArray == null || (list = CollectionsKt___CollectionsKt.toList(jsonArray)) == null) {
                return false;
            }
            for (Object obj : list) {
                JsonElement jsonElement2 = (JsonElement) obj;
                try {
                    if ((jsonElement2 instanceof JsonObject) && (jsonObject = (JsonObject) jsonElement2) != null && (asJsonObject = jsonObject.getAsJsonObject("decoration_module")) != null && (jsonElement = asJsonObject.get("component_type")) != null && jsonElement.getAsInt() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objCreateFailure = Boolean.valueOf(z2);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hy.ent1.com186", "haisvcom2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    objCreateFailure = Boolean.FALSE;
                }
                if (((Boolean) objCreateFailure).booleanValue()) {
                    if (obj == null) {
                        return false;
                    }
                }
            }
            return false;
        }
        for (Object obj2 : this.components) {
            Object obj3 = ((HashMap) obj2).get("component_type");
            if ((obj3 instanceof Number) && (number = (Number) obj3) != null && number.intValue() == 1) {
                if (obj2 == null) {
                    return false;
                }
            }
        }
        return false;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ComponentsWrapper(List<? extends HashMap<String, Object>> list, JsonObject jsonObject) {
        this.components = list;
        this.block = jsonObject;
        this.moduleWrapperList$delegate = LazyKt__LazyJVMKt.lazy(new Function0<JsonArray>() { // from class: com.bytedance.android.shopping.store.hybrid.entity.ComponentsWrapper$moduleWrapperList$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JsonArray invoke() {
                Object objCreateFailure;
                Object obj = null;
                try {
                    JsonObject block = this.this$0.getBlock();
                    if (block != null) {
                        objCreateFailure = block.getAsJsonArray("module_wrapper_list");
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hy.ent1.ComponentsWrapper$moduleWrapperList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                return (JsonArray) obj;
            }
        });
    }
}

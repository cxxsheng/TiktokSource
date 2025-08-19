package com.bytedance.iesgurd.model;

import X.C1560190qas;
import com.bytedance.iesgurd.core.ReqType;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes26.dex */
public final class RequestBodySettings extends RequestBodyBase {

    @SerializedName("local")
    public Local local;

    public static final class Local {

        @SerializedName("version")
        public String version;

        public Local(String str) {
            this.version = "0";
            if (str != null) {
                this.version = str;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RequestBodySettings(ReqType reqType, String str) {
        super(reqType);
        this.local = new Local(str);
        Set<String> set = C1560190qas.LIZ;
        for (Map.Entry entry : ((ConcurrentHashMap) C1560190qas.LIZIZ).entrySet()) {
            Object obj = ((ConcurrentHashMap) entry.getValue()).get("business_version");
            if (obj != null) {
                getCustom().put(entry.getKey(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("business_version", obj)));
            }
        }
    }
}

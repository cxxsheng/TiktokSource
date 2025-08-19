package com.bytedance.mt.protector;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes21.dex */
public final class SelfDataManager {
    public static final SelfDataManager LJ = new SelfDataManager();
    public final ThreadLocal<SelfDataItem> LIZ = new ThreadLocal<>();
    public final List<SelfDataItem> LIZIZ = Collections.synchronizedList(new ArrayList());
    public final Gson LIZJ;
    public final long LIZLLL;

    public static class SelfDataItem {

        @Expose
        public JsonElement payload;
        public Throwable sourceThrowable;

        @Expose
        public long timeStamp;

        @Expose
        public String type;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SelfDataItem{, payload=");
            sb.append(this.payload);
            sb.append(", timeStamp=");
            sb.append(this.timeStamp);
            sb.append(", type=");
            sb.append(this.type);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public JsonElement toJsonObject(Gson gson) {
            return gson.toJsonTree(this);
        }
    }

    public SelfDataManager() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setLenient();
        gsonBuilder.excludeFieldsWithoutExposeAnnotation();
        this.LIZJ = gsonBuilder.create();
        this.LIZLLL = System.currentTimeMillis();
    }

    public final void LIZ(String str, Throwable th, JsonObject jsonObject) {
        SelfDataItem selfDataItem = new SelfDataItem();
        selfDataItem.type = str;
        selfDataItem.payload = jsonObject;
        selfDataItem.sourceThrowable = th;
        selfDataItem.timeStamp = System.currentTimeMillis();
        if (this.LIZIZ.size() >= 5) {
            this.LIZIZ.remove(0);
        }
        this.LIZIZ.add(selfDataItem);
        this.LIZ.set(selfDataItem);
    }
}

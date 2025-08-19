package com.bytedance.mt.precisefuse;

import X.InterfaceC1258660ikX;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public final class BusinessTokenManager {
    public static final BusinessTokenManager LJFF = new BusinessTokenManager();
    public final Gson LIZIZ;
    public final long LIZJ;
    public final ConcurrentHashMap LIZ = new ConcurrentHashMap();
    public InterfaceC1258660ikX LIZLLL = null;
    public final long LJ = 600000;

    public static class TokenItem {
        public long createTime;
        public JsonElement payload;
        public int stage;
        public long timeout;
        public String token;
        public String tokenType;
        public long updateTime;

        public boolean isValid() {
            if (System.currentTimeMillis() - this.createTime < this.timeout) {
                return true;
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TokenItem{tokenType=");
            sb.append(this.tokenType);
            sb.append(", stage=");
            sb.append(this.stage);
            sb.append(", token='");
            sb.append(this.token);
            sb.append('\'');
            sb.append(", payload=");
            sb.append(this.payload);
            sb.append(", createTime=");
            sb.append(this.createTime);
            sb.append(", updateTime=");
            sb.append(this.updateTime);
            sb.append(", timeout=");
            sb.append(this.timeout);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public JsonElement toJsonObject(Gson gson) {
            return GsonProtectorUtils.toJsonTree(gson, this);
        }
    }

    public BusinessTokenManager() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setLenient();
        this.LIZIZ = gsonBuilder.create();
        this.LIZJ = System.currentTimeMillis();
    }
}

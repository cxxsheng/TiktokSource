package com.bytedance.ies.cutsame.resourcefetcher;

import X.C2239851Ceq;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes44.dex */
public abstract class EffectResourceFetcher implements ResourceFetcher {
    public abstract void LIZ(List list, C2239851Ceq c2239851Ceq);

    public static class EffectItem {
        public int sourcePlatform;
        public String id = "";
        public String type = "";
        public String effectId = "";
        public String path = "";
        public String emojiResourceId = "";

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(this.id);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.effectId);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.path);
            sb.append("]");
            return StringBuilderCache.release(sb);
        }
    }

    @Override // com.bytedance.ies.cutsame.resourcefetcher.ResourceFetcher
    public final void fetch(String str, ResourceFetcherCallBack resourceFetcherCallBack) {
        ArrayList arrayList = (ArrayList) GsonProtectorUtils.fromJson(new Gson(), str, new TypeToken<ArrayList<EffectItem>>() { // from class: X.1Cep
        }.getType());
        if (arrayList != null && arrayList.size() > 0) {
            LIZ(arrayList, new C2239851Ceq(resourceFetcherCallBack));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("input invalid = ");
        sb.append(str);
        resourceFetcherCallBack.notifyError(-1, StringBuilderCache.release(sb));
    }
}

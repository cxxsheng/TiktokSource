package com.huawei.hms.kit.awareness.donate.message;

import com.GlobalProxyLancet;
import com.huawei.hms.kit.awareness.b.a.c;
import com.huawei.hms.kit.awareness.donate.message.ContentData;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToIntFunction;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class Content {
    public List<ContentData> contentData = Collections.emptyList();
    public String contentVersion;

    public List<ContentData> getContentData() {
        return this.contentData;
    }

    public int getContentKeySize() {
        return this.contentData.stream().mapToInt(new ToIntFunction() { // from class: X.13J4
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((ContentData) obj).getKeySize();
            }
        }).sum();
    }

    public String getContentVersion() {
        return this.contentVersion;
    }

    public void setContentData(List<ContentData> list) {
        this.contentData = list;
    }

    public void setContentVersion(String str) {
        this.contentVersion = str;
    }

    public String toJsonString() {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<ContentData> it = this.contentData.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJson());
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("contentVersion", this.contentVersion).put("contentData", jSONArray));
        } catch (JSONException unused) {
            c.d("Content", "Invalid content", new Object[0]);
            return "";
        }
    }
}

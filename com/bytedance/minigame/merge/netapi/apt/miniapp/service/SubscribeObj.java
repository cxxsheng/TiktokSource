package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SubscribeObj {
    public final String extra;
    public final List<SubscriptionsObj> subscriptions;

    public final String paramErrMsg() {
        if (this.extra.length() == 0) {
            return "extra is empty!";
        }
        return null;
    }

    public static final class SubscriptionsObj {
        public Long action;
        public String tplid;

        public final String paramErrMsg() {
            return null;
        }

        public final JSONObject toJSON() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            String str = this.tplid;
            if (str != null) {
                jSONObject.put("tpl_id", str);
            }
            Long l = this.action;
            if (l != null) {
                jSONObject.put("action", l.longValue());
            }
            return jSONObject;
        }
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        List<SubscriptionsObj> list = this.subscriptions;
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(((SubscriptionsObj) it.next()).toJSON());
        }
        jSONObject.put("subscriptions", jSONArray);
        jSONObject.put(MiPushMessage.KEY_EXTRA, this.extra);
        return jSONObject;
    }

    public SubscribeObj(List<SubscriptionsObj> subscriptions, String extra) {
        Intrinsics.checkNotNullParameter(subscriptions, "subscriptions");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.subscriptions = subscriptions;
        this.extra = extra;
    }
}

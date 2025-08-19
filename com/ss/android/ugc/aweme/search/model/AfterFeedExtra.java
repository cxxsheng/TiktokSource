package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class AfterFeedExtra implements Serializable {
    public static final Companion Companion = new Companion();
    public static final String[] DEFAULT_TARGET_KEYS = {"recent_click_items", "recent_show_items"};

    @SerializedName("recent_click_items")
    public List<SugSource> _recentClickItems;

    @SerializedName("recent_show_items")
    public List<SugSource> _recentShowItems;
    public transient boolean a;
    public transient JSONArray b;
    public transient JSONArray c;

    public static final class Companion {
    }

    public static final class SugSource implements Serializable {

        @SerializedName("id")
        public final String id;

        @SerializedName("time")
        public final Long time;

        public final String getId() {
            return this.id;
        }

        public final Long getTime() {
            return this.time;
        }

        public SugSource() {
            this(null, null);
        }

        public int hashCode() {
            String str = this.id;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof SugSource) && Intrinsics.areEqual(this.id, ((SugSource) obj).id)) {
                return true;
            }
            return false;
        }

        public SugSource(String str, Long l) {
            this.id = str;
            this.time = l;
        }
    }

    @Deprecated(message = "无参构造方法只为防止序列化问题，正常使用请使用带参构造方法")
    public AfterFeedExtra() {
    }

    public final JSONArray getRecentClickItems() {
        return this.b;
    }

    public final JSONArray getRecentShowItems() {
        return this.c;
    }

    public final boolean isValid() {
        List<SugSource> list = this._recentClickItems;
        if (list == null || list.isEmpty()) {
            List<SugSource> list2 = this._recentShowItems;
            if (list2 == null || list2.isEmpty()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static JSONArray LIZ(List list) throws JSONException {
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SugSource sugSource = (SugSource) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("id", sugSource.getId());
                jSONObject.putOpt("time", sugSource.getTime());
                jSONArray.put(jSONObject);
            }
            return jSONArray;
        }
        return null;
    }

    public AfterFeedExtra(List<SugSource> list, List<SugSource> list2) {
        this._recentClickItems = list;
        this._recentShowItems = list2;
    }

    public AfterFeedExtra(SugSource sugSource, List<SugSource> list) {
        if (sugSource != null) {
            this._recentClickItems = CollectionsKt__CollectionsJVMKt.listOf(sugSource);
        }
        this._recentShowItems = list;
    }

    public final void putToTarget(JSONObject target, String[] keys) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(keys, "keys");
        if (!this.a) {
            this.a = true;
            this.b = LIZ(this._recentClickItems);
            this.c = LIZ(this._recentShowItems);
        }
        for (String str : keys) {
            if (Intrinsics.areEqual(str, "recent_click_items")) {
                target.putOpt(str, this.b);
            } else if (Intrinsics.areEqual(str, "recent_show_items")) {
                target.putOpt(str, this.c);
            }
        }
    }
}

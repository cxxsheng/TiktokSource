package com.bytedance.minigame.merge.netapi.apt.miniprogram.service;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class QueryHistoryModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;

    @JvmStatic
    public static final QueryHistoryModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public List<AppsModel> apps;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        /* loaded from: classes43.dex */
        public static final class AppsModel {
            public static final Companion Companion = new Companion();
            public final JSONObject _rawJson_;
            public String appid;
            public String icon;
            public String minjssdk;
            public String name;
            public Long orientation;
            public String schema;
            public Long state;
            public String summary;
            public Long timestamp;
            public String ttid;
            public Long type;

            @JvmStatic
            public static final AppsModel parseModel(JSONObject jSONObject) {
                return Companion.parseModel(jSONObject);
            }

            public AppsModel(JSONObject _rawJson_) {
                Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
                this._rawJson_ = _rawJson_;
            }

            public static final class Companion {
                @JvmStatic
                public final AppsModel parseModel(JSONObject json) {
                    Long lValueOf;
                    Long lValueOf2;
                    Long lValueOf3;
                    Intrinsics.checkNotNullParameter(json, "json");
                    AppsModel appsModel = new AppsModel(json);
                    Long lValueOf4 = null;
                    appsModel.ttid = json.optString("ttid", null);
                    appsModel.appid = json.optString(Constants.APP_ID, null);
                    appsModel.name = json.optString("name", null);
                    appsModel.icon = json.optString("icon", null);
                    appsModel.schema = json.optString("schema", null);
                    if (json.has("type")) {
                        lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "type"));
                    } else {
                        lValueOf = null;
                    }
                    appsModel.type = lValueOf;
                    if (json.has("orientation")) {
                        lValueOf2 = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "orientation"));
                    } else {
                        lValueOf2 = null;
                    }
                    appsModel.orientation = lValueOf2;
                    if (json.has("state")) {
                        lValueOf3 = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "state"));
                    } else {
                        lValueOf3 = null;
                    }
                    appsModel.state = lValueOf3;
                    appsModel.summary = json.optString("summary", null);
                    appsModel.minjssdk = json.optString("min_jssdk", null);
                    if (json.has("timestamp")) {
                        lValueOf4 = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "timestamp"));
                    }
                    appsModel.timestamp = lValueOf4;
                    return appsModel;
                }
            }
        }

        public DataModel(JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this._rawJson_ = _rawJson_;
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                DataModel dataModel = new DataModel(json);
                JSONArray jSONArrayOptJSONArray = json.optJSONArray("apps");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        AppsModel.Companion companion = AppsModel.Companion;
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "it.getJSONObject(i1)");
                        arrayList.add(companion.parseModel(jSONObject));
                    }
                    dataModel.apps = arrayList;
                }
                return dataModel;
            }
        }
    }

    public static final class Companion {
        @JvmStatic
        public final QueryHistoryModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            return new QueryHistoryModel(companion.parseModel(jSONObject), json);
        }
    }

    public QueryHistoryModel(DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}

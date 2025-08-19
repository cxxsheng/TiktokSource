package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SubscribeShowModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;

    @JvmStatic
    public static final SubscribeShowModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public Boolean showalways;
        public String subtitle;
        public String title;
        public TotallimitModel totallimit;
        public JSONObject tpldata;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public static final class TotallimitModel {
            public static final Companion Companion = new Companion();
            public final JSONObject _rawJson_;
            public Long maxcount;
            public Long timeunit;

            @JvmStatic
            public static final TotallimitModel parseModel(JSONObject jSONObject) {
                return Companion.parseModel(jSONObject);
            }

            public TotallimitModel(JSONObject _rawJson_) {
                Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
                this._rawJson_ = _rawJson_;
            }

            public static final class Companion {
                @JvmStatic
                public final TotallimitModel parseModel(JSONObject json) {
                    Long lValueOf;
                    Intrinsics.checkNotNullParameter(json, "json");
                    TotallimitModel totallimitModel = new TotallimitModel(json);
                    Long lValueOf2 = null;
                    if (json.has("max_count")) {
                        lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "max_count"));
                    } else {
                        lValueOf = null;
                    }
                    totallimitModel.maxcount = lValueOf;
                    if (json.has("time_unit")) {
                        lValueOf2 = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "time_unit"));
                    }
                    totallimitModel.timeunit = lValueOf2;
                    return totallimitModel;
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
                TotallimitModel model;
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(json, "json");
                DataModel dataModel = new DataModel(json);
                Boolean boolValueOf = null;
                if (json.has("total_limit")) {
                    TotallimitModel.Companion companion = TotallimitModel.Companion;
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(json, "total_limit");
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "json.getJSONObject(\"total_limit\")");
                    model = companion.parseModel(jSONObject2);
                } else {
                    model = null;
                }
                dataModel.totallimit = model;
                if (json.has("tpl_data")) {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "tpl_data");
                } else {
                    jSONObject = null;
                }
                dataModel.tpldata = jSONObject;
                dataModel.title = json.optString(MiPushMessage.KEY_TITLE, null);
                dataModel.subtitle = json.optString("sub_title", null);
                if (json.has("show_always")) {
                    boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(json, "show_always"));
                }
                dataModel.showalways = boolValueOf;
                return dataModel;
            }
        }
    }

    public static final class Companion {
        @JvmStatic
        public final SubscribeShowModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            return new SubscribeShowModel(companion.parseModel(jSONObject), json);
        }
    }

    public SubscribeShowModel(DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}

package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SubscribeQueryModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;

    @JvmStatic
    public static final SubscribeQueryModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public Long mainswitch;
        public List<SwitchesModel> switches;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public static final class SwitchesModel {
            public static final Companion Companion = new Companion();
            public final JSONObject _rawJson_;
            public Boolean accept;
            public String title;
            public String tplid;

            @JvmStatic
            public static final SwitchesModel parseModel(JSONObject jSONObject) {
                return Companion.parseModel(jSONObject);
            }

            public SwitchesModel(JSONObject _rawJson_) {
                Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
                this._rawJson_ = _rawJson_;
            }

            public static final class Companion {
                @JvmStatic
                public final SwitchesModel parseModel(JSONObject json) {
                    Boolean boolValueOf;
                    Intrinsics.checkNotNullParameter(json, "json");
                    SwitchesModel switchesModel = new SwitchesModel(json);
                    if (json.has("accept")) {
                        boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(json, "accept"));
                    } else {
                        boolValueOf = null;
                    }
                    switchesModel.accept = boolValueOf;
                    switchesModel.title = json.optString(MiPushMessage.KEY_TITLE, null);
                    switchesModel.tplid = json.optString("tpl_id", null);
                    return switchesModel;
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
                Long lValueOf;
                Intrinsics.checkNotNullParameter(json, "json");
                DataModel dataModel = new DataModel(json);
                if (json.has("main_switch")) {
                    lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "main_switch"));
                } else {
                    lValueOf = null;
                }
                dataModel.mainswitch = lValueOf;
                JSONArray jSONArrayOptJSONArray = json.optJSONArray("switches");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        SwitchesModel.Companion companion = SwitchesModel.Companion;
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "it.getJSONObject(i1)");
                        arrayList.add(companion.parseModel(jSONObject));
                    }
                    dataModel.switches = arrayList;
                }
                return dataModel;
            }
        }
    }

    public static final class Companion {
        @JvmStatic
        public final SubscribeQueryModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            return new SubscribeQueryModel(companion.parseModel(jSONObject), json);
        }
    }

    public SubscribeQueryModel(DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}

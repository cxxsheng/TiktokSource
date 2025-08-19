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
public final class SubscribeUpdateModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;

    @JvmStatic
    public static final SubscribeUpdateModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public final boolean mainswitch;
        public final List<SwitchesModel> switches;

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

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                boolean z = JSONObjectProtectorUtils.getBoolean(json, "main_switch");
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(json, "switches");
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    SwitchesModel.Companion companion = SwitchesModel.Companion;
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "it.getJSONObject(i1)");
                    arrayList.add(companion.parseModel(jSONObject));
                }
                return new DataModel(z, arrayList, json);
            }
        }

        public DataModel(boolean z, List<SwitchesModel> switches, JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(switches, "switches");
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this.mainswitch = z;
            this.switches = switches;
            this._rawJson_ = _rawJson_;
        }
    }

    public static final class Companion {
        @JvmStatic
        public final SubscribeUpdateModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            return new SubscribeUpdateModel(companion.parseModel(jSONObject), json);
        }
    }

    public SubscribeUpdateModel(DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}

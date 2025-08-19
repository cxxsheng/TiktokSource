package com.bytedance.ug.sdk.luckydog.api.task.pendant;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class PendantModel {
    public static final Companion Companion = new Companion();

    @SerializedName("enable")
    public Boolean LIZ;

    @SerializedName("icon_url")
    public String LIZIZ;

    @SerializedName("text_color")
    public String LIZJ;

    @SerializedName("has_border")
    public boolean LIZLLL;

    @SerializedName("border_color")
    public String LJ;

    @SerializedName("border_width")
    public Integer LJFF;

    @SerializedName("bg_color")
    public List<String> LJI;

    @SerializedName("contents")
    public List<PendantContent> LJII;

    @SerializedName("position")
    public String LJIIIIZZ;

    @SerializedName("schema")
    public String LJIIIZ;

    @SerializedName("require_login")
    public Boolean LJIIJ;

    @SerializedName("target_ts")
    public int LJIIJJI;

    @SerializedName("acked_ts")
    public volatile int LJIIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJIILIIL;

    @SerializedName("exit_duration")
    public Integer LJIILJJIL;

    @SerializedName("full_display_duration")
    public Integer LJIILL;

    @SerializedName("cross_domain_id")
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;

    public final int getAckedTs() {
        return this.LJIIL;
    }

    public final String getActivityId() {
        return this.LJIJI;
    }

    public final List<String> getBgColor() {
        return this.LJI;
    }

    public final String getBorderColor() {
        return this.LJ;
    }

    public final Integer getBorderWidth() {
        return this.LJFF;
    }

    public final List<PendantContent> getContents() {
        return this.LJII;
    }

    public final String getCrossDomainId() {
        return this.LJIILLIIL;
    }

    public final String getCrossToken() {
        return this.LJIJ;
    }

    public final Boolean getEnable() {
        return this.LIZ;
    }

    public final Integer getExitDuration() {
        return this.LJIILJJIL;
    }

    public final Integer getFullDisplayDuration() {
        return this.LJIILL;
    }

    public final boolean getHasBorder() {
        return this.LIZLLL;
    }

    public final String getIconUrl() {
        return this.LIZIZ;
    }

    public final String getPosition() {
        return this.LJIIIIZZ;
    }

    public final Boolean getRequireLogin() {
        return this.LJIIJ;
    }

    public final String getSceneId() {
        return this.LJIIZILJ;
    }

    public final String getSchema() {
        return this.LJIIIZ;
    }

    public final int getTargetTs() {
        return this.LJIIJJI;
    }

    public final String getTextColor() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantModel(enable=");
        sb.append(this.LIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZIZ);
        sb.append(", textColor=");
        sb.append(this.LIZJ);
        sb.append(", hasBorder=");
        sb.append(this.LIZLLL);
        sb.append(", borderColor=");
        sb.append(this.LJ);
        sb.append(", borderWidth=");
        sb.append(this.LJFF);
        sb.append(", bgColor=");
        sb.append(this.LJI);
        sb.append(", contents=");
        sb.append(this.LJII);
        sb.append(", position=");
        sb.append(this.LJIIIIZZ);
        sb.append(", schema=");
        sb.append(this.LJIIIZ);
        sb.append(", requireLogin=");
        sb.append(this.LJIIJ);
        sb.append(", targetTs=");
        sb.append(this.LJIIJJI);
        sb.append(", ackedTs=");
        sb.append(this.LJIIL);
        sb.append(", extra=");
        sb.append(this.LJIILIIL);
        sb.append(", exitDuration=");
        sb.append(this.LJIILJJIL);
        sb.append(", fullDisplayDuration=");
        sb.append(this.LJIILL);
        sb.append(", crossToken=");
        sb.append(this.LJIJ);
        sb.append(", sceneId=");
        sb.append(this.LJIIZILJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAckedTs(int i) {
        this.LJIIL = i;
    }

    public static final class Companion {
        public final Integer getAckedTime(JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("timer_component");
            if (jSONObjectOptJSONObject != null) {
                return Integer.valueOf(jSONObjectOptJSONObject.optInt("acked_ts"));
            }
            return null;
        }

        public final PendantModel convert(String str, String str2, JSONObject jSONObject) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("timer_component");
            Gson gson = new Gson();
            String string = null;
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            PendantModel pendantModel = (PendantModel) GsonProtectorUtils.fromJson(gson, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, PendantModel.class);
            if (pendantModel != null) {
                pendantModel.LJIJ = str;
                pendantModel.LJIJI = str2;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sceneId");
                if (jSONArrayOptJSONArray != null) {
                    string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, 0);
                }
                pendantModel.LJIIZILJ = string;
            }
            return pendantModel;
        }
    }
}

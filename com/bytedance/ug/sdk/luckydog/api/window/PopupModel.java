package com.bytedance.ug.sdk.luckydog.api.window;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;

/* loaded from: classes37.dex */
public class PopupModel {

    @SerializedName("popup_id")
    public long LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("sub_title")
    public String LIZJ;

    @SerializedName("reward")
    public RewardBean LIZLLL;

    @SerializedName("button_text")
    public String LJ;

    @SerializedName("button_bg_color")
    public ArrayList<String> LJFF;

    @SerializedName("button_bg_url")
    public String LJI;

    @SerializedName("bg_color")
    public String LJII;

    @SerializedName("close_color")
    public String LJIIIIZZ;

    @SerializedName("pic_url")
    public String LJIIIZ;

    @SerializedName("position")
    public int LJIIJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LJIIJJI;

    @SerializedName("pos_url")
    public ArrayList<String> LJIIL;

    @SerializedName("schema")
    public String LJIILIIL;

    @SerializedName("callback_url")
    public String LJIILJJIL;

    @SerializedName("ts_show_ms")
    public long LJIILL;

    @SerializedName("ts_expire_ms")
    public long LJIILLIIL;

    @SerializedName("forbid_landscape")
    public boolean LJIIZILJ;

    @SerializedName("hide_close_btn")
    public boolean LJIJ;

    @SerializedName("popup_type")
    public int LJIJI;

    @SerializedName("lynx_schema")
    public String LJIJJ;

    @SerializedName("priority")
    public int LJIJJLI;

    @SerializedName("is_cold_start")
    public boolean LJIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJJ;

    @SerializedName("android_block_list")
    public ArrayList<String> LJJI;

    @SerializedName("android_allow_list")
    public ArrayList<String> LJJIFFI;

    @SerializedName("tiny_enqueue")
    public boolean LJJII;

    @SerializedName("is_tinypopup")
    public boolean LJJIII;

    @SerializedName("popup_key")
    public String LJJIIJ;

    @SerializedName("not_show_once")
    public boolean LJJIIJZLJL;

    @SerializedName("activity_name")
    public String LJJIIZ;

    @SerializedName("cycle_id")
    public int LJJIIZI;

    @SerializedName("force_popup")
    public int LJJIJ;
    public String LJJIJIIJI = "";

    @SerializedName("resource_id")
    public String LJJIJIIJIL;

    @SerializedName("forbidden_cold_request")
    public boolean LJJIJIL;
    public String LJJIJL;
    public boolean LJJIJLIJ;

    public static class RewardBean {

        @SerializedName("amount_text")
        public String LIZ;

        @SerializedName("unit_text")
        public String LIZIZ;

        public String getAmount() {
            return this.LIZ;
        }

        public String getUnit() {
            return this.LIZIZ;
        }
    }

    public final String LIZ() {
        return this.LJJIJIIJIL;
    }

    public final boolean LIZIZ() {
        return this.LJJIJIL;
    }

    public ArrayList<String> getAllowList() {
        return this.LJJIFFI;
    }

    public String getBgColor() {
        return this.LJII;
    }

    public ArrayList<String> getBlockList() {
        return this.LJJI;
    }

    public String getButton() {
        return this.LJ;
    }

    public ArrayList<String> getButtonBgColor() {
        return this.LJFF;
    }

    public String getButtonBgUrl() {
        return this.LJI;
    }

    public String getCallbackUrl() {
        return this.LJIILJJIL;
    }

    public int getCid() {
        return this.LJJIIZI;
    }

    public String getCloseColor() {
        return this.LJIIIIZZ;
    }

    public String getEnterFrom() {
        return this.LJJIJIIJI;
    }

    public String getExtra() {
        return this.LJJ;
    }

    public boolean getIsFeedbackPop() {
        return this.LJJIJLIJ;
    }

    public int getIsForce() {
        return this.LJJIJ;
    }

    public boolean getIsTiny() {
        return this.LJJIII;
    }

    public String getLynxSchema() {
        return this.LJIJJ;
    }

    public String getPicUrl() {
        return this.LJIIIZ;
    }

    public long getPopupId() {
        return this.LIZ;
    }

    public String getPopupKey() {
        return this.LJJIIJ;
    }

    public int getPopupType() {
        return this.LJIJI;
    }

    public ArrayList<String> getPosUrl() {
        return this.LJIIL;
    }

    public int getPosition() {
        return this.LJIIJ;
    }

    public int getPriority() {
        return this.LJIJJLI;
    }

    public RewardBean getReward() {
        return this.LIZLLL;
    }

    public String getScene() {
        return this.LJIIJJI;
    }

    public String getSchema() {
        return this.LJIILIIL;
    }

    public String getStageName() {
        return this.LJJIIZ;
    }

    public String getSubTitle() {
        return this.LIZJ;
    }

    public boolean getTinyEnqueue() {
        return this.LJJII;
    }

    public String getTitle() {
        return this.LIZIZ;
    }

    public long getTsExpireMs() {
        return this.LJIILLIIL;
    }

    public long getTsShowMs() {
        return this.LJIILL;
    }

    public boolean isColdStart() {
        return this.LJIL;
    }

    public boolean isForbidLandscape() {
        return this.LJIIZILJ;
    }

    public boolean isHideCloseBtn() {
        return this.LJIJ;
    }

    public boolean notShowOnce() {
        return this.LJJIIJZLJL;
    }

    public final void LIZJ(String str) {
        this.LJJ = str;
    }

    public final void LIZLLL(int i) {
        this.LJJIJ = i;
    }

    public final void LJ(int i) {
        this.LJIJJLI = i;
    }

    public final void LJFF(long j) {
        this.LJIILLIIL = j;
    }

    public final void LJI(long j) {
        this.LJIILL = j;
    }

    public void setEnterFrom(String str) {
        this.LJJIJIIJI = str;
    }

    public void setIsFeedbackPop(boolean z) {
        this.LJJIJLIJ = z;
    }

    public void setIsTiny(boolean z) {
        this.LJJIII = z;
    }

    public void setLynxSchema(String str) {
        this.LJIJJ = str;
    }

    public void setPopupType(int i) {
        this.LJIJI = i;
    }

    public void setTinyEnqueue(boolean z) {
        this.LJJII = z;
    }
}

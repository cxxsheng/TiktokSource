package com.ss.android.ugc.aweme.shortvideo.redpacket;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class RedPacketDefaultSettings implements Serializable {

    @SerializedName("activity_video_types")
    public final int[] activityTypes;

    @SerializedName("red_packet_name")
    public final String b2cRpName;

    @SerializedName("banned_activity_video_types")
    public final int[] bannedActivityTypes;

    @SerializedName("banned_shoot_ways")
    public final String[] bannedShootWays;

    @SerializedName("coupon_red_packet_num")
    public final int couponRpDefaultCnt;

    @SerializedName("edit_position")
    public final int editIconPosition;

    @SerializedName("red_packet_edit_prompt")
    public final String editPrompt;

    @SerializedName("red_packet_edit_text")
    public final String editText;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("red_packet_url")
    public final String redPacketWebUrl;

    @SerializedName("red_packet_shoot_toast")
    public final String shootToast;

    public final RedPacketDefaultSettings copy(boolean z, String editText, String redPacketWebUrl, int i, int i2, int[] activityTypes, int[] bannedActivityTypes, String[] bannedShootWays, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(redPacketWebUrl, "redPacketWebUrl");
        Intrinsics.checkNotNullParameter(activityTypes, "activityTypes");
        Intrinsics.checkNotNullParameter(bannedActivityTypes, "bannedActivityTypes");
        Intrinsics.checkNotNullParameter(bannedShootWays, "bannedShootWays");
        return new RedPacketDefaultSettings(z, editText, redPacketWebUrl, i, i2, activityTypes, bannedActivityTypes, bannedShootWays, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketDefaultSettings)) {
            return false;
        }
        RedPacketDefaultSettings redPacketDefaultSettings = (RedPacketDefaultSettings) obj;
        return this.enable == redPacketDefaultSettings.enable && Intrinsics.areEqual(this.editText, redPacketDefaultSettings.editText) && Intrinsics.areEqual(this.redPacketWebUrl, redPacketDefaultSettings.redPacketWebUrl) && this.couponRpDefaultCnt == redPacketDefaultSettings.couponRpDefaultCnt && this.editIconPosition == redPacketDefaultSettings.editIconPosition && Intrinsics.areEqual(this.activityTypes, redPacketDefaultSettings.activityTypes) && Intrinsics.areEqual(this.bannedActivityTypes, redPacketDefaultSettings.bannedActivityTypes) && Intrinsics.areEqual(this.bannedShootWays, redPacketDefaultSettings.bannedShootWays) && Intrinsics.areEqual(this.shootToast, redPacketDefaultSettings.shootToast) && Intrinsics.areEqual(this.editPrompt, redPacketDefaultSettings.editPrompt) && Intrinsics.areEqual(this.b2cRpName, redPacketDefaultSettings.b2cRpName);
    }

    public int hashCode() {
        int iHashCode = (((((((((((((((this.enable ? 1231 : 1237) * 31) + this.editText.hashCode()) * 31) + this.redPacketWebUrl.hashCode()) * 31) + this.couponRpDefaultCnt) * 31) + this.editIconPosition) * 31) + Arrays.hashCode(this.activityTypes)) * 31) + Arrays.hashCode(this.bannedActivityTypes)) * 31) + Arrays.hashCode(this.bannedShootWays)) * 31;
        String str = this.shootToast;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.editPrompt;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.b2cRpName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return O.C("RedPacketDefaultSettings(enable=", Boolean.valueOf(this.enable), ", editText=", this.editText, ", redPacketWebUrl=", this.redPacketWebUrl, ", couponRpDefaultCnt=", Integer.valueOf(this.couponRpDefaultCnt), ", editIconPosition=", Integer.valueOf(this.editIconPosition), ", activityTypes=", Arrays.toString(this.activityTypes), ", bannedActivityTypes=", Arrays.toString(this.bannedActivityTypes), ", bannedShootWays=", Arrays.toString(this.bannedShootWays), ", shootToast=", this.shootToast, ", editPrompt=", this.editPrompt, ", b2cRpName=", this.b2cRpName, ')');
    }

    public final int[] getActivityTypes() {
        return this.activityTypes;
    }

    public final String getB2cRpName() {
        return this.b2cRpName;
    }

    public final int[] getBannedActivityTypes() {
        return this.bannedActivityTypes;
    }

    public final String[] getBannedShootWays() {
        return this.bannedShootWays;
    }

    public final int getCouponRpDefaultCnt() {
        return this.couponRpDefaultCnt;
    }

    public final int getEditIconPosition() {
        return this.editIconPosition;
    }

    public final String getEditPrompt() {
        return this.editPrompt;
    }

    public final String getEditText() {
        return this.editText;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getRedPacketWebUrl() {
        return this.redPacketWebUrl;
    }

    public final String getShootToast() {
        return this.shootToast;
    }

    public RedPacketDefaultSettings() {
        this(false, ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), "发{social_brand}，邀朋友领红包", (Map) null, 2, (Object) null), "sslocal://polaris/proxy?scene_key=pitaya_send_pop&ug_activity_id=open_microgame", 10, 0, new int[]{36, 46}, new int[0], new String[0], "拍摄并发布视频，邀朋友一起领红包", "给朋友发红包", "红包");
    }

    public RedPacketDefaultSettings(boolean z, String editText, String redPacketWebUrl, int i, int i2, int[] activityTypes, int[] bannedActivityTypes, String[] bannedShootWays, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(redPacketWebUrl, "redPacketWebUrl");
        Intrinsics.checkNotNullParameter(activityTypes, "activityTypes");
        Intrinsics.checkNotNullParameter(bannedActivityTypes, "bannedActivityTypes");
        Intrinsics.checkNotNullParameter(bannedShootWays, "bannedShootWays");
        this.enable = z;
        this.editText = editText;
        this.redPacketWebUrl = redPacketWebUrl;
        this.couponRpDefaultCnt = i;
        this.editIconPosition = i2;
        this.activityTypes = activityTypes;
        this.bannedActivityTypes = bannedActivityTypes;
        this.bannedShootWays = bannedShootWays;
        this.shootToast = str;
        this.editPrompt = str2;
        this.b2cRpName = str3;
    }
}

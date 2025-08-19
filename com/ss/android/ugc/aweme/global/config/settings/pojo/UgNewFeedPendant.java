package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes47.dex */
public class UgNewFeedPendant {

    @SerializedName("disappear_after")
    public Integer disappearAfter;

    @SerializedName("display_id")
    public String displayId;

    @SerializedName("enter_lottie")
    public LottieStruct enterLottie;

    @SerializedName("frequent_limit")
    public UgFrequentLimit frequentLimit;

    @SerializedName("h5_link")
    public String h5Link;

    @SerializedName("is_multi")
    public boolean isMulti;

    @SerializedName("k_capsule")
    public Boolean kCapsule;

    @SerializedName("lottie_file_md5")
    public String lottieFileMd5;

    @SerializedName("frequent_limit_no_click")
    public UGFrequentLimitNoClick mFrequentLimitNoClick;

    @SerializedName("mini_pendant_closable")
    public Boolean miniPendantClosable;

    @SerializedName("mini_pendant_switchable")
    public Boolean miniPendantSwitchable;

    @SerializedName("multi_schema")
    public String multiSchema;

    @SerializedName("new_user")
    public UgNewUser newUser;

    @SerializedName("second_h5_link")
    public String secondH5Link;

    @SerializedName("second_multi_schema")
    public String secondMultiSchema;

    @SerializedName("show_in_follow")
    public Boolean showInFollow;

    @SerializedName("show_times")
    public Integer showTimes;

    @SerializedName("teenager_mode_enable")
    public Boolean teenagerModeEnable;

    @SerializedName("test_display_id")
    public String testDisplayId;

    @SerializedName("user_limit")
    public UgUserLimit userLimit;

    @SerializedName("resource_url")
    public List<UrlModel> resourceUrl = new ArrayList();

    @SerializedName("frequent_limit_strategy_list")
    public List<UgFrequentLimit> limitList = new ArrayList();

    @SerializedName("exempt_period")
    public List<IntArray> mExemptPeriod = new ArrayList();

    @SerializedName("pendant_type")
    public Integer pendantType = 0;

    @SerializedName("lottie_file_zip")
    public List<String> lottieFileZip = new ArrayList();

    @SerializedName("fragment_lottie_frame_list")
    public List<Integer> fragmentLottieFrameList = new ArrayList();

    @SerializedName("big_png_fragments_urls")
    public List<String> bigPngFragmentsUrls = new ArrayList();

    @SerializedName("small_png_fragments_urls")
    public List<String> smallPngFragmentsUrls = new ArrayList();

    @SerializedName("k_capsule_content")
    public List<String> kCapsuleContent = new ArrayList();

    @SerializedName("capsule_color")
    public List<String> capsuleColor = new ArrayList();

    @SerializedName("expanded_pendant_frame_list")
    public List<Integer> expandedPendantFrameList = new ArrayList();

    @SerializedName("folded_pendant_frame_list")
    public List<Integer> foldedPendantFrameList = new ArrayList();

    @SerializedName("second_lottie_time")
    public List<IntArray> secondLottieTime = new ArrayList();

    @SerializedName("switch_mode")
    public int switchMode = -1;

    @SerializedName("resource_material")
    public List<ResourceMaterial> resourceMaterialList = new ArrayList();

    @SerializedName("frequent_limit_by_material")
    public boolean frequentAndMobMaterial = false;

    public List<String> getBigPngFragmentsUrls() {
        return this.bigPngFragmentsUrls;
    }

    public List<String> getCapsuleColor() {
        return this.capsuleColor;
    }

    public String getDisplayId() {
        return this.displayId;
    }

    public List<IntArray> getExemptPeriod() {
        return this.mExemptPeriod;
    }

    public List<Integer> getFragmentLottieFrameList() {
        return this.fragmentLottieFrameList;
    }

    public List<String> getKCapsuleContent() {
        return this.kCapsuleContent;
    }

    public List<UgFrequentLimit> getLimitList() {
        return this.limitList;
    }

    public String getLottieFileMd5() {
        return this.lottieFileMd5;
    }

    public List<String> getLottieFileZip() {
        return this.lottieFileZip;
    }

    public String getMultiSchema() {
        return this.multiSchema;
    }

    public List<ResourceMaterial> getResourceMaterialList() {
        return this.resourceMaterialList;
    }

    public List<UrlModel> getResourceUrl() {
        return this.resourceUrl;
    }

    public List<IntArray> getSecondLottieTime() {
        return this.secondLottieTime;
    }

    public List<String> getSmallPngFragmentsUrls() {
        return this.smallPngFragmentsUrls;
    }

    public int getSwitchMode() {
        return this.switchMode;
    }

    public String getTestDisplayId() {
        return this.testDisplayId;
    }

    public boolean isFrequentAndMobMaterial() {
        return this.frequentAndMobMaterial;
    }

    public boolean isMulti() {
        return this.isMulti;
    }

    public boolean isInIdSwitchMode() {
        if (this.switchMode == 1) {
            return true;
        }
        return false;
    }

    public boolean isTimeSwitchMode() {
        if (this.switchMode == 0) {
            return true;
        }
        return false;
    }

    public Integer getDisappearAfter() throws NullValueException {
        Integer num = this.disappearAfter;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public List<Integer> getExpandedPendantFrameList() {
        if (this.isMulti) {
            return new ArrayList();
        }
        return this.expandedPendantFrameList;
    }

    public List<Integer> getFoldedPendantFrameList() {
        if (this.isMulti) {
            return new ArrayList();
        }
        return this.foldedPendantFrameList;
    }

    public UgFrequentLimit getFrequentLimit() throws NullValueException {
        UgFrequentLimit ugFrequentLimit = this.frequentLimit;
        if (ugFrequentLimit != null) {
            return ugFrequentLimit;
        }
        throw new NullValueException();
    }

    public UGFrequentLimitNoClick getFrequentLimitNoClick() throws NullValueException {
        UGFrequentLimitNoClick uGFrequentLimitNoClick = this.mFrequentLimitNoClick;
        if (uGFrequentLimitNoClick != null) {
            return uGFrequentLimitNoClick;
        }
        throw new NullValueException();
    }

    public String getH5Link() throws NullValueException {
        String str = this.h5Link;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Boolean getKCapsule() throws NullValueException {
        Boolean bool = this.kCapsule;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getMiniPendantClosable() throws NullValueException {
        Boolean bool = this.miniPendantClosable;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getMiniPendantSwitchable() throws NullValueException {
        Boolean bool = this.miniPendantSwitchable;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public UgNewUser getNewUser() throws NullValueException {
        UgNewUser ugNewUser = this.newUser;
        if (ugNewUser != null) {
            return ugNewUser;
        }
        throw new NullValueException();
    }

    public String getSecondH5Link() throws NullValueException {
        String str = this.secondH5Link;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getSecondMultiSchema() {
        String str = this.secondMultiSchema;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Boolean getShowInFollow() throws NullValueException {
        Boolean bool = this.showInFollow;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Integer getShowTimes() throws NullValueException {
        Integer num = this.showTimes;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Boolean getTeenagerModeEnable() throws NullValueException {
        Boolean bool = this.teenagerModeEnable;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public UgUserLimit getUserLimit() throws NullValueException {
        UgUserLimit ugUserLimit = this.userLimit;
        if (ugUserLimit != null) {
            return ugUserLimit;
        }
        throw new NullValueException();
    }

    public Boolean isMultiResource() {
        boolean z;
        if (getFirstMaterialOrNull() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public ResourceMaterial getFirstMaterialOrNull() {
        List<ResourceMaterial> list;
        if (!this.isMulti || (list = this.resourceMaterialList) == null || list.size() <= 0) {
            return null;
        }
        return this.resourceMaterialList.get(0);
    }

    public Integer getPendantType() throws NullValueException {
        ResourceMaterial firstMaterialOrNull = getFirstMaterialOrNull();
        if (firstMaterialOrNull != null) {
            return Integer.valueOf(firstMaterialOrNull.getPendantType());
        }
        Integer num = this.pendantType;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgNewFeedPendant{resourceUrl=");
        sb.append(this.resourceUrl);
        sb.append(", newUser=");
        sb.append(this.newUser);
        sb.append(", disappearAfter=");
        sb.append(this.disappearAfter);
        sb.append(", h5Link='");
        sb.append(this.h5Link);
        sb.append('\'');
        sb.append(", userLimit=");
        sb.append(this.userLimit);
        sb.append(", showTimes=");
        sb.append(this.showTimes);
        sb.append(", showInFollow=");
        sb.append(this.showInFollow);
        sb.append(", frequentLimit=");
        sb.append(this.frequentLimit);
        sb.append(", mFrequentLimitNoClick=");
        sb.append(this.mFrequentLimitNoClick);
        sb.append(", limitList=");
        sb.append(this.limitList);
        sb.append(", mExemptPeriod=");
        sb.append(this.mExemptPeriod);
        sb.append(", pendantType=");
        sb.append(this.pendantType);
        sb.append(", lottieFileMd5='");
        sb.append(this.lottieFileMd5);
        sb.append('\'');
        sb.append(", lottieFileZip=");
        sb.append(this.lottieFileZip);
        sb.append(", teenagerModeEnable=");
        sb.append(this.teenagerModeEnable);
        sb.append(", miniPendantSwitchable=");
        sb.append(this.miniPendantSwitchable);
        sb.append(", miniPendantClosable=");
        sb.append(this.miniPendantClosable);
        sb.append(", fragmentLottieFrameList=");
        sb.append(this.fragmentLottieFrameList);
        sb.append(", bigPngFragmentsUrls=");
        sb.append(this.bigPngFragmentsUrls);
        sb.append(", smallPngFragmentsUrls=");
        sb.append(this.smallPngFragmentsUrls);
        sb.append(", secondH5Link='");
        sb.append(this.secondH5Link);
        sb.append('\'');
        sb.append(", kCapsuleContent=");
        sb.append(this.kCapsuleContent);
        sb.append(", kCapsule=");
        sb.append(this.kCapsule);
        sb.append(", capsuleColor=");
        sb.append(this.capsuleColor);
        sb.append(", expandedPendantFrameList=");
        sb.append(this.expandedPendantFrameList);
        sb.append(", foldedPendantFrameList=");
        sb.append(this.foldedPendantFrameList);
        sb.append(", secondLottieTime=");
        sb.append(this.secondLottieTime);
        sb.append(", multiSchema='");
        sb.append(this.multiSchema);
        sb.append('\'');
        sb.append(", secondMultiSchema='");
        sb.append(this.secondMultiSchema);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

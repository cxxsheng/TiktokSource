package com.ss.android.ugc.aweme.im.group.api.exp;

import X.C1748530vUe;
import com.bd.im.model.group.tag.DisplayTagCategory;
import com.bd.im.model.group.tag.DisplayTagChooseKey;
import com.bd.im.model.group.tag.DisplayTagSetting;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes29.dex */
public final class GroupMemberTagConfig implements Serializable {

    @SerializedName("api_internal")
    public Map<String, Long> apiInternal;

    @SerializedName("default_display_tag")
    public DisplayTagSetting defaultDisplayTagSetting;

    @SerializedName("enable")
    public boolean enable = true;

    @SerializedName("expire_default_display_tag")
    public DisplayTagSetting expireDefaultDisplayTagSetting;

    @SerializedName("preload")
    public Boolean preload;

    @SerializedName("tag_category_api_internal")
    public Map<String, Long> tagCategoryApiInternal;

    @SerializedName("tag_description_dialog_schema")
    public String tagDescriptionDialogSchema;

    @SerializedName("tag_expire_notice_internal")
    public long tagExpireNoticeInternal;

    @SerializedName("tag_scan_limit")
    public long tagScanLimit;

    @SerializedName("thread_chat_support_group_member_tag")
    public Boolean threadChatSupportGroupMemberTag;

    public final Map<String, Long> getApiInternal() {
        return this.apiInternal;
    }

    public final DisplayTagSetting getDefaultDisplayTagSetting() {
        return this.defaultDisplayTagSetting;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final DisplayTagSetting getExpireDefaultDisplayTagSetting() {
        return this.expireDefaultDisplayTagSetting;
    }

    public final Boolean getPreload() {
        return this.preload;
    }

    public final Map<String, Long> getTagCategoryApiInternal() {
        return this.tagCategoryApiInternal;
    }

    public final String getTagDescriptionDialogSchema() {
        return this.tagDescriptionDialogSchema;
    }

    public final long getTagExpireNoticeInternal() {
        return this.tagExpireNoticeInternal;
    }

    public final long getTagScanLimit() {
        return this.tagScanLimit;
    }

    public final Boolean getThreadChatSupportGroupMemberTag() {
        return this.threadChatSupportGroupMemberTag;
    }

    public GroupMemberTagConfig() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("default", 3600000L);
        linkedHashMap.put(DisplayTagChooseKey.ACTIVE_INFO_ITEM.getKey(), 86400000L);
        this.apiInternal = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(DisplayTagCategory.CUSTOMIZED_ITEM.getCategory(), Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL));
        this.tagCategoryApiInternal = linkedHashMap2;
        this.tagScanLimit = 200L;
        this.defaultDisplayTagSetting = C1748530vUe.LIZ;
        this.expireDefaultDisplayTagSetting = C1748530vUe.LIZIZ;
        this.tagDescriptionDialogSchema = "aweme://hunter_popup?channel=im_commerce_reactlynx&bundle=popup_group_tag_panel%2Ftemplate.js&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Ffe%2Fdouyin%2Fim%2Fim_commerce_reactlynx%2Fpopup_group_tag_panel%2Ftemplate.js&need_im_data=1";
        this.tagExpireNoticeInternal = 604800000L;
        Boolean bool = Boolean.TRUE;
        this.preload = bool;
        this.threadChatSupportGroupMemberTag = bool;
    }

    public final void setApiInternal(Map<String, Long> map) {
        this.apiInternal = map;
    }

    public final void setDefaultDisplayTagSetting(DisplayTagSetting displayTagSetting) {
        this.defaultDisplayTagSetting = displayTagSetting;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setExpireDefaultDisplayTagSetting(DisplayTagSetting displayTagSetting) {
        this.expireDefaultDisplayTagSetting = displayTagSetting;
    }

    public final void setPreload(Boolean bool) {
        this.preload = bool;
    }

    public final void setTagCategoryApiInternal(Map<String, Long> map) {
        this.tagCategoryApiInternal = map;
    }

    public final void setTagDescriptionDialogSchema(String str) {
        this.tagDescriptionDialogSchema = str;
    }

    public final void setTagExpireNoticeInternal(long j) {
        this.tagExpireNoticeInternal = j;
    }

    public final void setTagScanLimit(long j) {
        this.tagScanLimit = j;
    }

    public final void setThreadChatSupportGroupMemberTag(Boolean bool) {
        this.threadChatSupportGroupMemberTag = bool;
    }
}

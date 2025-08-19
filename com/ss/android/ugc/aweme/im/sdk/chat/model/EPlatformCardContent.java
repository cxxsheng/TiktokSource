package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.InterfaceC1754250vds;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* loaded from: classes6.dex */
public class EPlatformCardContent extends BaseContent {

    @SerializedName("actions")
    public Map<String, LinkItem> actions;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;
    public String contentForSearch;

    @SerializedName("push_detail")
    public String pushDetail;

    public static class ExtraParams {

        @SerializedName("need_light_mode")
        public String needLightMode;

        @SerializedName("show_custom_icon")
        public String showCustomIcon;

        @SerializedName("show_more_button")
        public String showMoreButton;
    }

    public static class LinkItem {

        @SerializedName("action_type")
        public int actionType;

        @SerializedName("ext_params")
        public ExtraParams extraParams;

        @SerializedName("micro_app_info")
        public MicroAppInfo microAppInfo;

        @SerializedName("name")
        public String name;

        @SerializedName("phone_encrypt_key")
        public String phoneEncryptKey;

        @SerializedName("phone_instance_id")
        public String phoneInstanceId;

        @SerializedName("phone_number")
        public String phoneNumber;

        @SerializedName("value")
        public String value;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        return this.pushDetail;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        String str = this.contentForSearch;
        if (str != null) {
            return str;
        }
        InterfaceC1754250vds legacy = PlatformAbility.LIZIZ.getLegacy();
        String str2 = this.content;
        String strLJJIII = legacy.LJJIII(str2, this.actions, str2);
        this.contentForSearch = strLJJIII;
        return strLJJIII;
    }
}

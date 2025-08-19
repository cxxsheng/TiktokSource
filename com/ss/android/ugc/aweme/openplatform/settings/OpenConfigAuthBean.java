package com.ss.android.ugc.aweme.openplatform.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes38.dex */
public final class OpenConfigAuthBean {

    @SerializedName("get_location_jsb_user_alert_frequency_interval_h")
    public final int alertFrequencyIntervalH;

    @SerializedName("auth_info_request_extra_params")
    public final List<String> authInfoRequestExtraParams;

    @SerializedName("block_open_platform_auth_schema")
    public final int blockOpenPlatformAuthSchema;

    @SerializedName("block_scheme_list")
    public final List<String> blockSchemeList;

    @SerializedName("block_scheme_open")
    public final int blockSchemeOpen;

    @SerializedName("can_prefetch_auth_info")
    public final int canPrefetchAuthInfo;

    @SerializedName("force_not_skip_confirm_in_qr_code")
    public final int forceNotSkipConfirmInQrCode;

    @SerializedName("jsb_hole_config")
    public final int jsbHoleConfig;

    @SerializedName("lynx_auth_alloc_entrance")
    public final String[] lynxAuthAllocEntrance;

    @SerializedName("lynx_auth_alloc_page_type")
    public final String[] lynxAuthAllocPageType;

    @SerializedName("lynx_auth_url")
    public final String lynxAuthUrl;

    @SerializedName("lynx_open")
    public final int lynxOpen;

    @SerializedName("no_auth_remind_dialog_title")
    public final String noAuthRemindDialogTitle;

    @SerializedName("open_random_identity")
    public final int openRandomIdentity;

    @SerializedName("qrcode_external_package_downgrade_open")
    public final int qrCodeExternalPackageDowngrade;

    @SerializedName("qr_code_switch_account_downgrade")
    public final int qrCodeSwitchAccountDowngrade;

    @SerializedName("reuse_auth_info")
    public final int reuseAuthInfo;

    @SerializedName("risk_level")
    public final int riskLevel;

    @SerializedName("show_refuse_button")
    public final int showRefuseButton;

    @SerializedName("show_refuse_button2")
    public final int showRefuseButton2;

    @SerializedName("show_refuse_button_has_user_info")
    public final int showRefuseButtonHasUserInfo;

    @SerializedName("show_switch_account")
    public final int showWitchAccount;

    @SerializedName("silent_auth_downgrade_reset_to_sdk")
    public final int silentAuthDowngradeResetToSdk;

    @SerializedName("use_auth_info_v4")
    public final int useAuthInfoV4;

    @SerializedName("use_new_realNameVerify")
    public final Integer useNewRealNameVerify;

    public final int getAlertFrequencyIntervalH() {
        return this.alertFrequencyIntervalH;
    }

    public final List<String> getAuthInfoRequestExtraParams() {
        return this.authInfoRequestExtraParams;
    }

    public final int getBlockOpenPlatformAuthSchema() {
        return this.blockOpenPlatformAuthSchema;
    }

    public final List<String> getBlockSchemeList() {
        return this.blockSchemeList;
    }

    public final int getBlockSchemeOpen() {
        return this.blockSchemeOpen;
    }

    public final int getCanPrefetchAuthInfo() {
        return this.canPrefetchAuthInfo;
    }

    public final int getForceNotSkipConfirmInQrCode() {
        return this.forceNotSkipConfirmInQrCode;
    }

    public final int getJsbHoleConfig() {
        return this.jsbHoleConfig;
    }

    public final String[] getLynxAuthAllocEntrance() {
        return this.lynxAuthAllocEntrance;
    }

    public final String[] getLynxAuthAllocPageType() {
        return this.lynxAuthAllocPageType;
    }

    public final String getLynxAuthUrl() {
        return this.lynxAuthUrl;
    }

    public final int getLynxOpen() {
        return this.lynxOpen;
    }

    public final String getNoAuthRemindDialogTitle() {
        return this.noAuthRemindDialogTitle;
    }

    public final int getOpenRandomIdentity() {
        return this.openRandomIdentity;
    }

    public final int getQrCodeExternalPackageDowngrade() {
        return this.qrCodeExternalPackageDowngrade;
    }

    public final int getQrCodeSwitchAccountDowngrade() {
        return this.qrCodeSwitchAccountDowngrade;
    }

    public final int getReuseAuthInfo() {
        return this.reuseAuthInfo;
    }

    public final int getRiskLevel() {
        return this.riskLevel;
    }

    public final int getShowRefuseButton() {
        return this.showRefuseButton;
    }

    public final int getShowRefuseButton2() {
        return this.showRefuseButton2;
    }

    public final int getShowRefuseButtonHasUserInfo() {
        return this.showRefuseButtonHasUserInfo;
    }

    public final int getShowWitchAccount() {
        return this.showWitchAccount;
    }

    public final int getSilentAuthDowngradeResetToSdk() {
        return this.silentAuthDowngradeResetToSdk;
    }

    public final int getUseAuthInfoV4() {
        return this.useAuthInfoV4;
    }

    public final Integer getUseNewRealNameVerify() {
        return this.useNewRealNameVerify;
    }

    public OpenConfigAuthBean() {
        this(1, 168, 1, 0, 1, null, null, 2, 1, "aweme://lynxview/?surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fauthorize%2Fdouyin_auth_lynx%2Fpages%2Findex%2Ftemplate.js&channel=douyin_auth_lynx&bundle=pages/index/template.js&accessKey=5fb33cde3ebff01c8433ddc22aac0816&hide_nav_bar=true&block_back_press=1&loader_name=forest&enable_preload=main&enable_prefetch=1&enable_code_cache=1&bdhm_bid=douyin_open_lynx_auth&bdhm_pid=index_v1", new String[]{"sdk", "jsb", "native", "scan", "schema", "template", "native_landscape"}, new String[]{"half", "full"}, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("snssdk1128", "snssdk2329", "sslocal", "snssdk8663"), 1, 0, 0, 0, 0, null, 1, 1, 1);
    }

    public OpenConfigAuthBean(int i, int i2, int i3, int i4, int i5, String str, Integer num, int i6, int i7, String str2, String[] strArr, String[] strArr2, int i8, int i9, int i10, List<String> list, int i11, int i12, int i13, int i14, int i15, List<String> list2, int i16, int i17, int i18) {
        this.showWitchAccount = i;
        this.alertFrequencyIntervalH = i2;
        this.showRefuseButton = i3;
        this.showRefuseButtonHasUserInfo = i4;
        this.showRefuseButton2 = i5;
        this.noAuthRemindDialogTitle = str;
        this.useNewRealNameVerify = num;
        this.riskLevel = i6;
        this.useAuthInfoV4 = i7;
        this.lynxAuthUrl = str2;
        this.lynxAuthAllocEntrance = strArr;
        this.lynxAuthAllocPageType = strArr2;
        this.lynxOpen = i8;
        this.reuseAuthInfo = i9;
        this.blockSchemeOpen = i10;
        this.blockSchemeList = list;
        this.qrCodeExternalPackageDowngrade = i11;
        this.jsbHoleConfig = i12;
        this.blockOpenPlatformAuthSchema = i13;
        this.canPrefetchAuthInfo = i14;
        this.openRandomIdentity = i15;
        this.authInfoRequestExtraParams = list2;
        this.silentAuthDowngradeResetToSdk = i16;
        this.forceNotSkipConfirmInQrCode = i17;
        this.qrCodeSwitchAccountDowngrade = i18;
    }
}

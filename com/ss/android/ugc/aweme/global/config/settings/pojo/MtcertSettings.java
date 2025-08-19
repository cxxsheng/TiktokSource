package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class MtcertSettings {

    @SerializedName("cert_url_schema")
    public String certUrlSchema;

    @SerializedName("enable_change_handle_notice")
    public Boolean enableChangeHandleNotice;

    @SerializedName("enable_change_mobile_notice")
    public Boolean enableChangeMobileNotice;

    @SerializedName("enable_change_nickname_notice")
    public Boolean enableChangeNicknameNotice;

    @SerializedName("enable_private_account_notice")
    public Boolean enablePrivateAccountNotice;

    @SerializedName("show_cert_entry")
    public Boolean showCertEntry;

    @SerializedName("verification_badge_type")
    public List<VerificationBadgeType> verificationBadgeType;

    public String getCertUrlSchema() {
        return this.certUrlSchema;
    }

    public Boolean getEnableChangeHandleNotice() {
        return this.enableChangeHandleNotice;
    }

    public Boolean getEnableChangeMobileNotice() {
        return this.enableChangeMobileNotice;
    }

    public Boolean getEnableChangeNicknameNotice() {
        return this.enableChangeNicknameNotice;
    }

    public Boolean getEnablePrivateAccountNotice() {
        return this.enablePrivateAccountNotice;
    }

    public Boolean getShowCertEntry() {
        return this.showCertEntry;
    }

    public List<VerificationBadgeType> getVerificationBadgeType() {
        return this.verificationBadgeType;
    }

    public MtcertSettings() {
        Boolean bool = Boolean.FALSE;
        this.showCertEntry = bool;
        this.enablePrivateAccountNotice = bool;
        this.enableChangeMobileNotice = bool;
        this.enableChangeHandleNotice = bool;
        this.enableChangeNicknameNotice = bool;
        this.verificationBadgeType = new ArrayList();
        this.certUrlSchema = "";
    }
}

package com.bytedance.bdp.appbase.auth.ui.entity;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.List;

/* loaded from: classes30.dex */
public class AuthViewProperty {
    public String allowText;
    public String appIconURL;
    public String authSubTitleText;
    public String authTitleText;
    public int authViewType;
    public String cancelText;
    public Integer permissionId;
    public List<PermissionInfoEntity> permissionInfo;
    public PrivacyPolicyConfig privacyPolicyConfig;
    public String rememberChoiceText;
    public boolean remindCheck;
    public boolean showAgreementCheckbox;
    public AuthViewStyle style;

    public AuthViewProperty() {
        throw null;
    }

    public static final class Builder {
        public String LIZ;
        public String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public String LJ;
        public String LJFF;
        public PrivacyPolicyConfig LJI;
        public List<PermissionInfoEntity> LJII;
        public AuthViewStyle LJIIIIZZ;
        public boolean LJIIIZ;
        public boolean LJIIJ;

        public final Builder remindAgreementCheck(boolean z) {
            this.LJIIJ = z;
            return this;
        }

        public final Builder setAllowText(String str) {
            this.LIZLLL = str;
            return this;
        }

        public final Builder setAppIconURL(String str) {
            this.LIZJ = str;
            return this;
        }

        public final Builder setAuthSubTitleText(String str) {
            this.LIZIZ = str;
            return this;
        }

        public final Builder setAuthTitleText(String str) {
            this.LIZ = str;
            return this;
        }

        public final Builder setCancelText(String str) {
            this.LJ = str;
            return this;
        }

        public final Builder setPermissionInfo(List<PermissionInfoEntity> list) {
            this.LJII = list;
            return this;
        }

        public final Builder setPrivacyPolicyConfig(PrivacyPolicyConfig privacyPolicyConfig) {
            this.LJI = privacyPolicyConfig;
            return this;
        }

        public final Builder setRememberChoiceText(String str) {
            this.LJFF = str;
            return this;
        }

        public final Builder setStyle(AuthViewStyle authViewStyle) {
            this.LJIIIIZZ = authViewStyle;
            return this;
        }

        public final Builder showAgreementCheckbox(boolean z) {
            this.LJIIIZ = z;
            return this;
        }

        public final AuthViewProperty build(BdpAppContext bdpAppContext, int i, Integer num) {
            if (this.LJII != null) {
                bdpAppContext.getApplicationContext();
                if (this.LIZ == null) {
                    this.LIZ = bdpAppContext.getAppInfo().getAppName();
                }
                if (this.LIZJ == null) {
                    this.LIZJ = bdpAppContext.getAppInfo().getIcon();
                }
                DefaultValueConfig defaultValueConfig = ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeUIManager().getDefaultValueConfig();
                if (this.LIZIZ == null) {
                    this.LIZIZ = defaultValueConfig.authSubTitleText;
                }
                if (this.LIZLLL == null) {
                    this.LIZLLL = defaultValueConfig.allowText;
                }
                if (this.LJ == null) {
                    this.LJ = defaultValueConfig.cancelText;
                }
                if (this.LJFF == null) {
                    this.LJFF = defaultValueConfig.rememberChoiceText;
                }
                return new AuthViewProperty(i, this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ, num, this.LJIIIZ, this.LJIIJ, this.LJI);
            }
            throw new RuntimeException("required param permissionInfo is null");
        }
    }

    public static final class PrivacyPolicyConfig {
        public String appName;
        public String customerText;
        public String privacyPolicySuffix;

        public PrivacyPolicyConfig(String str, String str2, String str3) {
            this.appName = str;
            this.privacyPolicySuffix = str2;
            this.customerText = str3;
        }
    }

    public AuthViewProperty(int i, String str, String str2, String str3, String str4, String str5, String str6, List list, AuthViewStyle authViewStyle, Integer num, boolean z, boolean z2, PrivacyPolicyConfig privacyPolicyConfig) {
        this.authViewType = i;
        this.authTitleText = str;
        this.authSubTitleText = str2;
        this.appIconURL = str3;
        this.allowText = str4;
        this.cancelText = str5;
        this.rememberChoiceText = str6;
        this.permissionInfo = list;
        this.style = authViewStyle;
        this.permissionId = num;
        this.showAgreementCheckbox = z;
        this.remindCheck = z2;
        this.privacyPolicyConfig = privacyPolicyConfig;
    }
}

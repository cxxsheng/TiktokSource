package com.bytedance.android.monitorV2.hybridSetting.entity;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.common.utility.collection.CollectionUtils;
import java.util.Collections;
import java.util.List;

/* loaded from: classes26.dex */
public class HybridSettingInitConfig {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public IThirdConfig LJIIJJI;
    public List<String> LJIIL;
    public List<String> LJIILIIL;

    public static abstract class IThirdConfig {
        public boolean isThirdPartyUrl(String str) {
            return false;
        }
    }

    public String getAid() {
        return this.LIZ;
    }

    public String getChannel() {
        return this.LJI;
    }

    public String getHost() {
        return this.LIZIZ;
    }

    public String getVersionCode() {
        return this.LJII;
    }

    public final List<String> LIZ() {
        if (CollectionUtils.isEmpty(this.LJIIL)) {
            if (TextUtils.equals(getHost(), "https://mon-va.byteoversea.com")) {
                this.LJIIL = Collections.singletonList(new String(Base64.decode("aHR0cHM6Ly9tb24uaXNuc3Nkay5jb20vbW9uaXRvci9hcHBtb25pdG9yL3YyL3NldHRpbmdz", 0)));
            } else {
                this.LJIIL = Collections.singletonList(new String(Base64.decode("aHR0cHM6Ly9tb24uc25zc2RrLmNvbS9tb25pdG9yL2FwcG1vbml0b3IvdjIvc2V0dGluZ3M=", 0)));
            }
        }
        return this.LJIIL;
    }

    public final List<String> LIZIZ() {
        if (CollectionUtils.isEmpty(this.LJIILIIL)) {
            if (TextUtils.equals(getHost(), "https://mon-va.byteoversea.com")) {
                this.LJIILIIL = Collections.singletonList(new String(Base64.decode("aHR0cHM6Ly9tb24uaXNuc3Nkay5jb20vbW9uaXRvci9jb2xsZWN0Lw==", 0)));
            } else {
                this.LJIILIIL = Collections.singletonList(new String(Base64.decode("aHR0cHM6Ly9tb24uc25zc2RrLmNvbS9tb25pdG9yL2NvbGxlY3Qv", 0)));
            }
        }
        return this.LJIILIIL;
    }

    public static class Builder {
        public String LIZ;
        public String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public String LJ;
        public String LJFF;
        public String LJI;
        public String LJII;
        public String LJIIIIZZ;
        public IThirdConfig LJIIIZ;

        public HybridSettingInitConfig build() {
            String str = this.LIZIZ;
            if (str != null && !"".equals(str)) {
                HybridSettingInitConfig hybridSettingInitConfig = new HybridSettingInitConfig();
                hybridSettingInitConfig.LIZ = this.LIZ;
                hybridSettingInitConfig.LIZIZ = this.LIZIZ;
                hybridSettingInitConfig.LIZJ = "Android";
                hybridSettingInitConfig.LIZLLL = String.valueOf(Build.VERSION.RELEASE);
                hybridSettingInitConfig.LJ = this.LIZJ;
                hybridSettingInitConfig.LJFF = this.LIZLLL;
                hybridSettingInitConfig.LJI = this.LJ;
                hybridSettingInitConfig.LJII = this.LJFF;
                hybridSettingInitConfig.LJIIIIZZ = this.LJI;
                hybridSettingInitConfig.LJIIIZ = this.LJII;
                hybridSettingInitConfig.LJIIJ = this.LJIIIIZZ;
                hybridSettingInitConfig.LJIIL = null;
                hybridSettingInitConfig.LJIILIIL = null;
                hybridSettingInitConfig.LJIIJJI = this.LJIIIZ;
                return hybridSettingInitConfig;
            }
            throw new RuntimeException("host is undefined");
        }

        public Builder setAid(String str) {
            this.LIZ = str;
            return this;
        }

        public Builder setChannel(String str) {
            this.LJ = str;
            return this;
        }

        public Builder setDeviceId(String str) {
            this.LIZLLL = str;
            return this;
        }

        public Builder setHost(String str) {
            this.LIZIZ = str;
            return this;
        }

        public Builder setInstallId(String str) {
            this.LIZJ = str;
            return this;
        }

        public Builder setLanguage(String str) {
            this.LJIIIIZZ = str;
            return this;
        }

        public Builder setRegion(String str) {
            this.LJII = str;
            return this;
        }

        public Builder setUpdateVersionCode(String str) {
            this.LJI = str;
            return this;
        }

        public Builder setVersionCode(String str) {
            this.LJFF = str;
            return this;
        }
    }
}

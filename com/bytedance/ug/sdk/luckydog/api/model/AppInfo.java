package com.bytedance.ug.sdk.luckydog.api.model;

import java.util.List;

/* loaded from: classes37.dex */
public final class AppInfo {
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public Long LIZLLL = -1L;
    public Long LJ = -1L;
    public String LJFF = "";
    public List<String> LJI;

    public static final class Builder {
        public final AppInfo LIZ = new AppInfo();

        public final AppInfo build() {
            return this.LIZ;
        }

        public final Builder setAid(String str) {
            this.LIZ.LJFF = str;
            return this;
        }

        public final Builder setAppName(String str) {
            this.LIZ.LIZ = str;
            return this;
        }

        public final Builder setAppSchemes(List<String> list) {
            this.LIZ.LJI = list;
            return this;
        }

        public final Builder setChannel(String str) {
            this.LIZ.LIZIZ = str;
            return this;
        }

        public final Builder setUpdateVersionCode(Long l) {
            this.LIZ.LJ = l;
            return this;
        }

        public final Builder setUpdateVersionName(String str) {
            this.LIZ.getClass();
            return this;
        }

        public final Builder setVersionCode(Long l) {
            this.LIZ.LIZLLL = l;
            return this;
        }

        public final Builder setVersionName(String str) {
            this.LIZ.LIZJ = str;
            return this;
        }
    }

    public final String getAid() {
        return this.LJFF;
    }

    public final String getAppName() {
        return this.LIZ;
    }

    public final List<String> getAppSchemes() {
        return this.LJI;
    }

    public final String getChannel() {
        return this.LIZIZ;
    }

    public final Long getUpdateVersionCode() {
        return this.LJ;
    }

    public final Long getVersionCode() {
        return this.LIZLLL;
    }

    public final String getVersionName() {
        return this.LIZJ;
    }
}

package com.bytedance.bdp.appbase.service.protocol.shortcut.entity;

/* loaded from: classes3.dex */
public class ShortcutEntity {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public String getIcon() {
        return this.LIZJ;
    }

    public String getId() {
        return this.LIZ;
    }

    public String getLabel() {
        return this.LIZIZ;
    }

    public String getLaunchClassName() {
        return this.LIZLLL;
    }

    public String getLaunchScheme() {
        return this.LJ;
    }

    public static class Builder {
        public String LIZ;
        public String LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public String LJ;

        public ShortcutEntity build() {
            return new ShortcutEntity(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
        }

        public Builder setIcon(String str) {
            this.LIZJ = str;
            return this;
        }

        public Builder setId(String str) {
            this.LIZ = str;
            return this;
        }

        public Builder setLabel(String str) {
            this.LIZIZ = str;
            return this;
        }

        public Builder setLaunchClassName(String str) {
            this.LIZLLL = str;
            return this;
        }

        public Builder setLaunchScheme(String str) {
            this.LJ = str;
            return this;
        }
    }

    public ShortcutEntity(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}

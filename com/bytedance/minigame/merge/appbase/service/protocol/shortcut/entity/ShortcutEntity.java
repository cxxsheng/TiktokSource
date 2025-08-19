package com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity;

/* loaded from: classes3.dex */
public class ShortcutEntity {
    public String icon;
    public String id;
    public String label;
    public String launchClassName;
    public String launchScheme;

    public String getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.id;
    }

    public String getLabel() {
        return this.label;
    }

    public String getLaunchClassName() {
        return this.launchClassName;
    }

    public String getLaunchScheme() {
        return this.launchScheme;
    }

    public static class Builder {
        public String icon;
        public String id;
        public String label;
        public String launchClassName;
        public String launchScheme;

        public ShortcutEntity build() {
            return new ShortcutEntity(this.id, this.label, this.icon, this.launchClassName, this.launchScheme);
        }

        public Builder setIcon(String str) {
            this.icon = str;
            return this;
        }

        public Builder setId(String str) {
            this.id = str;
            return this;
        }

        public Builder setLabel(String str) {
            this.label = str;
            return this;
        }

        public Builder setLaunchClassName(String str) {
            this.launchClassName = str;
            return this;
        }

        public Builder setLaunchScheme(String str) {
            this.launchScheme = str;
            return this;
        }
    }

    public ShortcutEntity(String str, String str2, String str3, String str4, String str5) {
        this.id = str;
        this.label = str2;
        this.icon = str3;
        this.launchClassName = str4;
        this.launchScheme = str5;
    }
}

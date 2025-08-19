package com.bytedance.bdp.serviceapi.defaults.ui.model;

/* loaded from: classes4.dex */
public class BdpTimePickerConfig {
    public int currentHour;
    public int currentMinute;
    public int endHour;
    public int endMinute;
    public String params;
    public int startHour;
    public int startMinute;

    public BdpTimePickerConfig() {
    }

    public static class Builder {
        public int currentHour;
        public int currentMinute;
        public int endHour;
        public int endMinute;
        public String params;
        public int startHour;
        public int startMinute;

        public BdpTimePickerConfig build() {
            BdpTimePickerConfig bdpTimePickerConfig = new BdpTimePickerConfig();
            bdpTimePickerConfig.params = this.params;
            bdpTimePickerConfig.startHour = this.startHour;
            bdpTimePickerConfig.startMinute = this.startMinute;
            bdpTimePickerConfig.endHour = this.endHour;
            bdpTimePickerConfig.endMinute = this.endMinute;
            bdpTimePickerConfig.currentHour = this.currentHour;
            bdpTimePickerConfig.currentMinute = this.currentMinute;
            return bdpTimePickerConfig;
        }

        public Builder setCurrentHour(int i) {
            this.currentHour = i;
            return this;
        }

        public Builder setCurrentMinute(int i) {
            this.currentMinute = i;
            return this;
        }

        public Builder setEndHour(int i) {
            this.endHour = i;
            return this;
        }

        public Builder setEndMinute(int i) {
            this.endMinute = i;
            return this;
        }

        public Builder setParams(String str) {
            this.params = str;
            return this;
        }

        public Builder setStartHour(int i) {
            this.startHour = i;
            return this;
        }

        public Builder setStartMinute(int i) {
            this.startMinute = i;
            return this;
        }
    }
}

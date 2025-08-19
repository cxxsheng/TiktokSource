package com.xiaomi.mipush.sdk;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.service.module.PushChannelRegion;

/* loaded from: classes3.dex */
public class PushConfiguration {
    public boolean mGeoEnable;
    public boolean mOpenCOSPush;
    public boolean mOpenFCMPush;
    public boolean mOpenFTOSPush;
    public boolean mOpenHmsPush;
    public PushChannelRegion mRegion;

    public boolean getOpenCOSPush() {
        return this.mOpenCOSPush;
    }

    public boolean getOpenFCMPush() {
        return this.mOpenFCMPush;
    }

    public boolean getOpenFTOSPush() {
        return this.mOpenFTOSPush;
    }

    public boolean getOpenHmsPush() {
        return this.mOpenHmsPush;
    }

    public PushChannelRegion getRegion() {
        return this.mRegion;
    }

    public static class PushConfigurationBuilder {
        public boolean mGeoEnable;
        public boolean mOpenCOSPush;
        public boolean mOpenFCMPush;
        public boolean mOpenFTOSPush;
        public boolean mOpenHmsPush;
        public PushChannelRegion mRegion;

        public PushConfiguration build() {
            return new PushConfiguration(this);
        }

        public PushConfigurationBuilder openCOSPush(boolean z) {
            this.mOpenCOSPush = z;
            return this;
        }

        public PushConfigurationBuilder openFCMPush(boolean z) {
            this.mOpenFCMPush = z;
            return this;
        }

        public PushConfigurationBuilder openFTOSPush(boolean z) {
            this.mOpenFTOSPush = z;
            return this;
        }

        public PushConfigurationBuilder openHmsPush(boolean z) {
            this.mOpenHmsPush = z;
            return this;
        }

        public PushConfigurationBuilder region(PushChannelRegion pushChannelRegion) {
            this.mRegion = pushChannelRegion;
            return this;
        }
    }

    public PushConfiguration() {
        this.mRegion = PushChannelRegion.China;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("PushConfiguration{Region:");
        PushChannelRegion pushChannelRegion = this.mRegion;
        if (pushChannelRegion == null) {
            stringBuffer.append("null");
        } else {
            stringBuffer.append(pushChannelRegion.name());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(",mOpenHmsPush:");
        sb.append(this.mOpenHmsPush);
        stringBuffer.append(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(",mOpenFCMPush:");
        sb2.append(this.mOpenFCMPush);
        stringBuffer.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(",mOpenCOSPush:");
        sb3.append(this.mOpenCOSPush);
        stringBuffer.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(",mOpenFTOSPush:");
        sb4.append(this.mOpenFTOSPush);
        stringBuffer.append(StringBuilderCache.release(sb4));
        stringBuffer.append('}');
        return stringBuffer.toString();
    }

    public void setOpenCOSPush(boolean z) {
        this.mOpenCOSPush = z;
    }

    public void setOpenFCMPush(boolean z) {
        this.mOpenFCMPush = z;
    }

    public void setOpenFTOSPush(boolean z) {
        this.mOpenFTOSPush = z;
    }

    public void setOpenHmsPush(boolean z) {
        this.mOpenHmsPush = z;
    }

    public void setRegion(PushChannelRegion pushChannelRegion) {
        this.mRegion = pushChannelRegion;
    }

    public PushConfiguration(PushConfigurationBuilder pushConfigurationBuilder) {
        PushChannelRegion pushChannelRegion = pushConfigurationBuilder.mRegion;
        this.mRegion = pushChannelRegion == null ? PushChannelRegion.China : pushChannelRegion;
        this.mOpenHmsPush = pushConfigurationBuilder.mOpenHmsPush;
        this.mOpenFCMPush = pushConfigurationBuilder.mOpenFCMPush;
        this.mOpenCOSPush = pushConfigurationBuilder.mOpenCOSPush;
        this.mOpenFTOSPush = pushConfigurationBuilder.mOpenFTOSPush;
    }
}

package com.bytedance.aweme.smart_client_api;

import com.bytedance.pitaya.api.bean.PTYCleanStrategy;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartClientDeviceConfig {
    public final PTYCleanStrategy cleanStrategy;
    public final String mAppID;
    public final String mAppName;
    public final String mAppVersion;
    public final String mChannel;
    public final String mDevice;
    public final String mDeviceID;
    public final String mOSVersion;

    private Object[] getObjects() {
        return new Object[]{this.mAppID, this.mAppName, this.mOSVersion, this.mDevice, this.mAppVersion, this.mChannel, this.mDeviceID, this.cleanStrategy};
    }

    public final SmartClientDeviceConfig copy(String mAppID, String mAppName, String mOSVersion, String mDevice, String mAppVersion, String mChannel, String mDeviceID, PTYCleanStrategy cleanStrategy) {
        Intrinsics.checkNotNullParameter(mAppID, "mAppID");
        Intrinsics.checkNotNullParameter(mAppName, "mAppName");
        Intrinsics.checkNotNullParameter(mOSVersion, "mOSVersion");
        Intrinsics.checkNotNullParameter(mDevice, "mDevice");
        Intrinsics.checkNotNullParameter(mAppVersion, "mAppVersion");
        Intrinsics.checkNotNullParameter(mChannel, "mChannel");
        Intrinsics.checkNotNullParameter(mDeviceID, "mDeviceID");
        Intrinsics.checkNotNullParameter(cleanStrategy, "cleanStrategy");
        return new SmartClientDeviceConfig(mAppID, mAppName, mOSVersion, mDevice, mAppVersion, mChannel, mDeviceID, cleanStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SmartClientDeviceConfig) {
            return CheckNpe.checkEqual(((SmartClientDeviceConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SmartClientDeviceConfig:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final PTYCleanStrategy getCleanStrategy() {
        return this.cleanStrategy;
    }

    public final String getMAppID() {
        return this.mAppID;
    }

    public final String getMAppName() {
        return this.mAppName;
    }

    public final String getMAppVersion() {
        return this.mAppVersion;
    }

    public final String getMChannel() {
        return this.mChannel;
    }

    public final String getMDevice() {
        return this.mDevice;
    }

    public final String getMDeviceID() {
        return this.mDeviceID;
    }

    public final String getMOSVersion() {
        return this.mOSVersion;
    }

    public SmartClientDeviceConfig(String mAppID, String mAppName, String mOSVersion, String mDevice, String mAppVersion, String mChannel, String mDeviceID, PTYCleanStrategy cleanStrategy) {
        Intrinsics.checkNotNullParameter(mAppID, "mAppID");
        Intrinsics.checkNotNullParameter(mAppName, "mAppName");
        Intrinsics.checkNotNullParameter(mOSVersion, "mOSVersion");
        Intrinsics.checkNotNullParameter(mDevice, "mDevice");
        Intrinsics.checkNotNullParameter(mAppVersion, "mAppVersion");
        Intrinsics.checkNotNullParameter(mChannel, "mChannel");
        Intrinsics.checkNotNullParameter(mDeviceID, "mDeviceID");
        Intrinsics.checkNotNullParameter(cleanStrategy, "cleanStrategy");
        this.mAppID = mAppID;
        this.mAppName = mAppName;
        this.mOSVersion = mOSVersion;
        this.mDevice = mDevice;
        this.mAppVersion = mAppVersion;
        this.mChannel = mChannel;
        this.mDeviceID = mDeviceID;
        this.cleanStrategy = cleanStrategy;
    }
}

package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DialogCompactConfig {

    @SerializedName("device_list")
    public final List<DeviceConfigWrapper> deviceList;

    @SerializedName("height_check")
    public final boolean heightCheck;

    public final DialogCompactConfig copy(List<DeviceConfigWrapper> list, boolean z) {
        return new DialogCompactConfig(list, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DialogCompactConfig)) {
            return false;
        }
        DialogCompactConfig dialogCompactConfig = (DialogCompactConfig) obj;
        return Intrinsics.areEqual(this.deviceList, dialogCompactConfig.deviceList) && this.heightCheck == dialogCompactConfig.heightCheck;
    }

    public int hashCode() {
        List<DeviceConfigWrapper> list = this.deviceList;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.heightCheck ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogCompactConfig(deviceList=");
        sb.append(this.deviceList);
        sb.append(", heightCheck=");
        sb.append(this.heightCheck);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<DeviceConfigWrapper> getDeviceList() {
        return this.deviceList;
    }

    public final boolean getHeightCheck() {
        return this.heightCheck;
    }

    public DialogCompactConfig() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceConfigWrapper("PBEM00", "oppo", 29));
        arrayList.add(new DeviceConfigWrapper("V2057A", "vivo", 29));
        arrayList.add(new DeviceConfigWrapper("SEA-AL10", "huawei", 29));
        arrayList.add(new DeviceConfigWrapper("SHARK KLE-A0", "blackshark", 29));
        arrayList.add(new DeviceConfigWrapper("PDBM00", "oppo", 29));
        arrayList.add(new DeviceConfigWrapper("V2002A", "vivo", 29));
        arrayList.add(new DeviceConfigWrapper("X20A", "vivo", 29));
        arrayList.add(new DeviceConfigWrapper("DUK-AL20", "huawei", 29));
        this(arrayList, true);
    }

    public DialogCompactConfig(List<DeviceConfigWrapper> list, boolean z) {
        this.deviceList = list;
        this.heightCheck = z;
    }
}

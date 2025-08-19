package com.ss.android.ugc.aweme.hamlet.impl.cache;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SCApkInfo {

    @SerializedName("apk_md5")
    public final String apkMd5;

    @SerializedName("apk_version")
    public final String apkVersion;

    private Object[] getObjects() {
        return new Object[]{this.apkVersion, this.apkMd5};
    }

    public final SCApkInfo copy(String apkVersion, String apkMd5) {
        Intrinsics.checkNotNullParameter(apkVersion, "apkVersion");
        Intrinsics.checkNotNullParameter(apkMd5, "apkMd5");
        return new SCApkInfo(apkVersion, apkMd5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SCApkInfo) {
            return CheckNpe.checkEqual(((SCApkInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SCApkInfo:%s,%s", getObjects());
    }

    public final String getApkMd5() {
        return this.apkMd5;
    }

    public final String getApkVersion() {
        return this.apkVersion;
    }

    public SCApkInfo(String apkVersion, String apkMd5) {
        Intrinsics.checkNotNullParameter(apkVersion, "apkVersion");
        Intrinsics.checkNotNullParameter(apkMd5, "apkMd5");
        this.apkVersion = apkVersion;
        this.apkMd5 = apkMd5;
    }
}

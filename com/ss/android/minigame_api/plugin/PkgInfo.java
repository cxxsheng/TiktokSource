package com.ss.android.minigame_api.plugin;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PkgInfo {
    public String appId;
    public boolean isInstalled;
    public String name;
    public String version;
    public long versionCode;

    private Object[] getObjects() {
        return new Object[]{this.appId, this.name, Boolean.valueOf(this.isInstalled), this.version, Long.valueOf(this.versionCode)};
    }

    public final PkgInfo copy(String appId, String name, boolean z, String version, long j) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        return new PkgInfo(appId, name, z, version, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PkgInfo) {
            return CheckNpe.checkEqual(((PkgInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PkgInfo:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getVersion() {
        return this.version;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    public final boolean isInstalled() {
        return this.isInstalled;
    }

    public PkgInfo() {
        this("", "", false, "", 0L);
    }

    public final void setInstalled(boolean z) {
        this.isInstalled = z;
    }

    public final void setVersionCode(long j) {
        this.versionCode = j;
    }

    public final void setAppId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appId = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public PkgInfo(String appId, String name, boolean z, String version, long j) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        this.appId = appId;
        this.name = name;
        this.isInstalled = z;
        this.version = version;
        this.versionCode = j;
    }
}

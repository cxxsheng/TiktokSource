package com.bytedance.ies.bullet.service.base.settings;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AppInfo {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppInfo) {
            return CheckNpe.checkEqual(((AppInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public final String getAppId() {
        return this.LIZ;
    }

    public final String getChannel() {
        return this.LJ;
    }

    public final String getDid() {
        return this.LIZLLL;
    }

    public final String getInstallId() {
        return this.LIZJ;
    }

    public AppInfo(String appId, String appVersion, String installId, String did, String channel) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(installId, "installId");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ = appId;
        this.LIZIZ = appVersion;
        this.LIZJ = installId;
        this.LIZLLL = did;
        this.LJ = channel;
    }
}

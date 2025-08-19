package com.relax.runtime.gen;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GlobalState {
    public double devicePixelRatio;
    public double fontScale;
    public boolean nightMode;
    public String platform;
    public String relaxVersion;
    public double screenHeight;
    public double screenWidth;
    public double viewportHeight;
    public double viewportWidth;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.screenWidth), Double.valueOf(this.screenHeight), Double.valueOf(this.viewportWidth), Double.valueOf(this.viewportHeight), Double.valueOf(this.devicePixelRatio), Double.valueOf(this.fontScale), Boolean.valueOf(this.nightMode), this.platform, this.relaxVersion};
    }

    public final GlobalState copy(double d, double d2, double d3, double d4, double d5, double d6, boolean z, String platform, String relaxVersion) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(relaxVersion, "relaxVersion");
        return new GlobalState(d, d2, d3, d4, d5, d6, z, platform, relaxVersion);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GlobalState) {
            return CheckNpe.checkEqual(((GlobalState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GlobalState:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final double getDevicePixelRatio() {
        return this.devicePixelRatio;
    }

    public final double getFontScale() {
        return this.fontScale;
    }

    public final boolean getNightMode() {
        return this.nightMode;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getRelaxVersion() {
        return this.relaxVersion;
    }

    public final double getScreenHeight() {
        return this.screenHeight;
    }

    public final double getScreenWidth() {
        return this.screenWidth;
    }

    public final double getViewportHeight() {
        return this.viewportHeight;
    }

    public final double getViewportWidth() {
        return this.viewportWidth;
    }

    public final void setDevicePixelRatio(double d) {
        this.devicePixelRatio = d;
    }

    public final void setFontScale(double d) {
        this.fontScale = d;
    }

    public final void setNightMode(boolean z) {
        this.nightMode = z;
    }

    public final void setScreenHeight(double d) {
        this.screenHeight = d;
    }

    public final void setScreenWidth(double d) {
        this.screenWidth = d;
    }

    public final void setViewportHeight(double d) {
        this.viewportHeight = d;
    }

    public final void setViewportWidth(double d) {
        this.viewportWidth = d;
    }

    public final void setPlatform(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.platform = str;
    }

    public final void setRelaxVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.relaxVersion = str;
    }

    public GlobalState(double d, double d2, double d3, double d4, double d5, double d6, boolean z, String platform, String relaxVersion) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(relaxVersion, "relaxVersion");
        this.screenWidth = d;
        this.screenHeight = d2;
        this.viewportWidth = d3;
        this.viewportHeight = d4;
        this.devicePixelRatio = d5;
        this.fontScale = d6;
        this.nightMode = z;
        this.platform = platform;
        this.relaxVersion = relaxVersion;
    }
}

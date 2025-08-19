package com.bytedance.minigame.merge.appbase.service.protocol.device;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class RealtimeDeviceInfo {
    public abstract int getBattery();

    public abstract String getDeviceId();

    public abstract DeviceScore getDeviceScore();

    public abstract String getLanguage();

    public abstract ScreenInfo getScreenInfo();

    public abstract int getWifiSignal();

    public static final class DeviceScore {
        public static final Companion Companion = new Companion();
        public final double cpu;
        public final double gpu;
        public final double memory;
        public final double overall;

        public static final class Companion {
        }

        private Object[] getObjects() {
            return new Object[]{Double.valueOf(this.cpu), Double.valueOf(this.gpu), Double.valueOf(this.memory), Double.valueOf(this.overall)};
        }

        public final DeviceScore copy(double d, double d2, double d3, double d4) {
            return new DeviceScore(d, d2, d3, d4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DeviceScore) {
                return CheckNpe.checkEqual(((DeviceScore) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("RealtimeDeviceInfo$DeviceScore:%s,%s,%s,%s", getObjects());
        }

        public final double getCpu() {
            return this.cpu;
        }

        public final double getGpu() {
            return this.gpu;
        }

        public final double getMemory() {
            return this.memory;
        }

        public final double getOverall() {
            return this.overall;
        }

        public DeviceScore(double d, double d2, double d3, double d4) {
            this.cpu = d;
            this.gpu = d2;
            this.memory = d3;
            this.overall = d4;
        }
    }

    public static final class ScreenInfo {
        public final float fontSizeSetting;
        public final float pixelRatio;
        public final ViewSafeArea safeArea;
        public final int screenHeight;
        public final int screenWidth;
        public final int statusBarHeight;
        public final int windowHeight;
        public final int windowWidth;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.screenWidth), Integer.valueOf(this.screenHeight), Integer.valueOf(this.windowWidth), Integer.valueOf(this.windowHeight), Integer.valueOf(this.statusBarHeight), this.safeArea, Float.valueOf(this.pixelRatio), Float.valueOf(this.fontSizeSetting)};
        }

        public final ScreenInfo copy(int i, int i2, int i3, int i4, int i5, ViewSafeArea safeArea, float f, float f2) {
            Intrinsics.checkNotNullParameter(safeArea, "safeArea");
            return new ScreenInfo(i, i2, i3, i4, i5, safeArea, f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ScreenInfo) {
                return CheckNpe.checkEqual(((ScreenInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("RealtimeDeviceInfo$ScreenInfo:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final float getFontSizeSetting() {
            return this.fontSizeSetting;
        }

        public final float getPixelRatio() {
            return this.pixelRatio;
        }

        public final ViewSafeArea getSafeArea() {
            return this.safeArea;
        }

        public final int getScreenHeight() {
            return this.screenHeight;
        }

        public final int getScreenWidth() {
            return this.screenWidth;
        }

        public final int getStatusBarHeight() {
            return this.statusBarHeight;
        }

        public final int getWindowHeight() {
            return this.windowHeight;
        }

        public final int getWindowWidth() {
            return this.windowWidth;
        }

        public ScreenInfo(int i, int i2, int i3, int i4, int i5, ViewSafeArea safeArea, float f, float f2) {
            Intrinsics.checkNotNullParameter(safeArea, "safeArea");
            this.screenWidth = i;
            this.screenHeight = i2;
            this.windowWidth = i3;
            this.windowHeight = i4;
            this.statusBarHeight = i5;
            this.safeArea = safeArea;
            this.pixelRatio = f;
            this.fontSizeSetting = f2;
        }
    }

    public static final class ViewSafeArea {
        public final int bottom;
        public final int height;
        public final int left;
        public final int right;
        public final int top;
        public final int width;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.left), Integer.valueOf(this.right), Integer.valueOf(this.top), Integer.valueOf(this.bottom), Integer.valueOf(this.width), Integer.valueOf(this.height)};
        }

        public final ViewSafeArea copy(int i, int i2, int i3, int i4, int i5, int i6) {
            return new ViewSafeArea(i, i2, i3, i4, i5, i6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ViewSafeArea) {
                return CheckNpe.checkEqual(((ViewSafeArea) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("RealtimeDeviceInfo$ViewSafeArea:%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getTop() {
            return this.top;
        }

        public final int getWidth() {
            return this.width;
        }

        public ViewSafeArea(int i, int i2, int i3, int i4, int i5, int i6) {
            this.left = i;
            this.right = i2;
            this.top = i3;
            this.bottom = i4;
            this.width = i5;
            this.height = i6;
        }
    }
}

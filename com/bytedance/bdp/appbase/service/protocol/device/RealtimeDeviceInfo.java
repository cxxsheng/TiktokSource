package com.bytedance.bdp.appbase.service.protocol.device;

import X.C1C2X;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class RealtimeDeviceInfo {
    public abstract int getBattery();

    public abstract String getDeviceId();

    public abstract DeviceScore getDeviceScore();

    public abstract String getLanguage();

    public abstract ScreenInfo getScreenInfo();

    public abstract int getWifiSignal();

    public static final class DeviceScore {
        public static final C1C2X Companion = new Object() { // from class: X.1C2X
        };
        public final double LIZ;
        public final double LIZIZ;
        public final double LIZJ;
        public final double LIZLLL;

        public final Object[] LIZ() {
            return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL)};
        }

        public final DeviceScore copy(double d, double d2, double d3, double d4) {
            return new DeviceScore(d, d2, d3, d4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DeviceScore) {
                return CheckNpe.checkEqual(((DeviceScore) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("RealtimeDeviceInfo$DeviceScore:%s,%s,%s,%s", LIZ());
        }

        public final double getCpu() {
            return this.LIZ;
        }

        public final double getGpu() {
            return this.LIZIZ;
        }

        public final double getMemory() {
            return this.LIZJ;
        }

        public final double getOverall() {
            return this.LIZLLL;
        }

        public DeviceScore(double d, double d2, double d3, double d4) {
            this.LIZ = d;
            this.LIZIZ = d2;
            this.LIZJ = d3;
            this.LIZLLL = d4;
        }
    }

    public static final class ScreenInfo {
        public final int LIZ;
        public final int LIZIZ;
        public final int LIZJ;
        public final int LIZLLL;
        public final int LJ;
        public final ViewSafeArea LJFF;
        public final float LJI;
        public final float LJII;
        public final int LJIIIIZZ;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, Float.valueOf(this.LJI), Float.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ)};
        }

        public final ScreenInfo copy(int i, int i2, int i3, int i4, int i5, ViewSafeArea safeArea, float f, float f2, int i6) {
            Intrinsics.checkNotNullParameter(safeArea, "safeArea");
            return new ScreenInfo(i, i2, i3, i4, i5, safeArea, f, f2, i6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ScreenInfo) {
                return CheckNpe.checkEqual(((ScreenInfo) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("RealtimeDeviceInfo$ScreenInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
        }

        public final float getFontSizeSetting() {
            return this.LJII;
        }

        public final int getFullScreenWindowHeight() {
            return this.LJIIIIZZ;
        }

        public final float getPixelRatio() {
            return this.LJI;
        }

        public final ViewSafeArea getSafeArea() {
            return this.LJFF;
        }

        public final int getScreenHeight() {
            return this.LIZIZ;
        }

        public final int getScreenWidth() {
            return this.LIZ;
        }

        public final int getStatusBarHeight() {
            return this.LJ;
        }

        public final int getWindowHeight() {
            return this.LIZLLL;
        }

        public final int getWindowWidth() {
            return this.LIZJ;
        }

        public ScreenInfo(int i, int i2, int i3, int i4, int i5, ViewSafeArea safeArea, float f, float f2, int i6) {
            Intrinsics.checkNotNullParameter(safeArea, "safeArea");
            this.LIZ = i;
            this.LIZIZ = i2;
            this.LIZJ = i3;
            this.LIZLLL = i4;
            this.LJ = i5;
            this.LJFF = safeArea;
            this.LJI = f;
            this.LJII = f2;
            this.LJIIIIZZ = i6;
        }
    }

    public static final class ViewSafeArea {
        public final int LIZ;
        public final int LIZIZ;
        public final int LIZJ;
        public final int LIZLLL;
        public final int LJ;
        public final int LJFF;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
        }

        public final ViewSafeArea copy(int i, int i2, int i3, int i4, int i5, int i6) {
            return new ViewSafeArea(i, i2, i3, i4, i5, i6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ViewSafeArea) {
                return CheckNpe.checkEqual(((ViewSafeArea) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("RealtimeDeviceInfo$ViewSafeArea:%s,%s,%s,%s,%s,%s", LIZ());
        }

        public final int getBottom() {
            return this.LIZLLL;
        }

        public final int getHeight() {
            return this.LJFF;
        }

        public final int getLeft() {
            return this.LIZ;
        }

        public final int getRight() {
            return this.LIZIZ;
        }

        public final int getTop() {
            return this.LIZJ;
        }

        public final int getWidth() {
            return this.LJ;
        }

        public ViewSafeArea(int i, int i2, int i3, int i4, int i5, int i6) {
            this.LIZ = i;
            this.LIZIZ = i2;
            this.LIZJ = i3;
            this.LIZLLL = i4;
            this.LJ = i5;
            this.LJFF = i6;
        }
    }
}

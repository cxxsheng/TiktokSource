package com.ss.android.ugc.aweme.live.alphaplayer.model;

import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;

/* loaded from: classes48.dex */
public final class Rect {
    public static final Companion Companion = new Companion();
    public static final Rect zero = new Rect(0.0f, 0.0f, 0.0f, 0.0f);
    public final float height;
    public final float radio;
    public final float width;
    public final float x;
    public final float y;

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[Axis.values().length];
            $EnumSwitchMapping$0 = iArr;
            Axis axis = Axis.X;
            iArr[axis.ordinal()] = 1;
            Axis axis2 = Axis.Y;
            iArr[axis2.ordinal()] = 2;
            Axis axis3 = Axis.Longer;
            iArr[axis3.ordinal()] = 3;
            Axis axis4 = Axis.Shorter;
            iArr[axis4.ordinal()] = 4;
            int[] iArr2 = new int[Align.values().length];
            $EnumSwitchMapping$1 = iArr2;
            Align align = Align.Start;
            iArr2[align.ordinal()] = 1;
            Align align2 = Align.End;
            iArr2[align2.ordinal()] = 2;
            Align align3 = Align.Center;
            iArr2[align3.ordinal()] = 3;
            int[] iArr3 = new int[Align.values().length];
            $EnumSwitchMapping$2 = iArr3;
            iArr3[align.ordinal()] = 1;
            iArr3[align2.ordinal()] = 2;
            iArr3[align3.ordinal()] = 3;
            int[] iArr4 = new int[Axis.values().length];
            $EnumSwitchMapping$3 = iArr4;
            iArr4[axis.ordinal()] = 1;
            iArr4[axis2.ordinal()] = 2;
            iArr4[axis3.ordinal()] = 3;
            iArr4[axis4.ordinal()] = 4;
        }
    }

    @JvmStatic
    public static final Rect from(DataSource.Area area, boolean z) {
        return Companion.from(area, z);
    }

    @JvmStatic
    public static final Rect from(float[] fArr) {
        return Companion.from(fArr);
    }

    @JvmStatic
    public static final Rect from(int[] iArr) {
        return Companion.from(iArr);
    }

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.x), Float.valueOf(this.y), Float.valueOf(this.width), Float.valueOf(this.height)};
    }

    @JvmStatic
    public static final Rect wh(float f, float f2) {
        return Companion.wh(f, f2);
    }

    public final Rect copy(float f, float f2, float f3, float f4) {
        return new Rect(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Rect) {
            return CheckNpe.checkEqual(((Rect) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Rect:%s,%s,%s,%s", getObjects());
    }

    public static final class Companion {
        public final Rect getZero() {
            return Rect.zero;
        }

        @JvmStatic
        public final Rect from(DataSource.Area area) {
            return from(area, false);
        }

        @JvmStatic
        public final Rect from(float[] fArr) {
            return new Rect(fArr[0], fArr[1], fArr[2], fArr[3]);
        }

        @JvmStatic
        public final Rect from(int[] iArr) {
            return new Rect(iArr[0], iArr[1], iArr[2], iArr[3]);
        }

        @JvmStatic
        public final Rect wh(float f, float f2) {
            return new Rect(0.0f, 0.0f, f, f2);
        }

        @JvmStatic
        public final Rect from(DataSource.Area area, boolean z) {
            float f;
            float f2;
            float f3;
            float f4 = area.left;
            if (!z) {
                f = area.top;
            } else {
                f = area.bottom;
            }
            float f5 = area.right - f4;
            if (!z) {
                f2 = area.bottom;
                f3 = area.top;
            } else {
                f2 = area.top;
                f3 = area.bottom;
            }
            return new Rect(f4, f, f5, f2 - f3);
        }
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getRadio() {
        return this.radio;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final DataSource.Area toArea() {
        float f = this.x;
        float f2 = this.y;
        return new DataSource.Area(f, f2, this.width + f, this.height + f2);
    }

    public final Rect toGL() {
        float f = 2;
        float f2 = (this.x - 0.5f) * f;
        float f3 = this.y;
        float f4 = this.height;
        return new Rect(f2, (-((f3 + f4) - 0.5f)) * f, this.width * f, f4 * f);
    }

    public final Rect scaled(float f) {
        return scaled(f, f);
    }

    @JvmStatic
    public static final Rect from(DataSource.Area area) {
        return Companion.from(area, false);
    }

    private final Axis longerAxis(Rect rect) {
        if (rect.radio < this.radio) {
            return Axis.X;
        }
        return Axis.Y;
    }

    private final Axis shorterAxis(Rect rect) {
        if (rect.radio >= this.radio) {
            return Axis.X;
        }
        return Axis.Y;
    }

    public final Rect normalized(float[] fArr) {
        float f = this.x;
        float f2 = fArr[0];
        float f3 = this.y;
        float f4 = fArr[1];
        return new Rect(f / f2, f3 / f4, this.width / f2, this.height / f4);
    }

    public final Rect moved(float f, float f2) {
        return new Rect(this.x + f, this.y + f2, this.width, this.height);
    }

    public final Rect scaled(float f, float f2) {
        return new Rect(this.x, this.y, this.width * f, this.height * f2);
    }

    public final Rect normalized(float f, float f2) {
        return new Rect(this.x / f, this.y / f2, this.width / f, this.height / f2);
    }

    public final Rect fitted(Rect rect, Axis axis) {
        int i = WhenMappings.$EnumSwitchMapping$0[axis.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return fitted(rect, shorterAxis(rect));
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return fitted(rect, longerAxis(rect));
            }
            return scaled(rect.height / this.height).aligned(rect, axis, Align.Start);
        }
        return scaled(rect.width / this.width).aligned(rect, axis, Align.Start);
    }

    public final Rect aligned(Rect rect, Axis axis, Align align) {
        int i = WhenMappings.$EnumSwitchMapping$3[axis.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return aligned(rect, shorterAxis(rect), align);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return aligned(rect, longerAxis(rect), align);
            }
            int i2 = WhenMappings.$EnumSwitchMapping$2[align.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        return moved(0.0f, (-this.y) + rect.y + ((rect.height - this.height) / 2));
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return moved(0.0f, (-this.y) + rect.y + (rect.height - this.height));
            }
            return moved(0.0f, (-this.y) + rect.y);
        }
        int i3 = WhenMappings.$EnumSwitchMapping$1[align.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    return moved((-this.x) + rect.x + ((rect.width - this.width) / 2), 0.0f);
                }
                throw new NoWhenBranchMatchedException();
            }
            return moved((-this.x) + rect.x + (rect.width - this.width), 0.0f);
        }
        return moved((-this.x) + rect.x, 0.0f);
    }

    public Rect(float f, float f2, float f3, float f4) {
        this.x = f;
        this.y = f2;
        this.width = f3;
        this.height = f4;
        this.radio = f3 / f4;
    }

    public final Rect clipped(float f, float f2, float f3, float f4) {
        float f5 = this.x;
        float f6 = this.width;
        float f7 = this.y;
        float f8 = this.height;
        float f9 = 1;
        return new Rect(f5 + (f6 * f), f7 + (f8 * f3), f6 * ((f9 - f) - f2), f8 * ((f9 - f3) - f4));
    }
}

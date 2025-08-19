package com.ss.android.ugc.aweme.feed.experiment;

import X.C02TQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@ABKey("feed_vertical_colouring_ab")
/* loaded from: classes5.dex */
public final class FeedVerticalColouringExperiment {

    @Group(isDefault = true, value = "feed_vertical_colouring_ab_default")
    public static final VerticalColouringConfigure LIZ = new VerticalColouringConfigure(false, 0.175f, 25.0f, 20, 20, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(149));

    public static final class VerticalColouringConfigure {
        public final float verticalBlurRadius;
        public final float verticalBlurScale;
        public final int verticalBottomHeight;
        public final boolean verticalEnable;
        public final int verticalTopHeight;
        public final int verticalTransparencyType;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.verticalEnable), Float.valueOf(this.verticalBlurScale), Float.valueOf(this.verticalBlurRadius), Integer.valueOf(this.verticalTopHeight), Integer.valueOf(this.verticalBottomHeight), Integer.valueOf(this.verticalTransparencyType)};
        }

        public final VerticalColouringConfigure copy(boolean z, float f, float f2, int i, int i2, int i3) {
            return new VerticalColouringConfigure(z, f, f2, i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VerticalColouringConfigure) {
                return CheckNpe.checkEqual(((VerticalColouringConfigure) obj).getObjects(), getObjects());
            }
            return false;
        }

        public Class getGsonSetClass() {
            return VerticalColouringConfigure.class;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        public void setGsonField(String str, Object obj) {
            switch (str.hashCode()) {
                case -957291960:
                    if (str.equals("verticalTransparencyType")) {
                        this.verticalTransparencyType = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case -861108071:
                    if (str.equals("verticalEnable")) {
                        this.verticalEnable = C02TQ.LIZ(obj);
                        break;
                    }
                    break;
                case -783888819:
                    if (str.equals("verticalBlurScale")) {
                        this.verticalBlurScale = C02TQ.LIZJ(obj);
                        break;
                    }
                    break;
                case -196753976:
                    if (str.equals("verticalBottomHeight")) {
                        this.verticalBottomHeight = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case 646965254:
                    if (str.equals("verticalTopHeight")) {
                        this.verticalTopHeight = C02TQ.LIZLLL(obj);
                        break;
                    }
                    break;
                case 1438861295:
                    if (str.equals("verticalBlurRadius")) {
                        this.verticalBlurRadius = C02TQ.LIZJ(obj);
                        break;
                    }
                    break;
            }
        }

        public String toString() {
            return CheckNpe.toStringFormat("FeedVerticalColouringExperiment$VerticalColouringConfigure:%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final float getVerticalBlurRadius() {
            return this.verticalBlurRadius;
        }

        public final float getVerticalBlurScale() {
            return this.verticalBlurScale;
        }

        public final int getVerticalBottomHeight() {
            return this.verticalBottomHeight;
        }

        public final boolean getVerticalEnable() {
            return this.verticalEnable;
        }

        public final int getVerticalTopHeight() {
            return this.verticalTopHeight;
        }

        public final int getVerticalTransparencyType() {
            return this.verticalTransparencyType;
        }

        public VerticalColouringConfigure() {
            this(false, 0.175f, 25.0f, 20, 20, 1);
        }

        public VerticalColouringConfigure(boolean z, float f, float f2, int i, int i2, int i3) {
            this.verticalEnable = z;
            this.verticalBlurScale = f;
            this.verticalBlurRadius = f2;
            this.verticalTopHeight = i;
            this.verticalBottomHeight = i2;
            this.verticalTransparencyType = i3;
        }
    }

    public static VerticalColouringConfigure LIZ() {
        return (VerticalColouringConfigure) LIZIZ.getValue();
    }
}

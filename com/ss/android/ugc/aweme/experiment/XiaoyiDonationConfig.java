package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

@ABKey("xiaoyi_donation_config")
/* loaded from: classes3.dex */
public final class XiaoyiDonationConfig {

    @Group(isDefault = true, value = "donation_config")
    public static final DonationConfig LIZ = new DonationConfig(0, 9, 0, 9, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(201));

    public static final class DonationConfig {
        public final int donationShowStartHour;
        public final int donationShowStartMin;
        public final int donationStartHour;
        public final int donationStartMin;
        public final int generation;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.generation), Integer.valueOf(this.donationStartHour), Integer.valueOf(this.donationStartMin), Integer.valueOf(this.donationShowStartHour), Integer.valueOf(this.donationShowStartMin)};
        }

        public final DonationConfig copy(int i, int i2, int i3, int i4, int i5) {
            return new DonationConfig(i, i2, i3, i4, i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DonationConfig) {
                return CheckNpe.checkEqual(((DonationConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("XiaoyiDonationConfig$DonationConfig:%s,%s,%s,%s,%s", getObjects());
        }

        public final int getDonationShowStartHour() {
            return this.donationShowStartHour;
        }

        public final int getDonationShowStartMin() {
            return this.donationShowStartMin;
        }

        public final int getDonationStartHour() {
            return this.donationStartHour;
        }

        public final int getDonationStartMin() {
            return this.donationStartMin;
        }

        public final int getGeneration() {
            return this.generation;
        }

        public DonationConfig() {
            this(0, 9, 0, 9, 0);
        }

        public DonationConfig(int i, int i2, int i3, int i4, int i5) {
            this.generation = i;
            this.donationStartHour = i2;
            this.donationStartMin = i3;
            this.donationShowStartHour = i4;
            this.donationShowStartMin = i5;
        }
    }

    public static DonationConfig LIZ() {
        return (DonationConfig) LIZIZ.getValue();
    }
}

package com.ss.android.ugc.aweme.innerpush.api.banner;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BannerColorRes {
    public int colorResId;
    public String colorString;

    /* JADX WARN: Multi-variable type inference failed */
    public BannerColorRes() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    private Object[] getObjects() {
        return new Object[]{this.colorString, Integer.valueOf(this.colorResId)};
    }

    public final BannerColorRes copy(String colorString, int i) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        return new BannerColorRes(colorString, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BannerColorRes) {
            return CheckNpe.checkEqual(((BannerColorRes) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BannerColorRes:%s,%s", getObjects());
    }

    public final int getColorResId() {
        return this.colorResId;
    }

    public final String getColorString() {
        return this.colorString;
    }

    public final boolean isAvailable() {
        if (this.colorString.length() > 0 || this.colorResId > 0) {
            return true;
        }
        return false;
    }

    public final void setColorResId(int i) {
        this.colorResId = i;
    }

    public final void setRes(int i) {
        this.colorResId = i;
    }

    public final void setColorString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.colorString = str;
    }

    public final void setRes(String colorString) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        this.colorString = colorString;
    }

    public BannerColorRes(String colorString, int i) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        this.colorString = colorString;
        this.colorResId = i;
    }

    public /* synthetic */ BannerColorRes(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? -1 : i);
    }
}

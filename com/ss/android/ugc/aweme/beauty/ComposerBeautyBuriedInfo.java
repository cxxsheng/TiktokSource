package com.ss.android.ugc.aweme.beauty;

import X.InterfaceC705780RfZ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ComposerBeautyBuriedInfo implements InterfaceC705780RfZ {

    @SerializedName("beautify_info")
    public final List<BeautifyInfo> beautifyInfo;

    @SerializedName("beautify_used")
    public final int beautifyUsed;

    @SerializedName("beautify_on")
    public final int beautyStatus;

    @SerializedName("is_composer")
    public final int modeChosen;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.beautifyUsed), Integer.valueOf(this.modeChosen), Integer.valueOf(this.beautyStatus), this.beautifyInfo};
    }

    public final ComposerBeautyBuriedInfo copy(int i, int i2, int i3, List<BeautifyInfo> beautifyInfo) {
        Intrinsics.checkNotNullParameter(beautifyInfo, "beautifyInfo");
        return new ComposerBeautyBuriedInfo(i, i2, i3, beautifyInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ComposerBeautyBuriedInfo) {
            return CheckNpe.checkEqual(((ComposerBeautyBuriedInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ComposerBeautyBuriedInfo:%s,%s,%s,%s", getObjects());
    }

    public final List<BeautifyInfo> getBeautifyInfo() {
        return this.beautifyInfo;
    }

    public final int getBeautifyUsed() {
        return this.beautifyUsed;
    }

    @Override // X.InterfaceC705780RfZ
    public int getBeautyStatus() {
        return this.beautyStatus;
    }

    public int getModeChosen() {
        return this.modeChosen;
    }

    public ComposerBeautyBuriedInfo() {
        this(0, 0, 0, new ArrayList());
    }

    public ComposerBeautyBuriedInfo(int i, int i2, int i3, List<BeautifyInfo> beautifyInfo) {
        Intrinsics.checkNotNullParameter(beautifyInfo, "beautifyInfo");
        this.beautifyUsed = i;
        this.modeChosen = i2;
        this.beautyStatus = i3;
        this.beautifyInfo = beautifyInfo;
    }
}

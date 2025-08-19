package com.example.ug.explore.api.widget.guide.configsystem;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class CustomSystemInstallDialogData {
    public final boolean allowCustomSysDialog;
    public final String negativeBtnText;
    public final String positiveBtnText;
    public final String riskDevice;
    public final String romBlackList;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.allowCustomSysDialog), this.riskDevice, this.positiveBtnText, this.negativeBtnText, this.romBlackList};
    }

    public final CustomSystemInstallDialogData copy(boolean z, String riskDevice, String positiveBtnText, String negativeBtnText, String romBlackList) {
        Intrinsics.checkNotNullParameter(riskDevice, "riskDevice");
        Intrinsics.checkNotNullParameter(positiveBtnText, "positiveBtnText");
        Intrinsics.checkNotNullParameter(negativeBtnText, "negativeBtnText");
        Intrinsics.checkNotNullParameter(romBlackList, "romBlackList");
        return new CustomSystemInstallDialogData(z, riskDevice, positiveBtnText, negativeBtnText, romBlackList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CustomSystemInstallDialogData) {
            return CheckNpe.checkEqual(((CustomSystemInstallDialogData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CustomSystemInstallDialogData:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getAllowCustomSysDialog() {
        return this.allowCustomSysDialog;
    }

    public final String getNegativeBtnText() {
        return this.negativeBtnText;
    }

    public final String getPositiveBtnText() {
        return this.positiveBtnText;
    }

    public final String getRiskDevice() {
        return this.riskDevice;
    }

    public final String getRomBlackList() {
        return this.romBlackList;
    }

    public CustomSystemInstallDialogData(boolean z, String riskDevice, String positiveBtnText, String negativeBtnText, String romBlackList) {
        Intrinsics.checkNotNullParameter(riskDevice, "riskDevice");
        Intrinsics.checkNotNullParameter(positiveBtnText, "positiveBtnText");
        Intrinsics.checkNotNullParameter(negativeBtnText, "negativeBtnText");
        Intrinsics.checkNotNullParameter(romBlackList, "romBlackList");
        this.allowCustomSysDialog = z;
        this.riskDevice = riskDevice;
        this.positiveBtnText = positiveBtnText;
        this.negativeBtnText = negativeBtnText;
        this.romBlackList = romBlackList;
    }
}

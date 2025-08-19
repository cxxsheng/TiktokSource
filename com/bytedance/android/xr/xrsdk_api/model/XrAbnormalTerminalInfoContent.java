package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class XrAbnormalTerminalInfoContent {

    @SerializedName("interrupt_type")
    public final int interruptType;

    @SerializedName("option_type")
    public final int optionType;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.optionType), Integer.valueOf(this.interruptType)};
    }

    public final XrAbnormalTerminalInfoContent copy(int i, int i2) {
        return new XrAbnormalTerminalInfoContent(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XrAbnormalTerminalInfoContent) {
            return CheckNpe.checkEqual(((XrAbnormalTerminalInfoContent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XrAbnormalTerminalInfoContent:%s,%s", getObjects());
    }

    public final int getInterruptType() {
        return this.interruptType;
    }

    public final int getOptionType() {
        return this.optionType;
    }

    public XrAbnormalTerminalInfoContent() {
        this(XrAbnormalTerminalOptType.INVALID.getOptInt(), XrAbnormalTerminalType.NONE.getType());
    }

    public XrAbnormalTerminalInfoContent(int i, int i2) {
        this.optionType = i;
        this.interruptType = i2;
    }
}

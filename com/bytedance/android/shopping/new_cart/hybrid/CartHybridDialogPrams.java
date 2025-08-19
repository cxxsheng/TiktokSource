package com.bytedance.android.shopping.new_cart.hybrid;

import O.O;
import X.C357840Dtj;
import X.C361380DzR;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CartHybridDialogPrams implements Serializable {
    public static final C361380DzR Companion = new Object() { // from class: X.0DzR
    };
    public static final long serialVersionUID = 1;

    @SerializedName("bottomOffset")
    public int bottomOffset;

    @SerializedName("closeTriggerEvent")
    public String closeTriggerEvent;

    @SerializedName("closeTriggerParams")
    public String closeTriggerParamsJson;

    @SerializedName("enablePullUp")
    public boolean enablePullUp;

    @SerializedName("hasMask")
    public boolean hasMask;

    @SerializedName("heightPercent")
    public int heightPercent;

    @SerializedName("maskClickDisable")
    public boolean maskClickDisable;

    @SerializedName("maskColor")
    public String maskColor;

    @SerializedName("popupCode")
    public String popupCode;

    @SerializedName("schema")
    public String schema;

    @SerializedName("type")
    public String type;

    public final CartHybridDialogPrams copy(String str, int i, int i2, boolean z, String str2, boolean z2, String str3, boolean z3, String str4, String str5, String str6) {
        return new CartHybridDialogPrams(str, i, i2, z, str2, z2, str3, z3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CartHybridDialogPrams)) {
            return false;
        }
        CartHybridDialogPrams cartHybridDialogPrams = (CartHybridDialogPrams) obj;
        return Intrinsics.areEqual(this.schema, cartHybridDialogPrams.schema) && this.heightPercent == cartHybridDialogPrams.heightPercent && this.bottomOffset == cartHybridDialogPrams.bottomOffset && this.hasMask == cartHybridDialogPrams.hasMask && Intrinsics.areEqual(this.maskColor, cartHybridDialogPrams.maskColor) && this.maskClickDisable == cartHybridDialogPrams.maskClickDisable && Intrinsics.areEqual(this.type, cartHybridDialogPrams.type) && this.enablePullUp == cartHybridDialogPrams.enablePullUp && Intrinsics.areEqual(this.closeTriggerEvent, cartHybridDialogPrams.closeTriggerEvent) && Intrinsics.areEqual(this.closeTriggerParamsJson, cartHybridDialogPrams.closeTriggerParamsJson) && Intrinsics.areEqual(this.popupCode, cartHybridDialogPrams.popupCode);
    }

    public int hashCode() {
        String str = this.schema;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.heightPercent) * 31) + this.bottomOffset) * 31) + (this.hasMask ? 1231 : 1237)) * 31;
        String str2 = this.maskColor;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.maskClickDisable ? 1231 : 1237)) * 31;
        String str3 = this.type;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.enablePullUp ? 1231 : 1237)) * 31;
        String str4 = this.closeTriggerEvent;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.closeTriggerParamsJson;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.popupCode;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return O.C("CartHybridDialogPrams(schema=", this.schema, ", heightPercent=", Integer.valueOf(this.heightPercent), ", bottomOffset=", Integer.valueOf(this.bottomOffset), ", hasMask=", Boolean.valueOf(this.hasMask), ", maskColor=", this.maskColor, ", maskClickDisable=", Boolean.valueOf(this.maskClickDisable), ", type=", this.type, ", enablePullUp=", Boolean.valueOf(this.enablePullUp), ", closeTriggerEvent=", this.closeTriggerEvent, ", closeTriggerParamsJson=", this.closeTriggerParamsJson, ", popupCode=", this.popupCode, ')');
    }

    public final int getBottomOffset() {
        return this.bottomOffset;
    }

    public final String getCloseTriggerEvent() {
        return this.closeTriggerEvent;
    }

    public final String getCloseTriggerParamsJson() {
        return this.closeTriggerParamsJson;
    }

    public final boolean getEnablePullUp() {
        return this.enablePullUp;
    }

    public final boolean getHasMask() {
        return this.hasMask;
    }

    public final int getHeightPercent() {
        return this.heightPercent;
    }

    public final boolean getMaskClickDisable() {
        return this.maskClickDisable;
    }

    public final String getMaskColor() {
        return this.maskColor;
    }

    public final String getPopupCode() {
        return this.popupCode;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getType() {
        return this.type;
    }

    public final JSONObject getCloseTriggerParams() {
        try {
            String str = this.closeTriggerParamsJson;
            if (str == null) {
                return null;
            }
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.hy.CartHybridDialogPrams", "getCloseTriggerParams", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    public CartHybridDialogPrams() {
        this(null, 73, C357840Dtj.LIZIZ(75), true, "1711276032", false, null, false, null, null, null);
    }

    public final void setBottomOffset(int i) {
        this.bottomOffset = i;
    }

    public final void setCloseTriggerEvent(String str) {
        this.closeTriggerEvent = str;
    }

    public final void setCloseTriggerParamsJson(String str) {
        this.closeTriggerParamsJson = str;
    }

    public final void setEnablePullUp(boolean z) {
        this.enablePullUp = z;
    }

    public final void setHasMask(boolean z) {
        this.hasMask = z;
    }

    public final void setHeightPercent(int i) {
        this.heightPercent = i;
    }

    public final void setMaskClickDisable(boolean z) {
        this.maskClickDisable = z;
    }

    public final void setMaskColor(String str) {
        this.maskColor = str;
    }

    public final void setPopupCode(String str) {
        this.popupCode = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setCloseTriggerParams(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        this.closeTriggerParamsJson = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public CartHybridDialogPrams(String str, int i, int i2, boolean z, String str2, boolean z2, String str3, boolean z3, String str4, String str5, String str6) {
        this.schema = str;
        this.heightPercent = i;
        this.bottomOffset = i2;
        this.hasMask = z;
        this.maskColor = str2;
        this.maskClickDisable = z2;
        this.type = str3;
        this.enablePullUp = z3;
        this.closeTriggerEvent = str4;
        this.closeTriggerParamsJson = str5;
        this.popupCode = str6;
    }
}

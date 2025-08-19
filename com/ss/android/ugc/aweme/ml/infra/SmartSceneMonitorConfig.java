package com.ss.android.ugc.aweme.ml.infra;

import X.C03W1;
import X.C199847131e;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.utils.AbstractParcelableAdapter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes36.dex */
public final class SmartSceneMonitorConfig extends AbstractParcelableAdapter {

    @SerializedName("did_ends")
    public List<String> didEnds;

    @SerializedName("disable")
    public boolean disable;
    public Boolean enableUserInner;

    @SerializedName("init_rate")
    public float initRate;

    @SerializedName("need_save")
    public boolean needSave;

    @SerializedName("need_wait")
    public boolean needWait;

    @SerializedName("rate_mode")
    public int rateMode;

    @SerializedName("report_input_map")
    public boolean reportInputMap;

    @SerializedName("report_inputs")
    public boolean reportInputs;

    @SerializedName("run_rate")
    public float runRate;

    @SerializedName("user_rate")
    public float userRate;
    public static final C199847131e Companion = new Object() { // from class: X.131e
    };
    public static final Parcelable.Creator<SmartSceneMonitorConfig> CREATOR = new C445510HSg(SmartSceneMonitorConfig.class);

    @Override // com.ss.android.ugc.aweme.utils.AbstractParcelableAdapter, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    public final List<String> getDidEnds() {
        return this.didEnds;
    }

    public final boolean getDisable() {
        return this.disable;
    }

    public final float getInitRate() {
        return this.initRate;
    }

    public final boolean getNeedSave() {
        return this.needSave;
    }

    public final boolean getNeedWait() {
        return this.needWait;
    }

    public final int getRateMode() {
        return this.rateMode;
    }

    public final boolean getReportInputMap() {
        return this.reportInputMap;
    }

    public final boolean getReportInputs() {
        return this.reportInputs;
    }

    public final float getRunRate() {
        return this.runRate;
    }

    public final float getUserRate() {
        return this.userRate;
    }

    public String toString() {
        return super.toString();
    }

    public SmartSceneMonitorConfig() {
        this.rateMode = 1;
        this.userRate = 0.01f;
        this.didEnds = CollectionsKt__CollectionsKt.emptyList();
        this.initRate = 1.0f;
        this.runRate = 0.05f;
    }

    public final boolean enableUser() {
        boolean z = false;
        if (this.disable) {
            return false;
        }
        Boolean bool = this.enableUserInner;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.rateMode == 2) {
            MLCommonService.Companion.getClass();
            String deviceId = C03W1.LIZ.getDeviceId();
            for (String str : this.didEnds) {
                if (Intrinsics.areEqual(str, "none")) {
                    break;
                }
                if (Intrinsics.areEqual(str, "all") || StringsKt__StringsJVMKt.endsWith$default(deviceId, str, false, 2, null)) {
                    z = true;
                    break;
                }
            }
        } else {
            if (Random.Default.nextFloat() < this.userRate) {
                z = true;
                break;
            }
            z = true;
            break;
        }
        this.enableUserInner = Boolean.valueOf(z);
        return z;
    }

    public final void setDisable(boolean z) {
        this.disable = z;
    }

    public final void setInitRate(float f) {
        this.initRate = f;
    }

    public final void setNeedSave(boolean z) {
        this.needSave = z;
    }

    public final void setNeedWait(boolean z) {
        this.needWait = z;
    }

    public final void setRateMode(int i) {
        this.rateMode = i;
    }

    public final void setReportInputMap(boolean z) {
        this.reportInputMap = z;
    }

    public final void setReportInputs(boolean z) {
        this.reportInputs = z;
    }

    public final void setRunRate(float f) {
        this.runRate = f;
    }

    public final void setUserRate(float f) {
        this.userRate = f;
    }

    public final void setDidEnds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.didEnds = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SmartSceneMonitorConfig(Parcel source) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this();
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.readInt() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disable = z;
        this.rateMode = source.readInt();
        this.userRate = source.readFloat();
        List<String> listCreateStringArrayList = source.createStringArrayList();
        this.didEnds = listCreateStringArrayList == null ? CollectionsKt__CollectionsKt.emptyList() : listCreateStringArrayList;
        this.initRate = source.readFloat();
        this.runRate = source.readFloat();
        if (source.readInt() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.reportInputs = z2;
        if (source.readInt() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.reportInputMap = z3;
        if (source.readInt() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.needSave = z4;
        this.needWait = source.readInt() != 0;
    }

    @Override // com.ss.android.ugc.aweme.utils.AbstractParcelableAdapter, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.disable ? 1 : 0);
        dest.writeInt(this.rateMode);
        dest.writeFloat(this.userRate);
        dest.writeStringList(this.didEnds);
        dest.writeFloat(this.initRate);
        dest.writeFloat(this.runRate);
        dest.writeInt(this.reportInputs ? 1 : 0);
        dest.writeInt(this.reportInputMap ? 1 : 0);
        dest.writeInt(this.needSave ? 1 : 0);
        dest.writeInt(this.needWait ? 1 : 0);
    }
}

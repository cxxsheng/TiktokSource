package com.ss.android.ugc.aweme.ipc;

import X.C02TQ;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public final class NetInfoOptConfig implements Parcelable {
    public static final Parcelable.Creator<NetInfoOptConfig> CREATOR = new C445510HSg(NetInfoOptConfig.class);

    @SerializedName("invalid_on_background")
    public boolean invalidOnBackground;

    @SerializedName("invalid_on_net_change")
    public int invalidOnNetChange;

    @SerializedName("opt_net_error_fallback")
    public boolean optNetworkErrorFallback;

    @SerializedName("opt_net_info")
    public boolean optNetworkInfo;

    @SerializedName("regular_update")
    public int regularUpdate;

    @SerializedName("support_sub_process")
    public boolean supportSubProcess;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Class getGsonSetClass() {
        return NetInfoOptConfig.class;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public void setGsonField(String str, Object obj) {
        switch (str.hashCode()) {
            case -1038840116:
                if (str.equals("regular_update")) {
                    this.regularUpdate = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 473109318:
                if (str.equals("invalid_on_background")) {
                    this.invalidOnBackground = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1095189287:
                if (str.equals("opt_net_error_fallback")) {
                    this.optNetworkErrorFallback = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1148750506:
                if (str.equals("invalid_on_net_change")) {
                    this.invalidOnNetChange = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 1915151104:
                if (str.equals("support_sub_process")) {
                    this.supportSubProcess = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 2109098524:
                if (str.equals("opt_net_info")) {
                    this.optNetworkInfo = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.optNetworkInfo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.supportSubProcess ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.invalidOnBackground ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.invalidOnNetChange);
        parcel.writeInt(this.regularUpdate);
        parcel.writeByte(this.optNetworkErrorFallback ? (byte) 1 : (byte) 0);
    }

    public final boolean getInvalidOnBackground() {
        return this.invalidOnBackground;
    }

    public final int getInvalidOnNetChange() {
        return this.invalidOnNetChange;
    }

    public final boolean getOptNetworkErrorFallback() {
        return this.optNetworkErrorFallback;
    }

    public final boolean getOptNetworkInfo() {
        return this.optNetworkInfo;
    }

    public final int getRegularUpdate() {
        return this.regularUpdate;
    }

    public final boolean getSupportSubProcess() {
        return this.supportSubProcess;
    }

    public NetInfoOptConfig() {
        this.invalidOnBackground = true;
        this.invalidOnNetChange = 1000;
        this.regularUpdate = 3000;
    }

    public final void setInvalidOnBackground(boolean z) {
        this.invalidOnBackground = z;
    }

    public final void setInvalidOnNetChange(int i) {
        this.invalidOnNetChange = i;
    }

    public final void setOptNetworkErrorFallback(boolean z) {
        this.optNetworkErrorFallback = z;
    }

    public final void setOptNetworkInfo(boolean z) {
        this.optNetworkInfo = z;
    }

    public final void setRegularUpdate(int i) {
        this.regularUpdate = i;
    }

    public final void setSupportSubProcess(boolean z) {
        this.supportSubProcess = z;
    }

    public NetInfoOptConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.invalidOnBackground = true;
        this.invalidOnNetChange = 1000;
        this.regularUpdate = 3000;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.optNetworkInfo = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.supportSubProcess = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.invalidOnBackground = z3;
        this.invalidOnNetChange = parcel.readInt();
        this.regularUpdate = parcel.readInt();
        this.optNetworkErrorFallback = parcel.readByte() != 0;
    }
}

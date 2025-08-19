package com.bytedance.im.core.client;

import X.C02TQ;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes36.dex */
public class ReportTaskInfoConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<ReportTaskInfoConfig> CREATOR = new C445510HSg(ReportTaskInfoConfig.class);

    @SerializedName("callback_too_long_ms")
    public long callbackTooLongMs;

    @SerializedName("enable")
    public int enable;

    @SerializedName("execute_too_long_ms")
    public long executeTooLongMs;

    @SerializedName("timeout_duration_ms")
    public long timeoutDurationMs;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Class getGsonSetClass() {
        return ReportTaskInfoConfig.class;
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
            case -1298848381:
                if (str.equals("enable")) {
                    this.enable = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 65727636:
                if (str.equals("execute_too_long_ms")) {
                    this.executeTooLongMs = C02TQ.LJFF(obj);
                    break;
                }
                break;
            case 256335204:
                if (str.equals("callback_too_long_ms")) {
                    this.callbackTooLongMs = C02TQ.LJFF(obj);
                    break;
                }
                break;
            case 708243027:
                if (str.equals("timeout_duration_ms")) {
                    this.timeoutDurationMs = C02TQ.LJFF(obj);
                    break;
                }
                break;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.enable);
        parcel.writeLong(this.timeoutDurationMs);
        parcel.writeLong(this.executeTooLongMs);
        parcel.writeLong(this.callbackTooLongMs);
    }

    public ReportTaskInfoConfig() {
        this.timeoutDurationMs = 8000L;
        this.executeTooLongMs = 8000L;
        this.callbackTooLongMs = 2000L;
    }

    public ReportTaskInfoConfig(Parcel parcel) {
        this.timeoutDurationMs = 8000L;
        this.executeTooLongMs = 8000L;
        this.callbackTooLongMs = 2000L;
        this.enable = parcel.readInt();
        this.timeoutDurationMs = parcel.readLong();
        this.executeTooLongMs = parcel.readLong();
        this.callbackTooLongMs = parcel.readLong();
    }
}

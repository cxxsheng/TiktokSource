package com.ss.android.ugc.aweme.ml.ab;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public class OHRHistoryRecordExperiment$OHRHistoryRecordModel {

    @SerializedName("enable_habit_window")
    public boolean enableHabitWindow;

    @SerializedName("record_enable")
    public boolean recordEnable;

    @SerializedName("window_length")
    public int windowLength = 5;

    @SerializedName("threshold")
    public float threshold = 0.8f;

    @SerializedName("habit_window_length")
    public int habitWindowLength = 14;

    @SerializedName("habit_count_threshold")
    public int habitCountThreshold = 100;

    public Class getGsonSetClass() {
        return OHRHistoryRecordExperiment$OHRHistoryRecordModel.class;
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
            case -1545477013:
                if (str.equals("threshold")) {
                    this.threshold = C02TQ.LIZJ(obj);
                    break;
                }
                break;
            case -1372821199:
                if (str.equals("record_enable")) {
                    this.recordEnable = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1100904560:
                if (str.equals("habit_count_threshold")) {
                    this.habitCountThreshold = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 1470326410:
                if (str.equals("habit_window_length")) {
                    this.habitWindowLength = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 1620053525:
                if (str.equals("window_length")) {
                    this.windowLength = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case 1884454487:
                if (str.equals("enable_habit_window")) {
                    this.enableHabitWindow = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return super.toString();
    }
}

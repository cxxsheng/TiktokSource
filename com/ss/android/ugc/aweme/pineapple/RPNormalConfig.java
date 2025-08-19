package com.ss.android.ugc.aweme.pineapple;

import X.C02TQ;
import X.C1149250fu4;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class RPNormalConfig implements Serializable {
    public static final C1149250fu4 Companion = new Object() { // from class: X.0fu4
    };
    public static final RPNormalConfig DEFAULT = new RPNormalConfig();

    @SerializedName("read_every")
    public boolean readFlowerSettingEveryTime;

    @SerializedName("enable")
    public boolean isEnable = true;

    @SerializedName("check_plugin")
    public boolean isShouldCheckPlugin = true;

    @SerializedName("check_privacy")
    public boolean isEntranceShouldCheckPrivacy = true;

    @SerializedName("comment_space")
    public String commentJsbSpace = "Flower";

    public Class getGsonSetClass() {
        return RPNormalConfig.class;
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
                    this.isEnable = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1106198746:
                if (str.equals("comment_space")) {
                    this.commentJsbSpace = C02TQ.LJI(obj);
                    break;
                }
                break;
            case -170383566:
                if (str.equals("read_every")) {
                    this.readFlowerSettingEveryTime = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -2011574:
                if (str.equals("check_plugin")) {
                    this.isShouldCheckPlugin = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 98772817:
                if (str.equals("check_privacy")) {
                    this.isEntranceShouldCheckPrivacy = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public final String getCommentJsbSpace() {
        return this.commentJsbSpace;
    }

    public final boolean getReadFlowerSettingEveryTime() {
        return this.readFlowerSettingEveryTime;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final boolean isEntranceShouldCheckPrivacy() {
        return this.isEntranceShouldCheckPrivacy;
    }

    public final boolean isShouldCheckPlugin() {
        return this.isShouldCheckPlugin;
    }

    public final void setCommentJsbSpace(String str) {
        this.commentJsbSpace = str;
    }

    public final void setEnable(boolean z) {
        this.isEnable = z;
    }

    public final void setEntranceShouldCheckPrivacy(boolean z) {
        this.isEntranceShouldCheckPrivacy = z;
    }

    public final void setReadFlowerSettingEveryTime(boolean z) {
        this.readFlowerSettingEveryTime = z;
    }

    public final void setShouldCheckPlugin(boolean z) {
        this.isShouldCheckPlugin = z;
    }
}

package com.ss.android.ugc.aweme.familiar.setting;

import X.C02TQ;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class PrivacyMapConfig implements Parcelable {
    public static final Parcelable.Creator<PrivacyMapConfig> CREATOR = new C445510HSg(PrivacyMapConfig.class);

    @SerializedName("disable_browser_record")
    public final boolean disableBrowserRecord;

    @SerializedName("disable_browser_record_check")
    public final boolean disableBrowserRecordCheck;

    @SerializedName("disable_contact_check")
    public final boolean disableContactCheck;

    @SerializedName("disable_digg_list_check")
    public final boolean disableDiggCheck;

    @SerializedName("disable_digg_list")
    public final boolean disableDiggList;

    @SerializedName("disable_familiar_feed_check")
    public final boolean disableFamiliarFeedCheck;

    @SerializedName("disable_feed_monitor")
    public final boolean disableFeedMonitor;

    @SerializedName("disable_find_me_check")
    public final boolean disableFindMeCheck;

    @SerializedName("disable_friend_digg_list_check")
    public final boolean disableFriendDiggCheck;

    @SerializedName("disable_friend_digg_list")
    public final boolean disableFriendDiggList;

    @SerializedName("disable_location_check")
    public final boolean disableLocationCheck;

    @SerializedName("disable_mark_name_check")
    public final boolean disableMarkNameCheck;

    @SerializedName("disable_post_work_check")
    public final boolean disableProfileFeedCheck;

    @SerializedName("disable_profile_visitor")
    public final boolean disableProfileVisitor;

    @SerializedName("disable_qr_check")
    public final boolean disableQrPermissionCheck;

    @SerializedName("disable_recommend_feed_check")
    public final boolean disableRecommendFeedCheck;

    @SerializedName("disable_secret_relation_check")
    public final boolean disableSecretRelationCheck;

    @SerializedName("disable_user_list_check")
    public final boolean disableUserListCheck;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.disableMarkNameCheck), Boolean.valueOf(this.disableContactCheck), Boolean.valueOf(this.disableLocationCheck), Boolean.valueOf(this.disableBrowserRecordCheck), Boolean.valueOf(this.disableDiggCheck), Boolean.valueOf(this.disableFamiliarFeedCheck), Boolean.valueOf(this.disableProfileFeedCheck), Boolean.valueOf(this.disableRecommendFeedCheck), Boolean.valueOf(this.disableBrowserRecord), Boolean.valueOf(this.disableProfileVisitor), Boolean.valueOf(this.disableDiggList), Boolean.valueOf(this.disableQrPermissionCheck), Boolean.valueOf(this.disableFriendDiggList), Boolean.valueOf(this.disableFriendDiggCheck), Boolean.valueOf(this.disableFindMeCheck), Boolean.valueOf(this.disableUserListCheck), Boolean.valueOf(this.disableFeedMonitor), Boolean.valueOf(this.disableSecretRelationCheck)};
    }

    public final PrivacyMapConfig copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        return new PrivacyMapConfig(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrivacyMapConfig) {
            return CheckNpe.checkEqual(((PrivacyMapConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return PrivacyMapConfig.class;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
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
            case -2038494288:
                if (str.equals("disable_feed_monitor")) {
                    this.disableFeedMonitor = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1768157311:
                if (str.equals("disable_recommend_feed_check")) {
                    this.disableRecommendFeedCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -979402750:
                if (str.equals("disable_post_work_check")) {
                    this.disableProfileFeedCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -912550377:
                if (str.equals("disable_friend_digg_list_check")) {
                    this.disableFriendDiggCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -47127766:
                if (str.equals("disable_digg_list_check")) {
                    this.disableDiggCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 130501857:
                if (str.equals("disable_qr_check")) {
                    this.disableQrPermissionCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 522733898:
                if (str.equals("disable_familiar_feed_check")) {
                    this.disableFamiliarFeedCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 856429487:
                if (str.equals("disable_mark_name_check")) {
                    this.disableMarkNameCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1035437149:
                if (str.equals("disable_secret_relation_check")) {
                    this.disableSecretRelationCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1057546180:
                if (str.equals("disable_user_list_check")) {
                    this.disableUserListCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1136291982:
                if (str.equals("disable_friend_digg_list")) {
                    this.disableFriendDiggList = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1404343058:
                if (str.equals("disable_contact_check")) {
                    this.disableContactCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1478208053:
                if (str.equals("disable_location_check")) {
                    this.disableLocationCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1623419976:
                if (str.equals("disable_browser_record_check")) {
                    this.disableBrowserRecordCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1857115265:
                if (str.equals("disable_profile_visitor")) {
                    this.disableProfileVisitor = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1883752417:
                if (str.equals("disable_digg_list")) {
                    this.disableDiggList = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1917255551:
                if (str.equals("disable_browser_record")) {
                    this.disableBrowserRecord = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 2034376272:
                if (str.equals("disable_find_me_check")) {
                    this.disableFindMeCheck = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("PrivacyMapConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.disableMarkNameCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableContactCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableLocationCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableBrowserRecordCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableDiggCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableFamiliarFeedCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableProfileFeedCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableRecommendFeedCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableBrowserRecord ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableProfileVisitor ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableDiggList ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableQrPermissionCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableFriendDiggList ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableFriendDiggCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableFindMeCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableUserListCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableFeedMonitor ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableSecretRelationCheck ? (byte) 1 : (byte) 0);
    }

    public final boolean getDisableBrowserRecord() {
        return this.disableBrowserRecord;
    }

    public final boolean getDisableBrowserRecordCheck() {
        return this.disableBrowserRecordCheck;
    }

    public final boolean getDisableContactCheck() {
        return this.disableContactCheck;
    }

    public final boolean getDisableDiggCheck() {
        return this.disableDiggCheck;
    }

    public final boolean getDisableDiggList() {
        return this.disableDiggList;
    }

    public final boolean getDisableFamiliarFeedCheck() {
        return this.disableFamiliarFeedCheck;
    }

    public final boolean getDisableFeedMonitor() {
        return this.disableFeedMonitor;
    }

    public final boolean getDisableFindMeCheck() {
        return this.disableFindMeCheck;
    }

    public final boolean getDisableFriendDiggCheck() {
        return this.disableFriendDiggCheck;
    }

    public final boolean getDisableFriendDiggList() {
        return this.disableFriendDiggList;
    }

    public final boolean getDisableLocationCheck() {
        return this.disableLocationCheck;
    }

    public final boolean getDisableMarkNameCheck() {
        return this.disableMarkNameCheck;
    }

    public final boolean getDisableProfileFeedCheck() {
        return this.disableProfileFeedCheck;
    }

    public final boolean getDisableProfileVisitor() {
        return this.disableProfileVisitor;
    }

    public final boolean getDisableQrPermissionCheck() {
        return this.disableQrPermissionCheck;
    }

    public final boolean getDisableRecommendFeedCheck() {
        return this.disableRecommendFeedCheck;
    }

    public final boolean getDisableSecretRelationCheck() {
        return this.disableSecretRelationCheck;
    }

    public final boolean getDisableUserListCheck() {
        return this.disableUserListCheck;
    }

    public PrivacyMapConfig() {
        this(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
    }

    public PrivacyMapConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        this(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        this.disableMarkNameCheck = parcel.readByte() != 0;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disableContactCheck = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.disableLocationCheck = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.disableBrowserRecordCheck = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.disableDiggCheck = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.disableFamiliarFeedCheck = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.disableProfileFeedCheck = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.disableRecommendFeedCheck = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.disableBrowserRecord = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.disableProfileVisitor = z9;
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.disableDiggList = z10;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.disableQrPermissionCheck = z11;
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.disableFriendDiggList = z12;
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.disableFriendDiggCheck = z13;
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.disableFindMeCheck = z14;
        if (parcel.readByte() != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.disableUserListCheck = z15;
        if (parcel.readByte() != 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.disableFeedMonitor = z16;
        this.disableSecretRelationCheck = parcel.readByte() != 0;
    }

    public PrivacyMapConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this.disableMarkNameCheck = z;
        this.disableContactCheck = z2;
        this.disableLocationCheck = z3;
        this.disableBrowserRecordCheck = z4;
        this.disableDiggCheck = z5;
        this.disableFamiliarFeedCheck = z6;
        this.disableProfileFeedCheck = z7;
        this.disableRecommendFeedCheck = z8;
        this.disableBrowserRecord = z9;
        this.disableProfileVisitor = z10;
        this.disableDiggList = z11;
        this.disableQrPermissionCheck = z12;
        this.disableFriendDiggList = z13;
        this.disableFriendDiggCheck = z14;
        this.disableFindMeCheck = z15;
        this.disableUserListCheck = z16;
        this.disableFeedMonitor = z17;
        this.disableSecretRelationCheck = z18;
    }
}

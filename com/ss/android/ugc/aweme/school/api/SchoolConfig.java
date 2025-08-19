package com.ss.android.ugc.aweme.school.api;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SchoolConfig {

    @SerializedName("comment_interaction_blocked")
    public final boolean commentInteractionBlocked;

    @SerializedName("enable_camera_edit_page_school_circle")
    public final boolean enableCameraEditPageSchoolCircle;

    @SerializedName("enable_camera_post_page_school_circle")
    public final boolean enableCameraPostPageSchoolCircle;

    @SerializedName("friends_feed_enabled")
    public final boolean friendsFeedEnabled;

    @SerializedName("is_enabled")
    public final boolean isEnabled;

    @SerializedName("like_interaction_blocked")
    public final boolean likeInteractionBlocked;

    @SerializedName("location_accuracy_distance")
    public final int locationAccuracyDistance;

    @SerializedName("location_expire_interval")
    public final int locationExpireInterval;

    @SerializedName("location_verify_failed_count")
    public final int locationVerifyFailedCount;

    @SerializedName("need_location")
    public final boolean needLocation;

    @SerializedName("post_comment_interaction_blocked")
    public final boolean postCommentInteractionBlocked;

    @SerializedName("publish_blocked")
    public final boolean publishBlocked;

    @SerializedName("recommend_feed_enabled")
    public final boolean recommendFeedEnabled;

    @SerializedName("school_circle_shoot_btn_title")
    public final String schoolCircleShootBtnTitle;

    @SerializedName("setting_bottom_btn_enabled")
    public final boolean settingBottomBtnEnabled;

    @SerializedName("shoot_bottom_btn_enabled")
    public final boolean shootBottomBtnEnabled;

    @SerializedName("should_improve_school_anchor_familiar")
    public final boolean shouldImproveSchoolAnchorFamiliar;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isEnabled), Boolean.valueOf(this.needLocation), Boolean.valueOf(this.settingBottomBtnEnabled), Boolean.valueOf(this.shootBottomBtnEnabled), Boolean.valueOf(this.likeInteractionBlocked), Boolean.valueOf(this.commentInteractionBlocked), Boolean.valueOf(this.postCommentInteractionBlocked), Boolean.valueOf(this.publishBlocked), Boolean.valueOf(this.recommendFeedEnabled), Boolean.valueOf(this.friendsFeedEnabled), Boolean.valueOf(this.enableCameraEditPageSchoolCircle), Boolean.valueOf(this.enableCameraPostPageSchoolCircle), Integer.valueOf(this.locationExpireInterval), Boolean.valueOf(this.shouldImproveSchoolAnchorFamiliar), this.schoolCircleShootBtnTitle, Integer.valueOf(this.locationVerifyFailedCount), Integer.valueOf(this.locationAccuracyDistance)};
    }

    public final SchoolConfig copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, int i, boolean z13, String schoolCircleShootBtnTitle, int i2, int i3) {
        Intrinsics.checkNotNullParameter(schoolCircleShootBtnTitle, "schoolCircleShootBtnTitle");
        return new SchoolConfig(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, i, z13, schoolCircleShootBtnTitle, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SchoolConfig) {
            return CheckNpe.checkEqual(((SchoolConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public Class getGsonSetClass() {
        return SchoolConfig.class;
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
            case -1841040783:
                if (str.equals("location_accuracy_distance")) {
                    this.locationAccuracyDistance = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -1708149750:
                if (str.equals("friends_feed_enabled")) {
                    this.friendsFeedEnabled = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1609154889:
                if (str.equals("should_improve_school_anchor_familiar")) {
                    this.shouldImproveSchoolAnchorFamiliar = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -1386830148:
                if (str.equals("publish_blocked")) {
                    this.publishBlocked = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -744378345:
                if (str.equals("like_interaction_blocked")) {
                    this.likeInteractionBlocked = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -598059173:
                if (str.equals("location_expire_interval")) {
                    this.locationExpireInterval = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -201720382:
                if (str.equals("enable_camera_edit_page_school_circle")) {
                    this.enableCameraEditPageSchoolCircle = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -169487095:
                if (str.equals("location_verify_failed_count")) {
                    this.locationVerifyFailedCount = C02TQ.LIZLLL(obj);
                    break;
                }
                break;
            case -142140775:
                if (str.equals("setting_bottom_btn_enabled")) {
                    this.settingBottomBtnEnabled = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case -109284052:
                if (str.equals("is_enabled")) {
                    this.isEnabled = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 654479678:
                if (str.equals("need_location")) {
                    this.needLocation = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 931773151:
                if (str.equals("comment_interaction_blocked")) {
                    this.commentInteractionBlocked = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1089134528:
                if (str.equals("post_comment_interaction_blocked")) {
                    this.postCommentInteractionBlocked = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1245316163:
                if (str.equals("recommend_feed_enabled")) {
                    this.recommendFeedEnabled = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 1775513452:
                if (str.equals("enable_camera_post_page_school_circle")) {
                    this.enableCameraPostPageSchoolCircle = C02TQ.LIZ(obj);
                    break;
                }
                break;
            case 2084259409:
                if (str.equals("school_circle_shoot_btn_title")) {
                    this.schoolCircleShootBtnTitle = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 2088164458:
                if (str.equals("shoot_bottom_btn_enabled")) {
                    this.shootBottomBtnEnabled = C02TQ.LIZ(obj);
                    break;
                }
                break;
        }
    }

    public String toString() {
        return CheckNpe.toStringFormat("SchoolConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getCommentInteractionBlocked() {
        return this.commentInteractionBlocked;
    }

    public final boolean getEnableCameraEditPageSchoolCircle() {
        return this.enableCameraEditPageSchoolCircle;
    }

    public final boolean getEnableCameraPostPageSchoolCircle() {
        return this.enableCameraPostPageSchoolCircle;
    }

    public final boolean getFriendsFeedEnabled() {
        return this.friendsFeedEnabled;
    }

    public final boolean getLikeInteractionBlocked() {
        return this.likeInteractionBlocked;
    }

    public final int getLocationAccuracyDistance() {
        return this.locationAccuracyDistance;
    }

    public final int getLocationExpireInterval() {
        return this.locationExpireInterval;
    }

    public final int getLocationVerifyFailedCount() {
        return this.locationVerifyFailedCount;
    }

    public final boolean getNeedLocation() {
        return this.needLocation;
    }

    public final boolean getPostCommentInteractionBlocked() {
        return this.postCommentInteractionBlocked;
    }

    public final boolean getPublishBlocked() {
        return this.publishBlocked;
    }

    public final boolean getRecommendFeedEnabled() {
        return this.recommendFeedEnabled;
    }

    public final String getSchoolCircleShootBtnTitle() {
        return this.schoolCircleShootBtnTitle;
    }

    public final boolean getSettingBottomBtnEnabled() {
        return this.settingBottomBtnEnabled;
    }

    public final boolean getShootBottomBtnEnabled() {
        return this.shootBottomBtnEnabled;
    }

    public final boolean getShouldImproveSchoolAnchorFamiliar() {
        return this.shouldImproveSchoolAnchorFamiliar;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public SchoolConfig() {
        this(false, false, false, false, false, false, false, false, false, false, false, false, 600, false, "发校园圈", 3, 100);
    }

    public SchoolConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, int i, boolean z13, String schoolCircleShootBtnTitle, int i2, int i3) {
        Intrinsics.checkNotNullParameter(schoolCircleShootBtnTitle, "schoolCircleShootBtnTitle");
        this.isEnabled = z;
        this.needLocation = z2;
        this.settingBottomBtnEnabled = z3;
        this.shootBottomBtnEnabled = z4;
        this.likeInteractionBlocked = z5;
        this.commentInteractionBlocked = z6;
        this.postCommentInteractionBlocked = z7;
        this.publishBlocked = z8;
        this.recommendFeedEnabled = z9;
        this.friendsFeedEnabled = z10;
        this.enableCameraEditPageSchoolCircle = z11;
        this.enableCameraPostPageSchoolCircle = z12;
        this.locationExpireInterval = i;
        this.shouldImproveSchoolAnchorFamiliar = z13;
        this.schoolCircleShootBtnTitle = schoolCircleShootBtnTitle;
        this.locationVerifyFailedCount = i2;
        this.locationAccuracyDistance = i3;
    }
}

package com.ss.android.ugc.aweme.singlecreation;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

@ABKey("tool_single_creation")
/* loaded from: classes40.dex */
public final class SingleCreationAB {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, false, false, false, 0.0f, false, false, false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"direct_shoot", "single_song", "prop_page"}), false, false, false, false, true, true, false, true, false, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(887));

    public static final class Config {

        @SerializedName("recycle_invisible_scene")
        public final float autoRecycleInvisibleScene;

        @SerializedName("decouple_activity")
        public final boolean decoupleActivity;

        @SerializedName("disable_activity_lifecycle_owner")
        public final boolean disableActivityLifeCycleOwner;

        @SerializedName("disable_activity_activity_methods")
        public final boolean disableActivityMethods;

        @SerializedName("disable_activity_viewmodel")
        public final boolean disableActivityViewModel;

        @SerializedName("disable_als_log")
        public final boolean disableAlsLog;

        @SerializedName("edit_publish_merge")
        public final boolean editPublishMerge;

        @SerializedName("enable_all")
        public final boolean enableAll;

        @SerializedName("enable_edit_use_post")
        public final boolean enableEditUsePost;

        @SerializedName("enable_publish_page_anim")
        public final boolean enablePublishPageAnim;

        @SerializedName("enable_publish_use_post")
        public final boolean enablePublishUsePost;

        @SerializedName("surface_view_reuse")
        public final boolean enableSurfaceViewReuse;

        @SerializedName("enter_edit_new_control")
        public final boolean enterEditNewControl;

        @SerializedName("fix_template_edit")
        public final boolean fixTemplateEdit;

        @SerializedName("forbidden_all_illegal_invoke")
        public final boolean forbiddenAllIllegalInvoke;

        @SerializedName("record_merge")
        public final boolean recordMerge;

        @SerializedName("remove_dialog_fragment")
        public final boolean removeDialogFragment;

        @SerializedName("shoot_way_white_list")
        public final List<String> shootWayWhiteList;

        @SerializedName("use_post")
        public final boolean usePost;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enableAll), Boolean.valueOf(this.decoupleActivity), Boolean.valueOf(this.usePost), Boolean.valueOf(this.removeDialogFragment), Float.valueOf(this.autoRecycleInvisibleScene), Boolean.valueOf(this.disableActivityViewModel), Boolean.valueOf(this.disableActivityLifeCycleOwner), Boolean.valueOf(this.disableActivityMethods), this.shootWayWhiteList, Boolean.valueOf(this.editPublishMerge), Boolean.valueOf(this.enablePublishPageAnim), Boolean.valueOf(this.enableEditUsePost), Boolean.valueOf(this.enablePublishUsePost), Boolean.valueOf(this.recordMerge), Boolean.valueOf(this.fixTemplateEdit), Boolean.valueOf(this.enableSurfaceViewReuse), Boolean.valueOf(this.disableAlsLog), Boolean.valueOf(this.enterEditNewControl), Boolean.valueOf(this.forbiddenAllIllegalInvoke)};
        }

        public final Config copy(boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, boolean z6, boolean z7, List<String> shootWayWhiteList, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
            Intrinsics.checkNotNullParameter(shootWayWhiteList, "shootWayWhiteList");
            return new Config(z, z2, z3, z4, f, z5, z6, z7, shootWayWhiteList, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Config) {
                return CheckNpe.checkEqual(((Config) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("SingleCreationAB$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final float getAutoRecycleInvisibleScene() {
            return this.autoRecycleInvisibleScene;
        }

        public final boolean getDecoupleActivity() {
            return this.decoupleActivity;
        }

        public final boolean getDisableActivityLifeCycleOwner() {
            return this.disableActivityLifeCycleOwner;
        }

        public final boolean getDisableActivityMethods() {
            return this.disableActivityMethods;
        }

        public final boolean getDisableActivityViewModel() {
            return this.disableActivityViewModel;
        }

        public final boolean getDisableAlsLog() {
            return this.disableAlsLog;
        }

        public final boolean getEditPublishMerge() {
            return this.editPublishMerge;
        }

        public final boolean getEnableAll() {
            return this.enableAll;
        }

        public final boolean getEnableEditUsePost() {
            return this.enableEditUsePost;
        }

        public final boolean getEnablePublishPageAnim() {
            return this.enablePublishPageAnim;
        }

        public final boolean getEnablePublishUsePost() {
            return this.enablePublishUsePost;
        }

        public final boolean getEnableSurfaceViewReuse() {
            return this.enableSurfaceViewReuse;
        }

        public final boolean getEnterEditNewControl() {
            return this.enterEditNewControl;
        }

        public final boolean getFixTemplateEdit() {
            return this.fixTemplateEdit;
        }

        public final boolean getForbiddenAllIllegalInvoke() {
            return this.forbiddenAllIllegalInvoke;
        }

        public final boolean getRecordMerge() {
            return this.recordMerge;
        }

        public final boolean getRemoveDialogFragment() {
            return this.removeDialogFragment;
        }

        public final List<String> getShootWayWhiteList() {
            return this.shootWayWhiteList;
        }

        public final boolean getUsePost() {
            return this.usePost;
        }

        public Config() {
            this(false, false, false, false, 0.0f, false, false, false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"direct_shoot", "single_song", "prop_page"}), false, false, false, false, true, true, false, true, false, true);
        }

        public Config(boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, boolean z6, boolean z7, List<String> shootWayWhiteList, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
            Intrinsics.checkNotNullParameter(shootWayWhiteList, "shootWayWhiteList");
            this.enableAll = z;
            this.decoupleActivity = z2;
            this.usePost = z3;
            this.removeDialogFragment = z4;
            this.autoRecycleInvisibleScene = f;
            this.disableActivityViewModel = z5;
            this.disableActivityLifeCycleOwner = z6;
            this.disableActivityMethods = z7;
            this.shootWayWhiteList = shootWayWhiteList;
            this.editPublishMerge = z8;
            this.enablePublishPageAnim = z9;
            this.enableEditUsePost = z10;
            this.enablePublishUsePost = z11;
            this.recordMerge = z12;
            this.fixTemplateEdit = z13;
            this.enableSurfaceViewReuse = z14;
            this.disableAlsLog = z15;
            this.enterEditNewControl = z16;
            this.forbiddenAllIllegalInvoke = z17;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}

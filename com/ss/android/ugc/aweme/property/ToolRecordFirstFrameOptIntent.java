package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

@ABKey("tool_record_first_frame_opt_intent")
/* loaded from: classes9.dex */
public final class ToolRecordFirstFrameOptIntent {

    @Group(isDefault = true, value = "默认：线上")
    public static final Config LIZ = new Config(false, false, false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"direct_shoot", "single_song", "prop_page", "im_shoot", "reality", "duet", "shoot_pic_cmt", "draft_again", "new_story", "homepage_story_button"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(391));

    public static final class Config {

        @SerializedName("clone_bundle_on_first_frame")
        public final boolean cloneBundleOnFirstFrame;

        @SerializedName("clone_on_thread")
        public final boolean cloneOnThread;

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("shootway_list")
        public final List<String> shootWayList;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.cloneBundleOnFirstFrame), Boolean.valueOf(this.cloneOnThread), this.shootWayList};
        }

        public final Config copy(boolean z, boolean z2, boolean z3, List<String> shootWayList) {
            Intrinsics.checkNotNullParameter(shootWayList, "shootWayList");
            return new Config(z, z2, z3, shootWayList);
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
            return CheckNpe.toStringFormat("ToolRecordFirstFrameOptIntent$Config:%s,%s,%s,%s", getObjects());
        }

        public final boolean getCloneBundleOnFirstFrame() {
            return this.cloneBundleOnFirstFrame;
        }

        public final boolean getCloneOnThread() {
            return this.cloneOnThread;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final List<String> getShootWayList() {
            return this.shootWayList;
        }

        public Config() {
            this(false, false, false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"direct_shoot", "single_song", "prop_page", "im_shoot", "reality", "duet", "shoot_pic_cmt", "draft_again", "new_story", "homepage_story_button"}));
        }

        public Config(boolean z, boolean z2, boolean z3, List<String> shootWayList) {
            Intrinsics.checkNotNullParameter(shootWayList, "shootWayList");
            this.enable = z;
            this.cloneBundleOnFirstFrame = z2;
            this.cloneOnThread = z3;
            this.shootWayList = shootWayList;
        }
    }

    public static Config LIZIZ() {
        return (Config) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (str == null || !LIZIZ().getEnable()) {
            return false;
        }
        if (!LIZIZ().getShootWayList().contains(str) && !LIZIZ().getShootWayList().isEmpty()) {
            return false;
        }
        return true;
    }
}

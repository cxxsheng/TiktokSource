package com.bytedance.ies.ugc.aweme.photos.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("PhotosFirstLaunchOpt2")
/* loaded from: classes28.dex */
public final class PhotoFirstLaunchOptAB2 {

    @Group(isDefault = true, value = "线上，不优化")
    public static final Config LIZ = new Config(false, false, false, false, false, false, false, false, false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(35));

    public static final class Config {

        @SerializedName("dot_reduce")
        public final boolean dotReduce;

        @SerializedName("image_preload_memory")
        public final boolean imagePreloadMemory;

        @SerializedName("music_delay")
        public final boolean musicDelay;

        @SerializedName("no_check_image_download")
        public final boolean noCheckImageDownload;

        @SerializedName("offscreen_page_limit")
        public final boolean offscreenPageLimit;

        @SerializedName("photo_index_view")
        public final boolean photoIndexView;

        @SerializedName("photo_progress")
        public final boolean photoProgress;

        @SerializedName("quick_root_visibility")
        public final boolean quickRootVisibility;

        @SerializedName("search_slow_method")
        public final boolean searchMethod;

        @SerializedName("slides_preload")
        public final boolean slidesPreload;

        @SerializedName(SyncSampleEntry.TYPE)
        public final boolean sync;

        @SerializedName("tag_module")
        public final boolean tagModule;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.sync), Boolean.valueOf(this.dotReduce), Boolean.valueOf(this.searchMethod), Boolean.valueOf(this.photoIndexView), Boolean.valueOf(this.photoProgress), Boolean.valueOf(this.tagModule), Boolean.valueOf(this.quickRootVisibility), Boolean.valueOf(this.offscreenPageLimit), Boolean.valueOf(this.musicDelay), Boolean.valueOf(this.imagePreloadMemory), Boolean.valueOf(this.slidesPreload), Boolean.valueOf(this.noCheckImageDownload)};
        }

        public final Config copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
            return new Config(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12);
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
            return CheckNpe.toStringFormat("PhotoFirstLaunchOptAB2$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final boolean getDotReduce() {
            return this.dotReduce;
        }

        public final boolean getImagePreloadMemory() {
            return this.imagePreloadMemory;
        }

        public final boolean getMusicDelay() {
            return this.musicDelay;
        }

        public final boolean getNoCheckImageDownload() {
            return this.noCheckImageDownload;
        }

        public final boolean getOffscreenPageLimit() {
            return this.offscreenPageLimit;
        }

        public final boolean getPhotoIndexView() {
            return this.photoIndexView;
        }

        public final boolean getPhotoProgress() {
            return this.photoProgress;
        }

        public final boolean getQuickRootVisibility() {
            return this.quickRootVisibility;
        }

        public final boolean getSearchMethod() {
            return this.searchMethod;
        }

        public final boolean getSlidesPreload() {
            return this.slidesPreload;
        }

        public final boolean getSync() {
            return this.sync;
        }

        public final boolean getTagModule() {
            return this.tagModule;
        }

        public Config() {
            this(false, false, false, false, false, false, false, false, false, false, false, false);
        }

        public Config(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
            this.sync = z;
            this.dotReduce = z2;
            this.searchMethod = z3;
            this.photoIndexView = z4;
            this.photoProgress = z5;
            this.tagModule = z6;
            this.quickRootVisibility = z7;
            this.offscreenPageLimit = z8;
            this.musicDelay = z9;
            this.imagePreloadMemory = z10;
            this.slidesPreload = z11;
            this.noCheckImageDownload = z12;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}

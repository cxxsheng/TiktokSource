package com.ss.android.ugc.aweme.feed.anchor.framework.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("feed_anchor_detail_hunter_preload_enable")
/* loaded from: classes36.dex */
public final class FeedAnchorDetailHunterPreloadEnable {

    @Group("线上对照")
    public static final FeedAnchorDetailHunterPreloadConfig LIZ = new FeedAnchorDetailHunterPreloadConfig(true, false);

    @Group(isDefault = true, value = "关闭预加载")
    public static final FeedAnchorDetailHunterPreloadConfig LIZIZ = new FeedAnchorDetailHunterPreloadConfig(false, false);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(340));

    public static final class FeedAnchorDetailHunterPreloadConfig {

        @SerializedName("closeTemplateReload")
        public final boolean closeTemplateReload;

        @SerializedName("enable")
        public final boolean enable;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.closeTemplateReload)};
        }

        public final FeedAnchorDetailHunterPreloadConfig copy(boolean z, boolean z2) {
            return new FeedAnchorDetailHunterPreloadConfig(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof FeedAnchorDetailHunterPreloadConfig) {
                return CheckNpe.checkEqual(((FeedAnchorDetailHunterPreloadConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("FeedAnchorDetailHunterPreloadEnable$FeedAnchorDetailHunterPreloadConfig:%s,%s", getObjects());
        }

        public final boolean getCloseTemplateReload() {
            return this.closeTemplateReload;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public FeedAnchorDetailHunterPreloadConfig() {
            this(true, false);
        }

        public FeedAnchorDetailHunterPreloadConfig(boolean z, boolean z2) {
            this.enable = z;
            this.closeTemplateReload = z2;
        }
    }
}

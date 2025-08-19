package com.ss.android.ugc.aweme.aggregation.story.experiment;

import X.C0UV5;
import X.C0W3S;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("story_moment_settings")
/* loaded from: classes13.dex */
public final class StoryMomentFusionSettings {

    @Group(isDefault = true, value = "默认值")
    public static final C0UV5 LIZ = new Object(new C0W3S()) { // from class: X.0UV5

        @SerializedName("moment_tag_config")
        public C0W3S LIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0UV5) && Intrinsics.areEqual(this.LIZ, ((C0UV5) obj).LIZ);
        }

        public final int hashCode() {
            C0W3S c0w3s = this.LIZ;
            if (c0w3s == null) {
                return 0;
            }
            return c0w3s.hashCode();
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StoryMomentFusionConfig(tagConfig=");
            sb.append(this.LIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final C0W3S LIZ() {
            return this.LIZ;
        }

        {
            this.LIZ = c0w3s;
        }
    };
    public static final Lazy LIZIZ;
    public static final C0W3S LIZJ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0UV5] */
    static {
        C0W3S c0w3sLIZ;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(365));
        LIZIZ = lazy;
        C0UV5 c0uv5 = (C0UV5) lazy.getValue();
        if (c0uv5 != null) {
            c0w3sLIZ = c0uv5.LIZ();
        } else {
            c0w3sLIZ = null;
        }
        LIZJ = c0w3sLIZ;
    }
}

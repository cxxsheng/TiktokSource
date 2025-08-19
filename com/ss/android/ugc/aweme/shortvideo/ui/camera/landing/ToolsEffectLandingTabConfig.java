package com.ss.android.ugc.aweme.shortvideo.ui.camera.landing;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

@ABKey("tools_record_effect_landing_strategy_config")
/* loaded from: classes2.dex */
public final class ToolsEffectLandingTabConfig {

    @Group(isDefault = true, value = "default")
    public static final EffectLandingTabConfig LIZ = new EffectLandingTabConfig(new String[]{"26468557"});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(584));

    public static final class EffectLandingTabConfig implements Serializable {

        @SerializedName(UGCMonitor.TYPE_PHOTO)
        public final String[] photo;

        public final EffectLandingTabConfig copy(String[] photo) {
            Intrinsics.checkNotNullParameter(photo, "photo");
            return new EffectLandingTabConfig(photo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof EffectLandingTabConfig) && Intrinsics.areEqual(this.photo, ((EffectLandingTabConfig) obj).photo);
        }

        public int hashCode() {
            return Arrays.hashCode(this.photo);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EffectLandingTabConfig(photo=");
            sb.append(Arrays.toString(this.photo));
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String[] getPhoto() {
            return this.photo;
        }

        public EffectLandingTabConfig() {
            this(new String[]{"26468557"});
        }

        public EffectLandingTabConfig(String[] photo) {
            Intrinsics.checkNotNullParameter(photo, "photo");
            this.photo = photo;
        }
    }
}

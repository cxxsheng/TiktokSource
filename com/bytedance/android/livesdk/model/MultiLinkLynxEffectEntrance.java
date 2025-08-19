package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkLynxEffectEntrance {

    @SerializedName("schema")
    public String LIZ;

    @SerializedName("enable_use_lynx")
    public boolean enabled;

    @SerializedName("url")
    public String lynxUrl;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.enabled), this.lynxUrl, this.LIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MultiLinkLynxEffectEntrance) {
            return CheckNpe.checkEqual(((MultiLinkLynxEffectEntrance) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiLinkLynxEffectEntrance:%s,%s,%s", LIZ());
    }

    public MultiLinkLynxEffectEntrance() {
        this(true, "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/common_effect_lynx_douyin/pages/multilink_effect/template.js", "sslocal://webcast_lynxview?enable_dynamic_v8=1&enable_canvas=1&type=popup&gravity=bottom&width_percent=100&height_percent=100&open_animate=0&enable_canvas_optimize=1&enable_latch=1");
    }

    public MultiLinkLynxEffectEntrance(boolean z, String lynxUrl, String lynxSchema) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        this.enabled = z;
        this.lynxUrl = lynxUrl;
        this.LIZ = lynxSchema;
    }
}

package com.ss.android.ugc.aweme.social.camera.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SocialCameraPassData implements ComposerPassData {
    public Map<String, ? extends Object> extra;
    public SocialCameraConfig initConfigType;

    public final SocialCameraPassData copy(SocialCameraConfig initConfigType, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(initConfigType, "initConfigType");
        return new SocialCameraPassData(initConfigType, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocialCameraPassData)) {
            return false;
        }
        SocialCameraPassData socialCameraPassData = (SocialCameraPassData) obj;
        return Intrinsics.areEqual(this.initConfigType, socialCameraPassData.initConfigType) && Intrinsics.areEqual(this.extra, socialCameraPassData.extra);
    }

    public int hashCode() {
        int iHashCode = this.initConfigType.hashCode() * 31;
        Map<String, ? extends Object> map = this.extra;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialCameraPassData(initConfigType=");
        sb.append(this.initConfigType);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final SocialCameraConfig getInitConfigType() {
        return this.initConfigType;
    }

    public final void setExtra(Map<String, ? extends Object> map) {
        this.extra = map;
    }

    public final void setInitConfigType(SocialCameraConfig socialCameraConfig) {
        Intrinsics.checkNotNullParameter(socialCameraConfig, "<set-?>");
        this.initConfigType = socialCameraConfig;
    }

    public SocialCameraPassData(SocialCameraConfig initConfigType, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(initConfigType, "initConfigType");
        this.initConfigType = initConfigType;
        this.extra = map;
    }
}

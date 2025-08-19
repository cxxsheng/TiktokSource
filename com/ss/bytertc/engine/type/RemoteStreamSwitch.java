package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalRemoteStreamSwitch;

/* loaded from: classes8.dex */
public class RemoteStreamSwitch {
    public boolean afterEnable;
    public int afterVideoIndex;
    public boolean beforeEnable;
    public int beforeVideoIndex;
    public boolean isScreen;
    public FallbackOrRecoverReason reason;
    public String uid;

    public RemoteStreamSwitch() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteStreamSwitch{uid='");
        sb.append(this.uid);
        sb.append('\'');
        sb.append(", isScreen='");
        sb.append(this.isScreen);
        sb.append('\'');
        sb.append(", before_video_index='");
        sb.append(this.beforeVideoIndex);
        sb.append('\'');
        sb.append(", after_video_index='");
        sb.append(this.afterVideoIndex);
        sb.append('\'');
        sb.append(", before_enable='");
        sb.append(this.beforeEnable);
        sb.append('\'');
        sb.append(", after_enable='");
        sb.append(this.afterEnable);
        sb.append('\'');
        sb.append(", reason='");
        sb.append(this.reason);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RemoteStreamSwitch(InternalRemoteStreamSwitch internalRemoteStreamSwitch) {
        this.uid = internalRemoteStreamSwitch.uid;
        this.beforeVideoIndex = internalRemoteStreamSwitch.beforeVideoIndex;
        this.afterVideoIndex = internalRemoteStreamSwitch.afterVideoIndex;
        this.beforeEnable = internalRemoteStreamSwitch.beforeEnable;
        this.afterEnable = internalRemoteStreamSwitch.afterEnable;
        this.reason = getFallbackOrRecoverReason(internalRemoteStreamSwitch.reason);
    }

    private FallbackOrRecoverReason getFallbackOrRecoverReason(int i) {
        switch (i) {
            case 0:
                return FallbackOrRecoverReason.FALLBACK_OR_RECOVER_REASON_SUBSCRIBE_FALLBACK_BY_BANDWIDTH;
            case 1:
                return FallbackOrRecoverReason.FALLBACK_OR_RECOVER_REASON_SUBSCRIBE_FALLBACK_BY_PERFORMANCE;
            case 2:
                return FallbackOrRecoverReason.FALLBACK_OR_RECOVER_REASON_SUBSCRIBE_RECOVER_BY_BANDWIDTH;
            case 3:
                return FallbackOrRecoverReason.FALLBACK_OR_RECOVER_REASON_SUBSCRIBE_RECOVER_BY_PERFORMANCE;
            case 4:
                return FallbackOrRecoverReason.FALLBACK_OR_RECOVER_REASON_PUBLISH_FALLBACK_BY_BANDWIDTH;
            case 5:
                return FallbackOrRecoverReason.FALLBACK_OR_RECOVER_REASON_PUBLISH_FALLBACK_BY_PERFORMANCE;
            case 6:
                return FallbackOrRecoverReason.FALLBACK_OR_RECOVER_REASON_PUBLISH_RECOVER_BY_BANDWIDTH;
            case 7:
                return FallbackOrRecoverReason.FALLBACK_OR_RECOVER_REASON_PUBLISH_RECOVER_BY_PERFORMANCE;
            default:
                return FallbackOrRecoverReason.FALLBACK_OR_RECOVER_REASON_UNKNOWN;
        }
    }
}

package com.tt.miniapp.jsbridge;

import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JscCreateInfo {
    public PreloadEntryType entryType;
    public String preloadId = "";
    public long jsCoreStartTs = -1;
    public long jsCoreEndTs = -1;
    public String createType = LiveAudienceAvatarConfig.DEFAULT;
    public long preJsCoreStartTs = -1;
    public long preJsCoreEndTs = -1;
    public long lynxRuntimeCreateTs = -1;

    public final String getCreateType() {
        return this.createType;
    }

    public final PreloadEntryType getEntryType() {
        return this.entryType;
    }

    public final long getJsCoreEndTs() {
        return this.jsCoreEndTs;
    }

    public final long getJsCoreStartTs() {
        return this.jsCoreStartTs;
    }

    public final long getLynxRuntimeCreateTs() {
        return this.lynxRuntimeCreateTs;
    }

    public final long getPreJsCoreEndTs() {
        return this.preJsCoreEndTs;
    }

    public final long getPreJsCoreStartTs() {
        return this.preJsCoreStartTs;
    }

    public final String getPreloadId() {
        return this.preloadId;
    }

    public final void setEntryType(PreloadEntryType preloadEntryType) {
        this.entryType = preloadEntryType;
    }

    public final void setJsCoreEndTs(long j) {
        this.jsCoreEndTs = j;
    }

    public final void setJsCoreStartTs(long j) {
        this.jsCoreStartTs = j;
    }

    public final void setLynxRuntimeCreateTs(long j) {
        this.lynxRuntimeCreateTs = j;
    }

    public final void setPreJsCoreEndTs(long j) {
        this.preJsCoreEndTs = j;
    }

    public final void setPreJsCoreStartTs(long j) {
        this.preJsCoreStartTs = j;
    }

    public final void setCreateType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createType = str;
    }

    public final void setPreloadId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preloadId = str;
    }
}

package com.ss.android.ugc.aweme.shortvideo.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class StartEditPagePrePublishParams {
    public final long duration;
    public final Function1<BaseShortVideoContext, Integer> remuxErrorCodeGetter;
    public final long startDelay;
    public final boolean useCopiedData;

    @Deprecated(message = "后续不再使用，由预发布任务统一调控是否需要copy数据")
    public static /* synthetic */ void getUseCopiedData$annotations() {
    }

    public final StartEditPagePrePublishParams copy(boolean z, long j, long j2, Function1<? super BaseShortVideoContext, Integer> remuxErrorCodeGetter) {
        Intrinsics.checkNotNullParameter(remuxErrorCodeGetter, "remuxErrorCodeGetter");
        return new StartEditPagePrePublishParams(z, j, j2, remuxErrorCodeGetter);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StartEditPagePrePublishParams)) {
            return false;
        }
        StartEditPagePrePublishParams startEditPagePrePublishParams = (StartEditPagePrePublishParams) obj;
        return this.useCopiedData == startEditPagePrePublishParams.useCopiedData && this.startDelay == startEditPagePrePublishParams.startDelay && this.duration == startEditPagePrePublishParams.duration && Intrinsics.areEqual(this.remuxErrorCodeGetter, startEditPagePrePublishParams.remuxErrorCodeGetter);
    }

    public int hashCode() {
        int i = this.useCopiedData ? 1231 : 1237;
        long j = this.startDelay;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.duration;
        return ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.remuxErrorCodeGetter.hashCode();
    }

    public final long getDuration() {
        return this.duration;
    }

    public final Function1<BaseShortVideoContext, Integer> getRemuxErrorCodeGetter() {
        return this.remuxErrorCodeGetter;
    }

    public final long getStartDelay() {
        return this.startDelay;
    }

    public final boolean getUseCopiedData() {
        return this.useCopiedData;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("useCopiedData=");
        sb.append(this.useCopiedData);
        sb.append(",startDelay=");
        sb.append(this.startDelay);
        sb.append(",duration=");
        sb.append(this.duration);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StartEditPagePrePublishParams(boolean z, long j, long j2, Function1<? super BaseShortVideoContext, Integer> remuxErrorCodeGetter) {
        Intrinsics.checkNotNullParameter(remuxErrorCodeGetter, "remuxErrorCodeGetter");
        this.useCopiedData = z;
        this.startDelay = j;
        this.duration = j2;
        this.remuxErrorCodeGetter = remuxErrorCodeGetter;
    }
}

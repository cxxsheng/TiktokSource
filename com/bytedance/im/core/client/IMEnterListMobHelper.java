package com.bytedance.im.core.client;

import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMEnterListMobHelper extends MultiInstanceBaseObject {
    public static final Companion Companion = new Companion();
    public long finishRequestTime;
    public boolean hasEnterMsgTab;
    public boolean hasMore;
    public boolean hasReported;
    public boolean hasRequestSucceed;
    public long requestMsgSize;

    public static final class Companion {
    }

    public final long getFinishRequestTime() {
        return this.finishRequestTime;
    }

    public final boolean getHasEnterMsgTab() {
        return this.hasEnterMsgTab;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final long getRequestMsgSize() {
        return this.requestMsgSize;
    }

    public final void tryTriggerMob() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMEnterListMobHelper trigger, hasReported=");
        sb.append(this.hasReported);
        sb.append(", hasClickMsgTab=");
        sb.append(this.hasEnterMsgTab);
        sb.append(", hasRequestSucceed=");
        sb.append(this.hasRequestSucceed);
        logd(StringBuilderCache.release(sb));
        if (!this.hasReported && this.hasEnterMsgTab && this.hasRequestSucceed) {
            this.hasReported = true;
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_enter_list_with_latest_message";
            teaEventMonitorBuilder.LIZ(Long.valueOf(this.finishRequestTime - getOptions().msgTabEnterTime), "duration");
            teaEventMonitorBuilder.LIZ(Long.valueOf(this.requestMsgSize), "message_size");
            teaEventMonitorBuilder.LIZ(Boolean.valueOf(this.hasMore), "has_new_msg");
            teaEventMonitorBuilder.LIZ(Long.valueOf(getOptions().msgTabEnterTime - getOptions().appStartTime), "enter_message_list_duration");
            teaEventMonitorBuilder.LIZ(Long.valueOf(this.finishRequestTime - getOptions().appStartTime), "user_msg_get_duration");
            teaEventMonitorBuilder.LIZ(Boolean.valueOf(Intrinsics.areEqual(getOptions().msgTabEnterMethod, "out_push")), "is_from_push");
            teaEventMonitorBuilder.LJFF();
        }
    }

    public final void setHasEnterMsgTab(boolean z) {
        this.hasEnterMsgTab = z;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMEnterListMobHelper(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.finishRequestTime = -1L;
        this.requestMsgSize = -1L;
    }

    public final void setFinishRequestTime(long j) {
        if (this.finishRequestTime == -1) {
            this.finishRequestTime = j;
            this.hasRequestSucceed = true;
        }
    }

    public final void setRequestMsgSize(long j) {
        if (this.requestMsgSize == -1) {
            this.requestMsgSize = j;
        }
    }
}

package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTEWithResult;
import com.tt.miniapp.report.pagetimeline.compoment.CompTimelineType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEVideoBase extends BaseCompTEWithResult {
    public final VideoModelWrap entity;
    public final String eventName;

    public final VideoModelWrap getEntity() {
        return this.entity;
    }

    public final String getEventName() {
        return this.eventName;
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTEWithResult, com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent
    public String toString() {
        Boolean boolValueOf;
        String realComponentId;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append("(routeId=");
        sb.append(getRouteId());
        sb.append(", resultType=");
        sb.append(getResultType());
        sb.append(" prerender=");
        VideoModelWrap videoModelWrap = this.entity;
        String str2 = null;
        if (videoModelWrap != null) {
            boolValueOf = Boolean.valueOf(videoModelWrap.prerender);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" compId=");
        VideoModelWrap videoModelWrap2 = this.entity;
        if (videoModelWrap2 != null) {
            realComponentId = videoModelWrap2.getRealComponentId();
        } else {
            realComponentId = null;
        }
        sb.append(realComponentId);
        sb.append(" src=");
        VideoModelWrap videoModelWrap3 = this.entity;
        if (videoModelWrap3 != null) {
            str = videoModelWrap3.src;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" videoId=");
        VideoModelWrap videoModelWrap4 = this.entity;
        if (videoModelWrap4 != null) {
            str2 = videoModelWrap4.videoId;
        }
        sb.append(str2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEVideoBase(String eventName, String routeId, VideoModelWrap videoModelWrap, String resultType, int i, String errorMsg) {
        super(routeId, CompTimelineType.VIDEO, resultType, i, errorMsg);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.eventName = eventName;
        this.entity = videoModelWrap;
    }
}

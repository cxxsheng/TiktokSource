package com.tt.miniapp.report.pagetimeline.compoment.infos;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent;
import com.tt.miniapp.report.pagetimeline.compoment.CompTimelineType;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEFlowADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEFlowADShowResult;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class CTCollectorDelegateFlowAD extends BaseCompTimelineCollectorDelegate {
    public final JSONObject detail;
    public int eventUniqIdIndex;
    public final CTCollectorDelegateStat requestStats;
    public final CTCollectorDelegateStat showStats;

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public String getEventName() {
        return "na_flow_ad_event";
    }

    public String getLogTAG() {
        return "TimelineInfoFlowAD";
    }

    public CTCollectorDelegateFlowAD() {
        super(CompTimelineType.FLOW_AD);
        this.requestStats = new CTCollectorDelegateStat("request_result", 0, 0, new JSONArray());
        this.showStats = new CTCollectorDelegateStat("show_result", 0, 0, new JSONArray());
        this.detail = new JSONObject();
        this.eventUniqIdIndex = 1;
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", getEventName()).put("params", new JSONObject().put("request_count", this.requestStats.getCount()).put("request_success_count", this.requestStats.getSuccessCount()).put("request_fail_list", this.requestStats.getFailList()).put("show_count", this.showStats.getCount()).put("show_success_count", this.showStats.getSuccessCount()).put("show_fail_list", this.showStats.getFailList()).put("detail", this.detail));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …l\", detail)\n            )");
        return jSONObjectPut;
    }

    private final boolean isNeedRealTimeReport(BaseCompTimelineEvent baseCompTimelineEvent) {
        if (!(baseCompTimelineEvent instanceof TEFlowADRequestResult) && !(baseCompTimelineEvent instanceof TEFlowADShowResult)) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public boolean appendEvent(BaseCompTimelineEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getType() != getType()) {
            String logTAG = getLogTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendEvent: type not match event type = ");
            sb.append(event.getType());
            sb.append(" info type = ");
            sb.append(getType());
            BdpLogger.e(logTAG, StringBuilderCache.release(sb));
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("event_");
        sb2.append(this.eventUniqIdIndex);
        String strRelease = StringBuilderCache.release(sb2);
        String logTAG2 = getLogTAG();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("appendEvent: type = ");
        sb3.append(event.getType());
        sb3.append(' ');
        sb3.append(event);
        BdpLogger.d(logTAG2, StringBuilderCache.release(sb3));
        return handlerEvent(event, strRelease);
    }

    public boolean handlerEvent(BaseCompTimelineEvent event, String eventKey) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        if (event instanceof TEFlowADRequestResult) {
            this.eventUniqIdIndex++;
            eventRequestResult(this.requestStats, eventKey, (TEFlowADRequestResult) event);
        } else if (event instanceof TEFlowADShowResult) {
            this.eventUniqIdIndex++;
            eventShowResult(this.showStats, eventKey, (TEFlowADShowResult) event);
        } else {
            String logTAG = getLogTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendEvent: event type not match event type = ");
            sb.append(event.getType());
            BdpLogger.e(logTAG, StringBuilderCache.release(sb));
        }
        return isNeedRealTimeReport(event);
    }

    private final void eventRequestResult(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TEFlowADRequestResult tEFlowADRequestResult) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tEFlowADRequestResult, this.detail, new ALambdaS572S0200000_47(tEFlowADRequestResult, cTCollectorDelegateStat, 53));
    }

    private final void eventShowResult(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TEFlowADShowResult tEFlowADShowResult) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tEFlowADShowResult, this.detail, new ALambdaS572S0200000_47(tEFlowADShowResult, cTCollectorDelegateStat, 54));
    }
}

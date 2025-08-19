package com.tt.miniapp.report.pagetimeline.compoment.infos;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent;
import com.tt.miniapp.report.pagetimeline.compoment.CompTimelineType;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADBase;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADMannorShowResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADPlayResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEDrawADShowResult;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class CTCollectorDelegateDrawAD extends BaseCompTimelineCollectorDelegate {
    public final JSONObject detail;
    public final CTCollectorDelegateStat mannorShowStats;
    public final CTCollectorDelegateStat playStats;
    public final CTCollectorDelegateStat requestStats;
    public final CTCollectorDelegateStat showStats;

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public String getEventName() {
        return "na_draw_ad_event";
    }

    public String getLogTAG() {
        return "TimelineInfoDrawAD";
    }

    public CTCollectorDelegateDrawAD() {
        super(CompTimelineType.DRAW_STREAM_AD);
        this.requestStats = new CTCollectorDelegateStat("request_result", 0, 0, new JSONArray());
        this.playStats = new CTCollectorDelegateStat("play_result", 0, 0, new JSONArray());
        this.mannorShowStats = new CTCollectorDelegateStat("mannor_show_result", 0, 0, new JSONArray());
        this.showStats = new CTCollectorDelegateStat("show_result", 0, 0, new JSONArray());
        this.detail = new JSONObject();
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", getEventName()).put("params", new JSONObject().put("request_count", this.requestStats.getCount()).put("request_success_count", this.requestStats.getSuccessCount()).put("request_fail_list", this.requestStats.getFailList()).put("play_count", this.playStats.getCount()).put("play_success_count", this.playStats.getSuccessCount()).put("play_fail_list", this.playStats.getFailList()).put("mannor_show_count", this.mannorShowStats.getCount()).put("mannor_show_success_count", this.mannorShowStats.getSuccessCount()).put("mannor_show_fail_list", this.mannorShowStats.getFailList()).put("show_count", this.showStats.getCount()).put("show_success_count", this.showStats.getSuccessCount()).put("show_fail_list", this.showStats.getFailList()).put("detail", this.detail));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …l\", detail)\n            )");
        return jSONObjectPut;
    }

    private final boolean isNeedRealTimeReport(BaseCompTimelineEvent baseCompTimelineEvent) {
        if (!(baseCompTimelineEvent instanceof TEDrawADRequestResult) && !(baseCompTimelineEvent instanceof TEDrawADPlayResult) && !(baseCompTimelineEvent instanceof TEDrawADMannorShowResult) && !(baseCompTimelineEvent instanceof TEDrawADShowResult)) {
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
        sb2.append("component_");
        sb2.append(((TEDrawADBase) event).getComponentId());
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
        if (event instanceof TEDrawADRequestResult) {
            eventRequestResult(this.requestStats, eventKey, (TEDrawADRequestResult) event);
        } else if (event instanceof TEDrawADPlayResult) {
            eventPlayResult(this.playStats, eventKey, (TEDrawADPlayResult) event);
        } else if (event instanceof TEDrawADMannorShowResult) {
            eventMannorShowResult(this.mannorShowStats, eventKey, (TEDrawADMannorShowResult) event);
        } else if (event instanceof TEDrawADShowResult) {
            eventShowResult(this.showStats, eventKey, (TEDrawADShowResult) event);
        } else {
            String logTAG = getLogTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendEvent: event type not match event type = ");
            sb.append(event.getType());
            BdpLogger.e(logTAG, StringBuilderCache.release(sb));
        }
        return isNeedRealTimeReport(event);
    }

    private final void eventMannorShowResult(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TEDrawADMannorShowResult tEDrawADMannorShowResult) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tEDrawADMannorShowResult, this.detail, new ALambdaS572S0200000_47(tEDrawADMannorShowResult, cTCollectorDelegateStat, 48));
    }

    private final void eventPlayResult(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TEDrawADPlayResult tEDrawADPlayResult) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tEDrawADPlayResult, this.detail, new ALambdaS572S0200000_47(tEDrawADPlayResult, cTCollectorDelegateStat, 49));
    }

    private final void eventRequestResult(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TEDrawADRequestResult tEDrawADRequestResult) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tEDrawADRequestResult, this.detail, new ALambdaS572S0200000_47(tEDrawADRequestResult, cTCollectorDelegateStat, 50), new ALambdaS572S0200000_47(tEDrawADRequestResult, cTCollectorDelegateStat, 51));
    }

    private final void eventShowResult(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TEDrawADShowResult tEDrawADShowResult) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tEDrawADShowResult, this.detail, new ALambdaS572S0200000_47(tEDrawADShowResult, cTCollectorDelegateStat, 52));
    }
}

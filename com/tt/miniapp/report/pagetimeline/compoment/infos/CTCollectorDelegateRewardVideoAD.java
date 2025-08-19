package com.tt.miniapp.report.pagetimeline.compoment.infos;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent;
import com.tt.miniapp.report.pagetimeline.compoment.CompTimelineType;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADClose;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADLoadStart;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADOperatorFinish;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADOperatorStart;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADShowResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADSkipAd;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class CTCollectorDelegateRewardVideoAD extends BaseCompTimelineCollectorDelegate {
    public final JSONObject detail;
    public int eventUniqIdIndex;
    public final CTCollectorDelegateStat requestStats;
    public final CTCollectorDelegateStat showStats;

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public String getEventName() {
        return "na_rewarded_video_ad_event";
    }

    public String getLogTAG() {
        return "TimelineInfoRewardVideoAD";
    }

    private final String getEventKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event_");
        sb.append(this.eventUniqIdIndex);
        return StringBuilderCache.release(sb);
    }

    public CTCollectorDelegateRewardVideoAD() {
        super(CompTimelineType.REWARDED_VIDEO);
        this.requestStats = new CTCollectorDelegateStat("request_result", 0, 0, new JSONArray());
        this.showStats = new CTCollectorDelegateStat("show_result", 0, 0, new JSONArray());
        this.detail = new JSONObject();
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", getEventName()).put("params", new JSONObject().put("request_count", this.requestStats.getCount()).put("request_success_count", this.requestStats.getSuccessCount()).put("request_fail_list", this.requestStats.getFailList()).put("show_count", this.showStats.getCount()).put("show_success_count", this.showStats.getSuccessCount()).put("show_fail_list", this.showStats.getFailList()).put("detail", this.detail));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …l\", detail)\n            )");
        return jSONObjectPut;
    }

    private final void eventOperatorAdStart(TERewardVideoADOperatorStart tERewardVideoADOperatorStart) throws JSONException {
        if (Intrinsics.areEqual(tERewardVideoADOperatorStart.getOperatorType(), "show")) {
            eventLoadStart(new TERewardVideoADLoadStart(tERewardVideoADOperatorStart.getRouteId(), tERewardVideoADOperatorStart.getAdUnitId()));
        }
    }

    private final boolean isNeedRealTimeReport(BaseCompTimelineEvent baseCompTimelineEvent) {
        if (!(baseCompTimelineEvent instanceof TERewardVideoADRequestResult)) {
            if ((baseCompTimelineEvent instanceof TERewardVideoADOperatorFinish) && Intrinsics.areEqual(((TERewardVideoADOperatorFinish) baseCompTimelineEvent).getOperatorType(), "show")) {
                return true;
            }
            return false;
        }
        return true;
    }

    private final void eventLoadStart(TERewardVideoADLoadStart tERewardVideoADLoadStart) throws JSONException {
        this.eventUniqIdIndex++;
        String eventKey = getEventKey();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("load_start", new JSONObject().put("ad_unit_id", tERewardVideoADLoadStart.getAdUnitId()).put("timestamp", tERewardVideoADLoadStart.getTimestamp()));
        this.detail.put(eventKey, jSONObject);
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
        String eventKey = getEventKey();
        String logTAG2 = getLogTAG();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("appendEvent: type = ");
        sb2.append(event.getType());
        sb2.append(' ');
        sb2.append(event);
        BdpLogger.d(logTAG2, StringBuilderCache.release(sb2));
        return handlerEvent(event, eventKey);
    }

    private final void eventOperatorAdFinish(String str, TERewardVideoADOperatorFinish tERewardVideoADOperatorFinish) throws JSONException {
        if (Intrinsics.areEqual(tERewardVideoADOperatorFinish.getOperatorType(), "show")) {
            eventShowResult(this.showStats, str, new TERewardVideoADShowResult(tERewardVideoADOperatorFinish.getRouteId(), tERewardVideoADOperatorFinish.getAdUnitId(), tERewardVideoADOperatorFinish.getResultType(), tERewardVideoADOperatorFinish.getErrorCode(), tERewardVideoADOperatorFinish.getErrorMsg()));
        }
    }

    private final void eventSkipAd(String str, TERewardVideoADSkipAd tERewardVideoADSkipAd) throws JSONException {
        JSONObject jSONObjectOptJSONObject = this.detail.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put("skip_ad", new JSONObject().put("ad_unit_id", tERewardVideoADSkipAd.getAdUnitId()).put("timestamp", tERewardVideoADSkipAd.getTimestamp()));
        this.detail.put(str, jSONObjectOptJSONObject);
    }

    private final void eventClose(String str, TERewardVideoADClose tERewardVideoADClose) throws JSONException {
        JSONObject jSONObjectOptJSONObject = this.detail.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObjectPut = new JSONObject().put("ad_unit_id", tERewardVideoADClose.getAdUnitId());
        boolean z = true;
        if (tERewardVideoADClose.isEnd() != 1) {
            z = false;
        }
        jSONObjectOptJSONObject.put("close", jSONObjectPut.put("is_end", z).put("play_time", tERewardVideoADClose.getPlayTime()).put("timestamp", tERewardVideoADClose.getTimestamp()));
        this.detail.put(str, jSONObjectOptJSONObject);
    }

    public boolean handlerEvent(BaseCompTimelineEvent event, String eventKey) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        if (event instanceof TERewardVideoADOperatorStart) {
            eventOperatorAdStart((TERewardVideoADOperatorStart) event);
        } else if (event instanceof TERewardVideoADRequestResult) {
            eventRequestResult(this.requestStats, eventKey, (TERewardVideoADRequestResult) event);
        } else if (event instanceof TERewardVideoADSkipAd) {
            eventSkipAd(eventKey, (TERewardVideoADSkipAd) event);
        } else if (event instanceof TERewardVideoADOperatorFinish) {
            eventOperatorAdFinish(eventKey, (TERewardVideoADOperatorFinish) event);
        } else if (event instanceof TERewardVideoADClose) {
            eventClose(eventKey, (TERewardVideoADClose) event);
        } else {
            String logTAG = getLogTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendEvent: event type not match event type = ");
            sb.append(event.getType());
            BdpLogger.e(logTAG, StringBuilderCache.release(sb));
        }
        return isNeedRealTimeReport(event);
    }

    private final void eventRequestResult(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TERewardVideoADRequestResult tERewardVideoADRequestResult) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tERewardVideoADRequestResult, this.detail, new ALambdaS572S0200000_47(tERewardVideoADRequestResult, cTCollectorDelegateStat, 60));
    }

    private final void eventShowResult(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TERewardVideoADShowResult tERewardVideoADShowResult) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tERewardVideoADShowResult, this.detail, new ALambdaS572S0200000_47(tERewardVideoADShowResult, cTCollectorDelegateStat, 61));
    }
}

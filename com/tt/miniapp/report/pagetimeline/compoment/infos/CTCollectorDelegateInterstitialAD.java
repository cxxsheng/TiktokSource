package com.tt.miniapp.report.pagetimeline.compoment.infos;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent;
import com.tt.miniapp.report.pagetimeline.compoment.CompTimelineType;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEInterstitialADLoadStart;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEInterstitialADOperatorFinish;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEInterstitialADOperatorStart;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEInterstitialADRequestResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEInterstitialADShowResult;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class CTCollectorDelegateInterstitialAD extends BaseCompTimelineCollectorDelegate {
    public final JSONObject detail;
    public int eventUniqIdIndex;
    public final CTCollectorDelegateStat requestStat;
    public final CTCollectorDelegateStat showStat;

    private final String getLogTAG() {
        return "TimelineInfoInterstitialAD";
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public String getEventName() {
        return "na_interstitial_ad_event";
    }

    public CTCollectorDelegateInterstitialAD() {
        super(CompTimelineType.INTERSTITIAL_AD);
        this.requestStat = new CTCollectorDelegateStat("request_result", 0, 0, new JSONArray());
        this.showStat = new CTCollectorDelegateStat("show_result", 0, 0, new JSONArray());
        this.detail = new JSONObject();
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", getEventName()).put("params", new JSONObject().put("request_count", this.requestStat.getCount()).put("request_success_count", this.requestStat.getSuccessCount()).put("request_fail_list", this.requestStat.getFailList()).put("show_count", this.showStat.getCount()).put("show_success_count", this.showStat.getSuccessCount()).put("show_fail_list", this.showStat.getFailList()).put("detail", this.detail));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …l\", detail)\n            )");
        return jSONObjectPut;
    }

    private final boolean isNeedRealTimeReport(BaseCompTimelineEvent baseCompTimelineEvent) {
        if (!(baseCompTimelineEvent instanceof TEInterstitialADShowResult) && !(baseCompTimelineEvent instanceof TEInterstitialADRequestResult)) {
            return false;
        }
        return true;
    }

    private final void eventLoadStart(TEInterstitialADLoadStart tEInterstitialADLoadStart) throws JSONException {
        this.eventUniqIdIndex++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event_");
        sb.append(this.eventUniqIdIndex);
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("load_start", new JSONObject().put("ad_unit_id", tEInterstitialADLoadStart.getAdUnitId()).put("timestamp", tEInterstitialADLoadStart.getTimestamp()));
        this.detail.put(strRelease, jSONObject);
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

    private final void eventOperatorAdStart(String str, TEInterstitialADOperatorStart tEInterstitialADOperatorStart) {
        if (Intrinsics.areEqual(tEInterstitialADOperatorStart.getOperatorType(), "show")) {
            appendEvent(new TEInterstitialADLoadStart(tEInterstitialADOperatorStart.getRouteId(), tEInterstitialADOperatorStart.getAdUnitId()));
        }
    }

    private final void eventOperatorAdFinish(String str, TEInterstitialADOperatorFinish tEInterstitialADOperatorFinish) {
        if (Intrinsics.areEqual(tEInterstitialADOperatorFinish.getOperatorType(), "show")) {
            appendEvent(new TEInterstitialADShowResult(tEInterstitialADOperatorFinish.getRouteId(), tEInterstitialADOperatorFinish.getAdUnitId(), tEInterstitialADOperatorFinish.getResultType(), tEInterstitialADOperatorFinish.getErrorCode(), tEInterstitialADOperatorFinish.getErrorType(), tEInterstitialADOperatorFinish.getErrorMsg()));
        }
    }

    private final boolean handlerEvent(BaseCompTimelineEvent baseCompTimelineEvent, String str) throws JSONException {
        if (baseCompTimelineEvent instanceof TEInterstitialADLoadStart) {
            eventLoadStart((TEInterstitialADLoadStart) baseCompTimelineEvent);
        } else if (baseCompTimelineEvent instanceof TEInterstitialADOperatorStart) {
            eventOperatorAdStart(str, (TEInterstitialADOperatorStart) baseCompTimelineEvent);
        } else if (baseCompTimelineEvent instanceof TEInterstitialADOperatorFinish) {
            eventOperatorAdFinish(str, (TEInterstitialADOperatorFinish) baseCompTimelineEvent);
        } else if (baseCompTimelineEvent instanceof TEInterstitialADShowResult) {
            eventShowResult(this.showStat, str, (TEInterstitialADShowResult) baseCompTimelineEvent);
        } else if (baseCompTimelineEvent instanceof TEInterstitialADRequestResult) {
            eventRequestResult(this.requestStat, str, (TEInterstitialADRequestResult) baseCompTimelineEvent);
        } else {
            String logTAG = getLogTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendEvent: event type not match event type = ");
            sb.append(baseCompTimelineEvent.getType());
            BdpLogger.e(logTAG, StringBuilderCache.release(sb));
        }
        return isNeedRealTimeReport(baseCompTimelineEvent);
    }

    private final void eventRequestResult(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TEInterstitialADRequestResult tEInterstitialADRequestResult) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tEInterstitialADRequestResult, this.detail, new ALambdaS572S0200000_47(tEInterstitialADRequestResult, cTCollectorDelegateStat, 55));
    }

    private final void eventShowResult(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TEInterstitialADShowResult tEInterstitialADShowResult) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tEInterstitialADShowResult, this.detail, new ALambdaS572S0200000_47(tEInterstitialADShowResult, cTCollectorDelegateStat, 56), new ALambdaS572S0200000_47(tEInterstitialADShowResult, cTCollectorDelegateStat, 57));
    }
}

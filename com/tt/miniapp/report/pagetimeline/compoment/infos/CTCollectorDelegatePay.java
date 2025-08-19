package com.tt.miniapp.report.pagetimeline.compoment.infos;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent;
import com.tt.miniapp.report.pagetimeline.compoment.CompTimelineType;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEPayBase;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEPayCenter;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEPayResult;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class CTCollectorDelegatePay extends BaseCompTimelineCollectorDelegate {
    public final CTCollectorDelegateStat centerShow;
    public final JSONObject detail;
    public final CTCollectorDelegateStat payResult;

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public String getEventName() {
        return "na_tt_pay_event";
    }

    public String getLogTAG() {
        return "TimelineInfoPay";
    }

    public CTCollectorDelegatePay() {
        super(CompTimelineType.PAYMENT);
        this.centerShow = new CTCollectorDelegateStat("center_show", 0, 0, new JSONArray());
        this.payResult = new CTCollectorDelegateStat("pay_result", 0, 0, new JSONArray());
        this.detail = new JSONObject();
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", getEventName()).put("params", new JSONObject().put("center_show_count", this.centerShow.getCount()).put("pay_count", this.payResult.getCount()).put("pay_success_count", this.payResult.getSuccessCount()).put("pay_fail_list", this.payResult.getFailList()).put("detail", this.detail));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …l\", detail)\n            )");
        return jSONObjectPut;
    }

    private final boolean isNeedRealTimeReport(BaseCompTimelineEvent baseCompTimelineEvent) {
        if (!(baseCompTimelineEvent instanceof TEPayCenter) && !(baseCompTimelineEvent instanceof TEPayResult)) {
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
        String orderId = ((TEPayBase) event).getOrderId();
        String logTAG2 = getLogTAG();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("appendEvent: type = ");
        sb2.append(event.getType());
        sb2.append(' ');
        sb2.append(event);
        BdpLogger.d(logTAG2, StringBuilderCache.release(sb2));
        return handlerEvent(event, orderId);
    }

    public boolean handlerEvent(BaseCompTimelineEvent event, String eventKey) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        if (event instanceof TEPayCenter) {
            eventPayCenter(this.centerShow, eventKey, (TEPayCenter) event);
        } else if (event instanceof TEPayResult) {
            eventPayResult(this.payResult, eventKey, (TEPayResult) event);
        } else {
            String logTAG = getLogTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendEvent: event type not match event type = ");
            sb.append(event.getType());
            BdpLogger.e(logTAG, StringBuilderCache.release(sb));
        }
        return isNeedRealTimeReport(event);
    }

    private final void eventPayCenter(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TEPayCenter tEPayCenter) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tEPayCenter, this.detail, new ALambdaS572S0200000_47(tEPayCenter, cTCollectorDelegateStat, 58));
    }

    private final void eventPayResult(CTCollectorDelegateStat cTCollectorDelegateStat, String str, TEPayResult tEPayResult) throws JSONException {
        handleWithResultWithStat(cTCollectorDelegateStat, str, tEPayResult, this.detail, new ALambdaS572S0200000_47(tEPayResult, cTCollectorDelegateStat, 59));
    }
}

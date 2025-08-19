package com.tt.miniapp.report.pagetimeline.compoment;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.tt.miniapp.report.pagetimeline.compoment.infos.CTCollectorDelegateStat;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class BaseCompTimelineCollectorDelegate {
    public CompTimelineType type;

    public abstract boolean appendEvent(BaseCompTimelineEvent baseCompTimelineEvent);

    public abstract String getEventName();

    public abstract JSONObject toJson();

    public final CompTimelineType getType() {
        return this.type;
    }

    public final void setType(CompTimelineType compTimelineType) {
        Intrinsics.checkNotNullParameter(compTimelineType, "<set-?>");
        this.type = compTimelineType;
    }

    public BaseCompTimelineCollectorDelegate(CompTimelineType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    public final void handleWithResultWithStat(CTCollectorDelegateStat stat, String eventKey, BaseCompTEWithResult event, JSONObject detail, Function0<? extends Pair<String, ? extends JSONObject>> onDetail) throws JSONException {
        Intrinsics.checkNotNullParameter(stat, "stat");
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(onDetail, "onDetail");
        handleWithResult(eventKey, event, detail, new ALambdaS878S0100000_47(stat, 314), onDetail, new ALambdaS878S0100000_47(stat, 315), new ALambdaS931S0100000_47(stat, 120));
    }

    public final void handleWithResultWithStat(CTCollectorDelegateStat stat, String eventKey, BaseCompTEWithResult event, JSONObject detail, Function0<Boolean> onFirstCall, Function0<? extends Pair<String, ? extends JSONObject>> onDetail) throws JSONException {
        Intrinsics.checkNotNullParameter(stat, "stat");
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(onFirstCall, "onFirstCall");
        Intrinsics.checkNotNullParameter(onDetail, "onDetail");
        handleWithResult(eventKey, event, detail, onFirstCall, onDetail, new ALambdaS878S0100000_47(stat, 313), new ALambdaS931S0100000_47(stat, 119));
    }

    public final void handleWithResult(String eventKey, BaseCompTEWithResult event, JSONObject detail, Function0<Boolean> onFirstCall, Function0<? extends Pair<String, ? extends JSONObject>> onDetail, Function0<Unit> onSuccess, Function1<? super JSONObject, Unit> onFail) throws JSONException {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(onFirstCall, "onFirstCall");
        Intrinsics.checkNotNullParameter(onDetail, "onDetail");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        if (!onFirstCall.invoke().booleanValue()) {
            BdpLogger.d(getEventName(), "handleWithResult return when onFirstCall return false");
            return;
        }
        JSONObject jSONObjectOptJSONObject = detail.optJSONObject(eventKey);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        Pair<String, ? extends JSONObject> pairInvoke = onDetail.invoke();
        jSONObjectOptJSONObject.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        detail.put(eventKey, jSONObjectOptJSONObject);
        if (Intrinsics.areEqual(event.getResultType(), "success")) {
            onSuccess.invoke();
            return;
        }
        JSONObject failItem = new JSONObject().put("error_code", event.getErrorCode()).put("error_msg", event.getErrorMsg());
        Intrinsics.checkNotNullExpressionValue(failItem, "failItem");
        onFail.invoke(failItem);
    }
}

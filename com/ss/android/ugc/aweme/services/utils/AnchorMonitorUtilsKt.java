package com.ss.android.ugc.aweme.services.utils;

import X.C2268221DjV;
import X.C2325508x8;
import X.C545560LLb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.services.AnchorExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import com.ss.ugc.aweme.poi.POIModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S5200000_18;
import kotlin.jvm.internal.ALambdaS1S4300000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class AnchorMonitorUtilsKt {
    public static final void anchorMonitoringCommon(String str, String str2, String str3, CommerceModel commerceModel, String str4, Integer num) {
        Anchor anchor;
        if (commerceModel != null) {
            anchor = commerceModel.getAnchor();
        } else {
            anchor = null;
        }
        String string = AnchorExtKt.toString(anchor);
        CreativeMonitorExperiment.LJII("anchors_monitoring", new ALambdaS0S5200000_18(str, str2, str3, string, str4, num, commerceModel, 0));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("creation_id", str);
            jSONObject.put("enter_from", str2);
            jSONObject.put("shoot_way", str3);
            jSONObject.put("commerce_data", string);
            jSONObject.put("step_type", str4);
            jSONObject.put("anchor_error", num);
            TerminalMonitor.monitorDuration("anchors_monitoring", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ut.anc10", "ancmon1com", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchors_monitoring creationId ");
        sb.append(str);
        sb.append(" stepType=");
        sb.append(str4);
        sb.append(" shootWay=");
        sb.append(str3);
        sb.append(" enterFrom=");
        sb.append(str2);
        sb.append(" anchor=");
        sb.append(string);
        c545560LLb.LJ(StringBuilderCache.release(sb));
    }

    public static final void anchorMonitoringMicroApp(String str, String str2, String str3, MicroAppModel microAppModel, String str4, Integer num) {
        String strLIZJ = C2325508x8.LIZJ(microAppModel);
        CreativeMonitorExperiment.LJII("anchors_monitoring", new ALambdaS0S5200000_18(str, str2, str3, strLIZJ, str4, num, microAppModel, 1));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("creation_id", str);
            jSONObject.put("enter_from", str2);
            jSONObject.put("shoot_way", str3);
            jSONObject.put("commerce_data", strLIZJ);
            jSONObject.put("step_type", str4);
            jSONObject.put("anchor_error", num);
            TerminalMonitor.monitorDuration("anchors_monitoring", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ut.anc10", "ancmon1micapp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchors_monitoring creationId ");
        sb.append(str);
        sb.append(" stepType=");
        sb.append(str4);
        sb.append(" shootWay=");
        sb.append(str3);
        sb.append(" enterFrom=");
        sb.append(str2);
        sb.append(" anchor=");
        sb.append(strLIZJ);
        c545560LLb.LJ(StringBuilderCache.release(sb));
    }

    public static final void anchorMonitoringMission(String str, String str2, String str3, Mission mission, String str4, Integer num) {
        String strLIZJ = C2325508x8.LIZJ(mission);
        CreativeMonitorExperiment.LJII("anchors_monitoring", new ALambdaS0S5200000_18(str, str2, str3, strLIZJ, str4, num, mission, 2));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("creation_id", str);
            jSONObject.put("enter_from", str2);
            jSONObject.put("shoot_way", str3);
            jSONObject.put("commerce_data", strLIZJ);
            jSONObject.put("step_type", str4);
            jSONObject.put("anchor_error", num);
            TerminalMonitor.monitorDuration("anchors_monitoring", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ut.anc10", "ancmon1mis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchors_monitoring creationId ");
        sb.append(str);
        sb.append(" stepType=");
        sb.append(str4);
        sb.append(" shootWay=");
        sb.append(str3);
        sb.append(" enterFrom=");
        sb.append(str2);
        sb.append(" anchor=");
        sb.append(strLIZJ);
        c545560LLb.LJ(StringBuilderCache.release(sb));
    }

    public static final void anchorMonitoringNonCommerce(final String str, final String str2, final String str3, final Anchor anchor, final String str4, final Integer num) {
        CreativeMonitorExperiment.LJII("anchors_monitoring", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.services.utils.AnchorMonitorUtilsKt.anchorMonitoringNonCommerce.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", str);
                creativeMobEvent.appendParam("enter_from", str2);
                creativeMobEvent.appendParam("shoot_way", str3);
                creativeMobEvent.appendParam("step_type", str4);
                creativeMobEvent.appendParam("fans_count", C2268221DjV.LIZ().getAccountService().getCurUser().getFansCount());
                creativeMobEvent.appendParam("anchor_error", num);
                Anchor anchor2 = anchor;
                if (anchor2 != null) {
                    creativeMobEvent.appendParam("anchor_id", anchor2.getId());
                    creativeMobEvent.appendParam("anchor_source", anchor2.getSource());
                    creativeMobEvent.appendParam("anchor_type", anchor2.getType());
                }
                return Unit.INSTANCE;
            }
        });
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("creation_id", str);
            jSONObject.put("enter_from", str2);
            jSONObject.put("shoot_way", str3);
            jSONObject.put("step_type", str4);
            jSONObject.put("anchor_error", num);
            TerminalMonitor.monitorDuration("anchors_monitoring", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ut.anc10", "ancmon1noncom7", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchors_monitoring nonCommerce creationId ");
        sb.append(str);
        sb.append(" stepType=");
        sb.append(str4);
        sb.append(" shootWay=");
        sb.append(str3);
        sb.append(" enterFrom=");
        sb.append(str2);
        sb.append(" anchor=");
        sb.append(anchor);
        c545560LLb.LJ(StringBuilderCache.release(sb));
    }

    public static final void anchorMonitoringPoi(String str, String str2, String str3, POIModel pOIModel, String str4, Integer num) {
        String poiId;
        String poiId2 = null;
        if (pOIModel != null) {
            pOIModel.setSaveLocation(null);
        }
        CreativeMonitorExperiment.LJII("anchors_monitoring", new ALambdaS1S4300000_18(str, str2, str3, pOIModel, str4, num, pOIModel, 1));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("creation_id", str);
            jSONObject.put("enter_from", str2);
            jSONObject.put("shoot_way", str3);
            if (pOIModel != null) {
                poiId = pOIModel.getPoiId();
            } else {
                poiId = null;
            }
            jSONObject.put("commerce_data", poiId);
            jSONObject.put("step_type", str4);
            jSONObject.put("anchor_error", num);
            TerminalMonitor.monitorDuration("anchors_monitoring", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.ut.anc10", "ancmon1poi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchors_monitoring creationId ");
        sb.append(str);
        sb.append(" stepType=");
        sb.append(str4);
        sb.append(" shootWay=");
        sb.append(str3);
        sb.append(" enterFrom=");
        sb.append(str2);
        sb.append(" anchor=");
        if (pOIModel != null) {
            poiId2 = pOIModel.getPoiId();
        }
        sb.append(poiId2);
        c545560LLb.LJ(StringBuilderCache.release(sb));
    }
}

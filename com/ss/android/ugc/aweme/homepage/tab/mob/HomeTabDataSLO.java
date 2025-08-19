package com.ss.android.ugc.aweme.homepage.tab.mob;

import X.C2208461BOv;
import X.C806920VeJ;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class HomeTabDataSLO {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HotSwitchResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HotSwitchResult[] $VALUES;
        public static final HotSwitchResult CURRENT_TAB_NOT_SHOW;
        public static final HotSwitchResult EDIT_SYNC;
        public static final HotSwitchResult HAS_SHOW_EDIT_PANEL;
        public static final HotSwitchResult HOT_SWITCH_CLOSE;
        public static final HotSwitchResult INTERCEPTED_BY_BUSINESS;
        public static final HotSwitchResult NOT_SERVER_TYPE;
        public static final HotSwitchResult NO_SERVER_DATA;
        public static final HotSwitchResult ON_ACTIVITY_TAB;
        public static final HotSwitchResult OPEN_SOURCE_CLOSE;
        public static final HotSwitchResult RECOMMEND_CONTAINER_TAB_CHANGE;
        public static final HotSwitchResult RIGHT_FIRST_ENTRANCE_CHANGED;
        public static final HotSwitchResult SUCCESS;
        public static final HotSwitchResult TIME_NOT_ALLOWED;
        public static final HotSwitchResult TOP_MALL_SHOWING;
        public static final HotSwitchResult WILL_BOTTOM_TAB_CHANGE;
        public static final HotSwitchResult WILL_REMOVE_CURRENT;
        public final int code;
        public final String message;

        public static EnumEntries<HotSwitchResult> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMessage() {
            return this.message;
        }

        public static HotSwitchResult[] values() {
            return (HotSwitchResult[]) $VALUES.clone();
        }

        static {
            HotSwitchResult hotSwitchResult = new HotSwitchResult("SUCCESS", 0, 0, "");
            SUCCESS = hotSwitchResult;
            HotSwitchResult hotSwitchResult2 = new HotSwitchResult("OPEN_SOURCE_CLOSE", 1, 1, "migrate to server switch not open");
            OPEN_SOURCE_CLOSE = hotSwitchResult2;
            HotSwitchResult hotSwitchResult3 = new HotSwitchResult("HOT_SWITCH_CLOSE", 2, 2, "hot switch not open");
            HOT_SWITCH_CLOSE = hotSwitchResult3;
            HotSwitchResult hotSwitchResult4 = new HotSwitchResult("NOT_SERVER_TYPE", 3, 3, "current not user server data");
            NOT_SERVER_TYPE = hotSwitchResult4;
            HotSwitchResult hotSwitchResult5 = new HotSwitchResult("TIME_NOT_ALLOWED", 4, 4, "timeout");
            TIME_NOT_ALLOWED = hotSwitchResult5;
            HotSwitchResult hotSwitchResult6 = new HotSwitchResult("WILL_BOTTOM_TAB_CHANGE", 5, 5, "will change bottom tabs");
            WILL_BOTTOM_TAB_CHANGE = hotSwitchResult6;
            HotSwitchResult hotSwitchResult7 = new HotSwitchResult("WILL_REMOVE_CURRENT", 6, 6, "will remove current top tab");
            WILL_REMOVE_CURRENT = hotSwitchResult7;
            HotSwitchResult hotSwitchResult8 = new HotSwitchResult("NO_SERVER_DATA", 7, 7, "target user has't server data");
            NO_SERVER_DATA = hotSwitchResult8;
            HotSwitchResult hotSwitchResult9 = new HotSwitchResult("ON_ACTIVITY_TAB", 8, 8, "can not hot switch on activity tab.");
            ON_ACTIVITY_TAB = hotSwitchResult9;
            HotSwitchResult hotSwitchResult10 = new HotSwitchResult("RIGHT_FIRST_ENTRANCE_CHANGED", 9, 9, "right first entrance changed.");
            RIGHT_FIRST_ENTRANCE_CHANGED = hotSwitchResult10;
            HotSwitchResult hotSwitchResult11 = new HotSwitchResult("RECOMMEND_CONTAINER_TAB_CHANGE", 10, 10, "recommend container id will change if hot switch");
            RECOMMEND_CONTAINER_TAB_CHANGE = hotSwitchResult11;
            HotSwitchResult hotSwitchResult12 = new HotSwitchResult("HAS_SHOW_EDIT_PANEL", 11, 11, "has showed edit panel.");
            HAS_SHOW_EDIT_PANEL = hotSwitchResult12;
            HotSwitchResult hotSwitchResult13 = new HotSwitchResult("EDIT_SYNC", 12, 12, "edit sync, do not hotswitch.");
            EDIT_SYNC = hotSwitchResult13;
            HotSwitchResult hotSwitchResult14 = new HotSwitchResult("TOP_MALL_SHOWING", 13, 13, "top mall is showing.");
            TOP_MALL_SHOWING = hotSwitchResult14;
            HotSwitchResult hotSwitchResult15 = new HotSwitchResult("CURRENT_TAB_NOT_SHOW", 14, 14, "current tab not show.");
            CURRENT_TAB_NOT_SHOW = hotSwitchResult15;
            HotSwitchResult hotSwitchResult16 = new HotSwitchResult("INTERCEPTED_BY_BUSINESS", 15, 15, "intercepted by business.");
            INTERCEPTED_BY_BUSINESS = hotSwitchResult16;
            HotSwitchResult[] hotSwitchResultArr = {hotSwitchResult, hotSwitchResult2, hotSwitchResult3, hotSwitchResult4, hotSwitchResult5, hotSwitchResult6, hotSwitchResult7, hotSwitchResult8, hotSwitchResult9, hotSwitchResult10, hotSwitchResult11, hotSwitchResult12, hotSwitchResult13, hotSwitchResult14, hotSwitchResult15, hotSwitchResult16};
            $VALUES = hotSwitchResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hotSwitchResultArr);
        }

        public static HotSwitchResult valueOf(String str) {
            return (HotSwitchResult) Enum.valueOf(HotSwitchResult.class, str);
        }

        public HotSwitchResult(String str, int i, int i2, String str2) {
            this.code = i2;
            this.message = str2;
        }
    }

    public static void LIZJ(HotSwitchResult result, String str) {
        Object objCreateFailure;
        int i;
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            if (result.getCode() == 0) {
                i = 0;
            } else {
                i = 1;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", result.getCode());
            jSONObject.put("message", result.getMessage());
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            C2208461BOv c2208461BOv = C2208461BOv.LIZ;
            jSONObject.put("switch_type", C2208461BOv.LIZJ());
            jSONObject.put("switch_strategy", 0);
            ApmAgent.monitorStatusAndEvent("monitor_home_tab_hot_switch", i, jSONObject, null, null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.mob.hom11", "mohotsw", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    public static void LIZIZ(int i, int i2, String str, boolean z) {
        Object objCreateFailure;
        try {
            C806920VeJ.LIZIZ.LIZLLL("HomeTabDataSLO", "monitorDataSource, isColdLaunch:" + z + " type:" + i + " errCode:" + i2 + " msg:" + str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i);
            jSONObject.put("is_cold_launch", z);
            jSONObject.put("error_code", i2);
            jSONObject.put("message", str);
            ApmAgent.monitorEvent("monitor_home_tab_source_type", jSONObject, null, null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.mob.hom11", "modso", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    public static void LIZ(String handler, long j, boolean z, boolean z2, Boolean bool, Long l) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(handler, "handler");
        try {
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            String str = "monitorDataHandlerCost, handler:" + handler + " cost:" + j + " isFirstLaunch:" + z;
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c806920VeJ.getClass();
                PLog.LJFF("HomeTabDataSLO", str);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("handler", handler);
            jSONObject.put("cost", j);
            jSONObject.put("isFirstLaunch", z);
            jSONObject.put("isSync", z2);
            if (bool != null) {
                jSONObject.put("isFinishBeforeTimeout", bool.booleanValue());
            }
            if (l != null) {
                jSONObject.put("timeLimit", l.longValue());
            }
            ApmAgent.monitorEvent("monitor_home_tab_data_handler_cost", jSONObject, null, null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.mob.hom11", "monitorDataHandlerCost", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }
}

package com.bytedance.bdp.app.miniapp.se.business.calendar;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.event.Event;

/* loaded from: classes30.dex */
public final class CalendarEventHelper {
    public static void LIZIZ(BdpAppContext bdpAppContext, OperateType operateType) {
        String str;
        Event.Builder builder = Event.builder("mp_calendar_operate_result", bdpAppContext, null, null);
        if (operateType != null) {
            str = operateType.type;
        } else {
            str = "";
        }
        builder.kv("operation_type", str);
        builder.kv("result_type", "success");
        builder.flush();
    }

    public enum OperateType {
        ADD("add"),
        CHECK("check"),
        DELETE("delete");

        public String type;

        OperateType(String str) {
            this.type = str;
        }
    }

    public static void LIZ(BdpAppContext bdpAppContext, OperateType operateType, String str) {
        String str2;
        Event.Builder builder = Event.builder("mp_calendar_operate_result", bdpAppContext, null, null);
        if (operateType != null) {
            str2 = operateType.type;
        } else {
            str2 = "";
        }
        builder.kv("operation_type", str2);
        builder.kv("result_type", "fail");
        builder.kv("error_msg", str);
        builder.flush();
    }
}

package com.bytedance.bdp.app.miniapp.se.cpapi.handler.pay;

import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.event.Event;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LynxModalEventHelper {
    public static final /* synthetic */ int LIZ = 0;

    public enum OPERATIONTYPE {
        OPEN("open"),
        UPDATE("update"),
        DESTROY("destroy");

        public final String desc;

        public final String getDesc() {
            return this.desc;
        }

        OPERATIONTYPE(String str) {
            this.desc = str;
        }
    }

    public enum STAGE {
        START("start"),
        ERROR("error"),
        OPEN("open"),
        CLOSE("close"),
        LOADSUCCESS("loadSuccess"),
        FAILED("failed"),
        SUCCESS("success"),
        ONBULLETVIEWRELEASE("onBulletViewRelease");

        public final String desc;

        public final String getDesc() {
            return this.desc;
        }

        STAGE(String str) {
            this.desc = str;
        }
    }

    public static void LIZ(BdpAppContext bdpAppContext, String str, String str2, OPERATIONTYPE operationtype, STAGE stage, String str3, Boolean bool) {
        long totalDuration;
        LoadStateManager loadStateManager;
        Intrinsics.checkNotNullParameter(operationtype, "operationtype");
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (bdpAppContext != null && (loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class)) != null) {
            totalDuration = loadStateManager.getTotalDuration();
        } else {
            totalDuration = -1;
        }
        Event.Builder builder = Event.builder("mp_open_lx_modal_stage", bdpAppContext, null, null);
        builder.kv("container_id", str);
        builder.kv("schema", str2);
        builder.kv("operationtype", operationtype.getDesc());
        builder.kv("stage", stage.getDesc());
        builder.kv("totalDuration", Long.valueOf(totalDuration));
        builder.kv("msg", str3);
        builder.kv("isShow", bool);
        builder.flush();
    }
}

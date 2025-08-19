package com.tt.miniapp.trust;

import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.event.Event;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BulletEventHelper {
    public static final BulletEventHelper INSTANCE = new BulletEventHelper();
    public static String EVENT_MP_BULLET_CONTAINER_STAGE = "mp_bullet_container_stage";

    public enum OPERATIONTYPE {
        OPEN("open"),
        CLOSE("close");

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
        PAGEREADY("pageReady"),
        GETSTRATEGOSRESPONSE("getStrategosResponse"),
        SUCCESS("success");

        public final String desc;

        public final String getDesc() {
            return this.desc;
        }

        STAGE(String str) {
            this.desc = str;
        }
    }

    public final String getEVENT_MP_BULLET_CONTAINER_STAGE() {
        return EVENT_MP_BULLET_CONTAINER_STAGE;
    }

    public final void setEVENT_MP_BULLET_CONTAINER_STAGE(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        EVENT_MP_BULLET_CONTAINER_STAGE = str;
    }

    public final void mpDynamicContainerStage(BdpAppContext bdpAppContext, String str, String str2, OPERATIONTYPE operationtype, STAGE stage, String str3) {
        long totalDuration;
        LoadStateManager loadStateManager;
        Intrinsics.checkNotNullParameter(operationtype, "operationtype");
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (bdpAppContext != null && (loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class)) != null) {
            totalDuration = loadStateManager.getTotalDuration();
        } else {
            totalDuration = -1;
        }
        Event.Builder builder = Event.builder(EVENT_MP_BULLET_CONTAINER_STAGE, bdpAppContext, null, null);
        builder.kv("container_id", str);
        builder.kv("schema", str2);
        builder.kv("operationtype", operationtype.getDesc());
        builder.kv("stage", stage.getDesc());
        builder.kv("totalDuration", Long.valueOf(totalDuration));
        builder.kv("msg", str3);
        builder.flush();
    }
}

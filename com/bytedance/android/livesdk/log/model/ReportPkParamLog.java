package com.bytedance.android.livesdk.log.model;

import kotlin.jvm.JvmStatic;

/* loaded from: classes34.dex */
public final class ReportPkParamLog {
    public static final Companion Companion = new Companion();
    public final LinkCrossRoomLog LIZ;

    @JvmStatic
    public static final ReportPkParamLog generateFrom(LinkCrossRoomLog linkCrossRoomLog) {
        return Companion.generateFrom(linkCrossRoomLog);
    }

    @JvmStatic
    public static final ReportPkParamLog generateFromCompat(Object obj) {
        return Companion.generateFromCompat(obj);
    }

    public final LinkCrossRoomLog getLinkCrossRoomLog() {
        return this.LIZ;
    }

    public static final class Companion {
        @JvmStatic
        public final ReportPkParamLog generateFrom(LinkCrossRoomLog linkCrossRoomLog) {
            return new ReportPkParamLog(linkCrossRoomLog);
        }

        @JvmStatic
        public final ReportPkParamLog generateFromCompat(Object obj) {
            LinkCrossRoomLog linkCrossRoomLog;
            if (obj instanceof LinkCrossRoomLog) {
                linkCrossRoomLog = (LinkCrossRoomLog) obj;
            } else {
                linkCrossRoomLog = null;
            }
            return new ReportPkParamLog(linkCrossRoomLog);
        }
    }

    public ReportPkParamLog(LinkCrossRoomLog linkCrossRoomLog) {
        this.LIZ = linkCrossRoomLog;
    }
}

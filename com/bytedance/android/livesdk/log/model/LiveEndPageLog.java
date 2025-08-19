package com.bytedance.android.livesdk.log.model;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveEndPageLog {
    public static final Companion Companion = new Companion();
    public final String LIZ = "";
    public final String LIZIZ = "";
    public final String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";

    public final String getFirstRequestPage() {
        return this.LIZJ;
    }

    public final String getOrder() {
        return this.LIZ;
    }

    public final String isAutoPlay() {
        return this.LIZIZ;
    }

    public final void setAnchorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public final void setInserted(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void setRoomId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }

    public static final class Companion {
        public final void pathLiveEndInsertedParams(LiveEndPageLog endPageLog, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(endPageLog, "endPageLog");
            if (map != null) {
                if (endPageLog.LIZLLL.length() > 0) {
                    map.put("is_inserted", endPageLog.LIZLLL);
                }
                if (endPageLog.LJ.length() > 0) {
                    map.put("lifve_end_anchor_id", endPageLog.LJ);
                }
                if (endPageLog.LJFF.length() > 0) {
                    map.put("live_end_room_id", endPageLog.LJFF);
                }
            }
        }
    }
}

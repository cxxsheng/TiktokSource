package com.bytedance.bdp.app.miniapp.se.subscribe.data;

import X.C1801930wsm;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class SubscribeResultModel {
    public final String LIZ;
    public final boolean LIZIZ;
    public final RejectReason LIZJ;
    public final boolean LIZLLL;
    public final JSONArray LJ;

    public enum RejectReason {
        USER("user"),
        SWITCH("switch"),
        SERVER("server"),
        REPEAT("repeat"),
        LIMIT("limit");

        public static final C1801930wsm Companion = new Object() { // from class: X.0wsm
        };
        public final String reason;

        public final String getReason() {
            return this.reason;
        }

        RejectReason(String str) {
            this.reason = str;
        }
    }

    public SubscribeResultModel(String templateId, boolean z, RejectReason rejectReason, boolean z2, JSONArray reminderList) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(reminderList, "reminderList");
        this.LIZ = templateId;
        this.LIZIZ = z;
        this.LIZJ = rejectReason;
        this.LIZLLL = z2;
        this.LJ = reminderList;
    }
}

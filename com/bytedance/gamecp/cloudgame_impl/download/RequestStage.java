package com.bytedance.gamecp.cloudgame_impl.download;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RequestStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestStage[] $VALUES;
    public static final RequestStage FAIL;
    public static final RequestStage IDLE;
    public static final RequestStage REQUESTING;
    public static final RequestStage SUC;

    public static EnumEntries<RequestStage> getEntries() {
        return $ENTRIES;
    }

    public static RequestStage[] values() {
        return (RequestStage[]) $VALUES.clone();
    }

    static {
        RequestStage requestStage = new RequestStage("IDLE", 0);
        IDLE = requestStage;
        RequestStage requestStage2 = new RequestStage("REQUESTING", 1);
        REQUESTING = requestStage2;
        RequestStage requestStage3 = new RequestStage("SUC", 2);
        SUC = requestStage3;
        RequestStage requestStage4 = new RequestStage("FAIL", 3);
        FAIL = requestStage4;
        RequestStage[] requestStageArr = {requestStage, requestStage2, requestStage3, requestStage4};
        $VALUES = requestStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestStageArr);
    }

    public static RequestStage valueOf(String str) {
        return (RequestStage) Enum.valueOf(RequestStage.class, str);
    }

    public RequestStage(String str, int i) {
    }
}

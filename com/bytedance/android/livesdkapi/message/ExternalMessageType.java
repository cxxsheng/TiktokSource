package com.bytedance.android.livesdkapi.message;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class ExternalMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExternalMessageType[] $VALUES;
    public static final ExternalMessageType EXTERNAL_COMMERCE;
    public static final ExternalMessageType EXTERNAL_END_ROOM;
    public static final ExternalMessageType EXTERNAL_FORMAT;
    public static final ExternalMessageType EXTERNAL_GAME_PROMOTE;
    public static final ExternalMessageType EXTERNAL_LIVE_INTERACTIVITY;
    public static final ExternalMessageType EXTERNAL_LIVE_LIFE;
    public static final ExternalMessageType EXTERNAL_LIVE_REVLINK;
    public static final ExternalMessageType EXTERNAL_SHOPPING;
    public static final ExternalMessageType LYNX_DYNAMIC_MESSAGE;
    public final int max;
    public final int min;

    public static EnumEntries<ExternalMessageType> getEntries() {
        return $ENTRIES;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    public static ExternalMessageType[] values() {
        return (ExternalMessageType[]) $VALUES.clone();
    }

    static {
        ExternalMessageType externalMessageType = new ExternalMessageType("EXTERNAL_COMMERCE", 0, 2001, 3000);
        EXTERNAL_COMMERCE = externalMessageType;
        ExternalMessageType externalMessageType2 = new ExternalMessageType("EXTERNAL_SHOPPING", 1, 1001, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        EXTERNAL_SHOPPING = externalMessageType2;
        ExternalMessageType externalMessageType3 = new ExternalMessageType("EXTERNAL_LIVE_LIFE", 2, 3001, ReportExperiment.REPORT_RANDOM_MAX);
        EXTERNAL_LIVE_LIFE = externalMessageType3;
        ExternalMessageType externalMessageType4 = new ExternalMessageType("EXTERNAL_LIVE_INTERACTIVITY", 3, 4001, 5000);
        EXTERNAL_LIVE_INTERACTIVITY = externalMessageType4;
        ExternalMessageType externalMessageType5 = new ExternalMessageType("EXTERNAL_LIVE_REVLINK", 4, 5001, 6000);
        EXTERNAL_LIVE_REVLINK = externalMessageType5;
        ExternalMessageType externalMessageType6 = new ExternalMessageType("EXTERNAL_GAME_PROMOTE", 5, 6001, 7000);
        EXTERNAL_GAME_PROMOTE = externalMessageType6;
        ExternalMessageType externalMessageType7 = new ExternalMessageType("LYNX_DYNAMIC_MESSAGE", 6, 7001, 8000);
        LYNX_DYNAMIC_MESSAGE = externalMessageType7;
        ExternalMessageType externalMessageType8 = new ExternalMessageType("EXTERNAL_END_ROOM", 7, 8001, 9000);
        EXTERNAL_END_ROOM = externalMessageType8;
        ExternalMessageType externalMessageType9 = new ExternalMessageType("EXTERNAL_FORMAT", 8, 9001, 10000);
        EXTERNAL_FORMAT = externalMessageType9;
        ExternalMessageType[] externalMessageTypeArr = {externalMessageType, externalMessageType2, externalMessageType3, externalMessageType4, externalMessageType5, externalMessageType6, externalMessageType7, externalMessageType8, externalMessageType9};
        $VALUES = externalMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(externalMessageTypeArr);
    }

    public static ExternalMessageType valueOf(String str) {
        return (ExternalMessageType) Enum.valueOf(ExternalMessageType.class, str);
    }

    public ExternalMessageType(String str, int i, int i2, int i3) {
        this.min = i2;
        this.max = i3;
    }
}

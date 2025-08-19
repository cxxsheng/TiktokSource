package com.ss.android.ugc.gamora.recorder.qrcode;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class QRCodeArg2 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QRCodeArg2[] $VALUES;
    public static final QRCodeArg2 RETRY_COUNT;
    public static final QRCodeArg2 SCAN_RESULT_NOTHING;
    public static final QRCodeArg2 SCAN_RESULT_SUCCESS;
    public static final QRCodeArg2 START_ANIMATION;
    public static final QRCodeArg2 START_SCAN;
    public static final QRCodeArg2 STOP_ANIMATION;
    public static final QRCodeArg2 STOP_SCAN;
    public final long value;

    public static EnumEntries<QRCodeArg2> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static QRCodeArg2[] values() {
        return (QRCodeArg2[]) $VALUES.clone();
    }

    static {
        QRCodeArg2 qRCodeArg2 = new QRCodeArg2("START_SCAN", 0, 1L);
        START_SCAN = qRCodeArg2;
        QRCodeArg2 qRCodeArg22 = new QRCodeArg2("STOP_SCAN", 1, 0L);
        STOP_SCAN = qRCodeArg22;
        QRCodeArg2 qRCodeArg23 = new QRCodeArg2("START_ANIMATION", 2, 1L);
        START_ANIMATION = qRCodeArg23;
        QRCodeArg2 qRCodeArg24 = new QRCodeArg2("STOP_ANIMATION", 3, 0L);
        STOP_ANIMATION = qRCodeArg24;
        QRCodeArg2 qRCodeArg25 = new QRCodeArg2("SCAN_RESULT_SUCCESS", 4, 1L);
        SCAN_RESULT_SUCCESS = qRCodeArg25;
        QRCodeArg2 qRCodeArg26 = new QRCodeArg2("SCAN_RESULT_NOTHING", 5, 0L);
        SCAN_RESULT_NOTHING = qRCodeArg26;
        QRCodeArg2 qRCodeArg27 = new QRCodeArg2("RETRY_COUNT", 6, -1L);
        RETRY_COUNT = qRCodeArg27;
        QRCodeArg2[] qRCodeArg2Arr = {qRCodeArg2, qRCodeArg22, qRCodeArg23, qRCodeArg24, qRCodeArg25, qRCodeArg26, qRCodeArg27};
        $VALUES = qRCodeArg2Arr;
        $ENTRIES = EnumEntriesKt.enumEntries(qRCodeArg2Arr);
    }

    public static QRCodeArg2 valueOf(String str) {
        return (QRCodeArg2) Enum.valueOf(QRCodeArg2.class, str);
    }

    public QRCodeArg2(String str, int i, long j) {
        this.value = j;
    }
}

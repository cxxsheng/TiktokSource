package com.ss.android.ugc.gamora.recorder.qrcode;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class QRCodeArg1 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QRCodeArg1[] $VALUES;
    public static final QRCodeArg1 CONFIG_RETRY_COUNT;
    public static final QRCodeArg1 CONTROL_SCAN;
    public static final QRCodeArg1 CONTROL_SCAN_ANIMATION;
    public static final QRCodeArg1 RECEIVE_RESULT;
    public final long value;

    public static EnumEntries<QRCodeArg1> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static QRCodeArg1[] values() {
        return (QRCodeArg1[]) $VALUES.clone();
    }

    static {
        QRCodeArg1 qRCodeArg1 = new QRCodeArg1("CONTROL_SCAN", 0, 1L);
        CONTROL_SCAN = qRCodeArg1;
        QRCodeArg1 qRCodeArg12 = new QRCodeArg1("CONTROL_SCAN_ANIMATION", 1, 2L);
        CONTROL_SCAN_ANIMATION = qRCodeArg12;
        QRCodeArg1 qRCodeArg13 = new QRCodeArg1("RECEIVE_RESULT", 2, 3L);
        RECEIVE_RESULT = qRCodeArg13;
        QRCodeArg1 qRCodeArg14 = new QRCodeArg1("CONFIG_RETRY_COUNT", 3, 4L);
        CONFIG_RETRY_COUNT = qRCodeArg14;
        QRCodeArg1[] qRCodeArg1Arr = {qRCodeArg1, qRCodeArg12, qRCodeArg13, qRCodeArg14};
        $VALUES = qRCodeArg1Arr;
        $ENTRIES = EnumEntriesKt.enumEntries(qRCodeArg1Arr);
    }

    public static QRCodeArg1 valueOf(String str) {
        return (QRCodeArg1) Enum.valueOf(QRCodeArg1.class, str);
    }

    public QRCodeArg1(String str, int i, long j) {
        this.value = j;
    }
}

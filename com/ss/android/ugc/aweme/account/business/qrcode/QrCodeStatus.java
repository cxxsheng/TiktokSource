package com.ss.android.ugc.aweme.account.business.qrcode;

import X.C797030V8g;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class QrCodeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QrCodeStatus[] $VALUES;
    public static final QrCodeStatus CONFIRMED;
    public static final C797030V8g Companion;
    public static final QrCodeStatus EXPIRED;
    public static final QrCodeStatus FAILED;
    public static final QrCodeStatus LOADING;
    public static final QrCodeStatus NEW;
    public static final QrCodeStatus REFUSED;
    public static final QrCodeStatus SCANNED;
    public final String status;

    public static EnumEntries<QrCodeStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static QrCodeStatus[] values() {
        return (QrCodeStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0V8g] */
    static {
        QrCodeStatus qrCodeStatus = new QrCodeStatus("LOADING", 0, "loading");
        LOADING = qrCodeStatus;
        QrCodeStatus qrCodeStatus2 = new QrCodeStatus("EXPIRED", 1, "expired");
        EXPIRED = qrCodeStatus2;
        QrCodeStatus qrCodeStatus3 = new QrCodeStatus("SCANNED", 2, "scanned");
        SCANNED = qrCodeStatus3;
        QrCodeStatus qrCodeStatus4 = new QrCodeStatus("REFUSED", 3, "refused");
        REFUSED = qrCodeStatus4;
        QrCodeStatus qrCodeStatus5 = new QrCodeStatus("CONFIRMED", 4, "confirmed");
        CONFIRMED = qrCodeStatus5;
        QrCodeStatus qrCodeStatus6 = new QrCodeStatus("FAILED", 5, "failed");
        FAILED = qrCodeStatus6;
        QrCodeStatus qrCodeStatus7 = new QrCodeStatus("NEW", 6, "new");
        NEW = qrCodeStatus7;
        QrCodeStatus[] qrCodeStatusArr = {qrCodeStatus, qrCodeStatus2, qrCodeStatus3, qrCodeStatus4, qrCodeStatus5, qrCodeStatus6, qrCodeStatus7};
        $VALUES = qrCodeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qrCodeStatusArr);
        Companion = new Object() { // from class: X.0V8g
        };
    }

    public static QrCodeStatus valueOf(String str) {
        return (QrCodeStatus) Enum.valueOf(QrCodeStatus.class, str);
    }

    public QrCodeStatus(String str, int i, String str2) {
        this.status = str2;
    }
}

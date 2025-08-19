package com.ss.android.ugc.aweme.specact.pendant.method;

import X.C2310781FQj;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes47.dex */
public final class UpdateKProjectStateMethodImpl {
    public static final AtomicInteger LIZ = new AtomicInteger(0);
    public static final AtomicInteger LIZIZ = new AtomicInteger(0);
    public static final AtomicInteger LIZJ = new AtomicInteger(0);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class KProjectStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ KProjectStatus[] $VALUES;
        public static final KProjectStatus CONTENT;
        public static final KProjectStatus COUNT;
        public static final C2310781FQj Companion;
        public static final KProjectStatus NORMAL;
        public static final KProjectStatus UNFETCH;
        public final int status;

        public static EnumEntries<KProjectStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getStatus() {
            return this.status;
        }

        public static KProjectStatus[] values() {
            return (KProjectStatus[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [X.1FQj] */
        static {
            KProjectStatus kProjectStatus = new KProjectStatus("CONTENT", 0, 0);
            CONTENT = kProjectStatus;
            KProjectStatus kProjectStatus2 = new KProjectStatus("COUNT", 1, 1);
            COUNT = kProjectStatus2;
            KProjectStatus kProjectStatus3 = new KProjectStatus("UNFETCH", 2, 2);
            UNFETCH = kProjectStatus3;
            KProjectStatus kProjectStatus4 = new KProjectStatus("NORMAL", 3, 3);
            NORMAL = kProjectStatus4;
            KProjectStatus[] kProjectStatusArr = {kProjectStatus, kProjectStatus2, kProjectStatus3, kProjectStatus4};
            $VALUES = kProjectStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(kProjectStatusArr);
            Companion = new Object() { // from class: X.1FQj
            };
        }

        public static KProjectStatus valueOf(String str) {
            return (KProjectStatus) Enum.valueOf(KProjectStatus.class, str);
        }

        public KProjectStatus(String str, int i, int i2) {
            this.status = i2;
        }
    }
}

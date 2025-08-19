package com.ss.android.ugc.aweme.feed;

import X.InterfaceC1073100dvF;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes18.dex */
public final class FeedExposureStatusManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(364));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExposureStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExposureStatus[] $VALUES;
        public static final ExposureStatus INVALID;
        public static final ExposureStatus NOT_INTERESTED;
        public static final ExposureStatus UN_EXPOSURE;
        public static final ExposureStatus VALID;
        public final int value;

        public static EnumEntries<ExposureStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ExposureStatus[] values() {
            return (ExposureStatus[]) $VALUES.clone();
        }

        static {
            ExposureStatus exposureStatus = new ExposureStatus("UN_EXPOSURE", 0, 0);
            UN_EXPOSURE = exposureStatus;
            ExposureStatus exposureStatus2 = new ExposureStatus("VALID", 1, 1);
            VALID = exposureStatus2;
            ExposureStatus exposureStatus3 = new ExposureStatus("INVALID", 2, 2);
            INVALID = exposureStatus3;
            ExposureStatus exposureStatus4 = new ExposureStatus("NOT_INTERESTED", 3, 3);
            NOT_INTERESTED = exposureStatus4;
            ExposureStatus[] exposureStatusArr = {exposureStatus, exposureStatus2, exposureStatus3, exposureStatus4};
            $VALUES = exposureStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(exposureStatusArr);
        }

        public static ExposureStatus valueOf(String str) {
            return (ExposureStatus) Enum.valueOf(ExposureStatus.class, str);
        }

        public ExposureStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static void LIZIZ(Aweme aweme, String str) {
        if (aweme != null && aweme.getExposureStatusForIM() == ExposureStatus.VALID.getValue()) {
            return;
        }
        LIZ(str, aweme, ExposureStatus.VALID.getValue());
    }

    public static void LIZ(String str, Aweme aweme, int i) {
        List list = (List) LIZ.getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((InterfaceC1073100dvF) obj).LIZ(aweme, str)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC1073100dvF) it.next()).LIZIZ(i);
            }
        }
    }
}

package com.ss.android.ugc.aweme.location.permission.guide;

import X.C2401111IsM;
import X.InterfaceC20545415Kv;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes38.dex */
public final class GuideAnimUtil {
    public static final InterfaceC20545415Kv LIZ = C2401111IsM.LIZIZ.LLLL("aweme_location_float_guide_anim");

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnimType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimType[] $VALUES;
        public static final AnimType PERMISSION;
        public static final AnimType SERVICE;
        public final String reportName;

        public static EnumEntries<AnimType> getEntries() {
            return $ENTRIES;
        }

        public final String getReportName() {
            return this.reportName;
        }

        public static AnimType[] values() {
            return (AnimType[]) $VALUES.clone();
        }

        static {
            AnimType animType = new AnimType("PERMISSION", 0, "permission");
            PERMISSION = animType;
            AnimType animType2 = new AnimType("SERVICE", 1, "service");
            SERVICE = animType2;
            AnimType[] animTypeArr = {animType, animType2};
            $VALUES = animTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animTypeArr);
        }

        public static AnimType valueOf(String str) {
            return (AnimType) Enum.valueOf(AnimType.class, str);
        }

        public AnimType(String str, int i, String str2) {
            this.reportName = str2;
        }
    }
}

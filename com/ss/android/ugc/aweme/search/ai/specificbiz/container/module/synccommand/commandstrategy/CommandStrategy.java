package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.synccommand.commandstrategy;

import X.C1215120hcJ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes20.dex */
public interface CommandStrategy {
    void LIZ(C1215120hcJ c1215120hcJ);

    CMDCode LIZIZ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes45.dex */
    public static final class CMDCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CMDCode[] $VALUES;
        public static final CMDCode DEFAULT;
        public static final CMDCode SHOW_TIPS;
        public final int code;

        public static EnumEntries<CMDCode> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public static CMDCode[] values() {
            return (CMDCode[]) $VALUES.clone();
        }

        static {
            CMDCode cMDCode = new CMDCode("DEFAULT", 0, 0);
            DEFAULT = cMDCode;
            CMDCode cMDCode2 = new CMDCode("SHOW_TIPS", 1, 200001);
            SHOW_TIPS = cMDCode2;
            CMDCode[] cMDCodeArr = {cMDCode, cMDCode2};
            $VALUES = cMDCodeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cMDCodeArr);
        }

        public static CMDCode valueOf(String str) {
            return (CMDCode) Enum.valueOf(CMDCode.class, str);
        }

        public CMDCode(String str, int i, int i2) {
            this.code = i2;
        }
    }
}

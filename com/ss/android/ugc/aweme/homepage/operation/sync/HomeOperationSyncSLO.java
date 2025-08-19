package com.ss.android.ugc.aweme.homepage.operation.sync;

import X.C561490LtQ;
import X.InterfaceC561500LtR;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HomeOperationSyncSLO extends C561490LtQ {
    public static final HomeOperationSyncSLO LJ = new HomeOperationSyncSLO();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Error implements InterfaceC561500LtR {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Error[] $VALUES;
        public static final Error JSON_PARSE_ERROR;
        public static final Error MERGE_ERROR;
        public final int errorCode;
        public final String errorDesc;
        public final int statusCode = getErrorCode() / 1000;

        public static EnumEntries<Error> getEntries() {
            return $ENTRIES;
        }

        @Override // X.InterfaceC561500LtR
        public int getErrorCode() {
            return this.errorCode;
        }

        @Override // X.InterfaceC561500LtR
        public String getErrorDesc() {
            return this.errorDesc;
        }

        @Override // X.InterfaceC561500LtR
        public int getStatusCode() {
            return this.statusCode;
        }

        public static Error[] values() {
            return (Error[]) $VALUES.clone();
        }

        static {
            Error error = new Error("JSON_PARSE_ERROR", 0, 4001, "json parse error");
            JSON_PARSE_ERROR = error;
            Error error2 = new Error("MERGE_ERROR", 1, 8001, "merge error");
            MERGE_ERROR = error2;
            Error[] errorArr = {error, error2};
            $VALUES = errorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorArr);
        }

        public static Error valueOf(String str) {
            return (Error) Enum.valueOf(Error.class, str);
        }

        public Error(String str, int i, int i2, String str2) {
            this.errorCode = i2;
            this.errorDesc = str2;
        }
    }

    public HomeOperationSyncSLO() {
        super("homepage_bytesync");
    }

    public static void LJI(HomeOperationSyncSLO homeOperationSyncSLO, InterfaceC561500LtR result, String str) {
        homeOperationSyncSLO.getClass();
        Intrinsics.checkNotNullParameter(result, "result");
        homeOperationSyncSLO.LJFF(result, null, str);
    }
}

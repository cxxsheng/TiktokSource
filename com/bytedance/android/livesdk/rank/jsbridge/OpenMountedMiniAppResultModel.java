package com.bytedance.android.livesdk.rank.jsbridge;

import com.bytedance.android.live.browser.jsbridge.base.IResultCode;
import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes8.dex */
public final class OpenMountedMiniAppResultModel implements IResultModel {
    public static final OpenMountedMiniAppResultModel LIZIZ;
    public static final OpenMountedMiniAppResultModel LIZJ;

    @SerializedName("code")
    public Code LIZ = Code.Success;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Code implements IResultCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Code[] $VALUES;
        public static final Code Failed;
        public static final Code Success;
        public final int value;

        public static EnumEntries<Code> getEntries() {
            return $ENTRIES;
        }

        @Override // com.bytedance.android.live.browser.jsbridge.base.IResultCode
        public int getCode() {
            return this.value;
        }

        public final int getValue() {
            return this.value;
        }

        public static Code[] values() {
            return (Code[]) $VALUES.clone();
        }

        static {
            Code code = new Code("Success", 0, 1);
            Success = code;
            Code code2 = new Code("Failed", 1, 0);
            Failed = code2;
            Code[] codeArr = {code, code2};
            $VALUES = codeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(codeArr);
        }

        public static Code valueOf(String str) {
            return (Code) Enum.valueOf(Code.class, str);
        }

        public Code(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    static {
        OpenMountedMiniAppResultModel openMountedMiniAppResultModel = new OpenMountedMiniAppResultModel();
        openMountedMiniAppResultModel.LIZ = Code.Success;
        LIZIZ = openMountedMiniAppResultModel;
        OpenMountedMiniAppResultModel openMountedMiniAppResultModel2 = new OpenMountedMiniAppResultModel();
        openMountedMiniAppResultModel2.LIZ = Code.Failed;
        LIZJ = openMountedMiniAppResultModel2;
    }
}

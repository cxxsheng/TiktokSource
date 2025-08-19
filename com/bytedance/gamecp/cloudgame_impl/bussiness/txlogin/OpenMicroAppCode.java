package com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin;

import X.C12BU;
import X.C826900WPd;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class OpenMicroAppCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenMicroAppCode[] $VALUES;
    public static final C12BU Companion;
    public static final OpenMicroAppCode QQ_NO_INSTALL;
    public static final OpenMicroAppCode SUCCESS;
    public static final OpenMicroAppCode UN_KNOW_FAIL;
    public static final OpenMicroAppCode WX_NO_INSTALL;
    public final int code;
    public final String msg;

    public static EnumEntries<OpenMicroAppCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public static OpenMicroAppCode[] values() {
        return (OpenMicroAppCode[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.12BU] */
    static {
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134c6);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        OpenMicroAppCode openMicroAppCode = new OpenMicroAppCode("UN_KNOW_FAIL", 0, -100, strLJIIJ);
        UN_KNOW_FAIL = openMicroAppCode;
        OpenMicroAppCode openMicroAppCode2 = new OpenMicroAppCode("SUCCESS", 1, 0, "");
        SUCCESS = openMicroAppCode2;
        String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f11356a);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
        OpenMicroAppCode openMicroAppCode3 = new OpenMicroAppCode("WX_NO_INSTALL", 2, -1, strLJIIJ2);
        WX_NO_INSTALL = openMicroAppCode3;
        String strLJIIJ3 = C826900WPd.LJIIJ(R.string.__res_0x7f113569);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ3, "getString(...)");
        OpenMicroAppCode openMicroAppCode4 = new OpenMicroAppCode("QQ_NO_INSTALL", 3, -1, strLJIIJ3);
        QQ_NO_INSTALL = openMicroAppCode4;
        OpenMicroAppCode[] openMicroAppCodeArr = {openMicroAppCode, openMicroAppCode2, openMicroAppCode3, openMicroAppCode4};
        $VALUES = openMicroAppCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openMicroAppCodeArr);
        Companion = new Object() { // from class: X.12BU
        };
    }

    public static OpenMicroAppCode valueOf(String str) {
        return (OpenMicroAppCode) Enum.valueOf(OpenMicroAppCode.class, str);
    }

    public OpenMicroAppCode(String str, int i, int i2, String str2) {
        this.code = i2;
        this.msg = str2;
    }
}

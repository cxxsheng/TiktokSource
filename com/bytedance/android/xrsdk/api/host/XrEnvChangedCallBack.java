package com.bytedance.android.xrsdk.api.host;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public interface XrEnvChangedCallBack {
    void LIZ(int i, boolean z);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class XrEnvType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XrEnvType[] $VALUES;
        public static final XrEnvType TEEN_MODE;
        public final int value = 0;

        public static EnumEntries<XrEnvType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static XrEnvType[] values() {
            return (XrEnvType[]) $VALUES.clone();
        }

        static {
            XrEnvType xrEnvType = new XrEnvType();
            TEEN_MODE = xrEnvType;
            XrEnvType[] xrEnvTypeArr = {xrEnvType};
            $VALUES = xrEnvTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xrEnvTypeArr);
        }

        public static XrEnvType valueOf(String str) {
            return (XrEnvType) Enum.valueOf(XrEnvType.class, str);
        }
    }
}

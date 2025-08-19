package com.bytedance.caijing.sdk.infra.base.api.hybridkit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ContainerErrorType implements IErrorInfo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerErrorType[] $VALUES;
    public final String errorCode;
    public final String errorMsg;
    public static final ContainerErrorType Failed = new ContainerErrorType("Failed", 0, "", "");
    public static final ContainerErrorType TIMEOUT = new ContainerErrorType("TIMEOUT", 1, "1001", "load timeout!");
    public static final ContainerErrorType LYNX_KIT_SERVICE_IS_NULL = new ContainerErrorType("LYNX_KIT_SERVICE_IS_NULL", 2, "1002", "lynx kit service is null!");
    public static final ContainerErrorType ENGINE_CONTEXT_IS_NULL = new ContainerErrorType("ENGINE_CONTEXT_IS_NULL", 3, "1003", "engine context is null!");

    public static final /* synthetic */ ContainerErrorType[] $values() {
        return new ContainerErrorType[]{Failed, TIMEOUT, LYNX_KIT_SERVICE_IS_NULL, ENGINE_CONTEXT_IS_NULL};
    }

    public static EnumEntries<ContainerErrorType> getEntries() {
        return $ENTRIES;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.hybridkit.IErrorInfo
    public String errorCode() {
        return this.errorCode;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.hybridkit.IErrorInfo
    public String errorMsg() {
        return this.errorMsg;
    }

    public final boolean isTimeout() {
        if (this == TIMEOUT) {
            return true;
        }
        return false;
    }

    public static ContainerErrorType[] values() {
        return (ContainerErrorType[]) $VALUES.clone();
    }

    static {
        ContainerErrorType[] containerErrorTypeArr$values = $values();
        $VALUES = containerErrorTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(containerErrorTypeArr$values);
    }

    public static ContainerErrorType valueOf(String str) {
        return (ContainerErrorType) Enum.valueOf(ContainerErrorType.class, str);
    }

    public ContainerErrorType(String str, int i, String str2, String str3) {
        this.errorCode = str2;
        this.errorMsg = str3;
    }
}

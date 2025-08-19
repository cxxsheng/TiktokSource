package com.bytedance.android.shopping.store.tabkit.ssr;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SSRModel {
    public Integer errorCode;
    public String errorMsg;
    public Integer errorNetCode;
    public byte[] hydrateBytes;
    public String hydrateData;
    public String hydrateHash;
    public String hydrateUrl;
    public byte[] ssrData;
    public Map<String, Long> timingData;

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final Integer getErrorNetCode() {
        return this.errorNetCode;
    }

    public final byte[] getHydrateBytes() {
        return this.hydrateBytes;
    }

    public final String getHydrateData() {
        return this.hydrateData;
    }

    public final String getHydrateHash() {
        return this.hydrateHash;
    }

    public final String getHydrateUrl() {
        return this.hydrateUrl;
    }

    public final byte[] getSsrData() {
        return this.ssrData;
    }

    public final Map<String, Long> getTimingData() {
        return this.timingData;
    }

    public SSRModel() {
        this(null, null, null, null, null, new LinkedHashMap(), null, null, null);
    }

    public final void setErrorCode(Integer num) {
        this.errorCode = num;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setErrorNetCode(Integer num) {
        this.errorNetCode = num;
    }

    public final void setHydrateBytes(byte[] bArr) {
        this.hydrateBytes = bArr;
    }

    public final void setHydrateData(String str) {
        this.hydrateData = str;
    }

    public final void setHydrateHash(String str) {
        this.hydrateHash = str;
    }

    public final void setHydrateUrl(String str) {
        this.hydrateUrl = str;
    }

    public final void setSsrData(byte[] bArr) {
        this.ssrData = bArr;
    }

    public final void setTimingData(Map<String, Long> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.timingData = map;
    }

    public SSRModel(byte[] bArr, String str, String str2, String str3, byte[] bArr2, Map<String, Long> timingData, Integer num, String str4, Integer num2) {
        Intrinsics.checkNotNullParameter(timingData, "timingData");
        this.ssrData = bArr;
        this.hydrateData = str;
        this.hydrateUrl = str2;
        this.hydrateHash = str3;
        this.hydrateBytes = bArr2;
        this.timingData = timingData;
        this.errorCode = num;
        this.errorMsg = str4;
        this.errorNetCode = num2;
    }
}

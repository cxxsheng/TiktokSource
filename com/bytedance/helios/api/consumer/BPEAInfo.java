package com.bytedance.helios.api.consumer;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class BPEAInfo {
    public String certToken;
    public String entryToken;
    public Map<String, ? extends Object> extra;

    private Object[] getObjects() {
        return new Object[]{this.certToken, this.entryToken, this.extra};
    }

    public final BPEAInfo copy(String str, String str2, Map<String, ? extends Object> map) {
        return new BPEAInfo(str, str2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BPEAInfo) {
            return CheckNpe.checkEqual(((BPEAInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BPEAInfo:%s,%s,%s", getObjects());
    }

    public final String getCertToken() {
        return this.certToken;
    }

    public final String getEntryToken() {
        return this.entryToken;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final void setCertToken(String str) {
        this.certToken = str;
    }

    public final void setEntryToken(String str) {
        this.entryToken = str;
    }

    public final void setExtra(Map<String, ? extends Object> map) {
        this.extra = map;
    }

    public BPEAInfo(String str, String str2, Map<String, ? extends Object> map) {
        this.certToken = str;
        this.entryToken = str2;
        this.extra = map;
    }
}

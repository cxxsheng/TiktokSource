package com.bytedance.timon.log.codec_v2;

import X.C1249640iVz;
import X.C1250410iXE;
import X.C1296300jjF;

/* loaded from: classes21.dex */
public final class ApiCall implements TagBody {
    public static final C1249640iVz Companion = new C1249640iVz();
    public final int apiId;
    public final byte appMode;
    public final boolean isDowngrade;
    public final String params;
    public String sceneContext;
    public int timestamp;
    public final String token;
    public final TraceType traceType;
    public int[] traceValues;

    public enum TraceType {
        unknown,
        hashToken,
        stackHash
    }

    public final int getApiId() {
        return this.apiId;
    }

    public final byte getAppMode() {
        return this.appMode;
    }

    public final String getParams() {
        return this.params;
    }

    public final String getSceneContext() {
        return this.sceneContext;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public Tag getTag() {
        return Tag.ApiCall;
    }

    public final int getTimestamp() {
        return this.timestamp;
    }

    public final String getToken() {
        return this.token;
    }

    public final TraceType getTraceType() {
        return this.traceType;
    }

    public final int[] getTraceValues() {
        return this.traceValues;
    }

    public final boolean isDowngrade() {
        return this.isDowngrade;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public int length() {
        return C1250410iXE.LIZ(this);
    }

    public final void setSceneContext(String str) {
        this.sceneContext = str;
    }

    public final void setTimestamp(int i) {
        this.timestamp = i;
    }

    public final void setTraceValues(int[] iArr) {
        this.traceValues = iArr;
    }

    @Override // com.bytedance.timon.log.codec_v2.TagBody
    public void pack(C1296300jjF c1296300jjF) {
        c1296300jjF.LJI(this.timestamp);
        c1296300jjF.LIZLLL(this.isDowngrade);
        c1296300jjF.LJI(this.apiId);
        c1296300jjF.LJIIIZ(this.token);
        c1296300jjF.LJIIIZ(this.params);
        c1296300jjF.LJ(this.appMode);
        c1296300jjF.LJ((byte) this.traceType.ordinal());
        c1296300jjF.LJII(this.traceValues);
    }

    public ApiCall(int i, boolean z, int i2, String str, String str2, byte b, TraceType traceType, int[] iArr) {
        this.timestamp = i;
        this.isDowngrade = z;
        this.apiId = i2;
        this.token = str;
        this.params = str2;
        this.appMode = b;
        this.traceType = traceType;
        this.traceValues = iArr;
    }
}

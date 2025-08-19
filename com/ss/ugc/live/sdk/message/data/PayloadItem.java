package com.ss.ugc.live.sdk.message.data;

import X.C1603020rhx;
import java.util.List;

/* loaded from: classes44.dex */
public class PayloadItem {
    public List<C1603020rhx> headers;
    public long logId;
    public int method;
    public byte[] payload;
    public String payloadEncoding;
    public String payloadType;
    public long receiveTime;
    public long seqId;
    public int service;

    public List<C1603020rhx> getHeaders() {
        return this.headers;
    }

    public long getLogId() {
        return this.logId;
    }

    public int getMethod() {
        return this.method;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    public String getPayloadEncoding() {
        return this.payloadEncoding;
    }

    public String getPayloadType() {
        return this.payloadType;
    }

    public long getSeqId() {
        return this.seqId;
    }

    public int getService() {
        return this.service;
    }

    public void setHeaders(List<C1603020rhx> list) {
        this.headers = list;
    }

    public void setLogId(long j) {
        this.logId = j;
    }

    public void setMethod(int i) {
        this.method = i;
    }

    public void setPayload(byte[] bArr) {
        this.payload = bArr;
    }

    public void setPayloadEncoding(String str) {
        this.payloadEncoding = str;
    }

    public void setPayloadType(String str) {
        this.payloadType = str;
    }

    public void setSeqId(long j) {
        this.seqId = j;
    }

    public void setService(int i) {
        this.service = i;
    }

    public PayloadItem(String str, String str2, byte[] bArr, List<C1603020rhx> list, long j, long j2) {
        this.payloadType = str;
        this.payloadEncoding = str2;
        this.payload = bArr;
        this.headers = list;
        this.logId = j;
        this.seqId = j2;
    }

    public PayloadItem(int i, int i2, String str, String str2, byte[] bArr, List<C1603020rhx> list, long j, long j2) {
        this.service = i;
        this.method = i2;
        this.payloadType = str;
        this.payloadEncoding = str2;
        this.payload = bArr;
        this.headers = list;
        this.logId = j;
        this.seqId = j2;
    }
}

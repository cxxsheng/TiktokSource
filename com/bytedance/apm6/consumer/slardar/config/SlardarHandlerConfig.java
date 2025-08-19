package com.bytedance.apm6.consumer.slardar.config;

import android.text.TextUtils;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class SlardarHandlerConfig {
    public int compressType;
    public List<String> doubleSendUrlList;
    public List<String> exceptionUrl;
    public boolean isEncrypt = true;
    public boolean isUploadInternalExcetpion = true;
    public int keepDays;
    public int maxSizeMB;
    public long onceReportMaxSizeBytes;
    public long reportInterval;
    public List<String> reportUrlList;
    public List<String> traceReportUrl;

    public int getCompressType() {
        return this.compressType;
    }

    public List<String> getDoubleSendUrlList() {
        return this.doubleSendUrlList;
    }

    public List<String> getExceptionUrl() {
        return this.exceptionUrl;
    }

    public int getKeepDays() {
        return this.keepDays;
    }

    public int getMaxSizeMB() {
        return this.maxSizeMB;
    }

    public long getOnceReportMaxSizeBytes() {
        return this.onceReportMaxSizeBytes;
    }

    public long getReportInterval() {
        return this.reportInterval;
    }

    public List<String> getReportUrlList() {
        return this.reportUrlList;
    }

    public List<String> getTraceReportUrl() {
        return this.traceReportUrl;
    }

    public boolean isEncrypt() {
        return this.isEncrypt;
    }

    public boolean isUploadInternalException() {
        return this.isUploadInternalExcetpion;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlardarHandlerConfig{onceReportMaxSizeBytes=");
        sb.append(this.onceReportMaxSizeBytes);
        sb.append(", reportUrlList=");
        sb.append(this.reportUrlList);
        sb.append(", exceptionUrl=");
        sb.append(this.exceptionUrl);
        sb.append(", traceReportUrl=");
        sb.append(this.traceReportUrl);
        sb.append(", isEncrypt=");
        sb.append(this.isEncrypt);
        sb.append(", isUploadInternalExcetpion=");
        sb.append(this.isUploadInternalExcetpion);
        sb.append(", reportInterval=");
        sb.append(this.reportInterval);
        sb.append(", maxSizeMB=");
        sb.append(this.maxSizeMB);
        sb.append(", keepDays=");
        sb.append(this.keepDays);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCompressType(int i) {
        this.compressType = i;
    }

    public void setEncrypt(boolean z) {
        this.isEncrypt = z;
    }

    public void setKeepDays(int i) {
        this.keepDays = i;
    }

    public void setMaxSizeMB(int i) {
        this.maxSizeMB = i;
    }

    public void setOnceReportMaxSizeBytes(long j) {
        this.onceReportMaxSizeBytes = j;
    }

    public void setReportInterval(long j) {
        this.reportInterval = j;
    }

    public void setUploadInternalException(boolean z) {
        this.isUploadInternalExcetpion = z;
    }

    public void setDoubleSendUrlList(List<String> list) {
        if (ListUtils.LIZIZ(list)) {
            return;
        }
        this.doubleSendUrlList = list;
    }

    public void setReportUrlList(List<String> list) {
        if (ListUtils.LIZIZ(list)) {
            return;
        }
        this.reportUrlList = list;
    }

    public void setExceptionUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.exceptionUrl = arrayList;
        arrayList.add(str);
    }

    public void setTraceReportUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.traceReportUrl = arrayList;
        arrayList.add(str);
    }
}

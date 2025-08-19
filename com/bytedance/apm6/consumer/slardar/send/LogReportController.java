package com.bytedance.apm6.consumer.slardar.send;

import com.bytedance.apm6.consumer.slardar.config.SlardarHandlerConfig;
import com.bytedance.apm6.util.ListUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class LogReportController {
    public static final long[] RETRY_INTERVALS = {120000, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, 600000, 1800000, 3600000};
    public SlardarHandlerConfig config;
    public List<String> doubleSendUrlList;
    public List<String> exceptionUrlList;
    public List<String> reportUrlList;
    public List<String> traceUrlList;

    public static class InnerHolder {
        public static LogReportController instance = new LogReportController();
    }

    public static LogReportController getInstance() {
        return InnerHolder.instance;
    }

    public boolean isEncrypt() {
        SlardarHandlerConfig slardarHandlerConfig = this.config;
        if (slardarHandlerConfig != null) {
            return slardarHandlerConfig.isEncrypt();
        }
        return true;
    }

    public LogReportController() {
        this.reportUrlList = new ArrayList();
        this.doubleSendUrlList = new ArrayList();
        this.traceUrlList = new ArrayList();
        this.exceptionUrlList = new ArrayList();
    }

    public List<String> getDoubleSendUrlList() {
        SlardarHandlerConfig slardarHandlerConfig = this.config;
        if (slardarHandlerConfig != null && !ListUtils.LIZIZ(slardarHandlerConfig.getDoubleSendUrlList())) {
            return this.config.getDoubleSendUrlList();
        }
        return this.doubleSendUrlList;
    }

    public List<String> getExceptionUrlList() {
        SlardarHandlerConfig slardarHandlerConfig = this.config;
        if (slardarHandlerConfig != null && !ListUtils.LIZIZ(slardarHandlerConfig.getExceptionUrl())) {
            return this.config.getExceptionUrl();
        }
        return this.exceptionUrlList;
    }

    public List<String> getReportList() {
        SlardarHandlerConfig slardarHandlerConfig = this.config;
        if (slardarHandlerConfig != null && !ListUtils.LIZIZ(slardarHandlerConfig.getReportUrlList())) {
            return this.config.getReportUrlList();
        }
        return this.reportUrlList;
    }

    public List<String> getTraceUrlList() {
        SlardarHandlerConfig slardarHandlerConfig = this.config;
        if (slardarHandlerConfig != null && !ListUtils.LIZIZ(slardarHandlerConfig.getTraceReportUrl())) {
            return this.config.getTraceReportUrl();
        }
        return this.traceUrlList;
    }

    public void updateConfig(SlardarHandlerConfig slardarHandlerConfig) {
        this.config = slardarHandlerConfig;
    }

    public long getRetryInterval(int i) {
        int i2 = i - 1;
        if (i2 < 0) {
            return 0L;
        }
        long[] jArr = RETRY_INTERVALS;
        if (i2 >= jArr.length) {
            return jArr[jArr.length - 1];
        }
        return jArr[i2];
    }

    public void setDefaultExceptionUrlList(List<String> list) {
        if (ListUtils.LIZIZ(list)) {
            return;
        }
        this.exceptionUrlList.clear();
        this.exceptionUrlList.addAll(list);
    }

    public void setDefaultReportUrlList(List<String> list) {
        if (ListUtils.LIZIZ(list)) {
            return;
        }
        this.reportUrlList.clear();
        this.reportUrlList.addAll(list);
    }

    public void setDoubleSendUrlList(List<String> list) {
        if (ListUtils.LIZIZ(list)) {
            return;
        }
        this.doubleSendUrlList.clear();
        this.doubleSendUrlList.addAll(list);
    }

    public void setTraceReportUrlList(List<String> list) {
        if (ListUtils.LIZIZ(list)) {
            return;
        }
        this.traceUrlList.clear();
        this.traceUrlList.addAll(list);
    }
}

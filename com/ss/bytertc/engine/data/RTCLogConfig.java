package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes6.dex */
public class RTCLogConfig {
    public int logFileSize;
    public String logFilenamePrefix;
    public LocalLogLevel logLevel;
    public String logPath;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCLogConfig{log_level='");
        sb.append(this.logLevel);
        sb.append('\'');
        sb.append(", log_path='");
        sb.append(this.logPath);
        sb.append('\'');
        sb.append(", log_file_size='");
        sb.append(this.logFileSize);
        sb.append('\'');
        sb.append(", log_filename_prefix='");
        sb.append(this.logFilenamePrefix);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RTCLogConfig(String str) {
        this.logFileSize = 10;
        this.logLevel = LocalLogLevel.WARNING;
        this.logPath = str;
    }

    public static RTCLogConfig create(LocalLogLevel localLogLevel, String str, int i, String str2) {
        return new RTCLogConfig(localLogLevel, str, i, str2);
    }

    public RTCLogConfig(LocalLogLevel localLogLevel, String str, int i, String str2) {
        this.logFileSize = 10;
        this.logLevel = localLogLevel;
        this.logPath = str;
        this.logFileSize = i;
        this.logFilenamePrefix = str2;
    }
}

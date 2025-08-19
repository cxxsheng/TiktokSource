package com.bytedance.liko.memoryexplorer;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes21.dex */
public class AnalyzerArgs {
    public File hprofFile;
    public File jsonConfigFile;
    public File projectDir;

    public AnalyzerArgs() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnalyzerArgs{jsonConfigFile=");
        sb.append(this.jsonConfigFile);
        sb.append(", hprofFile=");
        sb.append(this.hprofFile);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AnalyzerArgs(File file, File file2, File file3) {
        this.hprofFile = file;
        this.jsonConfigFile = file2;
        this.projectDir = file3;
    }
}

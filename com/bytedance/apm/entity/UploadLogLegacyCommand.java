package com.bytedance.apm.entity;

import java.util.List;

/* loaded from: classes.dex */
public class UploadLogLegacyCommand {
    public long endTime;
    public long startTime;
    public List<String> uploadTypeList;

    public List<String> getUploadTypeList() {
        return this.uploadTypeList;
    }

    public UploadLogLegacyCommand(long j, long j2, List<String> list) {
        this.startTime = j;
        this.endTime = j2;
        this.uploadTypeList = list;
    }
}

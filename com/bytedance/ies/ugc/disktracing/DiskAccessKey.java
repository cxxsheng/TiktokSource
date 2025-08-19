package com.bytedance.ies.ugc.disktracing;

/* loaded from: classes21.dex */
public class DiskAccessKey {
    public long access_time;
    public long first_access_count;
    public String path;

    public long getAccess_time() {
        return this.access_time;
    }

    public long getFirst_access_count() {
        return this.first_access_count;
    }

    public String getPath() {
        return this.path;
    }

    public DiskAccessKey(String str, long j, long j2) {
        this.path = str;
        this.access_time = j;
        this.first_access_count = j2;
    }
}

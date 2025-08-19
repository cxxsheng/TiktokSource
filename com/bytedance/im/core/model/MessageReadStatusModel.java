package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes31.dex */
public class MessageReadStatusModel {
    public List<Long> LIZ;
    public final List<Long> LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public int LJFF;
    public final int LJI;

    public int getAllCount() {
        return this.LJI;
    }

    public List<Long> getAllUidList() {
        return this.LIZIZ;
    }

    public String getConId() {
        return this.LIZJ;
    }

    public long getMsgId() {
        return this.LIZLLL;
    }

    public long getMsgSendUid() {
        return this.LJ;
    }

    public int getReadCount() {
        return this.LJFF;
    }

    public List<Long> getReadUidList() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageReadStatusModel{readUidList=");
        sb.append(this.LIZ);
        sb.append(", allUidList=");
        sb.append(this.LIZIZ);
        sb.append(", conId='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public MessageReadStatusModel(List<Long> list, List<Long> list2, String str, long j, long j2) {
        this.LIZ = new ArrayList();
        this.LIZIZ = new ArrayList();
        this.LIZJ = "";
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = str;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = list.size();
        this.LJI = list2.size();
    }
}

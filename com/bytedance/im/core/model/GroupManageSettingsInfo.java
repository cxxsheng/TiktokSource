package com.bytedance.im.core.model;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public class GroupManageSettingsInfo {
    public int LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;

    public GroupManageSettingsInfo() {
        this.LIZ = -1;
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = -1;
        this.LJI = -1;
    }

    public static class Builder {
        public String LIZIZ;
        public int LIZ = -1;
        public int LIZJ = -1;
        public int LIZLLL = -1;
        public int LJ = -1;
        public int LJFF = -1;
        public int LJI = -1;

        public final GroupManageSettingsInfo LIZ() {
            GroupManageSettingsInfo groupManageSettingsInfo = new GroupManageSettingsInfo();
            groupManageSettingsInfo.LIZIZ = this.LIZIZ;
            groupManageSettingsInfo.LIZ = this.LIZ;
            groupManageSettingsInfo.LIZJ = this.LIZJ;
            groupManageSettingsInfo.LIZLLL = this.LIZLLL;
            groupManageSettingsInfo.LJ = this.LJ;
            groupManageSettingsInfo.LJFF = this.LJFF;
            groupManageSettingsInfo.LJI = this.LJI;
            return groupManageSettingsInfo;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupManageSettingsInfo{welcomeWordsShowStatus=");
        sb.append(this.LIZ);
        sb.append(", welcomeWords='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", allowSelfItemShare=");
        sb.append(this.LIZJ);
        sb.append(", allowAdvJoin=");
        sb.append(this.LIZLLL);
        sb.append(", allowPraiseJoin=");
        sb.append(this.LJ);
        sb.append(", autoRemovedExpiredVip=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(GroupManageSettingsInfo groupManageSettingsInfo) {
        int i = groupManageSettingsInfo.LJFF;
        if (i != -1) {
            this.LJFF = i;
        }
        int i2 = groupManageSettingsInfo.LJI;
        if (i2 != -1) {
            this.LJI = i2;
        }
        int i3 = groupManageSettingsInfo.LIZLLL;
        if (i3 != -1) {
            this.LIZLLL = i3;
        }
        int i4 = groupManageSettingsInfo.LJ;
        if (i4 != -1) {
            this.LJ = i4;
        }
        int i5 = groupManageSettingsInfo.LIZJ;
        if (i5 != -1) {
            this.LIZJ = i5;
        }
        int i6 = groupManageSettingsInfo.LIZ;
        if (i6 != -1) {
            this.LIZ = i6;
        }
        if (!TextUtils.isEmpty(groupManageSettingsInfo.LIZIZ)) {
            this.LIZIZ = groupManageSettingsInfo.LIZIZ;
        }
    }

    public GroupManageSettingsInfo(int i, String str) {
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = -1;
        this.LJI = -1;
        this.LIZ = i;
        this.LIZIZ = str;
    }
}

package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentEvaluateData {
    public Integer canCreateAweme;
    public String cid;
    public CreateAwemeConfig createAwemeConfig;
    public String createAwemeToast;
    public int createAwemeToastType;

    public CommentEvaluateData() {
        this(null, null, null, 0, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentEvaluateData)) {
            return false;
        }
        CommentEvaluateData commentEvaluateData = (CommentEvaluateData) obj;
        return Intrinsics.areEqual(this.cid, commentEvaluateData.cid) && Intrinsics.areEqual(this.canCreateAweme, commentEvaluateData.canCreateAweme) && Intrinsics.areEqual(this.createAwemeToast, commentEvaluateData.createAwemeToast) && this.createAwemeToastType == commentEvaluateData.createAwemeToastType && Intrinsics.areEqual(this.createAwemeConfig, commentEvaluateData.createAwemeConfig);
    }

    public final int hashCode() {
        String str = this.cid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.canCreateAweme;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.createAwemeToast;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.createAwemeToastType) * 31;
        CreateAwemeConfig createAwemeConfig = this.createAwemeConfig;
        return iHashCode3 + (createAwemeConfig != null ? createAwemeConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEvaluateData(cid=");
        sb.append(this.cid);
        sb.append(", canCreateAweme=");
        sb.append(this.canCreateAweme);
        sb.append(", createAwemeToast=");
        sb.append(this.createAwemeToast);
        sb.append(", createAwemeToastType=");
        sb.append(this.createAwemeToastType);
        sb.append(", createAwemeConfig=");
        sb.append(this.createAwemeConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.canCreateAweme;
    }

    public final String LIZIZ() {
        return this.cid;
    }

    public final CreateAwemeConfig LIZJ() {
        return this.createAwemeConfig;
    }

    public final String LIZLLL() {
        return this.createAwemeToast;
    }

    public final int LJ() {
        return this.createAwemeToastType;
    }

    public final void LJFF(Integer num) {
        this.canCreateAweme = num;
    }

    public final void LJI(String str) {
        this.cid = str;
    }

    public final void LJII(CreateAwemeConfig createAwemeConfig) {
        this.createAwemeConfig = createAwemeConfig;
    }

    public final void LJIIIIZZ(String str) {
        this.createAwemeToast = str;
    }

    public final void LJIIIZ(int i) {
        this.createAwemeToastType = i;
    }

    public CommentEvaluateData(String str, Integer num, String str2, int i, CreateAwemeConfig createAwemeConfig, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        num = (i2 & 2) != 0 ? null : num;
        str2 = (i2 & 4) != 0 ? null : str2;
        i = (i2 & 8) != 0 ? 0 : i;
        createAwemeConfig = (i2 & 16) != 0 ? null : createAwemeConfig;
        this.cid = str;
        this.canCreateAweme = num;
        this.createAwemeToast = str2;
        this.createAwemeToastType = i;
        this.createAwemeConfig = createAwemeConfig;
    }
}

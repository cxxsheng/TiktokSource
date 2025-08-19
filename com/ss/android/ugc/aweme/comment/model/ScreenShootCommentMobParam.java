package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ScreenShootCommentMobParam {
    public final Aweme aweme;
    public final String cid;
    public final String enterForm;
    public final int position;
    public final String ssId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenShootCommentMobParam)) {
            return false;
        }
        ScreenShootCommentMobParam screenShootCommentMobParam = (ScreenShootCommentMobParam) obj;
        return Intrinsics.areEqual(this.enterForm, screenShootCommentMobParam.enterForm) && Intrinsics.areEqual(this.aweme, screenShootCommentMobParam.aweme) && Intrinsics.areEqual(this.ssId, screenShootCommentMobParam.ssId) && Intrinsics.areEqual(this.cid, screenShootCommentMobParam.cid) && this.position == screenShootCommentMobParam.position;
    }

    public final int hashCode() {
        String str = this.enterForm;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Aweme aweme = this.aweme;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str2 = this.ssId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cid;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.position;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScreenShootCommentMobParam(enterForm=");
        sb.append(this.enterForm);
        sb.append(", aweme=");
        sb.append(this.aweme);
        sb.append(", ssId=");
        sb.append(this.ssId);
        sb.append(", cid=");
        sb.append(this.cid);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZIZ() {
        return this.aweme;
    }

    public final String LIZJ() {
        return this.cid;
    }

    public final String LIZLLL() {
        return this.enterForm;
    }

    public final int LJ() {
        return this.position;
    }

    public final String LJFF() {
        return this.ssId;
    }

    public static ScreenShootCommentMobParam LIZ(ScreenShootCommentMobParam screenShootCommentMobParam, String str, int i) {
        return new ScreenShootCommentMobParam(i, screenShootCommentMobParam.aweme, screenShootCommentMobParam.enterForm, screenShootCommentMobParam.ssId, str);
    }

    public ScreenShootCommentMobParam(int i, Aweme aweme, String str, String str2, String str3) {
        this.enterForm = str;
        this.aweme = aweme;
        this.ssId = str2;
        this.cid = str3;
        this.position = i;
    }
}

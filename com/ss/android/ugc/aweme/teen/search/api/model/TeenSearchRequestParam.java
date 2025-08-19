package com.ss.android.ugc.aweme.teen.search.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSearchRequestParam implements Serializable {
    public final String authorId;
    public final String enterMethod;
    public final String groupId;
    public String keyword;
    public final String searchMethod;
    public final String specialFrom;

    public final Object[] LIZ() {
        return new Object[]{this.enterMethod, this.searchMethod, this.keyword, this.groupId, this.authorId, this.specialFrom};
    }

    public final TeenSearchRequestParam copy(String enterMethod, String searchMethod, String keyword, String groupId, String authorId, String specialFrom) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(searchMethod, "searchMethod");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(specialFrom, "specialFrom");
        return new TeenSearchRequestParam(enterMethod, searchMethod, keyword, groupId, authorId, specialFrom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TeenSearchRequestParam) {
            return CheckNpe.checkEqual(((TeenSearchRequestParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TeenSearchRequestParam:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final String getSearchMethod() {
        return this.searchMethod;
    }

    public final String getSpecialFrom() {
        return this.specialFrom;
    }

    public TeenSearchRequestParam() {
        this("", "", "", "", "", "");
    }

    public final void setKeyword(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keyword = str;
    }

    public TeenSearchRequestParam(String enterMethod, String searchMethod, String keyword, String groupId, String authorId, String specialFrom) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(searchMethod, "searchMethod");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(specialFrom, "specialFrom");
        this.enterMethod = enterMethod;
        this.searchMethod = searchMethod;
        this.keyword = keyword;
        this.groupId = groupId;
        this.authorId = authorId;
        this.specialFrom = specialFrom;
    }
}

package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchOperationInfo implements Serializable {

    @SerializedName("live_rooms")
    public List<? extends Aweme> awemeList;

    @SerializedName("activity")
    public SearchOperation operation;

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final SearchOperation getOperation() {
        return this.operation;
    }

    public SearchOperationInfo() {
        this(null, null);
    }

    public int hashCode() {
        int iHashCode;
        SearchOperation searchOperation = this.operation;
        int iHashCode2 = 0;
        if (searchOperation != null) {
            iHashCode = searchOperation.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        List<? extends Aweme> list = this.awemeList;
        if (list != null) {
            iHashCode2 = list.hashCode();
        }
        return i + iHashCode2;
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public final void setOperation(SearchOperation searchOperation) {
        this.operation = searchOperation;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(SearchOperationInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.SearchOperationInfo");
        SearchOperationInfo searchOperationInfo = (SearchOperationInfo) obj;
        if (Intrinsics.areEqual(this.operation, searchOperationInfo.operation) && Intrinsics.areEqual(this.awemeList, searchOperationInfo.awemeList)) {
            return true;
        }
        return false;
    }

    public SearchOperationInfo(SearchOperation searchOperation, List<? extends Aweme> list) {
        this.operation = searchOperation;
        this.awemeList = list;
    }
}

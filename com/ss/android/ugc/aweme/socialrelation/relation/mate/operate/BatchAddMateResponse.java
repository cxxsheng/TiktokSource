package com.ss.android.ugc.aweme.socialrelation.relation.mate.operate;

import X.C19311410a5;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes33.dex */
public final class BatchAddMateResponse extends OperateMateResponse {

    @SerializedName("commit_msg")
    public final String mateCommitMsg;

    @SerializedName("commit_result")
    public final List<C19311410a5> mateCommitResult;

    public final String getMateCommitMsg() {
        return this.mateCommitMsg;
    }

    public final List<C19311410a5> getMateCommitResult() {
        return this.mateCommitResult;
    }
}

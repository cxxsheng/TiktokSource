package com.ss.android.ugc.aweme.miniapp.anchor.response;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes22.dex */
public abstract class ListResponse<E> extends BaseResponse {
    public abstract List<E> LJJLIIIJLJLI();

    public abstract int getCursor();

    public abstract boolean isHasMore();
}

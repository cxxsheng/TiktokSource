package com.ss.android.ugc.aweme.search.common;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;

/* loaded from: classes7.dex */
public interface ICommonSearchViewHolderFactory {
    ICommonSearchViewHolder LIZ(RecyclerView recyclerView, String str, ECViewHolderParam eCViewHolderParam);

    int getItemType();

    /* synthetic */ void setECViewHolderParam(ECViewHolderParam eCViewHolderParam);
}

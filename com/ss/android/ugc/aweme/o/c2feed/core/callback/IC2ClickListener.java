package com.ss.android.ugc.aweme.o.c2feed.core.callback;

import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;

/* loaded from: classes23.dex */
public interface IC2ClickListener {
    void onClick(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder);

    boolean onLongClick(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder);
}

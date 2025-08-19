package com.ss.android.ugc.aweme.im.business.chat.msgcell.common;

import X.C0MXW;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes6.dex */
public interface CellInteractionController extends C0MXW, ExposeApi {
    @Override // X.C0MXW
    /* synthetic */ int getCount();

    void requestRefresh(CellInteract cellInteract, Object obj, boolean z);

    @Override // X.C0MXW
    /* synthetic */ CellInteract visit(int i);
}

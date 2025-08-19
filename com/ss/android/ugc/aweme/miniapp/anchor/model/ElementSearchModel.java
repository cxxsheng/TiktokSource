package com.ss.android.ugc.aweme.miniapp.anchor.model;

import X.AbstractC1023460cdB;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.miniapp.anchor.response.ListResponse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public abstract class ElementSearchModel<E, R extends ListResponse<E>> extends AbstractC1023460cdB<E, R> {
    public int a;
    public final List<E> b = new ArrayList();
    public boolean c = false;

    public abstract void LJIIJJI(int i, Object... objArr);

    @Override // X.AbstractC1023460cdB
    public final List<E> getItems() {
        return this.b;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.c;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        LJIIJJI(this.a, objArr);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        LJIIJJI(0, objArr);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final void handleData(Object obj) {
        ListResponse listResponse = (ListResponse) obj;
        if (listResponse != null && !CollectionUtils.isEmpty(listResponse.LJJLIIIJLJLI())) {
            this.c = listResponse.isHasMore();
            this.a = listResponse.getCursor();
            if (this.mListQueryType == 1) {
                ((ArrayList) this.b).clear();
            }
            ((ArrayList) this.b).addAll(listResponse.LJJLIIIJLJLI());
            return;
        }
        this.c = false;
        this.a = 0;
        ((ArrayList) this.b).clear();
    }
}

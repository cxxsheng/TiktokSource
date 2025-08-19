package com.ss.android.ugc.aweme.common.presenter;

import X.AbstractC1023460cdB;
import X.C083W;
import X.C0XH9;
import X.C21012084x;
import X.C2244551CmQ;
import X.InterfaceC1023470cdC;
import X.InterfaceC1023630cdS;
import X.InterfaceC1023640cdT;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes17.dex */
public class BaseListPresenter<T extends AbstractC1023460cdB> extends C2244551CmQ<T, C0XH9> implements InterfaceC1023640cdT {
    public InterfaceC1023630cdS mItemDeletedView;

    public /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    public /* synthetic */ boolean onItemInsertedNew(C21012084x c21012084x) {
        return false;
    }

    @Override // X.C2244551CmQ
    public void unBindView() {
        super.unBindView();
        this.mItemDeletedView = null;
        T t2 = this.mModel;
        if (t2 != 0) {
            ((AbstractC1023460cdB) t2).setListAdapter(null);
        }
    }

    @Override // X.C2244551CmQ
    public void showLoading() {
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType != 2) {
                    if (listQueryType != 4) {
                        if (listQueryType != 8) {
                            return;
                        }
                    } else {
                        ((C0XH9) this.mView).showLoadMoreLoading();
                        return;
                    }
                } else {
                    ((C0XH9) this.mView).showLoadLatestLoading();
                    return;
                }
            }
            ((C0XH9) this.mView).showLoading();
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onSuccess() {
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
            boolean z = true;
            if (listQueryType != 1) {
                if (listQueryType != 2) {
                    if (listQueryType != 4 && listQueryType != 6 && listQueryType != 8) {
                        return;
                    }
                    C0XH9 c0xh9 = (C0XH9) this.mView;
                    List items = ((AbstractC1023460cdB) this.mModel).getItems();
                    if (!((AbstractC1023460cdB) this.mModel).isHasMore() || ((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                        z = false;
                    }
                    c0xh9.onLoadMoreResult(items, z);
                    return;
                }
                C0XH9 c0xh92 = (C0XH9) this.mView;
                List items2 = ((AbstractC1023460cdB) this.mModel).getItems();
                if (!((AbstractC1023460cdB) this.mModel).isPreHasMore() || ((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                    z = false;
                }
                c0xh92.onLoadLatestResult(items2, z);
                return;
            }
            if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                ALog.i("baseListPresenter", "showLoadEmpty showEmptyStatsVuew");
                ((C0XH9) this.mView).showLoadEmpty();
            } else {
                ((C0XH9) this.mView).onRefreshResult(((AbstractC1023460cdB) this.mModel).getItems(), ((AbstractC1023460cdB) this.mModel).isHasMore());
            }
        }
    }

    public void LJJJJL(InterfaceC1023630cdS interfaceC1023630cdS) {
        this.mItemDeletedView = interfaceC1023630cdS;
    }

    public void onDelete(C083W c083w) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.mItemDeletedView;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onDelete(c083w);
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemChanged(int i) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.mItemDeletedView;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onItemChanged(i);
        }
    }

    public void onItemDeleted(int i) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.mItemDeletedView;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onItemDeleted(i);
        }
    }

    public final void LJJJJLI(InterfaceC1023470cdC interfaceC1023470cdC) {
        T t2 = this.mModel;
        if (t2 != 0) {
            ((AbstractC1023460cdB) t2).setListAdapter(interfaceC1023470cdC);
        }
    }

    public boolean LJJJJLL(Object obj) {
        T t2 = this.mModel;
        if (t2 != 0 && ((AbstractC1023460cdB) t2).deleteItem(obj)) {
            return true;
        }
        return false;
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType != 2) {
                    if (listQueryType != 4) {
                        if (listQueryType != 8) {
                            return;
                        }
                    } else {
                        ((C0XH9) this.mView).showLoadMoreError(exc);
                        return;
                    }
                } else {
                    ((C0XH9) this.mView).showLoadLatestError(exc);
                    return;
                }
            }
            ((C0XH9) this.mView).showLoadError(exc);
        }
    }

    public void onItemInserted(List list, int i) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.mItemDeletedView;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onItemInserted(list, i);
        }
    }

    public final boolean LJJJJZ(List<Aweme> list, int i) {
        T t2 = this.mModel;
        if (t2 != 0 && ((AbstractC1023460cdB) t2).insertItemList(list, i)) {
            return true;
        }
        return false;
    }
}

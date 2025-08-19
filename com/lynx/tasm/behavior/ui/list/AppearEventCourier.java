package com.lynx.tasm.behavior.ui.list;

import androidx.recyclerview.widget.RecyclerView;
import com.lynx.tasm.EventEmitter;

/* loaded from: classes46.dex */
public class AppearEventCourier implements AppearEventCourierInterface {
    public EventEmitter mEventEmitter;
    public AppearEventCourierInterface mImpl;
    public RecyclerView mRecyclerView;
    public boolean mUseNew;

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void onListLayout() {
        this.mImpl.onListLayout();
    }

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void holderAttached(ListViewHolder listViewHolder) {
        this.mImpl.holderAttached(listViewHolder);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void onListNodeAttached(ListViewHolder listViewHolder) {
        this.mImpl.onListNodeAttached(listViewHolder);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void onListNodeDetached(ListViewHolder listViewHolder) {
        this.mImpl.onListNodeDetached(listViewHolder);
    }

    public final void setDisappear(boolean z) {
        AppearEventCourierInterface appearEventCourierInterface = this.mImpl;
        if (appearEventCourierInterface instanceof AppearEventCourierImpl) {
            ((AppearEventCourierImpl) appearEventCourierInterface).setDisappear(z);
        }
    }

    public final void setNewAppear(boolean z) {
        if (z == this.mUseNew) {
            return;
        }
        this.mUseNew = z;
        if (z) {
            this.mImpl = new AppearEventCourierImplV2(this.mEventEmitter, this.mRecyclerView);
        } else {
            this.mImpl = new AppearEventCourierImpl(this.mEventEmitter);
        }
    }

    public AppearEventCourier(EventEmitter eventEmitter, RecyclerView recyclerView) {
        this.mEventEmitter = eventEmitter;
        this.mRecyclerView = recyclerView;
        this.mImpl = new AppearEventCourierImpl(eventEmitter);
    }
}

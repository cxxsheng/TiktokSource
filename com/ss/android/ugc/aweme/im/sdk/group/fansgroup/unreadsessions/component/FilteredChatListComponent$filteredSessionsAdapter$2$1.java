package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component;

import X.AbstractC1859050yMu;
import X.C1838050xp2;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.components.common.ViewComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class FilteredChatListComponent$filteredSessionsAdapter$2$1 extends FunctionReferenceImpl implements Function1<AbstractC1859050yMu, Unit> {
    public FilteredChatListComponent$filteredSessionsAdapter$2$1(Object obj) {
        super(1, obj, FilteredChatListComponent.class, "batchCheckListener", "batchCheckListener(Lcom/ss/android/ugc/aweme/im/service/session/BaseSession;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1859050yMu abstractC1859050yMu) {
        invoke2(abstractC1859050yMu);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC1859050yMu abstractC1859050yMu) {
        RecyclerView.LayoutManager layoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        ImageView imageView;
        ViewComponent viewComponent = (ViewComponent) this.receiver;
        RecyclerView recyclerView = (RecyclerView) viewComponent.LJIJI();
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        if (linearLayoutManager == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) > (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
            return;
        }
        while (true) {
            RecyclerView recyclerView2 = (RecyclerView) viewComponent.LJIJI();
            if (recyclerView2 != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof C1838050xp2) {
                C1838050xp2 c1838050xp2 = (C1838050xp2) viewHolderFindViewHolderForAdapterPosition;
                if (c1838050xp2.L0 != null && (imageView = (ImageView) c1838050xp2.P0.getValue()) != null) {
                    imageView.setSelected(false);
                }
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }
}

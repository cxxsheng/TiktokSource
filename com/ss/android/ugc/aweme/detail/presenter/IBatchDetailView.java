package com.ss.android.ugc.aweme.detail.presenter;

import X.InterfaceC2239708jI;
import com.ss.android.ugc.aweme.detail.model.VerificationFilter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes44.dex */
public interface IBatchDetailView extends InterfaceC2239708jI {

    /* renamed from: com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView$-CC, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        public static void $default$deleteItem(IBatchDetailView iBatchDetailView, Object obj) {
        }

        public static void $default$deleteItemWithSearchPosition(IBatchDetailView iBatchDetailView, Object obj) {
        }

        public static void $default$onBatchDetailLoading(IBatchDetailView iBatchDetailView) {
        }
    }

    void deleteItem(Object obj);

    void deleteItemWithSearchPosition(Object obj);

    void onBatchDetailFailed(Exception exc);

    void onBatchDetailLoading();

    void onBatchDetailSuccess(List<Aweme> list, List<VerificationFilter> list2);
}

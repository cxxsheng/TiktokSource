package com.bytedance.ies.ugc.aweme.interest.album.list.ext;

import X.C1ADG;
import X.C1ADX;
import X.C1AFJ;
import X.C1AFQ;
import X.C1AGT;
import X.C566170M2i;
import X.InterfaceC2264641Ddj;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SharedFluentDetailDataExt extends DetailFeedDataExtension<DetailFeedParam, C566170M2i> {
    public C1AGT<Aweme> fluentSyncAdapter;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        C1AGT<Aweme> c1agt = this.fluentSyncAdapter;
        if (c1agt == null || !c1agt.LIZJ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        C1AGT<Aweme> c1agt = this.fluentSyncAdapter;
        if (c1agt != null) {
            return c1agt.LIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        C1AGT<Aweme> c1agt = this.fluentSyncAdapter;
        if (c1agt == null || !c1agt.LIZLLL) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        C1AGT<Aweme> c1agt;
        if (!isLoadingMore() && (c1agt = this.fluentSyncAdapter) != null) {
            c1agt.LIZ.LJ(r1.size() - 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        final C1AGT<Aweme> c1agt;
        Intrinsics.checkNotNullParameter(view, "view");
        C566170M2i injectData = getInjectData();
        InterfaceC2264641Ddj interfaceC2264641Ddj = null;
        if (injectData != null) {
            c1agt = injectData.LIZ;
        } else {
            c1agt = null;
        }
        this.fluentSyncAdapter = c1agt;
        if (c1agt != null) {
            c1agt.LJ = view;
            if (c1agt.LIZ.LJIIIIZZ().LIZ() instanceof C1ADG) {
                c1agt.LIZJ = false;
            }
            C1AFJ<C1ADX> c1afjLJIIIIZZ = c1agt.LIZ.LJIIIIZZ();
            InterfaceC2264641Ddj interfaceC2264641Ddj2 = c1agt.LJ;
            if (interfaceC2264641Ddj2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailView");
            } else {
                interfaceC2264641Ddj = interfaceC2264641Ddj2;
            }
            LifecycleOwner lifecycleOwner = interfaceC2264641Ddj.getLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(lifecycleOwner, "getLifecycleOwner(...)");
            c1afjLJIIIIZZ.LJFF(lifecycleOwner, new C1AFQ() { // from class: X.1AGU
                @Override // X.C1AFQ
                public final void update(Object obj) {
                    C1AGT<Object> c1agt2 = c1agt;
                    if (c1agt2.LIZ.LJIIIIZZ().LIZ() instanceof C1ADG) {
                        c1agt2.LIZJ = false;
                    }
                    final C1AGT<Object> c1agt3 = c1agt;
                    boolean z = obj instanceof C1ADF;
                    if (c1agt3.LIZLLL != z) {
                        c1agt3.LIZLLL = z;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1AGV
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC2264641Ddj interfaceC2264641Ddj3 = c1agt3.LJ;
                                if (interfaceC2264641Ddj3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("detailView");
                                    interfaceC2264641Ddj3 = null;
                                }
                                interfaceC2264641Ddj3.onLoadMoreResult(c1agt3.LIZ(), c1agt3.LIZJ);
                            }
                        });
                    }
                }
            });
        }
        return super.onInit(view);
    }
}

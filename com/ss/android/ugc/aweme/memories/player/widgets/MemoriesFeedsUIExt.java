package com.ss.android.ugc.aweme.memories.player.widgets;

import X.C0M2Q;
import X.C566310M2w;
import X.InterfaceC1313910kBe;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryOptimize;
import defpackage.MemoriesBottomUIModule;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesFeedsUIExt extends DetailFeedUIExtension<MemoriesFeedParams> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        return C0M2Q.LIZ(AFLambdaS367S0000000_13.get$arr$(173));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        return new MemoriesBottomUIModule(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule topUIModule(int i) {
        return new MemoriesTopUIModule(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule frontLayerUIModule(int i) {
        if (PastMemoryOptimize.LIZ()) {
            return new MemoriesVideoProgressModule(i, getDetailFeedContext());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public void initStatusView(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        super.initStatusView(statusView);
        LoadMoreFrameLayout loadMoreFrameLayout = (LoadMoreFrameLayout) getDetailFeedContext().LIZIZ().LIZIZ(C566310M2w.LIZ);
        if (loadMoreFrameLayout != null) {
            loadMoreFrameLayout.setInterceptPredicate(new InterfaceC1313910kBe() { // from class: X.0m6y
                @Override // X.InterfaceC1313910kBe
                public final boolean enableIntercept() {
                    return false;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean interceptOnBack(X.InterfaceC21575019Ov r8) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.player.widgets.MemoriesFeedsUIExt.interceptOnBack(X.19Ov):boolean");
    }
}

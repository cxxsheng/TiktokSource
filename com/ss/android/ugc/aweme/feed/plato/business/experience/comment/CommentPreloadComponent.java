package com.ss.android.ugc.aweme.feed.plato.business.experience.comment;

import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.ab.CommentNitaInflateConfigOpt;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CommentPreloadComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CommentPreloadComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentPreloadComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        schedulerComputation.scheduleDirect(new Runnable() { // from class: X.0tVo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NitaOptInflate.LJ(this.a.getContext(), "page_selected");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (((Boolean) CommentNitaInflateConfigOpt.LIZJ.getValue()).booleanValue()) {
            Scheduler schedulerComputation = Schedulers.computation();
            Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
            schedulerComputation.scheduleDirect(new Runnable() { // from class: X.0tVp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NitaOptInflate.LJ(this.a.getContext(), "boot_finish");
                }
            });
        }
    }
}

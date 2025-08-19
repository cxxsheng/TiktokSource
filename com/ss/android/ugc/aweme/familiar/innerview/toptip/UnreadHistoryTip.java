package com.ss.android.ugc.aweme.familiar.innerview.toptip;

import X.C1025260cg5;
import X.C1383480lzr;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.familiar.innerview.toptip.view.UnreadHistoryView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class UnreadHistoryTip extends C1025260cg5 {
    public final UnreadHistoryView LIZLLL;

    @Override // X.C1025260cg5
    public final boolean LJI() {
        return true;
    }

    @Override // X.C1025260cg5
    public final int LIZJ() {
        return UnitUtils.dp2px(6.0d);
    }

    @Override // X.C1025260cg5
    public final void LJFF() {
        View view = this.LIZJ;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0cex
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1025260cg5.LIZLLL(this.a);
                }
            }, TimeUnit.SECONDS.toMillis(ABManager.getInstance().getIntValue(true, "familiar_tab_unread_toast_time", 31744, 4)));
        }
    }

    public final void LJIIIZ(Aweme aweme) {
        UnreadHistoryView unreadHistoryView = this.LIZLLL;
        if ((unreadHistoryView instanceof UnreadHistoryView) && unreadHistoryView != null) {
            unreadHistoryView.LIZ(aweme, new ALambdaS854S0100000_23(this, 357));
        }
    }

    public UnreadHistoryTip(ViewStub viewStub) {
        Context context;
        ViewGroup viewGroup;
        super(viewStub);
        View view = this.LIZJ;
        if (view != null && (context = view.getContext()) != null) {
            UnreadHistoryView unreadHistoryView = new UnreadHistoryView(context);
            this.LIZLLL = unreadHistoryView;
            View view2 = this.LIZJ;
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                viewGroup.addView(unreadHistoryView);
            }
        }
    }

    @Override // X.C1025260cg5
    public final void LIZ(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.animate().alpha(0.0f).setDuration(300L).setInterpolator(new C1383480lzr()).withEndAction(new Runnable() { // from class: X.0cey
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setVisibility(8);
            }
        }).start();
    }
}

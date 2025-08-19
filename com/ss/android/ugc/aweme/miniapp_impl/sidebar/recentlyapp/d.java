package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppViewBinder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes14.dex */
public final class d implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RecentlyAppViewBinder.ViewHolder a;
    public final /* synthetic */ RecentlyAppViewBinder b;

    public d(RecentlyAppViewBinder recentlyAppViewBinder, RecentlyAppViewBinder.ViewHolder viewHolder) {
        this.a = viewHolder;
        this.b = recentlyAppViewBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int width = this.a.d.getWidth();
        RecentlyAppViewBinder.ViewHolder viewHolder = this.a;
        View view = viewHolder.itemView;
        if ((view instanceof ConstraintLayout) && view != null) {
            RecentlyAppViewBinder recentlyAppViewBinder = this.b;
            if (viewHolder.getAdapterPosition() % 3 == 2 && width / 2 > DuxUnitExtensionKt.dp2px((((recentlyAppViewBinder.d.LIZIZ() - 48) / 2) - 4) + 8)) {
                viewHolder.d.setTranslationX(((-width) / 2.0f) + DuxUnitExtensionKt.dp2px((((recentlyAppViewBinder.d.LIZIZ() - 48) / 2.0f) - 4) + 8));
            } else {
                if (width / 2 <= DuxUnitExtensionKt.dp2px((recentlyAppViewBinder.d.LIZIZ() - 48) - 4)) {
                    return;
                }
                viewHolder.d.setTranslationX(((-width) / 2.0f) + DuxUnitExtensionKt.dp2px((recentlyAppViewBinder.d.LIZIZ() - 48) - 4));
            }
        }
    }
}

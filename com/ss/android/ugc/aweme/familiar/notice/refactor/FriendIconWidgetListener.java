package com.ss.android.ugc.aweme.familiar.notice.refactor;

import X.C1024870cfS;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FriendIconWidgetListener implements FTDListener {
    public static volatile FriendIconWidgetListener LIZIZ;
    public int LIZ;

    public static FriendIconWidgetListener LIZ() {
        if (LIZIZ == null) {
            synchronized (FriendIconWidgetListener.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FriendIconWidgetListener();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    @Deprecated(message = "后续迁移至朋友页生命周期")
    public final void o1() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void p1(C1024870cfS c1024870cfS) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void q1() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0cfg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Bundle bundle = new Bundle();
                bundle.putBoolean("clear_red_point_count", true);
                C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), bundle, AppWidgetKey.FRIEND_WIDGET);
            }
        });
        this.LIZ = 0;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void n1(C1024870cfS info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LIZ == FamiliarDotType.TRUE_DOT_UNREAD && info.LIZ()) {
            int i = this.LIZ;
            final int i2 = info.LIZJ;
            if (i != i2) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0cff
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bundle bundle = new Bundle();
                        int i3 = i2;
                        bundle.putBoolean("need_update_red_point_count", true);
                        bundle.putInt("update_red_point_count", i3);
                        C464620I3t.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), bundle, AppWidgetKey.FRIEND_WIDGET);
                    }
                });
                this.LIZ = info.LIZJ;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void m1(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }
}

package com.minigame.merge.miniapp.mix;

import X.C1783250wOe;
import X.C830730Wbc;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.minigame.merge.miniapp.mix.loading.entity.CustomLoadingConfig;
import java.util.LinkedList;
import kotlin.jvm.internal.ALambdaS182S1100000_6;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS33S1101000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityPluginLoadingService extends ContextService<BdpAppContext> {
    public C1783250wOe loadingView;

    public final boolean isLoading() {
        if (this.loadingView != null) {
            return true;
        }
        return false;
    }

    public final void hideLoading() {
        C1783250wOe c1783250wOe = this.loadingView;
        if (c1783250wOe != null) {
            BdpPool.runOnMain(new ALambdaS536S0200000_11(this, c1783250wOe, 91));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityPluginLoadingService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final void onLoadFailed(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.loadingView = null;
        BdpPool.runOnMain(new ALambdaS182S1100000_6(this, errorMsg, 10));
    }

    public final void showLoading(CustomLoadingConfig customLoadingConfig) {
        Activity last;
        FragmentActivity fragmentActivity;
        if (this.loadingView == null && customLoadingConfig != null) {
            C830730Wbc c830730Wbc = C830730Wbc.LIZ;
            synchronized (c830730Wbc) {
                LinkedList<Activity> linkedList = C830730Wbc.LIZIZ;
                if (!linkedList.isEmpty()) {
                    last = linkedList.getLast();
                    if (last == null) {
                    }
                    if (!(last instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) last) != null) {
                        BdpPool.runOnMain(new ALambdaS285S0300000_11(this, fragmentActivity, customLoadingConfig, 35));
                        return;
                    }
                }
            }
            last = c830730Wbc.LIZ();
            if (!(last instanceof FragmentActivity)) {
            }
        }
    }

    public final void updateLoading(int i, String hintText) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        if (this.loadingView == null) {
            return;
        }
        BdpPool.runOnMain(new ALambdaS33S1101000_11(this, i, hintText, 1));
    }
}

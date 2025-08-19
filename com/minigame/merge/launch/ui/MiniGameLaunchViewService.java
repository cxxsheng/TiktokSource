package com.minigame.merge.launch.ui;

import X.C492880JEl;
import X.C492890JEm;
import X.InterfaceC492940JEr;
import X.InterfaceC492980JEv;
import android.content.Context;
import android.content.res.Configuration;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class MiniGameLaunchViewService extends ContextService<BdpAppContext> {
    public abstract void addLaunchLoadingView(ViewGroup viewGroup);

    public abstract LaunchLoadingView createLoadingView();

    public abstract AbsBdpTitleBar getBdpTitleBar();

    public abstract LaunchLoadingView getLoadingView();

    public abstract void onConfigurationChanged(Configuration configuration);

    public abstract void preLoadLaunchLoadingView();

    public abstract void removeLaunchLoadingView(InterfaceC492980JEv interfaceC492980JEv);

    public abstract void resetLoadingState();

    public abstract void setBdpTitleBarVisibility(int i);

    public abstract void setGameLoadingProgressViewVisibility(int i);

    public abstract void showGameLoadingFail(String str, String str2, String str3, InterfaceC492940JEr interfaceC492940JEr);

    public abstract void showPlayAgainLaterViewVisibility(String str, int i, InterfaceC492940JEr interfaceC492940JEr);

    public abstract void showRightAgeImgTips(Context context, C492890JEm c492890JEm);

    public abstract void updateGameInfo(C492880JEl c492880JEl);

    public abstract void updateGameLoadProgress(int i);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameLaunchViewService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

package com.minigame.merge.launch.ui;

import X.C0J9U;
import X.C10923048w;
import X.C492880JEl;
import X.C492890JEm;
import X.InterfaceC492940JEr;
import X.InterfaceC492980JEv;
import X.RunnableC492790JEc;
import X.RunnableC492820JEf;
import X.RunnableC492950JEs;
import Y.ARunnableS150S0200000_11;
import Y.ARunnableS347S0100000_11;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.byted.mgl.merge.service.api.platform.IGetAbConfigService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS156S0101000_11;
import kotlin.jvm.internal.ALambdaS31S1201000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameLaunchViewServiceImpl extends MiniGameLaunchViewService {
    public final BdpAppContext a;
    public final String b;
    public WeakReference<View> c;
    public List<View> d;
    public LaunchLoadingView e;

    public final BdpAppContext getContext() {
        return this.a;
    }

    public final List<View> getList() {
        return this.d;
    }

    public final String getMTAG() {
        return this.b;
    }

    public final LaunchLoadingView getPreLoadingView() {
        return this.e;
    }

    public final WeakReference<View> getWeakReference() {
        return this.c;
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public LaunchLoadingView getLoadingView() {
        return getView();
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public LaunchLoadingView createLoadingView() {
        LaunchLoadingView launchLoadingView = new LaunchLoadingView(this.a, false);
        this.c = new WeakReference<>(launchLoadingView);
        return launchLoadingView;
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public AbsBdpTitleBar getBdpTitleBar() {
        LaunchLoadingView view = getView();
        if (view == null) {
            return null;
        }
        return view.e;
    }

    public final LaunchLoadingView getView() {
        View view;
        WeakReference<View> weakReference = this.c;
        if (weakReference != null && (view = weakReference.get()) != null) {
            return (LaunchLoadingView) view;
        }
        BdpLogger.e(this.b, "updateGameLoadProgress: launchView has been recycled");
        return null;
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public void resetLoadingState() {
        LaunchLoadingView view = getView();
        if (view == null) {
            return;
        }
        BdpPool.runOnMain(new ARunnableS347S0100000_11(view, 31));
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public synchronized void preLoadLaunchLoadingView() {
        if (this.d.isEmpty()) {
            this.d.add(new LaunchLoadingView(this.a, ((IGetAbConfigService) BdpManager.getInst().getService(IGetAbConfigService.class)).isOptLaunchLoadingView()));
        }
    }

    public final void setPreLoadingView(LaunchLoadingView launchLoadingView) {
        this.e = launchLoadingView;
    }

    public final void setWeakReference(WeakReference<View> weakReference) {
        this.c = weakReference;
    }

    public final void setList(List<View> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.d = list;
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        LaunchLoadingView view = getView();
        if (view == null) {
            return;
        }
        view.onConfigurationChanged(newConfig);
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public void setBdpTitleBarVisibility(int i) {
        LaunchLoadingView view = getView();
        if (view == null) {
            return;
        }
        view.setBdpTitleBarVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameLaunchViewServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = "MiniGameLaunchViewServiceImpl";
        this.d = new ArrayList();
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public void setGameLoadingProgressViewVisibility(int i) {
        LaunchLoadingView view = getView();
        if (view == null) {
            return;
        }
        BdpPool.runOnMain(new ALambdaS156S0101000_11(view, i, 12));
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public void updateGameLoadProgress(int i) {
        LaunchLoadingView view = getView();
        if (view == null) {
            return;
        }
        BdpPool.runOnMain(new ALambdaS156S0101000_11(view, i, 13));
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public void updateGameInfo(C492880JEl gameInfo) {
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        LaunchLoadingView view = getView();
        if (view == null) {
            return;
        }
        IAppInfo appInfo = this.a.getAppInfo();
        new C492880JEl(appInfo.getAppName(), appInfo.getIcon(), appInfo.getLoadingBg(), MiniAppSchemaParseHelper.INSTANCE.getToolbarStyle(appInfo.getSchemeInfo()));
        if (!view.b) {
            C0J9U.LIZLLL(new RunnableC492790JEc(view, gameInfo), false);
        }
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public void removeLaunchLoadingView(InterfaceC492980JEv listener) {
        BdpCustomLaunchViewConfig.LaunchLoadingListener launchLoadingListener;
        Intrinsics.checkNotNullParameter(listener, "listener");
        LaunchLoadingView view = getView();
        if (view == null) {
            return;
        }
        BdpLogger.i(this.b, "removeLaunchLoadingView");
        if (!view.x) {
            C10923048w c10923048w = view.v;
            if (c10923048w != null) {
                ObjectAnimator objectAnimator = c10923048w.b;
                if (objectAnimator == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mProgressAnimator");
                    objectAnimator = null;
                }
                objectAnimator.cancel();
            }
            BdpCustomUiConfig hostCustomUiConfig = view.getHostCustomUiConfig();
            if (hostCustomUiConfig != null && (launchLoadingListener = hostCustomUiConfig.getBdpCustomLaunchViewConfig().getLaunchLoadingListener()) != null) {
                launchLoadingListener.onLoadingEnd();
            }
            AppBrandLogger.d("LaunchLoadingView", "removeLoadingLayout");
            C0J9U.LIZLLL(new RunnableC492950JEs(view, listener), true);
        }
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public synchronized void addLaunchLoadingView(ViewGroup rootView) {
        LaunchLoadingView launchLoadingView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (!this.d.isEmpty()) {
            if (((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
                this.d.clear();
            } else {
                View viewRemove = this.d.remove(0);
                if ((viewRemove instanceof LaunchLoadingView) && (launchLoadingView = (LaunchLoadingView) viewRemove) != null) {
                    launchLoadingView.LIZIZ();
                }
                rootView.addView(viewRemove);
                this.c = new WeakReference<>(viewRemove);
                this.d.clear();
                return;
            }
        }
        WeakReference<View> weakReference = this.c;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view != null) {
                if (view.getParent() != null) {
                    String str = this.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loading view has parent:");
                    sb.append(view.getParent());
                    BdpLogger.e(str, StringBuilderCache.release(sb));
                    return;
                }
                rootView.addView(view);
                return;
            }
            LaunchLoadingView launchLoadingView2 = new LaunchLoadingView(this.a, false);
            this.c = new WeakReference<>(launchLoadingView2);
            rootView.addView(launchLoadingView2);
            return;
        }
        LaunchLoadingView launchLoadingView3 = new LaunchLoadingView(this.a, false);
        this.c = new WeakReference<>(launchLoadingView3);
        rootView.addView(launchLoadingView3);
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public void showRightAgeImgTips(Context context, C492890JEm rightAgeInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rightAgeInfo, "rightAgeInfo");
        LaunchLoadingView view = getView();
        if (view != null && !view.b && view.r.getAppInfo().isGame() && !view.x) {
            BdpPool.runOnMain(new ARunnableS150S0200000_11(view, rightAgeInfo, 16));
        }
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public void showPlayAgainLaterViewVisibility(String str, int i, InterfaceC492940JEr interfaceC492940JEr) {
        BdpPool.runOnMain(new ALambdaS31S1201000_11(this, str, i, interfaceC492940JEr, 1));
    }

    @Override // com.minigame.merge.launch.ui.MiniGameLaunchViewService
    public void showGameLoadingFail(String str, String str2, String str3, InterfaceC492940JEr interfaceC492940JEr) {
        LaunchLoadingView view = getView();
        if (view != null && !view.b) {
            BdpPool.runOnMain(new RunnableC492820JEf(view, str3, str2, str, interfaceC492940JEr));
        }
    }
}

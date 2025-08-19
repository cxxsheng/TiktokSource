package com.bytedance.ott.sourceui.api.plugin.view.base;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.ott.sourceui.api.common.view.CastDialog;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader;
import com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public abstract class AbsCastSourcePluginLoadingDialog extends CastDialog implements DialogInterface.OnDismissListener {
    public static final Companion Companion = new Companion();
    public static WeakReference<AbsCastSourcePluginLoadingDialog> searchDialogInst;
    public FrameLayout contentFl;
    public final ICastPluginLoader controller;
    public AbsCastSourcePluginLoadingDialog$controllerLoadedListener$1 controllerLoadedListener;
    public final ICastSourceUIDepend depend;
    public boolean hideNavBarForLandscape;
    public boolean hideNavBarForPortrait;
    public long loadPluginTimestamp;
    public AbsCastSourcePluginLoadingView pluginLoadingView;

    public abstract FrameLayout getContentFl();

    public abstract int getLayout();

    public abstract AbsCastSourcePluginLoadingView getPluginLoadingView();

    public abstract void showSearchView();

    public static final class Companion {
        public final boolean close() {
            AbsCastSourcePluginLoadingDialog absCastSourcePluginLoadingDialog;
            WeakReference<AbsCastSourcePluginLoadingDialog> weakReference = AbsCastSourcePluginLoadingDialog.searchDialogInst;
            if (weakReference != null && (absCastSourcePluginLoadingDialog = weakReference.get()) != null) {
                try {
                    if (absCastSourcePluginLoadingDialog.isShowing()) {
                        absCastSourcePluginLoadingDialog.dismiss();
                        return true;
                    }
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.ba.AbsCastSourcePluginLoadingDialog$Companion", "clo", "java/lang/Exception", ProfileManager.VERSION);
                    CastSourceUILog.INSTANCE.e("AbsCastSourcePluginLoadingDialog", "dialog dimiss error: " + e);
                    return true;
                }
            }
            return false;
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        AbsCastSourcePluginLoadingDialog absCastSourcePluginLoadingDialog;
        WeakReference<AbsCastSourcePluginLoadingDialog> weakReference = searchDialogInst;
        if (weakReference != null) {
            absCastSourcePluginLoadingDialog = weakReference.get();
        } else {
            absCastSourcePluginLoadingDialog = null;
        }
        if (Intrinsics.areEqual(absCastSourcePluginLoadingDialog, this)) {
            if (CastSourceUIManager.INSTANCE.getCastingDevice() == null) {
                CastSourceUIApiAppLogEvent.INSTANCE.exit();
            }
            WeakReference<AbsCastSourcePluginLoadingDialog> weakReference2 = searchDialogInst;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
        }
    }

    public final void showSearchView(View view) {
        CastSourceUIConfig config = CastSourceUIApiAppLogEvent.INSTANCE.getConfig();
        if ((config == null || config.getPluginLoadingTest() != 2) && view != null) {
            FrameLayout frameLayout = this.contentFl;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            FrameLayout frameLayout2 = this.contentFl;
            if (frameLayout2 != null) {
                frameLayout2.addView(view);
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        AbsCastSourcePluginLoadingDialog absCastSourcePluginLoadingDialog;
        requestWindowFeature(1);
        super.onCreate(bundle);
        WeakReference<AbsCastSourcePluginLoadingDialog> weakReference = searchDialogInst;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<AbsCastSourcePluginLoadingDialog> weakReference2 = searchDialogInst;
            if (weakReference2 != null && (absCastSourcePluginLoadingDialog = weakReference2.get()) != null) {
                try {
                    if (absCastSourcePluginLoadingDialog.isShowing()) {
                        absCastSourcePluginLoadingDialog.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.ba.AbsCastSourcePluginLoadingDialog", "oc", "java/lang/Exception", ProfileManager.VERSION);
                    CastSourceUILog.INSTANCE.e("AbsCastSourcePluginLoadingDialog", "dismiss dialog error: " + e);
                }
            }
            WeakReference<AbsCastSourcePluginLoadingDialog> weakReference3 = searchDialogInst;
            if (weakReference3 != null) {
                weakReference3.clear();
            }
        }
        searchDialogInst = new WeakReference<>(this);
        setContentView(getLayout());
        this.contentFl = getContentFl();
        AbsCastSourcePluginLoadingView pluginLoadingView = getPluginLoadingView();
        this.pluginLoadingView = pluginLoadingView;
        if (pluginLoadingView != null) {
            pluginLoadingView.setOnBackClick(new ALambdaS879S0100000_48(this, 39));
        }
        AbsCastSourcePluginLoadingView absCastSourcePluginLoadingView = this.pluginLoadingView;
        if (absCastSourcePluginLoadingView != null) {
            absCastSourcePluginLoadingView.setOnRetryClick(new ALambdaS879S0100000_48(this, 40));
        }
        FrameLayout frameLayout = this.contentFl;
        if (frameLayout != null) {
            frameLayout.addView(this.pluginLoadingView);
        }
        ICastPluginLoader iCastPluginLoader = this.controller;
        if (iCastPluginLoader == null) {
            AbsCastSourcePluginLoadingView absCastSourcePluginLoadingView2 = this.pluginLoadingView;
            if (absCastSourcePluginLoadingView2 != null) {
                absCastSourcePluginLoadingView2.updateViewStatus(2);
            }
        } else {
            if (iCastPluginLoader.hasLoadedController()) {
                showSearchView();
                return;
            }
            iCastPluginLoader.setPluginLoadListener(this.controllerLoadedListener);
            this.loadPluginTimestamp = SystemClock.uptimeMillis();
            ICastPluginLoader iCastPluginLoader2 = this.controller;
            if (iCastPluginLoader2 != null) {
                ICastPluginLoader.DefaultImpls.loadPlugin$default(iCastPluginLoader2, false, 1, null);
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Configuration configuration;
        super.onWindowFocusChanged(z);
        if (z) {
            CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adjustWindowLayout: hideNavBarForLandscape=");
            sb.append(this.hideNavBarForLandscape);
            sb.append(", hideNavBarForPortrait=");
            sb.append(this.hideNavBarForPortrait);
            castSourceUILog.d("AbsCastSourcePluginLoadingDialog", StringBuilderCache.release(sb));
            Window window = getWindow();
            if (window != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Resources resources = context.getResources();
            if (resources != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
                if (this.hideNavBarForLandscape && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                    Window window2 = getWindow();
                    if (window2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 201327616);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 4 | 1024 | 2 | 512);
                    return;
                }
                return;
            }
            if (!this.hideNavBarForPortrait || viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 2 | 512);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingDialog$controllerLoadedListener$1] */
    public AbsCastSourcePluginLoadingDialog(Context context, ICastPluginLoader iCastPluginLoader, ICastSourceUIDepend iCastSourceUIDepend) {
        Object obj;
        boolean zBooleanValue;
        Object obj2;
        Map<Integer, Object> options;
        Map<Integer, Object> options2;
        super(context);
        this.controller = iCastPluginLoader;
        this.depend = iCastSourceUIDepend;
        this.controllerLoadedListener = new IPluginLoadListener() { // from class: com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingDialog$controllerLoadedListener$1
            @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
            public void onSuccess() throws JSONException {
                CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(this.this$0.depend, SystemClock.uptimeMillis() - this.this$0.loadPluginTimestamp, true, 0, null, "cast");
                this.this$0.showSearchView();
            }

            @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
            public void onFailed(int i, String str) throws JSONException {
                CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(this.this$0.depend, SystemClock.uptimeMillis() - this.this$0.loadPluginTimestamp, false, i, str, "cast");
                AbsCastSourcePluginLoadingView absCastSourcePluginLoadingView = this.this$0.pluginLoadingView;
                if (absCastSourcePluginLoadingView != null) {
                    absCastSourcePluginLoadingView.updateViewStatus(2);
                }
            }
        };
        if (iCastSourceUIDepend != null && (options2 = iCastSourceUIDepend.getOptions()) != null) {
            obj = options2.get(100000);
        } else {
            obj = null;
        }
        Boolean bool = (Boolean) (obj instanceof Boolean ? obj : null);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.hideNavBarForLandscape = zBooleanValue;
        if (iCastSourceUIDepend != null && (options = iCastSourceUIDepend.getOptions()) != null) {
            obj2 = options.get(100001);
        } else {
            obj2 = null;
        }
        Boolean bool2 = (Boolean) (obj2 instanceof Boolean ? obj2 : null);
        this.hideNavBarForPortrait = bool2 != null ? bool2.booleanValue() : false;
    }
}

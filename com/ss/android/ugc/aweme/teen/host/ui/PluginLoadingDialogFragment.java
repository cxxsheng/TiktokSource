package com.ss.android.ugc.aweme.teen.host.ui;

import X.C0KFD;
import X.C1307760k1j;
import X.C405450FoK;
import Y.ACListenerS13S0300000_12;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PluginLoadingDialogFragment extends DialogFragment implements WeakHandler.IHandler, SceneInterface {
    public static final C0KFD Companion = new Object() { // from class: X.0KFD
    };
    public Function2<? super Boolean, ? super Boolean, Unit> callback;
    public DmtLoadingLayout loadingLayout;
    public final Lazy pluginService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(479));
    public DmtStatusView statusView;
    public final WeakHandler weakHandler;
    public int windowAnimations;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/host/ui/PluginLoadingDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PluginLoadingDialogFragment";
    }

    public final IPluginService getPluginService() {
        Object value = this.pluginService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IPluginService) value;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(this.windowAnimations);
        }
        this.weakHandler.post(new Runnable() { // from class: X.0KFJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.hos.ui.PluginLoadingDialogFragment$dismiss$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void installPlugin() {
        Lazy lazy = TeenPluginUtils.LIZ;
        TeenPluginUtils.LIZIZ(getContext(), new ALambdaS999S0100000_12(this, 15), 20000L, 24);
    }

    public PluginLoadingDialogFragment() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "PluginLoadingDialogFragment_<init>_weakHandler");
        this.weakHandler = weakHandler;
    }

    public final void showLoading(boolean z) {
        QmiHandler.removeMessages2(this.weakHandler, 1001);
        if (z) {
            this.weakHandler.sendEmptyMessageDelayed(1001, PageSessionHandleDelay.DEFAULT);
        } else {
            this.weakHandler.sendEmptyMessage(1002);
        }
    }

    private final void showLoadingReal(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLoadingReal show = ");
        sb.append(z);
        C405450FoK.LIZ(4, "PluginLoadingDialogFragment", StringBuilderCache.release(sb));
        if (z) {
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
            DmtLoadingLayout dmtLoadingLayout = this.loadingLayout;
            if (dmtLoadingLayout != null) {
                dmtLoadingLayout.setVisibility(0);
                return;
            }
            return;
        }
        DmtLoadingLayout dmtLoadingLayout2 = this.loadingLayout;
        if (dmtLoadingLayout2 == null) {
            return;
        }
        dmtLoadingLayout2.setVisibility(8);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        Integer numValueOf;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null) {
            if (numValueOf.intValue() == 1001) {
                showLoadingReal(true);
            } else {
                if (numValueOf.intValue() != 1002) {
                    return;
                }
                showLoadingReal(false);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Window window;
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120155);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            this.windowAnimations = attributes.windowAnimations;
        }
        this.weakHandler.post(new Runnable() { // from class: X.0Kzs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Dialog dialog2;
                Window window2;
                Dialog dialog3 = this.a.getDialog();
                if (dialog3 != null && dialog3.isShowing() && (dialog2 = this.a.getDialog()) != null && (window2 = dialog2.getWindow()) != null) {
                    window2.setWindowAnimations(0);
                }
            }
        });
    }

    private final void initStatusView(DmtStatusView dmtStatusView) {
        if (dmtStatusView != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
            Context context = dmtStatusView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
            builder.title(R.string.__res_0x7f118901);
            builder.desc(R.string.__res_0x7f1188f0);
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f118909, new ACListenerS13S0300000_12(dmtStatusView, this, dmtStatusView, 5));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
            DmtDefaultView dmtDefaultView = new DmtDefaultView(dmtStatusView.getContext(), null);
            dmtDefaultView.setBackground(ContextCompat.getDrawable(dmtStatusView.getContext(), R.color.__res_0x7f061b30));
            dmtDefaultView.setStatus(dmtDefaultStatusBuild);
            View viewInflate = LayoutInflater.from(dmtStatusView.getContext()).inflate(R.layout.__res_0x7f0d368f, (ViewGroup) null);
            this.loadingLayout = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z77);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
            builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
            builderCreateDefaultBuilder.LJIIIZ(viewInflate);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView.onColorModeChange(1);
            dmtStatusView.setUseScreenHeight((int) UIUtils.dip2Px(dmtStatusView.getContext(), 52.0f));
            dmtStatusView.setForceDarkTheme(Boolean.TRUE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z76);
        this.statusView = dmtStatusView;
        initStatusView(dmtStatusView);
        String str = TeenPluginManager.LIZ;
        TeenPluginManager.LJ = System.currentTimeMillis();
        TeenPluginManager.LIZ = "session_start_auto_retry";
        C1307760k1j.LIZJ();
        Lazy lazy = TeenPluginUtils.LIZ;
        TeenPluginUtils.LIZJ(new ALambdaS896S0100000_12(this, 957));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0KFG
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        C405450FoK.LIZ(4, "PluginLoadingDialogFragment", "KEYCODE_BACK activity finish");
                        FragmentActivity activity = this.a.getActivity();
                        if (activity != null) {
                            activity.finish();
                            return true;
                        }
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d368e, viewGroup, false);
    }
}

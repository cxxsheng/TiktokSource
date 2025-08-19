package com.bytedance.ott.sourceui.api.plugin.view;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.sourceui.api.bean.CastSourceUIDependWrapper;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.live.base.ScreenMode;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader;
import com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingDialog;
import com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingView;
import com.bytedance.ott.sourceui.api.utils.CastSourceUIUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class LVCastSourcePluginLoadingDialog extends AbsCastSourcePluginLoadingDialog {
    public static final Companion Companion = new Companion();
    public final ICastPluginLoader controller;
    public final ICastSourceUIDepend depend;
    public boolean hasLoggedPageShow;
    public final ScreenMode screenMode;

    public static final class Companion {
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingDialog
    public FrameLayout getContentFl() {
        View viewFindViewById = findViewById(R.id.e4f);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.content_fl)");
        return (FrameLayout) viewFindViewById;
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingDialog
    public int getLayout() {
        if (this.screenMode == ScreenMode.PORTRAIT) {
            return R.layout.__res_0x7f0d3576;
        }
        return R.layout.__res_0x7f0d3575;
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingDialog
    public AbsCastSourcePluginLoadingView getPluginLoadingView() {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        return new LVCastSourcePluginLoadingView(context, null, 0, this.depend, this.controller, this.screenMode);
    }

    @Override // com.bytedance.ott.sourceui.api.common.view.CastDialog, android.app.Dialog
    public void onStart() throws JSONException {
        int iDip2Px;
        Integer searchViewTargetHeight;
        INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LVCastSourcePluginLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        boolean z = false;
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
            if (this.screenMode == ScreenMode.LANDSCAPE) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, Integer.MIN_VALUE, Integer.MIN_VALUE);
                window.setWindowAnimations(R.style.__res_0x7f1208fd);
                window.setGravity(5);
                window.setLayout(-2, -1);
            } else {
                window.setWindowAnimations(R.style.__res_0x7f1208fc);
                ICastSourceUIDepend iCastSourceUIDepend = this.depend;
                if (iCastSourceUIDepend != null && (searchViewTargetHeight = iCastSourceUIDepend.getSearchViewTargetHeight()) != null) {
                    iDip2Px = searchViewTargetHeight.intValue();
                } else {
                    iDip2Px = (int) CastSourceUIUtilsKt.dip2Px(getContext(), 432.0f);
                }
                window.setGravity(80);
                window.setLayout(-1, iDip2Px);
            }
        }
        if (!this.hasLoggedPageShow) {
            this.hasLoggedPageShow = true;
            CastSourceUIApiAppLogEvent castSourceUIApiAppLogEvent = CastSourceUIApiAppLogEvent.INSTANCE;
            ICastSourceUIDepend iCastSourceUIDepend2 = this.depend;
            if (this.screenMode == ScreenMode.LANDSCAPE) {
                z = true;
            }
            castSourceUIApiAppLogEvent.sendPluginPageShow(iCastSourceUIDepend2, z);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingDialog
    public void showSearchView() {
        CastSourceUIConfig config = CastSourceUIApiAppLogEvent.INSTANCE.getConfig();
        if (config != null && config.getPluginLoadingTest() == 2) {
            return;
        }
        LVPluginLoadingCastSourceUIDepend lVPluginLoadingCastSourceUIDepend = new LVPluginLoadingCastSourceUIDepend(new WeakReference(this), this.depend);
        View castLandscapeSearchView2$default = null;
        if (this.screenMode == ScreenMode.PORTRAIT) {
            ICastPluginLoader iCastPluginLoader = this.controller;
            if (iCastPluginLoader != null) {
                castLandscapeSearchView2$default = iCastPluginLoader.getCastSearchView(getContext(), lVPluginLoadingCastSourceUIDepend);
            }
        } else {
            ICastPluginLoader iCastPluginLoader2 = this.controller;
            if (iCastPluginLoader2 != null) {
                castLandscapeSearchView2$default = ICastPluginLoader.DefaultImpls.getCastLandscapeSearchView2$default(iCastPluginLoader2, getContext(), lVPluginLoadingCastSourceUIDepend, false, 4, null);
            }
        }
        showSearchView(castLandscapeSearchView2$default);
    }

    public static void INVOKESPECIAL_com_bytedance_ott_sourceui_api_plugin_view_LVCastSourcePluginLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AbsCastSourcePluginLoadingDialog absCastSourcePluginLoadingDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(absCastSourcePluginLoadingDialog);
        }
        super.onStart();
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.view.base.AbsCastSourcePluginLoadingDialog, android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.screenMode == ScreenMode.LANDSCAPE) {
            Window window = getWindow();
            if (window != null) {
                window.setGravity(5);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setLayout(-2, -1);
            }
        }
    }

    public static final class LVPluginLoadingCastSourceUIDepend extends CastSourceUIDependWrapper {
        public final WeakReference<Dialog> dialogWR;

        public LVPluginLoadingCastSourceUIDepend(WeakReference<Dialog> weakReference, ICastSourceUIDepend iCastSourceUIDepend) {
            super(iCastSourceUIDepend);
            this.dialogWR = weakReference;
        }

        @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDependWrapper, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
        public void onSearchPageClose(Context context, boolean z, int i) {
            Dialog dialog = this.dialogWR.get();
            if (dialog != null) {
                try {
                    if (dialog.isShowing()) {
                        dialog.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.plu.v.lvc1", "oseapagclo", "java/lang/Exception", ProfileManager.VERSION);
                    CastSourceUILog.INSTANCE.e("LVCastSourcePluginLoadingDialog", "dismiss dialog error: " + e);
                }
            }
            super.onSearchPageClose(context, z, i);
        }
    }

    public LVCastSourcePluginLoadingDialog(Context context, ICastPluginLoader iCastPluginLoader, ICastSourceUIDepend iCastSourceUIDepend, ScreenMode screenMode) {
        super(context, iCastPluginLoader, iCastSourceUIDepend);
        this.controller = iCastPluginLoader;
        this.depend = iCastSourceUIDepend;
        this.screenMode = screenMode;
    }
}

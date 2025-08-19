package com.bytedance.android.livesdk.vscore_impl.component.tabs;

import X.C071K;
import X.C071L;
import X.C07FE;
import X.C07KM;
import X.C07KX;
import X.C07KY;
import X.C07KZ;
import X.C1539780q3x;
import X.C1621630sBy;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.matchroom.MatchLandFullShadowFrameLayout;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.utils.TabTraceMonitor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveXTabDialog extends LiveDialogFragment implements C07FE {
    public static final C07KX Companion = new C07KX();
    public DataCenter dataCenter;
    public Long selectedTabId;
    public Widget widget;
    public WidgetManager widgetManager;

    @JvmStatic
    public static final LiveXTabDialog open(Context context, DataCenter dataCenter, Long l) {
        Companion.getClass();
        return C07KX.LIZ(context, dataCenter, l);
    }

    public final Widget getWidget() {
        return this.widget;
    }

    public final WidgetManager getWidgetManager() {
        return this.widgetManager;
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d96);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (!PadConfigUtils.LIZJ()) {
            MatchRoomLandScapeAnimUtil.LIZ.LJI("LiveXTabDialog");
        }
        super.dismissAllowingStateLoss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        WidgetManager widgetManager;
        if (!PadConfigUtils.LIZJ()) {
            MatchRoomLandScapeAnimUtil.LIZ.LJI("LiveXTabDialog");
        }
        Widget widget = this.widget;
        if (widget != null && (widgetManager = this.widgetManager) != null) {
            widgetManager.unload(widget);
        }
        this.widget = null;
        this.widgetManager = null;
        this.dataCenter = null;
        MatchRoomLandScapeAnimUtil.LIZ.LJI("LiveXTabDialog");
        super.dismiss();
    }

    private final void initViews() {
        MatchLandFullShadowFrameLayout matchLandFullShadowFrameLayout;
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        this.widgetManager = widgetManagerOf;
        if (widgetManagerOf != null) {
            widgetManagerOf.setDataCenter(this.dataCenter);
        }
        this.widget = new C07KM(this, this.selectedTabId);
        WidgetManager widgetManager = this.widgetManager;
        if (widgetManager != null) {
            widgetManager.load(R.id._1d__res_0x7f0ab26a, this.widget, false);
        }
        View view = getView();
        if (view != null) {
            matchLandFullShadowFrameLayout = (MatchLandFullShadowFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1d9_res_0x7f0ab269);
        } else {
            matchLandFullShadowFrameLayout = null;
        }
        if (PadConfigUtils.LIZJ()) {
            if (matchLandFullShadowFrameLayout != null) {
                matchLandFullShadowFrameLayout.setEnableShader(false);
            } else {
                return;
            }
        } else if (matchLandFullShadowFrameLayout == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(matchLandFullShadowFrameLayout, new ACListenerS40S0100000_2(this, 837));
    }

    public final void setWidget(Widget widget) {
        this.widget = widget;
    }

    public final void setWidgetManager(WidgetManager widgetManager) {
        this.widgetManager = widgetManager;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (PadConfigUtils.LIZJ() || FoldScreenUtils.LJFF()) {
            dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b7e);
        setAnimationType("right");
        setVertical(false);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d95);
            window.setDimAmount(0.0f);
            if (PadConfigUtils.LIZJ()) {
                int iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d97);
                window.setGravity(85);
                window.setLayout(iLJIIIIZZ, iLJIIIIZZ2);
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
                C071L c071l = C071K.LIZJ;
                c071l.LIZ();
                c071l.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, OpenOptimizeTakePhotoMaxH.OPTION_H);
                c071l.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                window.setStatusBarColor(0);
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, C1539780q3x.LIZJ(getActivity()));
                return;
            }
            window.setGravity(5);
            window.setLayout(iLJIIIIZZ, -1);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!PadConfigUtils.LIZJ()) {
            MatchRoomLandScapeAnimUtil.LIZ.getClass();
            MatchRoomLandScapeAnimUtil.LJIJJ("LiveXTabDialog", this, -1);
        }
        super.onViewCreated(view, bundle);
        initViews();
        C07KY c07ky = new C07KY(new LinkedHashMap());
        TabTraceMonitor.Event event = TabTraceMonitor.Event.HorizonTabDialogShow;
        c07ky.LIZLLL(event);
        Intrinsics.checkNotNullParameter(event, "event");
        if (c07ky.LIZLLL != null) {
            C07KZ.LIZLLL(event, c07ky.LIZ, c07ky.LIZIZ, c07ky.LIZJ, new HashMap(c07ky.LIZLLL));
        } else {
            C07KZ.LIZLLL(event, c07ky.LIZ, c07ky.LIZIZ, c07ky.LIZJ, new HashMap());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d418b, viewGroup, false);
    }
}

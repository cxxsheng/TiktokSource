package com.ss.android.ugc.aweme.im.sdk.utils;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.ab.TMClipboardSuiteAbWrapper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.compatible.RipsChatRoomFullScreenFragmentCompanion;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingAccessibility2080;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMBubbleLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes31.dex */
public class Options {
    public static PopupWindow LIZJ(int i, Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, SettingAccessibility2080.enable());
        popupWindow.setAnimationStyle(R.style.__res_0x7f120878);
        popupWindow.setContentView(viewInflate);
        popupWindow.setTouchable(true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setInputMethodMode(2);
        if (ImEnterChatFragmentExp.LIZ()) {
            RipsChatRoomFullScreenFragmentCompanion.LIZ(popupWindow);
        }
        return popupWindow;
    }

    public static PopupWindow LIZIZ(final View view, final String str, final String str2) {
        final PopupWindow popupWindowLIZJ = LIZJ(R.layout.__res_0x7f0d1b5c, view.getContext());
        ((IMBubbleLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popupWindowLIZJ.getContentView(), R.id.plp)).isArrowInBottomAndCalculatePadding(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popupWindowLIZJ.getContentView(), R.id.e8q), new View.OnClickListener() { // from class: X.0MlJ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC581940MlJ.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC581940MlJ viewOnClickListenerC581940MlJ, View view2) {
                FragmentActivity fragmentActivity;
                if (popupWindowLIZJ.isShowing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindowLIZJ);
                }
                if (!TextUtils.isEmpty(str)) {
                    Context context = view.getContext();
                    String str3 = str;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append("-im_text_select_popup_window_copy");
                    Options.copyToClipboard(context, str3, StringBuilderCache.release(sb));
                }
                String simpleName = null;
                if ((ViewUtils.getActivity(view) instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ViewUtils.getActivity(view)) != null) {
                    SelectableTextViewModel.Companion.get(fragmentActivity).hideSelection();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC581940MlJ.toString());
                        sb2.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.Options$1", "com_ss_android_ugc_aweme_im_sdk_utils_Options$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        return popupWindowLIZJ;
    }

    public static void copyToClipboard(Context context, String str, String str2) {
        try {
            TMClipboardSuiteAbWrapper.setPrimaryClip((ClipboardManager) context.getSystemService("clipboard"), TokenCert.with(str2), ClipData.newPlainText("copy_im_label", str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.Options", "coptcli2", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            IMLog.i("copyToClipbord", "fail to copyToClipbord");
        }
    }

    public static int[] LIZ(View view, View view2, boolean z, int[] iArr, int[] iArr2, int i, int i2) {
        boolean z2;
        boolean z3;
        int statusBarHeight;
        int[] iArr3 = new int[2];
        int[] iArr4 = new int[2];
        int i3 = iArr2[1];
        int i4 = iArr2[0];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr4);
        int height = view.getHeight();
        int width = view.getWidth();
        IMBubbleLayout iMBubbleLayout = (IMBubbleLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.plp);
        if (!(view.getContext() instanceof Activity) || (statusBarHeight = ScreenUtils.getStatusBarHeight() + view.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706e8)) <= 0 ? i2 / 8 < iArr4[1] - i3 : statusBarHeight < iArr4[1] - i3) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i5 = iArr[1];
        if (i5 > 0) {
            if (i5 > iArr4[1] + height + i3) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else if (iArr4[1] + height + i3 < i2 * 0.9d) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2) {
            iArr3[1] = iArr4[1] - i3;
        } else if (z3) {
            iArr3[1] = iArr4[1] + height;
        } else {
            int i6 = iArr4[1];
            iArr3[1] = i6 + (Math.min(i5 - i6, height) / 2);
        }
        iMBubbleLayout.isArrowInBottomAndCalculatePadding(z2);
        if (z2) {
            iArr3[1] = iArr4[1] - i3;
        }
        if (z) {
            iArr3[0] = (i - iArr4[0]) - width;
        } else {
            iArr3[0] = iArr4[0];
        }
        int i7 = i4 / 2;
        if (i4 < width) {
            iArr3[0] = iArr3[0] + ((width - i4) / 2);
        } else if (z) {
            i7 = i4 - (width / 2);
        } else {
            i7 = width / 2;
        }
        iMBubbleLayout.setExpectArrowX(i7);
        return iArr3;
    }
}

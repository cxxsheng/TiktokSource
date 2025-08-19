package com.bytedance.sdk.xbridge.cn.ui.utils;

import X.C0HJL;
import X.C0IJA;
import X.C1498510ozO;
import X.C1539930q4C;
import android.app.Activity;
import android.app.Dialog;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.ies.bullet.container.popup.ui.draggable.DraggableDialog;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupDialog;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PopupConfig;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class NaviUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Activity activity, String str, Integer num) {
        if (activity != null && num != null) {
            if (num.intValue() == 1) {
                C0IJA.LIZIZ(activity, str);
                return;
            }
            if (num.intValue() != 0) {
                return;
            }
            Window window = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "activity.window");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2048);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 0);
            if (Intrinsics.areEqual("light", str)) {
                C0HJL.LIZLLL(activity.getWindow());
            } else {
                if (!Intrinsics.areEqual("dark", str)) {
                    return;
                }
                C0HJL.LJ(activity.getWindow(), Boolean.TRUE);
            }
        }
    }

    public static void LIZ(IBDXBridgeContext iBDXBridgeContext, Activity activity, PopupConfig popupConfig) {
        DialogFragment dialogFragment;
        Integer disableMaskClickClose;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        IContainer iContainerLIZIZ = C1498510ozO.LIZIZ(iBDXBridgeContext);
        boolean z5 = false;
        if (iContainerLIZIZ != null) {
            C1539930q4C c1539930q4C = (C1539930q4C) iContainerLIZIZ;
            Integer enablePullDownClose = popupConfig.getEnablePullDownClose();
            if (enablePullDownClose != null && enablePullDownClose.intValue() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            c1539930q4C.setPullDownClose(z3);
            Integer disableMaskClickClose2 = popupConfig.getDisableMaskClickClose();
            if (disableMaskClickClose2 != null && disableMaskClickClose2.intValue() == 1) {
                z4 = false;
            } else {
                z4 = true;
            }
            c1539930q4C.LJJ(z4);
            Integer enableInterceptTouchEvent = popupConfig.getEnableInterceptTouchEvent();
            if (enableInterceptTouchEvent != null) {
                if (enableInterceptTouchEvent.intValue() == 1) {
                    z5 = true;
                }
                c1539930q4C.i = z5;
                return;
            }
            return;
        }
        if (activity instanceof FragmentActivity) {
            Fragment fragmentFindFragmentByTag = ((FragmentActivity) activity).getSupportFragmentManager().findFragmentByTag("BulletPopUp");
            if ((fragmentFindFragmentByTag instanceof AbsPopupFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                if (dialogFragment.getDialog() instanceof DraggableDialog) {
                    Integer enablePullDownClose2 = popupConfig.getEnablePullDownClose();
                    if (enablePullDownClose2 != null && enablePullDownClose2.intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Integer disableMaskClickClose3 = popupConfig.getDisableMaskClickClose();
                    if (disableMaskClickClose3 != null && disableMaskClickClose3.intValue() == 1) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    Dialog dialog = dialogFragment.getDialog();
                    Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.bytedance.ies.bullet.container.popup.ui.draggable.DraggableDialog");
                    DraggableDialog draggableDialog = (DraggableDialog) dialog;
                    draggableDialog.setCanceledOnTouchOutside(z2);
                    if (z) {
                        draggableDialog.setCancelable(false);
                        draggableDialog.setCancelable(z);
                    } else {
                        draggableDialog.setCancelable(true);
                        draggableDialog.setCancelable(z);
                    }
                }
                if ((dialogFragment.getDialog() instanceof AbsPopupDialog) && (disableMaskClickClose = popupConfig.getDisableMaskClickClose()) != null) {
                    Dialog dialog2 = dialogFragment.getDialog();
                    Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.popup.ui.AbsPopupDialog");
                    ((AbsPopupDialog) dialog2).setCallbackIfMaskCancel(new ALambdaS850S0100000_19(disableMaskClickClose, 93));
                }
            }
        }
    }
}

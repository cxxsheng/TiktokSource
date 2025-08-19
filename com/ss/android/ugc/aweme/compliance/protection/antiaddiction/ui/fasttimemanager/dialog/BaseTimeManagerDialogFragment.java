package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog;

import X.C1318710kJO;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class BaseTimeManagerDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1318710kJO Companion = new Object() { // from class: X.0kJO
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/fasttimemanager/dialog/BaseTimeManagerDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseTimeManagerDialogFragment";
    }

    public boolean supportDragDismiss() {
        return false;
    }

    public void onBackKeyPressed() {
        safeDismiss();
    }

    private final void safeDismiss() {
        try {
            dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.fas4.di.bas170", "safdis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setState(3);
            }
            if (supportDragDismiss()) {
                if (bottomSheetBehaviorFrom != null) {
                    bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0kJN
                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                        public final void onSlide(View bottomSheet, float f) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        }

                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                        public final void onStateChanged(View bottomSheet, int i) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            if (i == 5) {
                                this.LIZ.dismissWithMob("pull_down");
                            }
                        }
                    });
                }
            } else {
                if (bottomSheetBehaviorFrom == null) {
                    return;
                }
                bottomSheetBehaviorFrom.setHideable(false);
            }
        }
    }

    public final void dismissWithMob(String cancelType) {
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        reportDialogCloseEvent(cancelType);
        safeDismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120617);
    }

    public final void reportDialogCloseEvent(String cancelType) {
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_addiction_half_notice_close", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cancel_type", cancelType)), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment", "reportDialogCloseEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0kJM
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.onBackKeyPressed();
                    }
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
            window2.setStatusBarColor(0);
        }
        return dialogOnCreateDialog;
    }

    public final void reportDialogShowEvent(String noticeType, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("notice_type", noticeType), TuplesKt.to("enter_from", enterFrom));
        if (str != null) {
            mapMutableMapOf.put("notice_style", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_addiction_half_notice_show", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment", "reportDialogShowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void reportDialogClickEvent(String noticeType, String enterFrom, String str, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Bundle bundle = new Bundle();
        bundle.putString("notice_type", noticeType);
        bundle.putString("enter_from", enterFrom);
        if (str != null) {
            bundle.putString("notice_style", str);
        }
        if (num != null) {
            bundle.putInt("rest_time_gap", num.intValue());
        }
        if (num2 != null) {
            bundle.putInt("sleep_start_from", num2.intValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_addiction_half_notice_confirm", bundle, "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment", "reportDialogClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "0");
    }

    public static /* synthetic */ void reportDialogShowEvent$default(BaseTimeManagerDialogFragment baseTimeManagerDialogFragment, String str, String str2, String str3, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                str3 = null;
            }
            baseTimeManagerDialogFragment.reportDialogShowEvent(str, str2, str3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportDialogShowEvent");
    }

    public static /* synthetic */ void reportDialogClickEvent$default(BaseTimeManagerDialogFragment baseTimeManagerDialogFragment, String str, String str2, String str3, Integer num, Integer num2, int i, Object obj) {
        Integer num3 = num;
        String str4 = str3;
        if (obj == null) {
            Integer num4 = null;
            if ((i & 4) != 0) {
                str4 = null;
            }
            if ((i & 8) != 0) {
                num3 = null;
            }
            if ((i & 16) == 0) {
                num4 = num2;
            }
            baseTimeManagerDialogFragment.reportDialogClickEvent(str, str2, str4, num3, num4);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportDialogClickEvent");
    }
}

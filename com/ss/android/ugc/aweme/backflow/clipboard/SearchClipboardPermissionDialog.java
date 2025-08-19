package com.ss.android.ugc.aweme.backflow.clipboard;

import X.C05FE;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencyServiceImpl;
import com.example.ug.explore.api.DialogKey;
import com.example.ug.explore.api.IDialogFrequencyService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SearchClipboardPermissionDialog extends Dialog {
    public static final C05FE Companion = new Object() { // from class: X.05FE
    };
    public static Function1<? super Boolean, Unit> callback = AFLambdaS354S0000000_2.get$arr$(103);

    public void com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void mobSearchClipboardDialogShow() {
        TrackerAttributionWrapper.LIZLLL("search_token_popup_show", "com.ss.android.ugc.aweme.backflow.clipboard.SearchClipboardPermissionDialog", "com.ss.android.ugc.aweme.backflow.clipboard.SearchClipboardPermissionDialog", "mobSearchClipboardDialogShow", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchClipboardPermissionDialog(Context context) {
        super(context, R.style.__res_0x7f120af7);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SearchClipboardPermissionDialog searchClipboardPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchClipboardPermissionDialog, false);
        }
        searchClipboardPermissionDialog.com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SearchClipboardPermissionDialog searchClipboardPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchClipboardPermissionDialog, true);
        }
        searchClipboardPermissionDialog.com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SearchClipboardPermissionDialog searchClipboardPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchClipboardPermissionDialog, false);
        }
        searchClipboardPermissionDialog.com_ss_android_ugc_aweme_backflow_clipboard_SearchClipboardPermissionDialog__onStop$___twin___();
    }

    public final void mobSearchClipboardDialogClick(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("target", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_token_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.clipboard.SearchClipboardPermissionDialog", "com.ss.android.ugc.aweme.backflow.clipboard.SearchClipboardPermissionDialog", "mobSearchClipboardDialogClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d06d2);
        View viewFindViewById = findViewById(R.id.w5y);
        View viewFindViewById2 = findViewById(R.id.w5w);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1461));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 1462));
        mobSearchClipboardDialogShow();
        IDialogFrequencyService iDialogFrequencyServiceLIZLLL = DialogFrequencyServiceImpl.LIZLLL();
        if (iDialogFrequencyServiceLIZLLL != null) {
            iDialogFrequencyServiceLIZLLL.LIZJ(DialogKey.DIALOG_CLIPBOARD_READ_PERMISSION);
        }
        setCanceledOnTouchOutside(false);
    }
}

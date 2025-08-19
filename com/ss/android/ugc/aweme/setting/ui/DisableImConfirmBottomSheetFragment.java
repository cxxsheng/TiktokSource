package com.ss.android.ugc.aweme.setting.ui;

import X.C1293804v7;
import X.C1IVM;
import X.C564520LyJ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.StrangerDisturbSetting;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DisableImConfirmBottomSheetFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1293804v7 Companion = new Object() { // from class: X.04v7
    };
    public boolean confirmed;
    public Function1<? super Boolean, Unit> dismissCallback;
    public DuxImageView ivClose;
    public DuxImageView ivFriend;
    public String source;
    public DuxTextView tvCancel;
    public DuxTextView tvConfirm;
    public DuxTextView tvDescription;
    public DuxTextView tvTitle;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/DisableImConfirmBottomSheetFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DisableImConfirmBottomSheetFragment";
    }

    public final Function1<Boolean, Unit> getDismissCallback() {
        return this.dismissCallback;
    }

    private final void fixAccessibility() {
        DuxTextView duxTextView = this.tvCancel;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            duxTextView = null;
        }
        C564520LyJ.LIZ(duxTextView);
        DuxTextView duxTextView3 = this.tvConfirm;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            duxTextView2 = duxTextView3;
        }
        C564520LyJ.LIZ(duxTextView2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.bytedance.dux.image.DuxImageView] */
    private final void initView() {
        String strLJII;
        String strLJI;
        String strLJ;
        String strLJFF;
        DuxTextView duxTextView = null;
        if (Intrinsics.areEqual(this.source, "nobody")) {
            DuxTextView duxTextView2 = this.tvTitle;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                duxTextView2 = null;
            }
            C1IVM c1ivmLIZ = StrangerDisturbSetting.LIZ();
            if (c1ivmLIZ != null) {
                strLJII = c1ivmLIZ.LJII();
            } else {
                strLJII = null;
            }
            duxTextView2.setText(strLJII);
            DuxTextView duxTextView3 = this.tvDescription;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDescription");
                duxTextView3 = null;
            }
            C1IVM c1ivmLIZ2 = StrangerDisturbSetting.LIZ();
            if (c1ivmLIZ2 != null) {
                strLJI = c1ivmLIZ2.LJI();
            } else {
                strLJI = null;
            }
            duxTextView3.setText(strLJI);
            DuxTextView duxTextView4 = this.tvCancel;
            if (duxTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
                duxTextView4 = null;
            }
            C1IVM c1ivmLIZ3 = StrangerDisturbSetting.LIZ();
            if (c1ivmLIZ3 != null) {
                strLJ = c1ivmLIZ3.LJ();
            } else {
                strLJ = null;
            }
            duxTextView4.setText(strLJ);
            DuxTextView duxTextView5 = this.tvConfirm;
            if (duxTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
                duxTextView5 = null;
            }
            C1IVM c1ivmLIZ4 = StrangerDisturbSetting.LIZ();
            if (c1ivmLIZ4 != null) {
                strLJFF = c1ivmLIZ4.LJFF();
            } else {
                strLJFF = null;
            }
            duxTextView5.setText(strLJFF);
            ?? r0 = this.ivFriend;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("ivFriend");
            } else {
                duxTextView = r0;
            }
            duxTextView.setBackground(ContextCompat.getDrawable(duxTextView.getContext(), R.drawable.__res_0x7f0857b4));
            return;
        }
        DuxTextView duxTextView6 = this.tvTitle;
        if (duxTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            duxTextView6 = null;
        }
        duxTextView6.setText(R.string.__res_0x7f117fae);
        DuxTextView duxTextView7 = this.tvDescription;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDescription");
            duxTextView7 = null;
        }
        duxTextView7.setText(R.string.__res_0x7f117faf);
        DuxTextView duxTextView8 = this.tvCancel;
        if (duxTextView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            duxTextView8 = null;
        }
        duxTextView8.setText(R.string.__res_0x7f117f6a);
        DuxTextView duxTextView9 = this.tvConfirm;
        if (duxTextView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            duxTextView = duxTextView9;
        }
        duxTextView.setText(R.string.__res_0x7f117c1a);
    }

    public final void setDismissCallback(Function1<? super Boolean, Unit> function1) {
        this.dismissCallback = function1;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    @JvmStatic
    public static final DisableImConfirmBottomSheetFragment newInstance(String str) {
        Companion.getClass();
        DisableImConfirmBottomSheetFragment disableImConfirmBottomSheetFragment = new DisableImConfirmBottomSheetFragment();
        disableImConfirmBottomSheetFragment.setSource(str);
        return disableImConfirmBottomSheetFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120ab6);
    }

    public final void show(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        show(fragmentManager, "DisableImConfirmBottomSheetFragment");
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function1<? super Boolean, Unit> function1 = this.dismissCallback;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this.confirmed));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ss.android.ugc.aweme.setting.ui.DisableImConfirmBottomSheetFragment$onCreateDialog$1$1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                IPadCommonServiceDelegate.INSTANCE.executeOperationInPadMode(new ALambdaS833S0100000_2(dialogInterface, 386));
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04v6
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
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
            window.setSoftInputMode(48);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        DuxImageView duxImageView = this.ivClose;
        DuxTextView duxTextView = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            duxImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 3776));
        DuxTextView duxTextView2 = this.tvCancel;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            duxTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(this, 3777));
        DuxTextView duxTextView3 = this.tvConfirm;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            duxTextView = duxTextView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 3778));
        fixAccessibility();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3286, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.ivClose = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.tvTitle = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_description);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.tvDescription = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.tvCancel = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.tvConfirm = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m2__res_0x7f0a57c7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.ivFriend = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

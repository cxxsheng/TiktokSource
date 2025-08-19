package com.ss.android.ugc.aweme.setting.ui;

import X.AnonymousClass1164;
import X.C0XNL;
import X.C1294104vA;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class EnableImGuideBottomSheetFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1294104vA Companion = new Object() { // from class: X.04vA
    };
    public ChatPermission chatPermission;
    public DuxImageView ivClose;
    public DuxTextView tvCancel;
    public DuxTextView tvConfirm;
    public DuxTextView tvDescription;
    public DuxTextView tvTitle;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/EnableImGuideBottomSheetFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "EnableImGuideBottomSheetFragment";
    }

    @JvmStatic
    public static final EnableImGuideBottomSheetFragment newInstance(ChatPermission chatPermission) {
        Companion.getClass();
        EnableImGuideBottomSheetFragment enableImGuideBottomSheetFragment = new EnableImGuideBottomSheetFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_permission", chatPermission);
        enableImGuideBottomSheetFragment.setArguments(bundle);
        return enableImGuideBottomSheetFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ChatPermission chatPermission;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120ab6);
        Bundle arguments = getArguments();
        if (arguments != null) {
            chatPermission = (ChatPermission) arguments.getParcelable("chat_permission");
        } else {
            chatPermission = null;
        }
        this.chatPermission = chatPermission;
    }

    public final void mobEvent(String str) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_privacy_notify", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", str), TuplesKt.to("enter_from", "homepage_message")), "com.ss.android.ugc.aweme.setting.ui.EnableImGuideBottomSheetFragment", "com.ss.android.ugc.aweme.setting.ui.EnableImGuideBottomSheetFragment", "mobEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ss.android.ugc.aweme.setting.ui.EnableImGuideBottomSheetFragment$onCreateDialog$1$1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                IPadCommonServiceDelegate.INSTANCE.executeOperationInPadMode(new ALambdaS833S0100000_2(dialogInterface, 387));
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04v9
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismissAllowingStateLoss();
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
        DuxTextView duxTextView = this.tvTitle;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            duxTextView = null;
        }
        duxTextView.setText(R.string.__res_0x7f117c6d);
        DuxTextView duxTextView3 = this.tvDescription;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDescription");
            duxTextView3 = null;
        }
        duxTextView3.setText(R.string.__res_0x7f117c6e);
        DuxTextView duxTextView4 = this.tvCancel;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            duxTextView4 = null;
        }
        duxTextView4.setText(R.string.__res_0x7f117d38);
        DuxTextView duxTextView5 = this.tvConfirm;
        if (duxTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
            duxTextView5 = null;
        }
        duxTextView5.setText(R.string.__res_0x7f117c6c);
        DuxImageView duxImageView = this.ivClose;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            duxImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 3786));
        DuxTextView duxTextView6 = this.tvCancel;
        if (duxTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            duxTextView6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS40S0100000_2(this, 3787));
        DuxTextView duxTextView7 = this.tvConfirm;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            duxTextView2 = duxTextView7;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.ui.EnableImGuideBottomSheetFragment.onViewCreated.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass3.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass3 anonymousClass3, View view2) {
                String simpleName;
                Observable observableObserveOn;
                Observable observableSubscribeOn;
                anonymousClass3.getClass();
                Observable observableLIZIZ = AnonymousClass1164.LIZIZ.LJIIJJI().LIZIZ(EnableImGuideBottomSheetFragment.this.chatPermission);
                if (observableLIZIZ != null && (observableObserveOn = observableLIZIZ.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
                    observableSubscribeOn.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS903S0100000_19(EnableImGuideBottomSheetFragment.this, 586), 98), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(EnableImGuideBottomSheetFragment.this, 343), 98));
                }
                EnableImGuideBottomSheetFragment.this.mobEvent("click");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.EnableImGuideBottomSheetFragment$onViewCreated$3", "com_ss_android_ugc_aweme_setting_ui_EnableImGuideBottomSheetFragment$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        mobEvent("show");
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
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

package com.ss.android.ugc.aweme.im.business.group.view;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "建议使用BaseRoundCornerBottomSheetDialogFragment")
/* loaded from: classes23.dex */
public abstract class BaseRoundCornerBottomSheetDialog extends BaseBottomShareDialog {
    public final Lazy behavior$delegate;

    public final int getRoundCornerResId() {
        return R.layout.__res_0x7f0d1b37;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void onCloseBtnClick() {
        dismiss();
    }

    public final BottomSheetBehavior<ViewGroup> getBehavior() {
        return (BottomSheetBehavior) this.behavior$delegate.getValue();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_group_view_BaseRoundCornerBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        BottomSheetBehavior<ViewGroup> behavior = getBehavior();
        if (behavior != null) {
            behavior.setState(3);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        View viewFindViewById = findViewById(R.id.ct__res_0x7f0a16be);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2488));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_group_view_BaseRoundCornerBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseBottomShareDialog baseBottomShareDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(baseBottomShareDialog);
        }
        super.onStart();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRoundCornerBottomSheetDialog(Context context) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        this.behavior$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 277));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        setContentView(getRoundCornerResId());
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int contentResId = getContentResId();
        View viewFindViewById = findViewById(R.id.d0e);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, contentResId, (ViewGroup) viewFindViewById, true);
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
            int screenHeight = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.setAttributes(attributes);
            setBottomSheetView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu));
            View bottomSheetView = getBottomSheetView();
            if (bottomSheetView != null) {
                bottomSheetView.setBackgroundDrawable(new ColorDrawable(0));
            }
            setCanceledOnTouchOutside(true);
        }
        getMLifecycleOwner().getLifecycle().addObserver(this);
        initView();
    }
}

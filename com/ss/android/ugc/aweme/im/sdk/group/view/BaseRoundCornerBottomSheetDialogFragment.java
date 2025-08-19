package com.ss.android.ugc.aweme.im.sdk.group.view;

import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public abstract class BaseRoundCornerBottomSheetDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public View closeBtn;
    public View dialogHandle;
    public View root;

    public abstract int getContentResId();

    public final int getRoundCornerResId() {
        return R.layout.__res_0x7f0d1b37;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/view/BaseRoundCornerBottomSheetDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseRoundCornerBottomSheetDialogFragment";
    }

    public final void onCloseBtnClick() {
        dismiss();
    }

    public static class InnerDialog extends BaseBottomShareDialog {
        public final Lazy behavior$delegate;

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
        @Deprecated(message = "不走这里")
        public int getContentResId() {
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        public final BottomSheetBehavior<ViewGroup> getBehavior() {
            return (BottomSheetBehavior) this.behavior$delegate.getValue();
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onStart() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_group_view_BaseRoundCornerBottomSheetDialogFragment$InnerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            BottomSheetBehavior<ViewGroup> behavior = getBehavior();
            if (behavior != null) {
                behavior.setState(3);
            }
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_group_view_BaseRoundCornerBottomSheetDialogFragment$InnerDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseBottomShareDialog baseBottomShareDialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(baseBottomShareDialog);
            }
            super.onStart();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(Context context) {
            super(context, R.style.__res_0x7f1208c9);
            Intrinsics.checkNotNullParameter(context, "context");
            this.behavior$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 309));
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            BottomSheetBehavior bottomSheetBehaviorFrom;
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
            }
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 400.0f);
            if (viewFindViewById != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
                bottomSheetBehaviorFrom.setPeekHeight(iDip2Px);
                bottomSheetBehaviorFrom.setState(3);
            }
            Window window = getWindow();
            if (window != null) {
                window.setLayout(-1, iDip2Px);
                window.setGravity(80);
                window.getAttributes().gravity = 80;
            }
        }
    }

    public final View getCloseBtn() {
        View view = this.closeBtn;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
        return null;
    }

    public final View getDialogHandle() {
        View view = this.dialogHandle;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialogHandle");
        return null;
    }

    public final View getRoot() {
        View view = this.root;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    public final void setCloseBtn(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.closeBtn = view;
    }

    public final void setDialogHandle(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.dialogHandle = view;
    }

    public final void setRoot(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.root = view;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new InnerDialog(context);
    }

    public void setUpInnerViews(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        getCloseBtn().setVisibility(0);
        getDialogHandle().setVisibility(0);
    }

    public void initView(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        setUpInnerViews(root);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.ct__res_0x7f0a16be);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setCloseBtn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f2__res_0x7f0a2b49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setDialogHandle(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCloseBtn(), new ACListenerS40S0100000_2(this, 2784));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getRoundCornerResId(), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        setRoot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View root = getRoot();
        if (root != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.d0e)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getContentResId(), viewGroup2, true);
        }
        return getRoot();
    }
}

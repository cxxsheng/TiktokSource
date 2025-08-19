package com.ss.android.ugc.push.permission_dialog.systemview;

import X.C2256591DDy;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MultiSystemDialogFragment extends BasePermissionDialogFragment {
    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public int[] getInvisibleViewIdArrayForCustomSysDialog() {
        return new int[0];
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment
    public String getNotifyType() {
        return "default";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/systemview/MultiSystemDialogFragment";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MultiSystemDialogFragment";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, null, new ALambdaS841S0100000_10(this, 133), false, false, false, false, false, false, 4087);
    }

    private final int getLayoutId() {
        if (RomUtils.isHuaweiOrHonor()) {
            return R.layout.__res_0x7f0d2c26;
        }
        if (RomUtils.isMiuiRom()) {
            return R.layout.__res_0x7f0d2c29;
        }
        if (RomUtils.isOppoRom()) {
            return R.layout.__res_0x7f0d2c27;
        }
        if (RomUtils.isVivoRom()) {
            return R.layout.__res_0x7f0d2c28;
        }
        return 0;
    }

    private final void onUserConfirm(boolean z) {
        tryOpenNotificationPermission();
    }

    private final void onUserDecline(boolean z) {
        if (!z) {
            dismissAllowingStateLoss();
        }
        BasePermissionDialogFragment.reportDialogClose$default(this, false, 1, null);
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (getLayoutId() == 0) {
            return new AppCompatDialog(getContext()) { // from class: com.ss.android.ugc.push.permission_dialog.systemview.MultiSystemDialogFragment.onCreateDialog.1
                @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
                public void onCreate(Bundle bundle2) {
                    super.onCreate(bundle2);
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2c25, (ViewGroup) null);
                    setContentView(viewInflate);
                    Window window = getWindow();
                    if (window != null) {
                        window.setLayout(-1, -2);
                        window.setBackgroundDrawable(new ColorDrawable(0));
                    }
                    MultiSystemDialogFragment multiSystemDialogFragment = MultiSystemDialogFragment.this;
                    Intrinsics.checkNotNull(viewInflate);
                    multiSystemDialogFragment.initView(viewInflate);
                }
            };
        }
        return super.onCreateDialog(bundle);
    }

    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        String targetText = getTargetText(MiPushMessage.KEY_TITLE, "是否允许“抖音精选”发送通知");
        String targetText2 = getTargetText("text", "包括消息推送、桌面图标角标、声音和振动提醒等,可在设置中修改。");
        String targetText3 = getTargetText("positive_btn_text", "允许");
        String targetText4 = getTargetText("negative_btn_text", "拒绝");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u89);
        if (textView != null) {
            textView.setText(targetText);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u84);
        if (textView2 != null) {
            textView2.setText(targetText2);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u8x);
        if (textView3 != null) {
            textView3.setText(targetText3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 4483));
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u8_);
        if (textView4 != null) {
            textView4.setText(targetText4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 4484));
        }
    }

    private final String getTargetText(String str, String str2) {
        Object obj;
        String string;
        Map<String, Object> extraData = getPushGuideParams().getExtraData();
        if (extraData != null && (obj = extraData.get(str)) != null && (string = obj.toString()) != null) {
            return string;
        }
        return str2;
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, int i2) {
        if (getLayoutId() == 0) {
            return null;
        }
        return super.onCreateAnimation(i, z, i2);
    }

    @Override // com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (getLayoutId() == 0) {
            return super.onCreateView(inflater, viewGroup, bundle);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* synthetic */ void onUserConfirm$default(MultiSystemDialogFragment multiSystemDialogFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        multiSystemDialogFragment.onUserConfirm(z);
    }

    public static /* synthetic */ void onUserDecline$default(MultiSystemDialogFragment multiSystemDialogFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        multiSystemDialogFragment.onUserDecline(z);
    }
}

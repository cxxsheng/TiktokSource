package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog;

import X.C819510Vyc;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.common.widget.RadiusLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes23.dex */
public final class ProfileGuideVerifyDialog extends BottomSheetDialog {
    public final DialogInterface.OnDismissListener dismissListener;
    public LinearLayout guideButton;
    public boolean isVerified;

    public final DialogInterface.OnDismissListener getDismissListener() {
        return this.dismissListener;
    }

    public final void safeDismiss() {
        try {
            if (isShowing()) {
                EventBusWrapper.unregister(this);
                dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ui.di.pro256", "safdis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private final void adjustDialogWindow() {
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.z8h).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 12.0f);
        marginLayoutParams.setMargins(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.z8h), marginLayoutParams);
        RadiusLayout radiusLayout = (RadiusLayout) findViewById(R.id.z8h);
        radiusLayout.a = iDip2Px;
        radiusLayout.b = iDip2Px;
        radiusLayout.c = iDip2Px;
        radiusLayout.d = iDip2Px;
    }

    @Subscribe
    public final void setUserBirthday(C819510Vyc c819510Vyc) {
        this.isVerified = true;
    }

    private final void fix(BottomSheetDialog bottomSheetDialog) {
        final Context context = bottomSheetDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Window window = bottomSheetDialog.getWindow();
        int screenHeight = UIUtils.getScreenHeight(context) - UIUtils.getStatusBarHeight(context);
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            setLayout(window, -1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(new ColorDrawable(0));
            BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById).setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04ud
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i == 5) {
                        this.LIZ.safeDismiss();
                        if (!this.LIZ.isVerified) {
                            DmtToast.makeNeutralToast(context, R.string.__res_0x7f118a2c).show();
                        }
                    }
                }
            });
            bottomSheetDialog.setCanceledOnTouchOutside(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_birthday_guardian_verify", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.ProfileGuideVerifyDialog", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.ProfileGuideVerifyDialog", "onCreate", "(Landroid/os/Bundle;)V", "0");
        setContentView(R.layout.__res_0x7f0d0a77);
        this.guideButton = (LinearLayout) findViewById(R.id.kfn);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f081690);
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.uyk));
        lightenImageRequestBuilderLoad.display();
        LinearLayout linearLayout = this.guideButton;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(R.drawable.__res_0x7f081629);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cch), new ACListenerS40S0100000_2(this, 1768));
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1769));
        }
        LinearLayout linearLayout2 = this.guideButton;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS40S0100000_2(this, 1770));
        }
        EventBusWrapper.register(this);
        fix(this);
        adjustDialogWindow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileGuideVerifyDialog(Context context, DialogInterface.OnDismissListener onDismissListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dismissListener = onDismissListener;
    }

    private final void setLayout(Window window, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.MANUFACTURER);
        sb.append('-');
        sb.append(Build.MODEL);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.equals("vivo-V1821A", strRelease) && !TextUtils.equals("vivo-V1821T", strRelease)) {
            window.setLayout(i, i2);
        } else {
            window.setLayout(i, -2);
        }
    }
}

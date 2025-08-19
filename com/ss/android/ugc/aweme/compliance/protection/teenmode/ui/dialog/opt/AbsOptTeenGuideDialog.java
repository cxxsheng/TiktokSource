package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.opt;

import X.C020P;
import X.C05IS;
import X.C0HHR;
import X.C0T9N;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public abstract class AbsOptTeenGuideDialog extends AbsNewUpdatedTeenGuideDialog {
    public static final C05IS Companion = new Object() { // from class: X.05IS
    };
    public DuxButton mEnterButton;
    public DuxButton mExitButton;
    public View.OnClickListener onClickEnterButtonListener;

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog
    public final void adjustLargeFontStyle(float f) {
    }

    public abstract int getButtonType();

    public View getCloseHotZoneView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog
    public int getContentLayout() {
        return R.layout.__res_0x7f0d0a51;
    }

    public abstract int getContentResId();

    public abstract String getEnterButtonText();

    public abstract String getExitButtonText();

    public abstract void initContent();

    public boolean needAdjustFontStyle() {
        return true;
    }

    public final DuxButton getMExitButton() {
        return this.mExitButton;
    }

    private final void initButton() {
        if (getButtonType() == 2) {
            initParentButton();
        } else {
            initNormalButton();
        }
    }

    public final View.OnClickListener getOnClickEnterButtonListener() {
        View.OnClickListener onClickListener = this.onClickEnterButtonListener;
        if (onClickListener == null) {
            return new ACListenerS40S0100000_2(this, 1793);
        }
        return onClickListener;
    }

    private final void adjustFontStyle() {
        if (shouldAdjustFontStyle()) {
            magnifierFont(LargeFontModeService.LIZ().getCurrentFontScale());
        }
    }

    public final boolean shouldAdjustFontStyle() {
        boolean zIsLargeFontMode = LargeFontModeService.LIZ().isLargeFontMode();
        boolean zIsElderModeEnable = LargeFontModeService.LIZ().isElderModeEnable();
        if (!isSmallDeviceSizeGearSecond()) {
            if (zIsLargeFontMode || zIsElderModeEnable) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void initNormalButton() {
        View viewFindViewById = findViewById(R.id.snp);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        View viewFindViewById2 = findViewById(R.id.snq);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.mEnterButton = (DuxButton) findViewById(R.id.snk);
        this.mExitButton = (DuxButton) findViewById(R.id.snl);
        bindButton();
    }

    private final void initParentButton() {
        View viewFindViewById = findViewById(R.id.snp);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.snq);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        this.mEnterButton = (DuxButton) findViewById(R.id.snn);
        this.mExitButton = (DuxButton) findViewById(R.id.sno);
        bindButton();
    }

    public final void mobAlertCancel() {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        TeenDialogController teenDialogController = TeenDialogController.LIZ;
        teenDialogController.getClass();
        eventMapBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        teenDialogController.getClass();
        eventMapBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_alert_cancel", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.opt.AbsOptTeenGuideDialog", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.opt.AbsOptTeenGuideDialog", "mobAlertCancel", "()V", "0");
    }

    private final void bindButton() {
        String exitButtonText;
        String enterButtonText;
        DuxButton duxButton = this.mEnterButton;
        if (duxButton != null) {
            String enterButtonText2 = getEnterButtonText();
            if (enterButtonText2 != null && enterButtonText2.length() != 0) {
                enterButtonText = getEnterButtonText();
            } else {
                enterButtonText = "体验一下";
            }
            duxButton.setText(enterButtonText);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, getOnClickEnterButtonListener());
            C0HHR.LJ(duxButton, new C0T9N() { // from class: X.05IQ
                @Override // X.C0T9N
                public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    info.setClassName(Button.class.getName());
                }
            });
        }
        DuxButton duxButton2 = this.mExitButton;
        if (duxButton2 != null) {
            String exitButtonText2 = getExitButtonText();
            if (exitButtonText2 != null && exitButtonText2.length() != 0) {
                exitButtonText = getExitButtonText();
            } else {
                exitButtonText = "我知道了";
            }
            duxButton2.setText(exitButtonText);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS40S0100000_2(this, 1791));
            C0HHR.LJ(duxButton2, new C0T9N() { // from class: X.05IR
                @Override // X.C0T9N
                public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    info.setClassName(Button.class.getName());
                }
            });
        }
    }

    public final void setMExitButton(DuxButton duxButton) {
        this.mExitButton = duxButton;
    }

    public final void setOnClickEnterButtonListener(View.OnClickListener onClickListener) {
        this.onClickEnterButtonListener = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsOptTeenGuideDialog(Context context) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        inflateContent(getContentResId());
        initContent();
        initButton();
        if (needAdjustFontStyle()) {
            adjustFontStyle();
        }
    }

    private final void inflateContent(int i) throws Throwable {
        final FrameLayout frameLayout = (FrameLayout) findViewById(R.id.sn3);
        if (frameLayout == null) {
            ALog.i("TAGOptTeenGuideDialog", "contentContainer null");
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, frameLayout, true);
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0502
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View closeHotZoneView = this.a.getCloseHotZoneView();
                    if (closeHotZoneView != null) {
                        FrameLayout frameLayout2 = frameLayout;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(closeHotZoneView, new ACListenerS40S0100000_2(this.a, 1792));
                        frameLayout2.addView(closeHotZoneView);
                    }
                }
            });
        }
    }

    public void magnifierFont(float f) {
        AppCompatButton appCompatButton = (AppCompatButton) findViewById(R.id.snk);
        if (appCompatButton != null) {
            appCompatButton.setTextSize(1, f * 15.0f);
        }
        AppCompatButton appCompatButton2 = (AppCompatButton) findViewById(R.id.snl);
        if (appCompatButton2 != null) {
            appCompatButton2.setTextSize(1, f * 15.0f);
        }
        AppCompatButton appCompatButton3 = (AppCompatButton) findViewById(R.id.snn);
        if (appCompatButton3 != null) {
            appCompatButton3.setTextSize(1, f * 15.0f);
        }
        AppCompatButton appCompatButton4 = (AppCompatButton) findViewById(R.id.sno);
        if (appCompatButton4 != null) {
            appCompatButton4.setTextSize(1, 15.0f * f);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsOptTeenGuideDialog adjustLargeFontStyle fontScale=");
        sb.append(f);
        C020P.LIZ(StringBuilderCache.release(sb));
    }
}

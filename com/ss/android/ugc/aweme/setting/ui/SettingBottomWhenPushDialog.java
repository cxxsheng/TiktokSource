package com.ss.android.ugc.aweme.setting.ui;

import X.C0HDD;
import X.C1233704lQ;
import X.C1DE0;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.radio.DuxRadio;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SettingBottomWhenPushDialog extends BottomSheetDialog implements InterfaceC2256481DDn {
    public static final C1233704lQ Companion = new Object() { // from class: X.04lQ
    };
    public Activity activity;
    public final Function1<Integer, Unit> cacllBack;
    public final int currentValue;
    public View itemAllRightIcon;
    public View itemInAppRightIcon;
    public View itemOutAppRightIcon;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final Function1<Integer, Unit> getCacllBack() {
        return this.cacllBack;
    }

    public final View getItemAllRightIcon() {
        return this.itemAllRightIcon;
    }

    public final View getItemInAppRightIcon() {
        return this.itemInAppRightIcon;
    }

    public final View getItemOutAppRightIcon() {
        return this.itemOutAppRightIcon;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f06011f, false, new C1DE0(2.0f, 2.0f, 2.0f, 0.0f), null, false, false, false, false, false, false, 4090);
    }

    private final void resetCheckState() {
        View view = this.itemAllRightIcon;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageView");
        ((ImageView) view).setImageResource(0);
        View view2 = this.itemInAppRightIcon;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.ImageView");
        ((ImageView) view2).setImageResource(0);
        View view3 = this.itemOutAppRightIcon;
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.widget.ImageView");
        ((ImageView) view3).setImageResource(0);
    }

    private final void resetDuxCheckState() {
        View view = this.itemAllRightIcon;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.dux.radio.DuxRadio");
        ((DuxRadio) view).setChecked(false);
        View view2 = this.itemInAppRightIcon;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.dux.radio.DuxRadio");
        ((DuxRadio) view2).setChecked(false);
        View view3 = this.itemOutAppRightIcon;
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type com.bytedance.dux.radio.DuxRadio");
        ((DuxRadio) view3).setChecked(false);
    }

    public final void initShowStyle() {
        int i = this.currentValue;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    setChecked(this.itemOutAppRightIcon);
                }
            } else {
                setChecked(this.itemInAppRightIcon);
            }
        } else {
            setChecked(this.itemAllRightIcon);
        }
        if (!C0HDD.LIZJ(getContext())) {
            View viewFindViewById = findViewById(R.id.mas);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
                return;
            }
            return;
        }
        View viewFindViewById2 = findViewById(R.id.mas);
        if (viewFindViewById2 == null) {
            return;
        }
        viewFindViewById2.setVisibility(8);
    }

    private final void initDialogStyle() {
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Window window = getWindow();
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            View viewFindViewById = findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setImportantForAccessibility(1);
                viewFindViewById.setClickable(true);
                viewFindViewById.setFocusable(true);
            }
            View viewFindViewById2 = findViewById(R.id.v9__res_0x7f0a9185);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setContentDescription("返回");
                viewFindViewById2.setImportantForAccessibility(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3810));
            }
        }
    }

    private final void setItemsClickListener() {
        View viewFindViewById = findViewById(R.id.l9o);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3811));
        }
        View viewFindViewById2 = findViewById(R.id.l___res_0x7f0a530f);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3812));
        }
        View viewFindViewById3 = findViewById(R.id.map);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 3813));
        }
        View viewFindViewById4 = findViewById(R.id.cya);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS40S0100000_2(this, 3814));
        }
    }

    public final void setItemAllRightIcon(View view) {
        this.itemAllRightIcon = view;
    }

    public final void setItemInAppRightIcon(View view) {
        this.itemInAppRightIcon = view;
    }

    public final void setItemOutAppRightIcon(View view) {
        this.itemOutAppRightIcon = view;
    }

    public final void setActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.activity = activity;
    }

    public final void setChecked(View view) {
        if (view == null) {
            return;
        }
        resetDuxCheckState();
        ((DuxRadio) view).setChecked(true);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d333e);
        this.itemAllRightIcon = findViewById(R.id.l9p);
        this.itemInAppRightIcon = findViewById(R.id.l___res_0x7f0a5310);
        this.itemOutAppRightIcon = findViewById(R.id.maq);
        setItemsClickListener();
        initShowStyle();
        initDialogStyle();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SettingBottomWhenPushDialog(Activity activity, int i, Function1<? super Integer, Unit> cacllBack) {
        super(activity, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120ab5, true));
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cacllBack, "cacllBack");
        this.activity = activity;
        this.currentValue = i;
        this.cacllBack = cacllBack;
    }
}

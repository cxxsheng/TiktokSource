package com.ss.android.ugc.aweme.poi.search;

import X.C16JU;
import X.C298130Bfc;
import Y.ACListenerS19S0200000_6;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.search.location.PoiLocationSearchLayoutContainerView;
import com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes52.dex */
public final class PoiSearchBottomDialog extends BottomSheetDialogFragment {
    public boolean isFromHalfScreenPanel;
    public C298130Bfc params = new C298130Bfc(null, 0 == true ? 1 : 0, 0, 0 == true ? 1 : 0, 63);

    public final C298130Bfc getParams() {
        return this.params;
    }

    public final boolean isFromHalfScreenPanel() {
        return this.isFromHalfScreenPanel;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initView();
    }

    private final void initView() {
        View viewFindViewById;
        PoiLocationSearchLayoutContainerView poiLocationSearchLayoutContainerView;
        TextView textView;
        int i;
        TextView textView2;
        String str;
        boolean z = this.isFromHalfScreenPanel;
        C298130Bfc c298130Bfc = this.params;
        PoiSearchDialogParams poiSearchDialogParams = new PoiSearchDialogParams("", "", "", false, !z, c298130Bfc.LIZJ, c298130Bfc.LIZ, false, "", "", false, null, "", false, "", null, false, false, c298130Bfc.LJFF, false, z);
        Dialog dialog = getDialog();
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.ehu);
        } else {
            viewFindViewById = null;
        }
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setPeekHeight(UIUtils.getScreenHeight(getContext()));
            bottomSheetBehaviorFrom.setState(3);
        }
        if (this.isFromHalfScreenPanel && bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0BKk
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i2) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i2 == 5) {
                        Dialog dialog2 = this.LIZ.getDialog();
                        if (dialog2 != null) {
                            dialog2.dismiss();
                        }
                        this.LIZ.getParams().LIZIZ.invoke(new C16JU(9));
                    }
                }
            });
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (textView2 = (TextView) dialog2.findViewById(R.id.t6a)) != null) {
            if (!TextUtils.isEmpty(this.params.LJ)) {
                str = this.params.LJ;
            } else if (!TextUtils.isEmpty(this.params.LIZ)) {
                if (this.isFromHalfScreenPanel) {
                    str = "更换地点";
                } else {
                    str = "更换直播地点";
                }
            } else {
                str = "添加详细地点";
            }
            textView2.setText(str);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (textView = (TextView) dialog3.findViewById(R.id.t6b)) != null) {
            textView.setText("详细地点将在主播资料卡与直播间介绍展示");
            if (this.isFromHalfScreenPanel) {
                i = 8;
            } else {
                i = 0;
            }
            textView.setVisibility(i);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (poiLocationSearchLayoutContainerView = (PoiLocationSearchLayoutContainerView) dialog4.findViewById(R.id.t5__res_0x7f0a8428)) != null) {
            poiLocationSearchLayoutContainerView.LJIILJJIL(poiSearchDialogParams);
            poiLocationSearchLayoutContainerView.onPageSelected();
        }
    }

    public final void setFromHalfScreenPanel(boolean z) {
        this.isFromHalfScreenPanel = z;
    }

    public final void setParams(C298130Bfc c298130Bfc) {
        Intrinsics.checkNotNullParameter(c298130Bfc, "<set-?>");
        this.params = c298130Bfc;
    }

    @Subscribe
    public final void onPoiSelectEvent(C16JU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.params.LIZIZ.invoke(event);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        EventBusWrapper.register(this);
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        WindowManager.LayoutParams attributes = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d28b3, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, this.params.LIZLLL));
        dialogOnCreateDialog.setContentView(viewInflate);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(new ColorDrawable(0));
        }
        if (this.isFromHalfScreenPanel) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dialogOnCreateDialog.findViewById(R.id.v9__res_0x7f0a9185), new ACListenerS19S0200000_6(dialogOnCreateDialog, this, BuildConfig.VERSION_CODE));
            dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0Bfb
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4 && keyEvent.getAction() == 1) {
                        this.a.getParams().LIZIZ.invoke(new C16JU(9));
                        return false;
                    }
                    return false;
                }
            });
            return dialogOnCreateDialog;
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null && (attributes = window2.getAttributes()) != null) {
            attributes.dimAmount = 0.0f;
        }
        Window window3 = dialogOnCreateDialog.getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        return dialogOnCreateDialog;
    }

    public final PoiSearchBottomDialog buildParams(C298130Bfc params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.isFromHalfScreenPanel = z;
        this.params = params;
        return this;
    }
}

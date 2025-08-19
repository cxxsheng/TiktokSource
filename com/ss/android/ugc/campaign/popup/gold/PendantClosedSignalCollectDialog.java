package com.ss.android.ugc.campaign.popup.gold;

import X.C04CH;
import X.C1284704te;
import X.C1284804tf;
import X.C1284904tg;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class PendantClosedSignalCollectDialog extends BottomSheetDialog {
    public static final C1284904tg Companion = new Object() { // from class: X.04tg
    };
    public String clickArea;
    public DuxImageView closeBtn;
    public DuxTextView confirmBtn;
    public final C04CH data;
    public DuxTextView dialogTitle;
    public final Function3<Integer, Integer, String, Unit> onConfirmClickListener;
    public LinearLayout optionsView;
    public int pendantClosedDays;
    public int selectedOptionAction;
    public String selectedOptionText;
    public String selectedOptionToast;
    public DuxTextView selectedOptionView;

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!Intrinsics.areEqual(this.clickArea, "major")) {
            sendPopupClickEvent(this.clickArea);
        }
        super.dismiss();
    }

    private final void sendPopupShowEvent() {
        String strLIZJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1284804tf c1284804tfLIZJ = this.data.LIZJ();
        if (c1284804tfLIZJ == null || (strLIZJ = c1284804tfLIZJ.LIZJ()) == null) {
            strLIZJ = "gold_pendant_close_popup";
        }
        eventMapBuilderNewBuilder.appendParam("popup_name", strLIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("task_page_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.popup.gold.PendantClosedSignalCollectDialog", "com.ss.android.ugc.campaign.popup.gold.PendantClosedSignalCollectDialog", "sendPopupShowEvent", "()V", "0");
    }

    private final void setDialogAttr() {
        Window window = getWindow();
        if (window != null) {
            int screenHeight = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.setAttributes(attributes);
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(new ColorDrawable(0));
            }
            setCanceledOnTouchOutside(true);
        }
    }

    private final void initView() {
        String strLIZLLL;
        String strLIZ;
        List<C1284704te> listLIZIZ;
        DuxTextView duxTextView;
        this.dialogTitle = (DuxTextView) findViewById(R.id._2vj_res_0x7f0abb70);
        this.closeBtn = (DuxImageView) findViewById(R.id.nai);
        this.optionsView = (LinearLayout) findViewById(R.id.pnz);
        this.confirmBtn = (DuxTextView) findViewById(R.id._2vh_res_0x7f0abb6e);
        C1284804tf c1284804tfLIZJ = this.data.LIZJ();
        if (c1284804tfLIZJ != null) {
            strLIZLLL = c1284804tfLIZJ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        DuxTextView duxTextView2 = this.dialogTitle;
        int size = 0;
        if (duxTextView2 != null) {
            if (strLIZLLL == null || strLIZLLL.length() == 0) {
                strLIZLLL = "可调整挂件显示方式";
            }
            duxTextView2.setText(strLIZLLL);
        }
        C1284804tf c1284804tfLIZJ2 = this.data.LIZJ();
        if (c1284804tfLIZJ2 != null) {
            strLIZ = c1284804tfLIZJ2.LIZ();
        } else {
            strLIZ = null;
        }
        DuxTextView duxTextView3 = this.confirmBtn;
        if (duxTextView3 != null) {
            if (strLIZ == null || strLIZ.length() == 0) {
                strLIZ = "确定";
            }
            duxTextView3.setText(strLIZ);
        }
        DuxTextView duxTextView4 = this.confirmBtn;
        if (duxTextView4 != null) {
            duxTextView4.setEnabled(false);
        }
        DuxTextView duxTextView5 = this.confirmBtn;
        if (duxTextView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView5, new ACListenerS40S0100000_2(this, 4413));
        }
        C1284804tf c1284804tfLIZJ3 = this.data.LIZJ();
        if (c1284804tfLIZJ3 != null) {
            listLIZIZ = c1284804tfLIZJ3.LIZIZ();
            if (listLIZIZ != null) {
                for (C1284704te c1284704te : listLIZIZ) {
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d06e1, (ViewGroup) null);
                    if ((viewInflate instanceof DuxTextView) && (duxTextView = (DuxTextView) viewInflate) != null) {
                        String strLIZJ = c1284704te.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        duxTextView.setText(strLIZJ);
                        if (Intrinsics.areEqual(c1284704te.LJ(), Boolean.TRUE)) {
                            changeOptionSelected(duxTextView, c1284704te);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS4S0300000_2(this, duxTextView, c1284704te, 166));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                        LinearLayout linearLayout = this.optionsView;
                        if (linearLayout != null) {
                            linearLayout.addView(duxTextView);
                        }
                    }
                }
            }
        } else {
            listLIZIZ = null;
        }
        DuxImageView duxImageView = this.closeBtn;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 4414));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initView, options size = ");
        if (listLIZIZ != null) {
            size = listLIZIZ.size();
        }
        sb.append(size);
        ALog.i("PendantClosedSignalCollectDialog", StringBuilderCache.release(sb));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d06e0);
        setDialogAttr();
        initView();
        sendPopupShowEvent();
    }

    private final void changeConfirmBtnEnableAndBg(boolean z) {
        if (z) {
            DuxTextView duxTextView = this.confirmBtn;
            if (duxTextView != null) {
                duxTextView.setBackground(ResourcesCompat.getDrawable(getContext().getResources(), R.drawable.__res_0x7f081070, null));
            }
            DuxTextView duxTextView2 = this.confirmBtn;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(-1);
            }
        } else {
            DuxTextView duxTextView3 = this.confirmBtn;
            if (duxTextView3 != null) {
                duxTextView3.setBackground(ResourcesCompat.getDrawable(getContext().getResources(), R.drawable.__res_0x7f08106f, null));
            }
            DuxTextView duxTextView4 = this.confirmBtn;
            if (duxTextView4 != null) {
                duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
            }
        }
        DuxTextView duxTextView5 = this.confirmBtn;
        if (duxTextView5 != null) {
            duxTextView5.setEnabled(z);
        }
    }

    public final void sendPopupClickEvent(String str) {
        String str2;
        String strLIZJ;
        if (Intrinsics.areEqual(str, "major")) {
            str2 = this.selectedOptionText;
        } else {
            str2 = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1284804tf c1284804tfLIZJ = this.data.LIZJ();
        if (c1284804tfLIZJ == null || (strLIZJ = c1284804tfLIZJ.LIZJ()) == null) {
            strLIZJ = "gold_pendant_close_popup";
        }
        eventMapBuilderNewBuilder.appendParam("popup_name", strLIZJ);
        eventMapBuilderNewBuilder.appendParam("click_target", str);
        eventMapBuilderNewBuilder.appendParam("button", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("task_page_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.popup.gold.PendantClosedSignalCollectDialog", "com.ss.android.ugc.campaign.popup.gold.PendantClosedSignalCollectDialog", "sendPopupClickEvent", "(Ljava/lang/String;)V", "0");
    }

    private final void changeOptionTextViewBg(DuxTextView duxTextView, boolean z) {
        if (duxTextView == null) {
            return;
        }
        if (z) {
            duxTextView.setBackground(ResourcesCompat.getDrawable(getContext().getResources(), R.drawable.__res_0x7f081072, null));
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        } else {
            duxTextView.setBackground(ResourcesCompat.getDrawable(getContext().getResources(), R.drawable.__res_0x7f081071, null));
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        }
    }

    public final void changeOptionSelected(DuxTextView duxTextView, C1284704te c1284704te) {
        int iIntValue;
        String str = "";
        int iIntValue2 = -1;
        if (!Intrinsics.areEqual(this.selectedOptionView, duxTextView)) {
            Integer numLIZ = c1284704te.LIZ();
            if (numLIZ != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = -1;
            }
            this.selectedOptionAction = iIntValue;
            Integer numLIZIZ = c1284704te.LIZIZ();
            if (numLIZIZ != null) {
                iIntValue2 = numLIZIZ.intValue();
            }
            this.pendantClosedDays = iIntValue2;
            String strLIZJ = c1284704te.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            this.selectedOptionText = strLIZJ;
            String strLIZLLL = c1284704te.LIZLLL();
            if (strLIZLLL != null) {
                str = strLIZLLL;
            }
            this.selectedOptionToast = str;
            changeOptionTextViewBg(this.selectedOptionView, false);
            changeOptionTextViewBg(duxTextView, true);
            this.selectedOptionView = duxTextView;
            changeConfirmBtnEnableAndBg(true);
            return;
        }
        this.selectedOptionAction = -1;
        this.pendantClosedDays = -1;
        this.selectedOptionText = "";
        this.selectedOptionToast = "";
        this.selectedOptionView = null;
        changeOptionTextViewBg(duxTextView, false);
        changeConfirmBtnEnableAndBg(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PendantClosedSignalCollectDialog(Context context, C04CH data, Function3<? super Integer, ? super Integer, ? super String, Unit> onConfirmClickListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onConfirmClickListener, "onConfirmClickListener");
        this.data = data;
        this.onConfirmClickListener = onConfirmClickListener;
        this.selectedOptionAction = -1;
        this.pendantClosedDays = -1;
        this.selectedOptionToast = "";
        this.selectedOptionText = "";
        this.clickArea = "blank";
    }
}

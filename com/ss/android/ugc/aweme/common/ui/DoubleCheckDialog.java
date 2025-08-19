package com.ss.android.ugc.aweme.common.ui;

import X.C0WFV;
import X.C1273204rn;
import X.C1317804yz;
import X.C1317904z0;
import X.C1D8O;
import X.C2256591DDy;
import X.C832230We2;
import X.C832240We3;
import X.C832250We4;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS626S0100000_20;
import Y.AUListenerS191S0100000_3;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class DoubleCheckDialog extends BottomSheetDialog implements C1D8O {
    public static final C832240We3 Companion = new Object() { // from class: X.0We3
    };
    public final Lazy cancelButton$delegate;
    public DialogInterface.OnCancelListener cancelListener;
    public final Lazy header$delegate;
    public final Lazy itemContainer$delegate;
    public List<C832250We4> itemData;
    public Function1<? super View, Unit> itemDataListener;
    public LinearLayout rootView;

    @Override // X.C1D8O
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    public final TextView getDialogHeader() {
        return getHeader();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final TextView getCancelButton() {
        return (TextView) this.cancelButton$delegate.getValue();
    }

    private final TextView getHeader() {
        return (TextView) this.header$delegate.getValue();
    }

    private final LinearLayout getItemContainer() {
        return (LinearLayout) this.itemContainer$delegate.getValue();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        LinearLayout linearLayout = this.rootView;
        if (linearLayout != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.c2a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._3om_res_0x7f0ac0a9);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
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
            setCanceledOnTouchOutside(true);
        }
    }

    private final void initView() {
        Drawable drawableMutate;
        LinearLayout itemContainer = getItemContainer();
        if (itemContainer != null) {
            itemContainer.setShowDividers(3);
        }
        LinearLayout itemContainer2 = getItemContainer();
        if (itemContainer2 != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.LineReverse2));
            gradientDrawable.setSize(-1, UnitUtils.dp2px(0.5d));
            itemContainer2.setDividerDrawable(gradientDrawable);
        }
        TextView cancelButton = getCancelButton();
        if (cancelButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cancelButton, new ACListenerS40S0100000_2(this, 1711));
            touchAlpha(cancelButton);
            Drawable background = cancelButton.getBackground();
            if (background != null && (drawableMutate = background.mutate()) != null) {
                drawableMutate.setAlpha(0);
            }
        }
        LinearLayout linearLayout = this.rootView;
        if (linearLayout != null) {
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(linearLayout);
            c1317904z0LIZ.LIZIZ(UnitUtils.dp2px(8.0d), UnitUtils.dp2px(8.0d), 0.0f, 0.0f);
            c1317904z0LIZ.LIZ(R.color.__res_0x7f060005);
            c1317904z0LIZ.LIZJ();
        }
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.cancelListener = onCancelListener;
        INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_DoubleCheckDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, onCancelListener);
    }

    private final void touchAlpha(View view) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS626S0100000_20(this, 6));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayout = this.rootView;
        if (linearLayout != null) {
            setContentView(linearLayout);
        }
        initDialogStyle();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleCheckDialog(Context context) {
        super(context, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120731, true));
        Intrinsics.checkNotNullParameter(context, "context");
        this.itemContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 297));
        this.header$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 296));
        this.cancelButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 295));
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d04e8, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.rootView = (LinearLayout) viewInflate;
        initView();
    }

    private final View getItemView(C832250We4 c832250We4) {
        int paddingLeft;
        int paddingTop;
        int paddingRight;
        int paddingBottom;
        Drawable drawableMutate;
        DmtTextView dmtTextView = new DmtTextView(getContext());
        dmtTextView.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getContext().getResources(), R.color.BGInputReverse)));
        dmtTextView.setGravity(17);
        dmtTextView.setWidth(-1);
        dmtTextView.setHeight(UnitUtils.dp2px(56.0d));
        dmtTextView.setTextSize(1, 15.0f);
        dmtTextView.setClickable(true);
        Drawable background = dmtTextView.getBackground();
        if (background != null && (drawableMutate = background.mutate()) != null) {
            drawableMutate.setAlpha(0);
        }
        dmtTextView.setPadding(UnitUtils.dp2px(24.0d), UnitUtils.dp2px(18.0d), UnitUtils.dp2px(24.0d), UnitUtils.dp2px(18.0d));
        touchAlpha(dmtTextView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(this, dmtTextView, 403));
        if (c832250We4 != null) {
            String str = c832250We4.LIZ;
            if (str != null) {
                dmtTextView.setText(str);
            }
            String str2 = c832250We4.LIZIZ;
            if (str2 != null) {
                if (Intrinsics.areEqual(str2, "style_red")) {
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getContext().getResources(), R.color.__res_0x7f0601e7));
                } else if (Intrinsics.areEqual(str2, "style_black")) {
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getContext().getResources(), R.color.TextReverse));
                }
            }
            String str3 = c832250We4.LIZJ;
            if (str3 != null) {
                dmtTextView.setTag(str3);
            }
            Float f = c832250We4.LIZLLL;
            if (f != null) {
                f.floatValue();
                dmtTextView.setTextSize(1, c832250We4.LIZLLL.floatValue());
            }
            C832230We2 c832230We2 = c832250We4.LJ;
            if (c832230We2 != null) {
                Integer num = c832230We2.LIZ;
                if (num != null) {
                    paddingLeft = num.intValue();
                } else {
                    paddingLeft = dmtTextView.getPaddingLeft();
                }
                Integer num2 = c832230We2.LIZIZ;
                if (num2 != null) {
                    paddingTop = num2.intValue();
                } else {
                    paddingTop = dmtTextView.getPaddingTop();
                }
                Integer num3 = c832230We2.LIZJ;
                if (num3 != null) {
                    paddingRight = num3.intValue();
                } else {
                    paddingRight = dmtTextView.getPaddingRight();
                }
                Integer num4 = c832230We2.LIZLLL;
                if (num4 != null) {
                    paddingBottom = num4.intValue();
                } else {
                    paddingBottom = dmtTextView.getPaddingBottom();
                }
                dmtTextView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
            }
        }
        return dmtTextView;
    }

    public final void bindView(List<C832250We4> list, Function1<? super View, Unit> function1) {
        bindView(null, list, function1);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_DoubleCheckDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(BottomSheetDialog bottomSheetDialog, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (!(onCancelListener instanceof C0WFV)) {
                onCancelListener = new C0WFV(onCancelListener);
            }
            super.setOnCancelListener(onCancelListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.ui.DoubleCheckDialog", "INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_DoubleCheckDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener", "java/lang/Exception", ProfileManager.VERSION);
            e.printStackTrace();
        }
    }

    public final void doDrawableAlpha(Drawable drawable, int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS191S0100000_3(drawable, 42));
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.start();
    }

    public final void bindView(String str, List<C832250We4> list, Function1<? super View, Unit> function1) {
        this.itemDataListener = function1;
        this.itemData = list;
        if (str != null) {
            TextView header = getHeader();
            if (header != null) {
                header.setText(str);
            }
            TextView header2 = getHeader();
            if (header2 != null) {
                header2.setVisibility(0);
            }
        }
        if (list != null) {
            for (C832250We4 c832250We4 : list) {
                LinearLayout itemContainer = getItemContainer();
                if (itemContainer != null) {
                    itemContainer.addView(getItemView(c832250We4));
                }
            }
        }
    }
}

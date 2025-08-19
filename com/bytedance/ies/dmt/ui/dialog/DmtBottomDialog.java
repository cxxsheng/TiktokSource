package com.bytedance.ies.dmt.ui.dialog;

import X.C1273304ro;
import X.C800350VLa;
import X.C809360ViF;
import X.C809370ViG;
import Y.ACListenerS19S0200000_6;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Use DuxBasePanelDialog instead.", replaceWith = @ReplaceWith(expression = "DuxBasePanelDialog", imports = {"com.bytedance.dux.panel.DuxBasePanelDialog"}))
/* loaded from: classes13.dex */
public class DmtBottomDialog extends BottomSheetDialog {
    public static final C809370ViG Companion = new Object() { // from class: X.0ViG
    };
    public static final int DEFAULT_NAV_BAR_COLOR = -1;
    public static final int MAX_OPTION_BUTTONS_SIZE = 6;
    public final Lazy bottomButton$delegate;
    public final C800350VLa builder;
    public final Lazy buttonViewIndexMap$delegate;
    public final Lazy buttons$delegate;
    public final Lazy message$delegate;
    public final Lazy navBarColor$delegate;
    public final Lazy title$delegate;

    public C800350VLa getBuilder() {
        return this.builder;
    }

    private final Map<Integer, ConstraintLayout> getButtonViewIndexMap() {
        return (Map) this.buttonViewIndexMap$delegate.getValue();
    }

    private final C809360ViF[] getButtons() {
        return (C809360ViF[]) this.buttons$delegate.getValue();
    }

    private final String getMessage() {
        return (String) this.message$delegate.getValue();
    }

    private final int getNavBarColor() {
        return ((Number) this.navBarColor$delegate.getValue()).intValue();
    }

    private final String getTitle() {
        return (String) this.title$delegate.getValue();
    }

    private final void setupNavBar() {
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, getNavBarColor());
        }
    }

    public final C809360ViF getBottomButton() {
        return (C809360ViF) this.bottomButton$delegate.getValue();
    }

    private final void setupViews() {
        boolean z;
        TextView textView = (TextView) findViewById(R.id._3rs_res_0x7f0ac12a);
        if (getTitle().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            textView.setVisibility(8);
        } else {
            textView.setText(getTitle());
        }
        TextView textView2 = (TextView) findViewById(R.id._3rl_res_0x7f0ac123);
        if (getMessage().length() == 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(getMessage());
        }
        C809360ViF[] buttons = getButtons();
        int length = buttons.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C809360ViF c809360ViF = buttons[i];
            int i3 = i2 + 1;
            if (c809360ViF != null) {
                ConstraintLayout constraintLayout = getButtonViewIndexMap().get(Integer.valueOf(i2));
                if (constraintLayout != null) {
                    ViewCompat.setAccessibilityDelegate(constraintLayout, new AccessibilityDelegateCompat() { // from class: X.0Sdn
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            info.setHintText(this.a.getContext().getString(R.string.__res_0x7f11016b));
                        }
                    });
                    setupButton(constraintLayout, c809360ViF);
                } else {
                    "Size of buttonViewIndexMap map must match with MAX_OPTION_BUTTONS_SIZE".toString();
                    throw new IllegalStateException("Size of buttonViewIndexMap map must match with MAX_OPTION_BUTTONS_SIZE");
                }
            }
            i++;
            i2 = i3;
        }
        View viewFindViewById = findViewById(R.id._3q8_res_0x7f0ac112);
        C809360ViF bottomButton = getBottomButton();
        if (bottomButton != null) {
            viewFindViewById.setVisibility(0);
            findViewById(R.id._3re_res_0x7f0ac11c).setVisibility(0);
            ((TextView) findViewById(R.id._3q__res_0x7f0ac114)).setText(bottomButton.LIZ);
            if (bottomButton.LIZJ != null) {
                ((AppCompatImageView) findViewById(R.id._3q9_res_0x7f0ac113)).setImageResource(bottomButton.LIZJ.intValue());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS19S0200000_6(bottomButton, this, 64));
        } else {
            viewFindViewById.setVisibility(8);
            findViewById(R.id._3re_res_0x7f0ac11c).setVisibility(8);
        }
        if (findViewById(R.id._3rs_res_0x7f0ac12a).getVisibility() != 0 && findViewById(R.id._3rl_res_0x7f0ac123).getVisibility() != 0) {
            findViewById(R.id._3rt_res_0x7f0ac12b).setVisibility(8);
            findViewById(R.id._3q__res_0x7f0ac116).setVisibility(8);
            findViewById(R.id._3q__res_0x7f0ac115).setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873a8));
        } else {
            findViewById(R.id._3rt_res_0x7f0ac12b).setVisibility(0);
            findViewById(R.id._3q__res_0x7f0ac116).setVisibility(0);
            findViewById(R.id._3q__res_0x7f0ac115).setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0873a7));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d4402);
        C1273304ro.LIZ(this, findViewById(R.id._3ru_res_0x7f0ac12c));
        setupNavBar();
        setupViews();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DmtBottomDialog(C800350VLa builder) {
        super(builder.LIZ, builder.LJI);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
        this.title$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 62));
        this.message$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 60));
        this.buttons$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 59));
        this.bottomButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 58));
        this.navBarColor$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 61));
        this.buttonViewIndexMap$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 246));
    }

    private final void setupButton(ViewGroup viewGroup, C809360ViF c809360ViF) {
        Integer num;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                textView.setText(c809360ViF.LIZ);
                Integer num2 = c809360ViF.LIZIZ;
                if (num2 != null) {
                    textView.setTextColor(num2.intValue());
                }
            } else if ((childAt instanceof ImageView) && (num = c809360ViF.LIZJ) != null) {
                int iIntValue = num.intValue();
                ImageView imageView = (ImageView) childAt;
                imageView.setVisibility(0);
                imageView.setImageResource(iIntValue);
            }
        }
        viewGroup.setTag(c809360ViF.LJ);
        viewGroup.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS19S0200000_6(c809360ViF, this, 63));
    }
}

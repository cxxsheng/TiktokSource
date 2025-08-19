package com.bytedance.ies.outertest.cn;

import X.AbstractC819690Vyu;
import X.C1244604nB;
import X.C12HN;
import X.C12HO;
import X.C19769412Gj;
import X.C19770212Gr;
import X.InterfaceC1244704nC;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UpdateDialogScene extends AbstractC819690Vyu {
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public final C12HO LJIIIIZZ;

    @Override // X.AbstractC819690Vyu
    public final void LIZIZ() {
    }

    @Override // X.AbstractC819690Vyu
    public final void LIZJ() {
        this.LJIIIIZZ.onCancelClick();
    }

    @Override // X.AbstractC819690Vyu
    public final void LIZ() {
        boolean z;
        int i;
        Activity activity = this.LIZIZ;
        this.LIZJ = activity.getIntent().getStringExtra("real_version_code");
        this.LIZLLL = activity.getIntent().getStringExtra("real_version_name");
        this.LJ = activity.getIntent().getStringExtra("_content");
        this.LJFF = activity.getIntent().getStringExtra("_title");
        this.LJI = activity.getIntent().getStringExtra("download_url");
        this.LJII = activity.getIntent().getStringExtra("md5");
        C12HN c12hn = this.LIZ;
        boolean z2 = false;
        if (c12hn != null && (i = c12hn.LJIIIIZZ) != -1 && c12hn.LJIIIZ != null) {
            activity.setContentView(i);
            this.LIZ.getClass();
            activity.setFinishOnTouchOutside(true);
            InterfaceC1244704nC interfaceC1244704nC = this.LIZ.LJIIIZ;
            if (interfaceC1244704nC != null) {
                Window window = activity.getWindow();
                Intrinsics.checkExpressionValueIsNotNull(window, "window");
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
                View rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView();
                if (rootView != null) {
                    View childAt = ((ViewGroup) rootView).getChildAt(0);
                    Intrinsics.checkExpressionValueIsNotNull(childAt, "(window.decorView.rootVi… ViewGroup).getChildAt(0)");
                    String str = this.LJFF;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    String str3 = this.LJ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = this.LIZLLL;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = this.LIZJ;
                    if (str5 != null) {
                        str2 = str5;
                    }
                    interfaceC1244704nC.LIZ(childAt, new C1244604nB(str, str3, str4, str2), this.LJIIIIZZ);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
                }
            }
        } else {
            activity.setContentView(R.layout.__res_0x7f0d277b);
            Activity activity2 = this.LIZIZ;
            View img_layout = activity2.findViewById(R.id.lk1);
            Intrinsics.checkExpressionValueIsNotNull(img_layout, "img_layout");
            img_layout.setVisibility(8);
            C12HN c12hn2 = this.LIZ;
            if (c12hn2 != null) {
                activity2.findViewById(R.id.divider).setBackgroundColor(c12hn2.LJFF);
                ((TextView) activity2.findViewById(R.id.f2b)).setTextColor(c12hn2.LIZIZ);
                activity2.findViewById(R.id.f2b).setBackgroundColor(c12hn2.LIZ);
                TextView dialog_button = (TextView) activity2.findViewById(R.id.f2b);
                Intrinsics.checkExpressionValueIsNotNull(dialog_button, "dialog_button");
                dialog_button.setText(c12hn2.LIZJ);
                ((TextView) activity2.findViewById(R.id.d_f)).setTextColor(c12hn2.LJII);
                ((TextView) activity2.findViewById(R.id.eny)).setTextColor(c12hn2.LJI);
                activity2.setFinishOnTouchOutside(true);
            }
            String str6 = this.LJFF;
            if (str6 != null && str6.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                TextView dialog_title = (TextView) activity2.findViewById(R.id.eny);
                Intrinsics.checkExpressionValueIsNotNull(dialog_title, "dialog_title");
                dialog_title.setText(this.LJFF);
            } else {
                View dialog_title2 = activity2.findViewById(R.id.eny);
                Intrinsics.checkExpressionValueIsNotNull(dialog_title2, "dialog_title");
                dialog_title2.setVisibility(8);
            }
            String str7 = this.LJ;
            if (str7 == null || str7.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                TextView dialog_content = (TextView) activity2.findViewById(R.id.d_f);
                Intrinsics.checkExpressionValueIsNotNull(dialog_content, "dialog_content");
                dialog_content.setText(this.LJ);
            } else {
                View dialog_content2 = activity2.findViewById(R.id.d_f);
                Intrinsics.checkExpressionValueIsNotNull(dialog_content2, "dialog_content");
                dialog_content2.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(activity2.findViewById(R.id.f2b), new ACListenerS40S0100000_2(this, 1089));
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        C19770212Gr.LIZ(gradientDrawable, new ALambdaS923S0100000_39(this, 435));
        activity.getWindow().setBackgroundDrawable(gradientDrawable);
        C19769412Gj.LIZIZ("test_invitation_popup", "show", "", this.LIZJ, null, 16);
    }

    public UpdateDialogScene(Activity activity) {
        super(activity);
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = new C12HO(this, activity);
    }
}

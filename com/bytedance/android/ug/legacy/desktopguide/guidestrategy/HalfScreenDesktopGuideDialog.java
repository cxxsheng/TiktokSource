package com.bytedance.android.ug.legacy.desktopguide.guidestrategy;

import X.C05EQ;
import X.C0O43;
import X.C1110880euB;
import X.C1111090euW;
import X.InterfaceC1110690ets;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.awemepushapi.settings.FoldPhoneOptExperiment;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class HalfScreenDesktopGuideDialog extends BottomSheetDialogFragment {
    public static final C05EQ Companion = new Object() { // from class: X.05EQ
    };
    public C1110880euB halfScreenDesktopGuideData;
    public boolean isManualClose;
    public InterfaceC1110690ets listener;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Dialog dialog;
        View viewFindViewById;
        super.onStart();
        if (FoldPhoneOptExperiment.LIZ() && (dialog = getDialog()) != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            BottomSheetBehavior.from(viewFindViewById).setState(3);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c9b);
        InterfaceC1110690ets interfaceC1110690ets = this.listener;
        if (interfaceC1110690ets != null) {
            interfaceC1110690ets.onGuideShow();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1110690ets interfaceC1110690ets;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.isManualClose && (interfaceC1110690ets = this.listener) != null) {
            interfaceC1110690ets.LIZ("close");
        }
        InterfaceC1110690ets interfaceC1110690ets2 = this.listener;
        if (interfaceC1110690ets2 != null) {
            interfaceC1110690ets2.LIZIZ();
        }
        super.onDismiss(dialog);
    }

    private final void adjustActiveButtonToLeft(View view) {
        if (C0O43.LIZ()) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5t);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cui);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dab);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    private final void toIncentiveStyle(View view) {
        String strLJI;
        if (view != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
            C1110880euB c1110880euB = this.halfScreenDesktopGuideData;
            String strLJII = null;
            if (c1110880euB != null) {
                strLJII = c1110880euB.LJII();
            }
            C1111090euW.LIZ(strLJII, new ALambdaS939S0100000_2(textView, 13));
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bl__res_0x7f0a0ed0);
            C1110880euB c1110880euB2 = this.halfScreenDesktopGuideData;
            if (c1110880euB2 != null && (strLJI = c1110880euB2.LJI()) != null && !StringsKt__StringsKt.isBlank(strLJI)) {
                textView2.setVisibility(0);
                textView2.setText(strLJI);
            } else {
                textView2.setVisibility(4);
            }
        }
    }

    private final void initView(View view) {
        String strLJ;
        String strLJIIIZ;
        String strLIZLLL;
        String strLJFF;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jdt);
        C1110880euB c1110880euB = this.halfScreenDesktopGuideData;
        String strLJIIIIZZ = null;
        if (c1110880euB != null) {
            strLJ = c1110880euB.LJ();
        } else {
            strLJ = null;
        }
        simpleDraweeView.setImageURI(strLJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab), new ACListenerS40S0100000_2(this, 946));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kep);
        C1110880euB c1110880euB2 = this.halfScreenDesktopGuideData;
        if (c1110880euB2 != null) {
            strLJIIIZ = c1110880euB2.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        textView.setText(strLJIIIZ);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hob);
        C1110880euB c1110880euB3 = this.halfScreenDesktopGuideData;
        if (c1110880euB3 != null) {
            strLIZLLL = c1110880euB3.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        textView2.setText(strLIZLLL);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn);
        C1110880euB c1110880euB4 = this.halfScreenDesktopGuideData;
        if (c1110880euB4 != null) {
            strLJFF = c1110880euB4.LJFF();
        } else {
            strLJFF = null;
        }
        textView3.setText(strLJFF);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 947));
        adjustActiveButtonToLeft(view);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        C1110880euB c1110880euB5 = this.halfScreenDesktopGuideData;
        if (c1110880euB5 != null) {
            strLJIIIIZZ = c1110880euB5.LJIIIIZZ();
        }
        textView4.setText(strLJIIIIZZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dab), new ACListenerS40S0100000_2(this, 948));
        toIncentiveStyle(view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d14fe, viewGroup, false);
    }
}

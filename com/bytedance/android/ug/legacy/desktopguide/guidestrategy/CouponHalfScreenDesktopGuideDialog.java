package com.bytedance.android.ug.legacy.desktopguide.guidestrategy;

import X.C1110900euD;
import X.C1288204uD;
import X.InterfaceC1110690ets;
import Y.ACListenerS40S0100000_2;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CouponHalfScreenDesktopGuideDialog extends BottomSheetDialogFragment {
    public static final C1288204uD Companion = new Object() { // from class: X.04uD
    };
    public C1110900euD couponHalfScreenDesktopGuideData;
    public boolean isManualClose;
    public InterfaceC1110690ets listener;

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
        super.onDismiss(dialog);
    }

    private final void initView(View view) {
        String strLJIIIZ;
        String strLJI;
        String strLJIIIIZZ;
        String strLJFF;
        String strLJ;
        boolean z;
        String strLIZLLL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab), new ACListenerS40S0100000_2(this, 940));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kep);
        C1110900euD c1110900euD = this.couponHalfScreenDesktopGuideData;
        String strLJII = null;
        if (c1110900euD != null) {
            strLJIIIZ = c1110900euD.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        textView.setText(strLJIIIZ);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hob);
        C1110900euD c1110900euD2 = this.couponHalfScreenDesktopGuideData;
        if (c1110900euD2 != null) {
            strLJI = c1110900euD2.LJI();
        } else {
            strLJI = null;
        }
        textView2.setText(strLJI);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        C1110900euD c1110900euD3 = this.couponHalfScreenDesktopGuideData;
        if (c1110900euD3 != null) {
            strLJIIIIZZ = c1110900euD3.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        textView3.setText(strLJIIIIZZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dab), new ACListenerS40S0100000_2(this, 941));
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jdt);
        C1110900euD c1110900euD4 = this.couponHalfScreenDesktopGuideData;
        if (c1110900euD4 != null) {
            strLJII = c1110900euD4.LJII();
        }
        simpleDraweeView.setImageURI(strLJII);
        C1110900euD c1110900euD5 = this.couponHalfScreenDesktopGuideData;
        String str = "";
        if (c1110900euD5 == null || (strLJFF = c1110900euD5.LJFF()) == null) {
            strLJFF = "";
        }
        C1110900euD c1110900euD6 = this.couponHalfScreenDesktopGuideData;
        if (c1110900euD6 == null || (strLJ = c1110900euD6.LJ()) == null) {
            strLJ = "";
        }
        C1110900euD c1110900euD7 = this.couponHalfScreenDesktopGuideData;
        if (c1110900euD7 != null && (strLIZLLL = c1110900euD7.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        if (strLJFF.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && strLJ.length() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pf5).setVisibility(8);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pf5).setVisibility(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJFF);
        sb.append(strLJ);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        int length = strLJFF.length();
        int length2 = strLJFF.length() + strLJ.length();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(view.getContext(), 27.0f)), 0, length, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, length, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(view.getContext(), 10.0f)), length, length2, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(0), length, length2, 0);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._11o_res_0x7f0ab61b)).setText(spannableString);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._11x_res_0x7f0ab624)).setText(str);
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
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0aa3, viewGroup, false);
    }
}

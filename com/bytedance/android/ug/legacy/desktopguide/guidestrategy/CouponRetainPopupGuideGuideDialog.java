package com.bytedance.android.ug.legacy.desktopguide.guidestrategy;

import X.C0O43;
import X.C1110890euC;
import X.C1288304uE;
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
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CouponRetainPopupGuideGuideDialog extends DialogFragment {
    public static final C1288304uE Companion = new Object() { // from class: X.04uE
    };
    public C1110890euC couponRetainPopupGuideData;
    public RemoteImageView guideLoadingPic;
    public boolean isManualClose;
    public InterfaceC1110690ets listener;

    public final RemoteImageView getGuideLoadingPic() {
        return this.guideLoadingPic;
    }

    public final void setGuideLoadingPic(RemoteImageView remoteImageView) {
        this.guideLoadingPic = remoteImageView;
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
        super.onDismiss(dialog);
    }

    private final void adjustActiveButtonToLeft(View view) {
        if (C0O43.LIZ()) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t9);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cui);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    private final void initView(View view) {
        String strLJIIJ;
        String strLJI;
        String strLJIIIZ;
        String strLJFF;
        String strLJ;
        boolean z;
        String strLJIIIIZZ;
        String strLIZLLL;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kep);
        C1110890euC c1110890euC = this.couponRetainPopupGuideData;
        String strLJII = null;
        if (c1110890euC != null) {
            strLJIIJ = c1110890euC.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        textView.setText(strLJIIJ);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hob);
        C1110890euC c1110890euC2 = this.couponRetainPopupGuideData;
        if (c1110890euC2 != null) {
            strLJI = c1110890euC2.LJI();
        } else {
            strLJI = null;
        }
        textView2.setText(strLJI);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        C1110890euC c1110890euC3 = this.couponRetainPopupGuideData;
        if (c1110890euC3 != null) {
            strLJIIIZ = c1110890euC3.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        textView3.setText(strLJIIIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 942));
        C1110890euC c1110890euC4 = this.couponRetainPopupGuideData;
        String str = "";
        if (c1110890euC4 == null || (strLJFF = c1110890euC4.LJFF()) == null) {
            strLJFF = "";
        }
        C1110890euC c1110890euC5 = this.couponRetainPopupGuideData;
        if (c1110890euC5 == null || (strLJ = c1110890euC5.LJ()) == null) {
            strLJ = "";
        }
        C1110890euC c1110890euC6 = this.couponRetainPopupGuideData;
        if (c1110890euC6 != null && (strLIZLLL = c1110890euC6.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        if (strLJFF.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && strLJ.length() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pf5).setVisibility(8);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pf5).setVisibility(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJFF);
            sb.append(strLJ);
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            int length = strLJFF.length();
            int length2 = strLJFF.length() + strLJ.length();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(view.getContext(), 23.0f)), 0, length, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, length, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(view.getContext(), 9.0f)), length, length2, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(0), length, length2, 0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._11o_res_0x7f0ab61b)).setText(spannableString);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._11x_res_0x7f0ab624)).setText(str);
        }
        adjustActiveButtonToLeft(view);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn);
        C1110890euC c1110890euC7 = this.couponRetainPopupGuideData;
        if (c1110890euC7 != null) {
            strLJIIIIZZ = c1110890euC7.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        textView4.setText(strLJIIIIZZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 943));
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mmt);
        this.guideLoadingPic = remoteImageView;
        C1110890euC c1110890euC8 = this.couponRetainPopupGuideData;
        if (c1110890euC8 != null) {
            strLJII = c1110890euC8.LJII();
        }
        remoteImageView.setImageURI(strLJII);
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
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0aa4, viewGroup, false);
    }
}

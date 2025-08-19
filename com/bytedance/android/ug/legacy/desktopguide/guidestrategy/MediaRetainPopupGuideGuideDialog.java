package com.bytedance.android.ug.legacy.desktopguide.guidestrategy;

import X.C0O43;
import X.C1106250emi;
import X.C1110560etf;
import X.C1110590eti;
import X.C1120120f95;
import X.InterfaceC1110690ets;
import Y.ACListenerS40S0100000_2;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MediaRetainPopupGuideGuideDialog extends AppCompatDialogFragment {
    public static final C1110590eti Companion = new C1110590eti();
    public boolean isManualClose;
    public InterfaceC1110690ets listener;
    public C1110560etf mediaRetainPopupGuideData;
    public C1120120f95 mediaSimPlayerProxy;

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
        String strLJIIJJI;
        String strLIZLLL;
        String strLJFF;
        String strLJ;
        String strLJIIJ;
        String strLJI;
        C1120120f95 c1120120f95;
        String strRelease;
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        this.mediaSimPlayerProxy = new C1120120f95();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kep);
        C1110560etf c1110560etf = this.mediaRetainPopupGuideData;
        String strLJFF2 = null;
        if (c1110560etf != null) {
            strLJIIJJI = c1110560etf.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        textView.setText(strLJIIJJI);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hob);
        C1110560etf c1110560etf2 = this.mediaRetainPopupGuideData;
        if (c1110560etf2 != null) {
            strLIZLLL = c1110560etf2.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        textView2.setText(strLIZLLL);
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ga_);
        C1110560etf c1110560etf3 = this.mediaRetainPopupGuideData;
        if (c1110560etf3 != null) {
            strLJFF = c1110560etf3.LJFF();
        } else {
            strLJFF = null;
        }
        if (StringExtKt.isNotNullOrEmpty(strLJFF)) {
            C1120120f95 c1120120f952 = this.mediaSimPlayerProxy;
            if (c1120120f952 != null) {
                c1120120f952.LJI = doubleColorBallAnimationView2;
                DoubleColorBallAnimationView doubleColorBallAnimationView3 = c1120120f952.LJI;
                if (doubleColorBallAnimationView3 != null) {
                    doubleColorBallAnimationView3.setVisibility(0);
                }
            }
            C1120120f95 c1120120f953 = this.mediaSimPlayerProxy;
            if (c1120120f953 != null && (doubleColorBallAnimationView = c1120120f953.LJI) != null) {
                doubleColorBallAnimationView.startAnimate();
            }
        }
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mmt);
        C1120120f95 c1120120f954 = this.mediaSimPlayerProxy;
        if (c1120120f954 != null) {
            c1120120f954.LJFF = remoteImageView;
        }
        C1110560etf c1110560etf4 = this.mediaRetainPopupGuideData;
        if (c1110560etf4 != null) {
            strLJ = c1110560etf4.LJ();
        } else {
            strLJ = null;
        }
        remoteImageView.setImageURI(strLJ);
        C1120120f95 c1120120f955 = this.mediaSimPlayerProxy;
        if (c1120120f955 != null) {
            c1120120f955.LIZIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mms);
        }
        C1120120f95 c1120120f956 = this.mediaSimPlayerProxy;
        if (c1120120f956 != null) {
            C1110560etf c1110560etf5 = this.mediaRetainPopupGuideData;
            if (c1110560etf5 == null || (strRelease = c1110560etf5.LJFF()) == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("guideResource");
                sb.append(System.currentTimeMillis());
                strRelease = StringBuilderCache.release(sb);
            }
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            c1120120f956.LIZ = strRelease;
        }
        adjustActiveButtonToLeft(view);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        C1110560etf c1110560etf6 = this.mediaRetainPopupGuideData;
        if (c1110560etf6 != null) {
            strLJIIJ = c1110560etf6.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        textView3.setText(strLJIIJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 955));
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn);
        C1110560etf c1110560etf7 = this.mediaRetainPopupGuideData;
        if (c1110560etf7 != null) {
            strLJI = c1110560etf7.LJI();
        } else {
            strLJI = null;
        }
        textView4.setText(strLJI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 956));
        C1110560etf c1110560etf8 = this.mediaRetainPopupGuideData;
        if (c1110560etf8 != null) {
            strLJFF2 = c1110560etf8.LJFF();
        }
        if (StringExtKt.isNotNullOrEmpty(strLJFF2) && (c1120120f95 = this.mediaSimPlayerProxy) != null) {
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            c1120120f95.LIZ(lifecycle, new C1106250emi(280.0f, 150.0f, 12.0f));
        }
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
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2468, viewGroup, false);
    }
}

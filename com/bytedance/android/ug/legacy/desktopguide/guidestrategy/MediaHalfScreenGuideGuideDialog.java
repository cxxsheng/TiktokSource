package com.bytedance.android.ug.legacy.desktopguide.guidestrategy;

import X.C1106230emg;
import X.C1106250emi;
import X.C1110600etj;
import X.C1110700ett;
import X.C1111090euW;
import X.C1120120f95;
import X.InterfaceC1110690ets;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.awemepushapi.settings.FoldPhoneOptExperiment;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class MediaHalfScreenGuideGuideDialog extends BottomSheetDialogFragment {
    public static final C1110700ett Companion = new Object() { // from class: X.0ett
    };
    public C1110600etj halfScreenDesktopGuideData;
    public boolean isManualClose;
    public InterfaceC1110690ets listener;
    public C1120120f95 mediaSimPlayerProxy;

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

    private final void toIncentiveStyle(View view) {
        String strLJIIIIZZ;
        if (view != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
            C1110600etj c1110600etj = this.halfScreenDesktopGuideData;
            String strLJIIIZ = null;
            if (c1110600etj != null) {
                strLJIIIZ = c1110600etj.LJIIIZ();
            }
            C1111090euW.LIZ(strLJIIIZ, new ALambdaS941S0100000_4(textView, 3));
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bl__res_0x7f0a0ed0);
            C1110600etj c1110600etj2 = this.halfScreenDesktopGuideData;
            if (c1110600etj2 != null && (strLJIIIIZZ = c1110600etj2.LJIIIIZZ()) != null && !StringsKt__StringsKt.isBlank(strLJIIIIZZ)) {
                textView2.setVisibility(0);
                textView2.setText(strLJIIIIZZ);
            } else {
                textView2.setVisibility(4);
            }
        }
    }

    private final void initView(View view) {
        String strLJIIJJI;
        String strLIZLLL;
        String strLJIIJ;
        String strLJFF;
        String strLJ;
        float f;
        C1120120f95 c1120120f95;
        String strRelease;
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        this.mediaSimPlayerProxy = new C1120120f95();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab), new ACListenerS40S0100000_2(this, 953));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kep);
        C1110600etj c1110600etj = this.halfScreenDesktopGuideData;
        String strLJFF2 = null;
        if (c1110600etj != null) {
            strLJIIJJI = c1110600etj.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        textView.setText(strLJIIJJI);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hob);
        C1110600etj c1110600etj2 = this.halfScreenDesktopGuideData;
        if (c1110600etj2 != null) {
            strLIZLLL = c1110600etj2.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        textView2.setText(strLIZLLL);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        C1110600etj c1110600etj3 = this.halfScreenDesktopGuideData;
        if (c1110600etj3 != null) {
            strLJIIJ = c1110600etj3.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        textView3.setText(strLJIIJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dab), new ACListenerS40S0100000_2(this, 954));
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ga_);
        C1110600etj c1110600etj4 = this.halfScreenDesktopGuideData;
        if (c1110600etj4 != null) {
            strLJFF = c1110600etj4.LJFF();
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
        } else {
            doubleColorBallAnimationView2.setVisibility(8);
        }
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mmt);
        C1120120f95 c1120120f954 = this.mediaSimPlayerProxy;
        if (c1120120f954 != null) {
            c1120120f954.LJFF = remoteImageView;
        }
        C1110600etj c1110600etj5 = this.halfScreenDesktopGuideData;
        if (c1110600etj5 != null) {
            strLJ = c1110600etj5.LJ();
        } else {
            strLJ = null;
        }
        remoteImageView.setImageURI(strLJ);
        toIncentiveStyle(view);
        C1120120f95 c1120120f955 = this.mediaSimPlayerProxy;
        if (c1120120f955 != null) {
            c1120120f955.LIZIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mms);
        }
        C1120120f95 c1120120f956 = this.mediaSimPlayerProxy;
        if (c1120120f956 != null) {
            C1110600etj c1110600etj6 = this.halfScreenDesktopGuideData;
            if (c1110600etj6 == null || (strRelease = c1110600etj6.LJFF()) == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("guideResource");
                sb.append(System.currentTimeMillis());
                strRelease = StringBuilderCache.release(sb);
            }
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            c1120120f956.LIZ = strRelease;
        }
        float fLIZ = C1106230emg.LIZ(UIUtils.getScreenWidth(getContext()), getContext());
        if (!FoldPhoneOptExperiment.LIZ()) {
            f = 195.0f;
        } else {
            f = fLIZ / 2;
        }
        C1110600etj c1110600etj7 = this.halfScreenDesktopGuideData;
        if (c1110600etj7 != null) {
            strLJFF2 = c1110600etj7.LJFF();
        }
        if (StringExtKt.isNotNullOrEmpty(strLJFF2) && (c1120120f95 = this.mediaSimPlayerProxy) != null) {
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            c1120120f95.LIZ(lifecycle, new C1106250emi(fLIZ, f, 20.0f));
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
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2467, viewGroup, false);
    }
}

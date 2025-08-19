package com.ss.android.ugc.aweme.modules.videoInfo.panel;

import X.C09AP;
import X.C09AQ;
import X.C09AR;
import X.C1214150hak;
import X.C14O7;
import X.C1DW4;
import X.C2314108vI;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class LVideoFormatDialogPanel extends AbsBottomDialogPanel {
    public static final C09AR Companion = new Object() { // from class: X.09AR
    };
    public static final String TAG = "LVideoFormatDialogPanel";
    public final String link;
    public final C2314108vI panelParams;
    public final String title;

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public String getInfoType() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    public LVideoFormatDialogPanel() {
        this(null, null, new C2314108vI());
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public void initContent(FrameLayout contentContainer) {
        Intrinsics.checkNotNullParameter(contentContainer, "contentContainer");
        Fragment fragmentCreateHybridFragment = createHybridFragment(getContext(), this.link);
        if (fragmentCreateHybridFragment == null) {
            dismiss();
            return;
        }
        ViewGroup.LayoutParams layoutParams = contentContainer.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(contentContainer, layoutParams);
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(contentContainer.getId(), fragmentCreateHybridFragment);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.ss.android.ugc.aweme.modules.videoInfo.panel.AbsBottomDialogPanel
    public void initTopTitle(FrameLayout topTitleContainer) {
        Intrinsics.checkNotNullParameter(topTitleContainer, "topTitleContainer");
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(topTitleContainer.getContext()), R.layout.__res_0x7f0d2c8e, topTitleContainer, true), "inflate(...)");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(topTitleContainer, R.id.title)).setText(this.title);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(topTitleContainer, R.id.f4k);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3203));
            if (C1DW4.LIZIZ.LIZIZ()) {
                C1214150hak.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            ViewExtensionsKt.expandTouchArea(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 53, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    private final Fragment createHybridFragment(Context context, String str) {
        C14O7 c14o7LLF;
        HashMap<String, String> map;
        if (context == null || str == null) {
            return null;
        }
        C09AP c09apLIZIZ = C09AQ.LIZIZ(str);
        c09apLIZIZ.LIZ("hide_navbar_back");
        c09apLIZIZ.LIZ("hide_nav_bar");
        if (c09apLIZIZ.LIZJ != null && (map = c09apLIZIZ.LIZLLL) != null) {
            map.put("mix_hide_title_bar", ProfileManager.VERSION);
        }
        c09apLIZIZ.LIZ.remove("trans_status_bar");
        HashMap<String, String> map2 = c09apLIZIZ.LIZLLL;
        if (map2 != null) {
            map2.remove("trans_status_bar");
        }
        Uri uriLIZIZ = c09apLIZIZ.LIZIZ();
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL == null || (c14o7LLF = iLiveOuterServiceLLLLLLIL.LLF()) == null) {
            return null;
        }
        return c14o7LLF.LIZJ(context, uriLIZIZ, null);
    }

    public LVideoFormatDialogPanel(String str, String str2, C2314108vI c2314108vI) {
        super(c2314108vI);
        this.title = str;
        this.link = str2;
        this.panelParams = c2314108vI;
    }
}

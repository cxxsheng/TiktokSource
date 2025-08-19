package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C05HL;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSmartSwitchIntroductionAB;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightFrameLayout;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DanmakuSmartSwitchIntroductionPanel extends DuxBasicPanelFragment {
    public static final C05HL Companion = new C05HL();
    public static final String IMAGE_URL = ((DanmakuSmartSwitchIntroductionAB.Config) DanmakuSmartSwitchIntroductionAB.LIZIZ.getValue()).getCover();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.ConstTextInverse);
        setAdaptNavBarColor(true);
        setNavBarColor(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
        setBackgroundDimEnable(true);
        Context context = getContext();
        if (context == null) {
            return;
        }
        setPanelHeader(new BasicPanelDefaultHeader(context, new ACListenerS40S0100000_2(this, 2065), null, false, false, 28, null));
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fn3);
        if (imageView != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(IMAGE_URL);
            lightenImageRequestBuilderLoad.getClass();
            lightenImageRequestBuilderLoad.LIZLLL = getActivity();
            lightenImageRequestBuilderLoad.callerId("DanmakuSmartSwitchIntroductionPanel");
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.display();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.igc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 512));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ige);
        if (textView != null) {
            textView.setText(((DanmakuSmartSwitchIntroductionAB.Config) DanmakuSmartSwitchIntroductionAB.LIZIZ.getValue()).getTitle());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.igd);
        if (textView2 != null) {
            textView2.setText(((DanmakuSmartSwitchIntroductionAB.Config) DanmakuSmartSwitchIntroductionAB.LIZIZ.getValue()).getContent());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        MaxHeightFrameLayout maxHeightFrameLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d115a, viewGroup, false);
        if (!PadCommonServiceImpl.LIZJ().isPad() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof MaxHeightFrameLayout) && (maxHeightFrameLayout = (MaxHeightFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
            maxHeightFrameLayout.setMaxHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 344, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

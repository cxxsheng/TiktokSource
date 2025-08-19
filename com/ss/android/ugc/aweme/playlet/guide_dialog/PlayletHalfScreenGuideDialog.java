package com.ss.android.ugc.aweme.playlet.guide_dialog;

import X.C1919060zvh;
import X.C192230102f;
import X.InterfaceC2168508Uu;
import Y.ACListenerS42S0100000_4;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.DraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.lynx.tasm.behavior.shadow.text.ForegroundColorSpan;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class PlayletHalfScreenGuideDialog extends BottomSheetDialogFragment {
    public static final C192230102f Companion = new Object() { // from class: X.102f
    };
    public C1919060zvh halfScreenGuideData;
    public boolean isManualClose;
    public InterfaceC2168508Uu listener;
    public RevisitGuideDialogType popType;

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f12091a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        FragmentActivity activity;
        InterfaceC2168508Uu interfaceC2168508Uu;
        if (!this.isManualClose && (interfaceC2168508Uu = this.listener) != null) {
            interfaceC2168508Uu.LIZ("blank");
        }
        if (this.popType == RevisitGuideDialogType.SERIES_INNER_BACK_TIPS_TYPE && (activity = getActivity()) != null) {
            activity.finish();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC2168508Uu interfaceC2168508Uu = this.listener;
        if (interfaceC2168508Uu != null) {
            interfaceC2168508Uu.onGuideShow();
        }
    }

    private final void initView(View view) {
        String strLIZ;
        String str;
        String strLJ;
        String strLIZJ;
        String strLIZLLL;
        UrlModel urlModelLIZIZ;
        List<String> urlList;
        C1919060zvh c1919060zvh = this.halfScreenGuideData;
        String str2 = "";
        if (c1919060zvh == null || (strLIZ = c1919060zvh.LIZ()) == null) {
            strLIZ = "";
        }
        if (strLIZ.length() > 0) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
        }
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jdt);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        C1919060zvh c1919060zvh2 = this.halfScreenGuideData;
        if (c1919060zvh2 != null && (urlModelLIZIZ = c1919060zvh2.LIZIZ()) != null && (urlList = urlModelLIZIZ.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        } else {
            str = null;
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab), new ACListenerS42S0100000_4(this, 456));
        C1919060zvh c1919060zvh3 = this.halfScreenGuideData;
        if (c1919060zvh3 == null || (strLJ = c1919060zvh3.LJ()) == null) {
            strLJ = "";
        }
        C1919060zvh c1919060zvh4 = this.halfScreenGuideData;
        if (c1919060zvh4 == null || (strLIZJ = c1919060zvh4.LIZJ()) == null) {
            strLIZJ = "";
        }
        SpannableString spannableString = new SpannableString(strLJ);
        if (strLJ.length() > 0 && strLIZJ.length() > 0) {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060156));
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJ, strLIZJ, 0, false, 6, (Object) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, iIndexOf$default, strLIZJ.length() + iIndexOf$default, 33);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kep)).setText(spannableString);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hob);
        C1919060zvh c1919060zvh5 = this.halfScreenGuideData;
        if (c1919060zvh5 != null && (strLIZLLL = c1919060zvh5.LIZLLL()) != null) {
            str2 = strLIZLLL;
        }
        textView.setText(str2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn), new ACListenerS42S0100000_4(this, 457));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b), new ACListenerS42S0100000_4(this, 458));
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
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2832, viewGroup, false);
    }
}

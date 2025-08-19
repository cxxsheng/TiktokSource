package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2;

import X.C1316650kG4;
import X.C1317600kHb;
import X.C1322240kP5;
import X.C1322610kPg;
import X.C1322620kPh;
import X.C1322660kPl;
import X.C1322670kPm;
import X.C1322680kPn;
import X.C1322690kPo;
import X.C1322700kPp;
import X.C959640ayF;
import Y.ACListenerS6S0300000_4;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HalfPopupStyle4DialogFragment extends BaseHalfPopupDialogFragment {
    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment, com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/fasttimemanager/dialog/v2/HalfPopupStyle4DialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment, com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HalfPopupStyle4DialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment
    public int layoutId() {
        return R.layout.__res_0x7f0d0a4b;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment
    public String styleDesc() {
        return "single_option";
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment
    public void initView(View root) {
        C1322240kP5 c1322240kP5LIZ;
        C1322610kPg c1322610kPgLIZ;
        int iIntValue;
        C1322660kPl c1322660kPl;
        C1322240kP5 c1322240kP5LIZ2;
        C1322610kPg c1322610kPgLIZIZ;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(root, "root");
        if (isNight()) {
            AntiAddictionNoticeComponent.a.getClass();
            C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
            c1317600kHb.LIZ();
            C1316650kG4 c1316650kG4 = c1317600kHb.LJJIJ;
            if (c1316650kG4 != null && (c1322240kP5LIZ2 = c1316650kG4.LIZ()) != null && (c1322610kPgLIZIZ = c1322240kP5LIZ2.LIZIZ()) != null) {
                float[] fArr = HalfPopupStyleModelUtils.LIZ;
                C1322680kPn c1322680kPnLIZJ = HalfPopupStyleModelUtils.LIZJ(c1322610kPgLIZIZ, "#232234");
                C1322690kPo c1322690kPoLJIIIIZZ = HalfPopupStyleModelUtils.LJIIIIZZ(c1322610kPgLIZIZ, "时间很晚啦", "#E5FFFFFF", "设置睡觉提醒，开启健康生活", "#80FFFFFF");
                C1322620kPh c1322620kPh = new C1322620kPh(R.drawable.__res_0x7f081650, new float[]{0.0f, UIUtils.dip2Px(HalfPopupStyleModelUtils.LIZ(), 20.0f), 0.0f, 0.0f}, c1322610kPgLIZIZ.LIZLLL(), c1322610kPgLIZIZ.LJIILLIIL(), c1322610kPgLIZIZ.LJIIIZ(), c1322610kPgLIZIZ.LJ());
                C1322670kPm c1322670kPmLIZLLL = HalfPopupStyleModelUtils.LIZLLL(c1322610kPgLIZIZ, "#FFFFFF", "#33FFFFFF", "提醒我睡觉", "#161616", "#FFFFFF");
                Integer numLIZJ = c1322610kPgLIZIZ.LIZJ();
                if (numLIZJ != null) {
                    iIntValue2 = numLIZJ.intValue();
                } else {
                    iIntValue2 = 2200;
                }
                c1322660kPl = new C1322660kPl(c1322680kPnLIZJ, c1322620kPh, c1322690kPoLJIIIIZZ, c1322670kPmLIZLLL, new C959640ayF(iIntValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFD")), HalfPopupStyleModelUtils.LJ(c1322610kPgLIZIZ, "#FFFFFD", "#1AFFFFFF", "aweme://webview/?url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_frame%2Faweme_usage_management%2Fcn%2Fpages%2Ftime_manage%2Fsleep_reminder_page%2Findex.html%3Fremind_type%3Dsleep%26enter_from%3Dhalf_notice&enter_method=click&disableBounces=1&prefix=obj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_frame%2F&awe_falcon=sh&use_bdx=1&aweme_use_new=1&hide_nav_bar=1&should_full_screen=1&enter_from=half_notice&hybrid_sdk_version=bullet"));
                updateBackground(root, c1322660kPl);
                updateIconView(root, c1322660kPl.LIZIZ);
                updateOption(root, c1322660kPl);
                updateTitle(root, c1322660kPl.LIZJ, c1322660kPl.LJ.LIZ);
                updateChangeButton(root, c1322660kPl);
                updateButton(root, c1322660kPl.LIZLLL, new ALambdaS854S0100000_23(c1322660kPl, 302));
                return;
            }
            dismiss();
        }
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb2 = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb2.LIZ();
        C1316650kG4 c1316650kG42 = c1317600kHb2.LJJIJ;
        if (c1316650kG42 != null && (c1322240kP5LIZ = c1316650kG42.LIZ()) != null && (c1322610kPgLIZ = c1322240kP5LIZ.LIZ()) != null) {
            float[] fArr2 = HalfPopupStyleModelUtils.LIZ;
            C1322680kPn c1322680kPnLIZJ2 = HalfPopupStyleModelUtils.LIZJ(c1322610kPgLIZ, "#FFFFFF");
            C1322690kPo c1322690kPoLJIIIIZZ2 = HalfPopupStyleModelUtils.LJIIIIZZ(c1322610kPgLIZ, "休息一下吧", "#161823", "设置提醒间隔，合理分配时间", "#99161823");
            C1322620kPh c1322620kPh2 = new C1322620kPh(R.drawable.__res_0x7f08164c, new float[]{0.0f, UIUtils.dip2Px(HalfPopupStyleModelUtils.LIZ(), 20.0f), 0.0f, 0.0f}, c1322610kPgLIZ.LIZLLL(), c1322610kPgLIZ.LJIILLIIL(), c1322610kPgLIZ.LJIIIZ(), c1322610kPgLIZ.LJ());
            C1322670kPm c1322670kPmLIZLLL2 = HalfPopupStyleModelUtils.LIZLLL(c1322610kPgLIZ, "#161823", "#0D161823", "提醒我休息", "#FE2C55", "#1FFE2C55");
            Integer numLIZJ2 = c1322610kPgLIZ.LIZJ();
            if (numLIZJ2 != null) {
                iIntValue = numLIZJ2.intValue();
            } else {
                iIntValue = 30;
            }
            c1322660kPl = new C1322660kPl(c1322680kPnLIZJ2, c1322620kPh2, c1322690kPoLJIIIIZZ2, c1322670kPmLIZLLL2, new C959640ayF(iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")), HalfPopupStyleModelUtils.LJ(c1322610kPgLIZ, "#BF161823", "#EFEFF0", "aweme://webview/?url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_frame%2Faweme_usage_management%2Fcn%2Fpages%2Ftime_manage%2Frest_reminder_page%2Findex.html%3Fremind_type%3Drest%26enter_from%3Dhalf_notice&enter_method=click&disableBounces=1&prefix=obj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_frame%2F&awe_falcon=sh&use_bdx=1&aweme_use_new=1&hide_nav_bar=1&should_full_screen=1&enter_from=half_notice&hybrid_sdk_version=bullet"));
            updateBackground(root, c1322660kPl);
            updateIconView(root, c1322660kPl.LIZIZ);
            updateOption(root, c1322660kPl);
            updateTitle(root, c1322660kPl.LIZJ, c1322660kPl.LJ.LIZ);
            updateChangeButton(root, c1322660kPl);
            updateButton(root, c1322660kPl.LIZLLL, new ALambdaS854S0100000_23(c1322660kPl, 302));
            return;
        }
        dismiss();
    }

    private final void updateBackground(View view, C1322660kPl c1322660kPl) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kg__res_0x7f0a4737).setBackground(c1322660kPl.LIZ.LIZ);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.blo);
        Uri uri = c1322660kPl.LIZ.LIZIZ;
        if (uri != null) {
            simpleDraweeView.setImageURI(uri);
        }
    }

    private final void updateChangeButton(View view, C1322660kPl c1322660kPl) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.da7);
        textView.setText(c1322660kPl.LJFF.LIZ);
        textView.setTextColor(c1322660kPl.LJFF.LIZIZ);
        textView.setBackground(c1322660kPl.LJFF.LIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS6S0300000_4(c1322660kPl, textView, this, 23));
    }

    private final void updateOption(View view, C1322660kPl c1322660kPl) {
        String strRelease;
        float[] fArr = HalfPopupStyleModelUtils.LIZ;
        C1322700kPp c1322700kPpLIZIZ = HalfPopupStyleModelUtils.LIZIZ(c1322660kPl.LJ.LIZ, isNight());
        if (isNight()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("每晚");
            sb.append(c1322700kPpLIZIZ.LIZIZ);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("每隔");
            sb2.append(c1322700kPpLIZIZ.LIZIZ);
            sb2.append(c1322700kPpLIZIZ.LIZJ);
            strRelease = StringBuilderCache.release(sb2);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.soc);
        textView.setText(strRelease);
        textView.setTextColor(c1322660kPl.LJ.LIZIZ);
    }
}

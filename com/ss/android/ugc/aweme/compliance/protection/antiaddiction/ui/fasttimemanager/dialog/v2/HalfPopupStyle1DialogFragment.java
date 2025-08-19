package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2;

import X.C1316650kG4;
import X.C1317600kHb;
import X.C1322240kP5;
import X.C1322590kPe;
import X.C1322610kPg;
import X.C1322620kPh;
import X.C1322630kPi;
import X.C1322670kPm;
import X.C1322690kPo;
import X.C1322710kPq;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.HalfPopupStyleModelUtils;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.view.HalfPopupSlider;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS147S0400000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HalfPopupStyle1DialogFragment extends BaseHalfPopupDialogFragment {
    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment, com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/fasttimemanager/dialog/v2/HalfPopupStyle1DialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment, com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.BaseTimeManagerDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HalfPopupStyle1DialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment
    public int layoutId() {
        return R.layout.__res_0x7f0d0a48;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment
    public String styleDesc() {
        return "slide";
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupDialogFragment
    public void initView(View root) {
        C1322240kP5 c1322240kP5LIZ;
        C1322610kPg c1322610kPgLIZ;
        int iIntValue;
        List<String> listListOf;
        C1322630kPi c1322630kPi;
        C1322240kP5 c1322240kP5LIZ2;
        C1322610kPg c1322610kPgLIZIZ;
        int iIntValue2;
        List<String> listListOf2;
        Intrinsics.checkNotNullParameter(root, "root");
        if (isNight()) {
            AntiAddictionNoticeComponent.a.getClass();
            C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
            c1317600kHb.LIZ();
            C1316650kG4 c1316650kG4 = c1317600kHb.LJJIJ;
            if (c1316650kG4 != null && (c1322240kP5LIZ2 = c1316650kG4.LIZ()) != null && (c1322610kPgLIZIZ = c1322240kP5LIZ2.LIZIZ()) != null) {
                float[] fArr = HalfPopupStyleModelUtils.LIZ;
                Drawable drawableLJFF = HalfPopupStyleModelUtils.LJFF(c1322610kPgLIZIZ, "#1D1F2A");
                C1322620kPh c1322620kPh = new C1322620kPh(R.drawable.__res_0x7f08164d, HalfPopupStyleModelUtils.LIZ, c1322610kPgLIZIZ.LIZLLL(), c1322610kPgLIZIZ.LJIILLIIL(), c1322610kPgLIZIZ.LJIIIZ(), c1322610kPgLIZIZ.LJ());
                C1322690kPo c1322690kPoLJIIIIZZ = HalfPopupStyleModelUtils.LJIIIIZZ(c1322610kPgLIZIZ, "时间很晚啦", "#E5FFFFFF", "设置睡觉提醒，开启健康生活", "#80FFFFFF");
                C1322670kPm c1322670kPmLIZLLL = HalfPopupStyleModelUtils.LIZLLL(c1322610kPgLIZIZ, "#FFFFFF", "#26FFFFFF", "提醒我睡觉", "#161616", "#FFFFFF");
                C1322710kPq c1322710kPqLJI = HalfPopupStyleModelUtils.LJI(c1322610kPgLIZIZ, "#FFFFFF", "#84BBF2", "aweme://webview/?url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_frame%2Faweme_usage_management%2Fcn%2Fpages%2Ftime_manage%2Fsleep_reminder_page%2Findex.html%3Fremind_type%3Dsleep%26enter_from%3Dhalf_notice&enter_method=click&disableBounces=1&prefix=obj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_frame%2F&awe_falcon=sh&use_bdx=1&aweme_use_new=1&hide_nav_bar=1&should_full_screen=1&enter_from=half_notice&hybrid_sdk_version=bullet");
                Lazy lazy = HalfPopupStyleModelUtils.SliderConfigUtils.LIZ;
                Context contextLIZ = HalfPopupStyleModelUtils.LIZ();
                Drawable drawable = ContextCompat.getDrawable(contextLIZ, R.drawable.__res_0x7f081653);
                TextPaint textPaint = new TextPaint();
                textPaint.setAntiAlias(true);
                textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                textPaint.setTextSize(UIUtils.dip2Px(contextLIZ, 14.0f));
                Drawable drawable2 = ContextCompat.getDrawable(contextLIZ, R.drawable.__res_0x7f081652);
                TextPaint textPaintLIZJ = HalfPopupStyleModelUtils.SliderConfigUtils.LIZJ(contextLIZ, "#FFFFFF");
                TextPaint textPaintLIZJ2 = HalfPopupStyleModelUtils.SliderConfigUtils.LIZJ(contextLIZ, "#80FFFFFF");
                Lazy lazy2 = HalfPopupStyleModelUtils.SliderConfigUtils.LIZ;
                List list = (List) lazy2.getValue();
                Integer numLIZJ = c1322610kPgLIZIZ.LIZJ();
                if (numLIZJ != null) {
                    iIntValue2 = numLIZJ.intValue();
                } else {
                    iIntValue2 = 2200;
                }
                int iIndexOf = list.indexOf(Integer.valueOf(iIntValue2));
                if (iIndexOf == -1) {
                    iIndexOf = ((List) lazy2.getValue()).indexOf(2200);
                }
                List listLIZ = HalfPopupStyleModelUtils.SliderConfigUtils.LIZ(textPaint, textPaintLIZJ, (List) lazy2.getValue(), (List) HalfPopupStyleModelUtils.SliderConfigUtils.LIZIZ.getValue(), (List) HalfPopupStyleModelUtils.SliderConfigUtils.LIZJ.getValue());
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(UIUtils.dip2Px(contextLIZ, 10.0f));
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#353741"));
                List<String> listLJIILJJIL = c1322610kPgLIZIZ.LJIILJJIL();
                if (listLJIILJJIL != null && !listLJIILJJIL.isEmpty()) {
                    listListOf2 = c1322610kPgLIZIZ.LJIILJJIL();
                } else {
                    listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"#D95CFF", "#9335FF", "#564BFF", "#3541FF"});
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf2, 10));
                Iterator<T> it = listListOf2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next())));
                }
                GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, CollectionsKt___CollectionsKt.toIntArray(arrayList));
                gradientDrawable2.setCornerRadius(UIUtils.dip2Px(contextLIZ, 10.0f));
                gradientDrawable2.setShape(0);
                gradientDrawable2.setGradientType(0);
                c1322630kPi = new C1322630kPi(drawableLJFF, c1322620kPh, c1322690kPoLJIIIIZZ, c1322670kPmLIZLLL, c1322710kPqLJI, new C1322590kPe(drawable, textPaint, drawable2, textPaintLIZJ, textPaintLIZJ2, iIndexOf, listLIZ, gradientDrawable, gradientDrawable2, HalfPopupStyleModelUtils.SliderConfigUtils.LIZIZ("#FFFFFF"), HalfPopupStyleModelUtils.SliderConfigUtils.LIZIZ("#33F3F3F4")));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.kg__res_0x7f0a4737).setBackground(c1322630kPi.LIZ);
                updateIconView(root, c1322630kPi.LIZIZ);
                HalfPopupSlider halfPopupSlider = (HalfPopupSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.yj__res_0x7f0aa069);
                C1322590kPe sliderConfig = c1322630kPi.LJFF;
                halfPopupSlider.getClass();
                Intrinsics.checkNotNullParameter(sliderConfig, "sliderConfig");
                halfPopupSlider.b = sliderConfig;
                halfPopupSlider.j = UIUtils.dip2Px(halfPopupSlider.getContext(), 20.0f);
                halfPopupSlider.f = UIUtils.dip2Px(halfPopupSlider.getContext(), 18.0f);
                halfPopupSlider.e = UIUtils.dip2Px(halfPopupSlider.getContext(), 18.0f);
                halfPopupSlider.l = UIUtils.dip2Px(halfPopupSlider.getContext(), 46.0f);
                halfPopupSlider.f9242m = UIUtils.dip2Px(halfPopupSlider.getContext(), 46.0f);
                halfPopupSlider.n = UIUtils.dip2Px(halfPopupSlider.getContext(), 89.0f);
                halfPopupSlider.setOnScaleChanged(new ALambdaS147S0400000_28(this, root, c1322630kPi, halfPopupSlider, 1));
                updateTitle(root, c1322630kPi.LIZJ, halfPopupSlider.getCurrentOptionValue());
                updateButton(root, c1322630kPi.LIZLLL, new ALambdaS859S0100000_28(halfPopupSlider, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                updateLink(root, c1322630kPi.LJ);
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
            Drawable drawableLJFF2 = HalfPopupStyleModelUtils.LJFF(c1322610kPgLIZ, "#FFFFFF");
            C1322620kPh c1322620kPh2 = new C1322620kPh(R.drawable.__res_0x7f081649, HalfPopupStyleModelUtils.LIZ, c1322610kPgLIZ.LIZLLL(), c1322610kPgLIZ.LJIILLIIL(), c1322610kPgLIZ.LJIIIZ(), c1322610kPgLIZ.LJ());
            C1322690kPo c1322690kPoLJIIIIZZ2 = HalfPopupStyleModelUtils.LJIIIIZZ(c1322610kPgLIZ, "休息一下吧", "#161823", "设置提醒间隔，合理分配时间", "#99161823");
            C1322670kPm c1322670kPmLIZLLL2 = HalfPopupStyleModelUtils.LIZLLL(c1322610kPgLIZ, "#161823", "#0D161823", "提醒我休息", "#FE2C55", "#1FFE2C55");
            C1322710kPq c1322710kPqLJI2 = HalfPopupStyleModelUtils.LJI(c1322610kPgLIZ, "#99161823", "#04498D", "aweme://webview/?url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_frame%2Faweme_usage_management%2Fcn%2Fpages%2Ftime_manage%2Frest_reminder_page%2Findex.html%3Fremind_type%3Drest%26enter_from%3Dhalf_notice&enter_method=click&disableBounces=1&prefix=obj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fmain_frame%2F&awe_falcon=sh&use_bdx=1&aweme_use_new=1&hide_nav_bar=1&should_full_screen=1&enter_from=half_notice&hybrid_sdk_version=bullet");
            Lazy lazy3 = HalfPopupStyleModelUtils.SliderConfigUtils.LIZ;
            Context contextLIZ2 = HalfPopupStyleModelUtils.LIZ();
            Drawable drawable3 = ContextCompat.getDrawable(contextLIZ2, R.drawable.__res_0x7f081672);
            TextPaint textPaint2 = new TextPaint();
            textPaint2.setAntiAlias(true);
            textPaint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            textPaint2.setTextSize(UIUtils.dip2Px(contextLIZ2, 14.0f));
            Drawable drawable4 = ContextCompat.getDrawable(contextLIZ2, R.drawable.__res_0x7f081651);
            TextPaint textPaintLIZJ3 = HalfPopupStyleModelUtils.SliderConfigUtils.LIZJ(contextLIZ2, "#161823");
            TextPaint textPaintLIZJ4 = HalfPopupStyleModelUtils.SliderConfigUtils.LIZJ(contextLIZ2, "#80161823");
            Lazy lazy4 = HalfPopupStyleModelUtils.SliderConfigUtils.LIZLLL;
            List list2 = (List) lazy4.getValue();
            Integer numLIZJ2 = c1322610kPgLIZ.LIZJ();
            if (numLIZJ2 != null) {
                iIntValue = numLIZJ2.intValue();
            } else {
                iIntValue = 120;
            }
            int iIndexOf2 = list2.indexOf(Integer.valueOf(iIntValue));
            if (iIndexOf2 == -1) {
                iIndexOf2 = ((List) lazy4.getValue()).indexOf(120);
            }
            List listLIZ2 = HalfPopupStyleModelUtils.SliderConfigUtils.LIZ(textPaint2, textPaintLIZJ3, (List) lazy4.getValue(), (List) HalfPopupStyleModelUtils.SliderConfigUtils.LJ.getValue(), (List) HalfPopupStyleModelUtils.SliderConfigUtils.LJFF.getValue());
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setCornerRadius(UIUtils.dip2Px(contextLIZ2, 10.0f));
            gradientDrawable3.setShape(0);
            gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
            List<String> listLJIILJJIL2 = c1322610kPgLIZ.LJIILJJIL();
            if (listLJIILJJIL2 != null && !listLJIILJJIL2.isEmpty()) {
                listListOf = c1322610kPgLIZ.LJIILJJIL();
            } else {
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"#D1E4FF", "#D7C5FF", "#FFAEFC", "#FA7A94"});
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator<T> it2 = listListOf.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it2.next())));
            }
            GradientDrawable gradientDrawable4 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, CollectionsKt___CollectionsKt.toIntArray(arrayList2));
            gradientDrawable4.setCornerRadius(UIUtils.dip2Px(contextLIZ2, 10.0f));
            gradientDrawable4.setShape(0);
            gradientDrawable4.setGradientType(0);
            c1322630kPi = new C1322630kPi(drawableLJFF2, c1322620kPh2, c1322690kPoLJIIIIZZ2, c1322670kPmLIZLLL2, c1322710kPqLJI2, new C1322590kPe(drawable3, textPaint2, drawable4, textPaintLIZJ3, textPaintLIZJ4, iIndexOf2, listLIZ2, gradientDrawable3, gradientDrawable4, HalfPopupStyleModelUtils.SliderConfigUtils.LIZIZ("#FFFFFF"), HalfPopupStyleModelUtils.SliderConfigUtils.LIZIZ("#33555657")));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.kg__res_0x7f0a4737).setBackground(c1322630kPi.LIZ);
            updateIconView(root, c1322630kPi.LIZIZ);
            HalfPopupSlider halfPopupSlider2 = (HalfPopupSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.yj__res_0x7f0aa069);
            C1322590kPe sliderConfig2 = c1322630kPi.LJFF;
            halfPopupSlider2.getClass();
            Intrinsics.checkNotNullParameter(sliderConfig2, "sliderConfig");
            halfPopupSlider2.b = sliderConfig2;
            halfPopupSlider2.j = UIUtils.dip2Px(halfPopupSlider2.getContext(), 20.0f);
            halfPopupSlider2.f = UIUtils.dip2Px(halfPopupSlider2.getContext(), 18.0f);
            halfPopupSlider2.e = UIUtils.dip2Px(halfPopupSlider2.getContext(), 18.0f);
            halfPopupSlider2.l = UIUtils.dip2Px(halfPopupSlider2.getContext(), 46.0f);
            halfPopupSlider2.f9242m = UIUtils.dip2Px(halfPopupSlider2.getContext(), 46.0f);
            halfPopupSlider2.n = UIUtils.dip2Px(halfPopupSlider2.getContext(), 89.0f);
            halfPopupSlider2.setOnScaleChanged(new ALambdaS147S0400000_28(this, root, c1322630kPi, halfPopupSlider2, 1));
            updateTitle(root, c1322630kPi.LIZJ, halfPopupSlider2.getCurrentOptionValue());
            updateButton(root, c1322630kPi.LIZLLL, new ALambdaS859S0100000_28(halfPopupSlider2, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
            updateLink(root, c1322630kPi.LJ);
            return;
        }
        dismiss();
    }
}

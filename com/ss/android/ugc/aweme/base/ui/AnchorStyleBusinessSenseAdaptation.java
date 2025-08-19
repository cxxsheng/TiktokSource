package com.ss.android.ugc.aweme.base.ui;

import X.C0X0R;
import X.C1044620dBJ;
import X.C1679950ti2;
import X.C21620319cc;
import X.C773900UHh;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.multicomponent.ab.FeedTagBgColorOptimize;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AnchorStyleBusinessSenseAdaptation {
    public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.mutableListOf(4);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ColorStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ColorStyle[] $VALUES;
        public static final ColorStyle DARK;
        public static final ColorStyle LIGHT;
        public static final ColorStyle LIGHT_OR_DARK;

        public static EnumEntries<ColorStyle> getEntries() {
            return $ENTRIES;
        }

        public static ColorStyle[] values() {
            return (ColorStyle[]) $VALUES.clone();
        }

        static {
            ColorStyle colorStyle = new ColorStyle("LIGHT_OR_DARK", 0);
            LIGHT_OR_DARK = colorStyle;
            ColorStyle colorStyle2 = new ColorStyle("DARK", 1);
            DARK = colorStyle2;
            ColorStyle colorStyle3 = new ColorStyle("LIGHT", 2);
            LIGHT = colorStyle3;
            ColorStyle[] colorStyleArr = {colorStyle, colorStyle2, colorStyle3};
            $VALUES = colorStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(colorStyleArr);
        }

        public static ColorStyle valueOf(String str) {
            return (ColorStyle) Enum.valueOf(ColorStyle.class, str);
        }

        public ColorStyle(String str, int i) {
        }
    }

    @JvmStatic
    public static final ColorStyle LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        if (commentServiceLLLL.LJJII(fragmentActivity)) {
            return ColorStyle.LIGHT_OR_DARK;
        }
        if (commentServiceLLLL.LJJIJIL(fragmentActivity)) {
            return ColorStyle.DARK;
        }
        return ColorStyle.LIGHT;
    }

    public static void LIZJ(View view) {
        float fLIZ = C1679950ti2.LIZ();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1n__res_0x7f0ab400);
        if (textView != null) {
            textView.setTextSize(1, 11 * fLIZ);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tsr);
        if (textView2 != null) {
            textView2.setTextSize(1, 11 * fLIZ);
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dmj);
        if (textView3 != null) {
            textView3.setTextSize(1, 11 * fLIZ);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_3_res_0x7f0a52a5);
        if (textView4 != null) {
            textView4.setTextSize(1, 11 * fLIZ);
        }
    }

    public static void LJFF(View view, float f, int i) {
        if (view != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
            gradientDrawable.setColor(i);
            view.setBackground(gradientDrawable);
        }
    }

    public static void LJ(View view, Context context, ColorStyle colorStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colorStyle, "colorStyle");
        int i = C773900UHh.LIZ[colorStyle.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (view != null) {
                        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08161823"));
                    }
                    LJFF(view, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#08161823"));
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
            }
            LJFF(view, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
            return;
        }
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06001d));
        }
        LJFF(view, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06001d));
    }

    public static void LJI(ImageView imageView, FragmentActivity context, ColorStyle colorStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colorStyle, "colorStyle");
        int i = C773900UHh.LIZ[colorStyle.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (imageView != null) {
                        imageView.setImageDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33161823")));
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (imageView == null) {
                return;
            }
            imageView.setImageDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF")));
            return;
        }
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(R.color.__res_0x7f0600f2);
    }

    public static void LIZIZ(FeedAnchorLayout feedAnchorLayout, QUIModuleBusinessScene qUIModuleBusinessScene, int i) {
        float f;
        String str;
        TextView textView;
        TextView textView2;
        if (qUIModuleBusinessScene != QUIModuleBusinessScene.FEED) {
            return;
        }
        LIZJ(feedAnchorLayout);
        if (FeedMainModuleLargeFontAdaption.LIZ()) {
            f = C21620319cc.LIZIZ.dataService().LJII().LIZ;
        } else {
            f = 1.0f;
        }
        float fLIZ = C1679950ti2.LIZ();
        if (((Boolean) FeedTagBgColorOptimize.LIZ.getValue()).booleanValue()) {
            str = "#804D4D4D";
        } else {
            str = "#58292929";
        }
        float f2 = 20;
        float f3 = f * f2;
        float f4 = 28 + (f3 - f2);
        float f5 = 13 * fLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.t5__res_0x7f0a8427);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(UtilityKotlinExtentionsKt.getDpInt(4), 0, UtilityKotlinExtentionsKt.getDpInt(6), 0);
            LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.t59);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C1044620dBJ.LJJJLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (int) UtilityKotlinExtentionsKt.LIZ(f4));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.m9u);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            LayoutParamExtensionsKt.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (int) UtilityKotlinExtentionsKt.LIZ(f3));
            LayoutParamExtensionsKt.setLayoutWidth(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (int) UtilityKotlinExtentionsKt.LIZ(f3));
            LayoutParamExtensionsKt.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, UtilityKotlinExtentionsKt.getDpInt(6));
        }
        List<Integer> list = LIZ;
        if (list.contains(Integer.valueOf(i))) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.t_m_res_0x7f0a8525);
        } else {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.pzr);
        }
        if (list.contains(Integer.valueOf(i))) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.pzr);
        } else {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id._3p9_res_0x7f0ac0eb);
        }
        if (textView != null) {
            textView.setTextSize(1, f5);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
            C0X0R.LIZJ(textView);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.f_9_res_0x7f0a2ce0);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.f_b_res_0x7f0a2ce6);
        if (imageView != null) {
            C1044620dBJ.LJJJLL(imageView, UtilityKotlinExtentionsKt.getDpInt(10));
            C1044620dBJ.LJJJZ(imageView, UtilityKotlinExtentionsKt.getDpInt(1));
            LayoutParamExtensionsKt.setLayoutMarginLeft(imageView, UtilityKotlinExtentionsKt.getDpInt(6));
            LayoutParamExtensionsKt.LJFF(imageView, UtilityKotlinExtentionsKt.getDpInt(6));
            imageView.setImageResource(R.color.__res_0x7f060097);
        }
        if (imageView2 != null) {
            C1044620dBJ.LJJJLL(imageView2, UtilityKotlinExtentionsKt.getDpInt(10));
            C1044620dBJ.LJJJZ(imageView2, UtilityKotlinExtentionsKt.getDpInt(1));
            LayoutParamExtensionsKt.setLayoutMarginLeft(imageView2, UtilityKotlinExtentionsKt.getDpInt(6));
            LayoutParamExtensionsKt.LJFF(imageView2, UtilityKotlinExtentionsKt.getDpInt(6));
            imageView2.setImageResource(R.color.__res_0x7f060097);
        }
        if (textView2 != null) {
            textView2.setTextSize(1, f5);
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
            C0X0R.LIZJ(textView2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.t3t);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            LayoutParamExtensionsKt.setLayoutMarginLeft(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (int) UtilityKotlinExtentionsKt.LIZ(6 + f3));
        }
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.f___res_0x7f0a2ce4);
        if (imageView3 != null) {
            C1044620dBJ.LJJJLL(imageView3, UtilityKotlinExtentionsKt.getDpInt(10));
            C1044620dBJ.LJJJZ(imageView3, UtilityKotlinExtentionsKt.getDpInt(1));
            LayoutParamExtensionsKt.setLayoutMarginLeft(imageView3, UtilityKotlinExtentionsKt.getDpInt(5));
            LayoutParamExtensionsKt.LJFF(imageView3, UtilityKotlinExtentionsKt.getDpInt(5));
            imageView3.setImageResource(R.color.__res_0x7f060097);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.t_m_res_0x7f0a8525));
        arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.pzr));
        arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id._3p9_res_0x7f0ac0eb));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TextView textView3 = (TextView) it.next();
            if (textView3 != null) {
                textView3.setPadding(textView3.getPaddingLeft(), textView3.getPaddingTop(), textView3.getPaddingRight(), UnitUtils.sp2px(0.0d));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0218  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout r14, X.AbstractC21596919Xg r15, com.ss.android.ugc.aweme.feed.model.Aweme r16) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.AnchorStyleBusinessSenseAdaptation.LIZLLL(com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout, X.19Xg, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static void LJII(TextView textView, Context context, ColorStyle colorStyle, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colorStyle, "colorStyle");
        int i4 = C773900UHh.LIZ[colorStyle.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 3) {
                    if (textView != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (textView == null) {
                return;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
            return;
        }
        if (textView == null) {
            return;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
    }
}

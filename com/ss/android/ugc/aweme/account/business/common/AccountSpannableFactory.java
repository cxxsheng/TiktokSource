package com.ss.android.ugc.aweme.account.business.common;

import X.C0V57;
import X.C0VCF;
import X.C0VCG;
import X.C0VCH;
import X.C0VCI;
import X.C0VEN;
import X.C0VER;
import X.C0VMS;
import X.C0VXD;
import android.app.Activity;
import android.content.Context;
import android.text.Spannable;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.flavor.DouyinAccountFlavorService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountSpannableFactory {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(179));

    public static boolean LJIIJJI() {
        if (((Boolean) LIZ.getValue()).booleanValue() && !C0VMS.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static Spannable LIZJ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f116c2f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C0VCH c0vch = new C0VCH(string);
        LIZ(c0vch, context);
        return c0vch.LIZIZ();
    }

    public static Spannable LJFF(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(context.getString(R.string.__res_0x7f11549e));
        spannableNewSpannable.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823")), 0, 4, 17);
        return spannableNewSpannable;
    }

    public static Spannable LIZIZ(Context context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJIIJJI()) {
            string = context.getString(R.string.__res_0x7f116c2f);
        } else {
            string = context.getString(R.string.__res_0x7f116be1);
        }
        Intrinsics.checkNotNull(string);
        C0VCH c0vch = new C0VCH(string);
        LIZ(c0vch, context);
        if (LJIIJJI()) {
            c0vch.LIZ(new C0V57("，", true));
            String string2 = context.getString(R.string.__res_0x7f11b661);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c0vch.LIZ(new C0V57(string2, false));
        }
        return c0vch.LIZIZ();
    }

    public static Spannable LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f116c2f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C0VCH c0vch = new C0VCH(string);
        LIZ(c0vch, context);
        if (LJIIJJI()) {
            c0vch.LIZ(new C0V57("，", true));
            String string2 = context.getString(R.string.__res_0x7f11b661);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c0vch.LIZ(new C0V57(string2, false));
        }
        return c0vch.LIZIZ();
    }

    public static Spannable LJIIJ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06093c);
        String string = context.getString(R.string.__res_0x7f116c2f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C0VCH c0vch = new C0VCH(string);
        LIZ(c0vch, context);
        String string2 = context.getString(R.string.__res_0x7f116492);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c0vch.LIZ(new C0V57(string2, true));
        String string3 = context.getString(R.string.__res_0x7f1108ee);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        c0vch.LIZ(new C0VCF(string3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, "https://sf3-cdn-tos.douyinstatic.com/obj/ies-hotsoon-draft/douyin_agreement/2b97f63a-ec09-4430-9369-6fb331629237.html", false, null, false, 56));
        return c0vch.LIZIZ();
    }

    public static Spannable LJII(Context context, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f116c2f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C0VCH c0vch = new C0VCH(string);
        LIZ(c0vch, context);
        if (LJIIJJI()) {
            c0vch.LIZ(new C0V57("，", true));
            if (z) {
                i = R.string.__res_0x7f11b661;
            } else {
                i = R.string.__res_0x7f11b660;
            }
            String string2 = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c0vch.LIZ(new C0V57(string2, false));
        }
        return c0vch.LIZIZ();
    }

    public static Spannable LJIIIIZZ(Context context, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f116c2f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C0VCH c0vch = new C0VCH(string);
        LIZ(c0vch, context);
        c0vch.LIZ(new C0V57("，", true));
        String string2 = context.getString(R.string.__res_0x7f1108e6);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c0vch.LIZ(new C0V57(string2, true));
        if (LJIIJJI()) {
            c0vch.LIZ(new C0V57("，", true));
            if (z) {
                i = R.string.__res_0x7f11b661;
            } else {
                i = R.string.__res_0x7f11b660;
            }
            String string3 = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            c0vch.LIZ(new C0V57(string3, false));
        }
        c0vch.LIZ(new C0V57("。", true));
        return c0vch.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    public static void LIZ(C0VCH c0vch, Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06093c);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (DouyinAccountFlavorService.LJIILLIIL().isCurrentAppCallOnAdapted()) {
            CallResult callResult = callScope.getCallResult();
            Iterator<T> it = C0VEN.LIZIZ.LJIILIIL(context).iterator();
            while (it.hasNext()) {
                c0vch.LIZ((C0VCI) it.next());
            }
            callResult.value = Unit.INSTANCE;
            callScope.setHasMatched(true);
        }
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            String string = context.getString(R.string.__res_0x7f1154c4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c0vch.LIZ(new C0VCF(string, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, "https://www.douyin.com/falcon/douyin_falcon/user_agreement/", false, null, false, 56));
            String string2 = context.getString(R.string.__res_0x7f110180);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c0vch.LIZ(new C0V57(string2, true));
            String string3 = context.getString(R.string.__res_0x7f1154c3);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            c0vch.LIZ(new C0VCF(string3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, C0VER.LIZ(), false, null, false, 56));
            callResult2.value = c0vch;
        }
        callScope.getCallResult();
    }

    public static Spannable LIZLLL(Context context, boolean z, int i) {
        int i2;
        if ((i & 4) != 0) {
            z = true;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f116c2f);
        Intrinsics.checkNotNull(string);
        C0VCH c0vch = new C0VCH(string);
        LIZ(c0vch, context);
        if (LJIIJJI()) {
            c0vch.LIZ(new C0V57("，", true));
            if (z) {
                i2 = R.string.__res_0x7f11b661;
            } else {
                i2 = R.string.__res_0x7f11b660;
            }
            String string2 = context.getString(i2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c0vch.LIZ(new C0V57(string2, false));
        }
        return c0vch.LIZIZ();
    }

    public static Spannable LJI(Context context, String carrierDesc, int i) {
        boolean z;
        int i2;
        if ((i & 64) != 0) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(carrierDesc, "carrierDesc");
        String string = context.getString(R.string.__res_0x7f116c2f);
        Intrinsics.checkNotNull(string);
        final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498d");
        C0VCH c0vch = new C0VCH(string);
        LIZ(c0vch, context);
        String string2 = context.getString(R.string.__res_0x7f116492);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c0vch.LIZ(new C0V57(string2, true));
        int iHashCode = carrierDesc.hashCode();
        if (iHashCode != -1940612441) {
            if (iHashCode != 618596989) {
                if (iHashCode == 618663094 && carrierDesc.equals("中国联通")) {
                    final String string3 = context.getString(R.string.__res_0x7f116483);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    c0vch.LIZ(new C0VCG(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, string3) { // from class: X.0VHO
                        public final String c;
                        public final int d;
                        public final boolean e;

                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            Context context2 = widget.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            String url = this.c;
                            boolean z2 = this.e;
                            int i3 = this.d;
                            Intrinsics.checkNotNullParameter(url, "url");
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, "//webview/");
                            if (!(context2 instanceof Activity)) {
                                smartRouteBuildRoute.addFlags(268435456);
                            }
                            smartRouteBuildRoute.withParam("url", url);
                            smartRouteBuildRoute.withParam("hide_nav_bar", z2);
                            smartRouteBuildRoute.withParam("bundle_webview_background", i3);
                            smartRouteBuildRoute.withParam("status_bar_color", "000000");
                            smartRouteBuildRoute.open();
                        }

                        {
                            Intrinsics.checkNotNullParameter(string3, "text");
                            this.c = "https://msv6.wosms.cn/html/oauth/protocol2.html";
                            this.d = -1;
                            this.e = false;
                        }
                    });
                }
            } else if (carrierDesc.equals("中国移动")) {
                String string4 = context.getString(R.string.__res_0x7f11647f);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                c0vch.LIZ(new C0VCF(string4, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, "https://wap.cmpassport.com/resources/html/contract.html", false, null, false, 48));
            }
        } else if (carrierDesc.equals("天翼数字生活账号")) {
            String string5 = context.getString(R.string.__res_0x7f116480);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://e.189.cn/sdk/agreement/detail.do?hidetop=true&appKey=");
            C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZIZ.getClass();
            sb.append("8025433306");
            String strRelease = StringBuilderCache.release(sb);
            String string6 = context.getString(R.string.__res_0x7f116480);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            c0vch.LIZ(new C0VCF(string5, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, strRelease, false, string6, false, 16));
        }
        if (LJIIJJI()) {
            c0vch.LIZ(new C0V57("，", true));
            if (z) {
                i2 = R.string.__res_0x7f11b661;
            } else {
                i2 = R.string.__res_0x7f11b660;
            }
            String string7 = context.getString(i2);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            c0vch.LIZ(new C0V57(string7, false));
        }
        return c0vch.LIZIZ();
    }

    public static Spannable LJIIIZ(Context context, boolean z, boolean z2, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = true;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498d");
        String string = context.getString(R.string.__res_0x7f116c2f);
        Intrinsics.checkNotNull(string);
        C0VCH c0vch = new C0VCH(string);
        LIZ(c0vch, context);
        if (C0VEN.LIZIZ.LIZ()) {
            String string2 = context.getString(R.string.__res_0x7f116492);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c0vch.LIZ(new C0V57(string2, true));
            String string3 = context.getString(R.string.__res_0x7f1108b7);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://api.amemv.com/ucenter_web/app/protocols_of_carriers?hide_nav_bar=1&title=");
            sb.append(context.getString(R.string.__res_0x7f1108b7));
            c0vch.LIZ(new C0VCF(string3, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, StringBuilderCache.release(sb), true, null, true, 32));
            if (LJIIJJI()) {
                c0vch.LIZ(new C0V57("，", true));
                if (!z2 && !z) {
                    String string4 = context.getString(R.string.__res_0x7f11b660);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    c0vch.LIZ(new C0V57(string4, false));
                } else {
                    String string5 = context.getString(R.string.__res_0x7f11b661);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    c0vch.LIZ(new C0V57(string5, false));
                }
            }
            c0vch.LIZ(new C0V57("，", true));
            String string6 = context.getString(R.string.__res_0x7f1108b8);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            c0vch.LIZ(new C0V57(string6, false));
        }
        return c0vch.LIZIZ();
    }
}

package com.bytedance.android.shopping.anchorv3.detail.utils;

import X.C357840Dtj;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.commerce.base.drawable.model.Shape;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS38S0210000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BannerRenderHelper {
    @JvmStatic
    public static final void LIZ(TextView textView, final PromotionProductBannerStruct banner, final boolean z) {
        int iLIZIZ;
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Object objCreateFailure2;
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        Object objCreateFailure3;
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(banner, "banner");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Object obj = null;
        final Context contextPluginContext = PluginResourcesKt.pluginContext(context, true);
        if (banner.getIcon() == null) {
            iLIZIZ = 0;
        } else {
            iLIZIZ = C357840Dtj.LIZIZ(4);
        }
        textView.setPadding(iLIZIZ, 0, C357840Dtj.LIZIZ(4), 0);
        textView.setTextSize(2, 12.0f);
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(banner.getTextColor()));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.de.ut.ban6", "setesty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = num.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextPluginContext, R.color.__res_0x7f0603d9);
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        try {
            objCreateFailure2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(banner.getDrawableLeftColor()));
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc.de.ut.ban6", "setesty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        Integer num2 = (Integer) objCreateFailure2;
        if (num2 != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = num2.intValue();
        } else if (z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextPluginContext, R.color.transparent);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextPluginContext, R.color.transparent);
        }
        try {
            objCreateFailure3 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(banner.getDrawableRightColor()));
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.sh.anc.de.ut.ban6", "setesty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure3)) {
            obj = objCreateFailure3;
        }
        Integer num3 = (Integer) obj;
        if (num3 != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = num3.intValue();
        } else if (z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextPluginContext, R.color.transparent);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextPluginContext, R.color.transparent);
        }
        textView.setBackground(DrawableDslKt.shapeDrawable(new Function1<IGradientDrawable, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.detail.utils.BannerRenderHelper$setTextStyle$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IGradientDrawable iGradientDrawable) {
                IGradientDrawable shapeDrawable = iGradientDrawable;
                Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
                shapeDrawable.setShape(Shape.Rectangle.INSTANCE);
                shapeDrawable.size(new ALambdaS891S0100000_7(banner, 71));
                shapeDrawable.corners(AFLambdaS359S0000000_7.get$arr$(67));
                shapeDrawable.stroke(new ALambdaS38S0210000_7(z, contextPluginContext, banner, 0));
                shapeDrawable.setColors(new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23});
                shapeDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                return Unit.INSTANCE;
            }
        }));
    }
}

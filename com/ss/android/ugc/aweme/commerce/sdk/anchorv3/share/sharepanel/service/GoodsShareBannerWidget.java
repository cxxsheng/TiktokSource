package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.sharepanel.service;

import X.C047S;
import X.C1027220cjF;
import X.C2236808ip;
import X.C344170DUm;
import X.C550160Lb9;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewPriority;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class GoodsShareBannerWidget implements ISharePanelBottomOfTitleViewService {
    public static volatile GoodsShareBannerWidget LIZ;

    public static GoodsShareBannerWidget LIZIZ() {
        if (LIZ == null) {
            synchronized (GoodsShareBannerWidget.class) {
                if (LIZ == null) {
                    LIZ = new GoodsShareBannerWidget();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final SharePanelBottomOfTitleViewPriority getPriority() {
        return SharePanelBottomOfTitleViewPriority.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final SharePanelBottomOfTitleViewTag getTag() {
        return SharePanelBottomOfTitleViewTag.SHOPPING_PDP_SERVICE;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final View LIZ(SharePackage sharePackage, Context context, Dialog dialog) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        RelativeLayout relativeLayout = new RelativeLayout(context);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, C047S.LIZ(40));
            marginLayoutParams.leftMargin = C047S.LIZ(16);
            marginLayoutParams.rightMargin = C047S.LIZ(16);
            marginLayoutParams.topMargin = C047S.LIZ(12);
            marginLayoutParams.bottomMargin = C047S.LIZ(12);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, marginLayoutParams);
            if (TiktokSkinHelper.isNightMode()) {
                relativeLayout.setBackgroundResource(R.drawable.__res_0x7f0810ce);
            } else {
                relativeLayout.setBackgroundResource(R.drawable.__res_0x7f0810cb);
            }
            TextView textView = new TextView(context);
            textView.setId(View.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(textView, "com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.sharepanel.service.GoodsShareBannerWidget.getView()");
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.leftMargin = C047S.LIZ(10);
            layoutParams.addRule(9);
            textView.setGravity(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            textView.setText(sharePackage.getExtras().getString("benefit_sub_title"));
            textView.setTextSize(12.0f);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            relativeLayout.addView(textView);
            TextView textView2 = new TextView(context);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams2.addRule(1, textView.getId());
            textView2.setGravity(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
            textView2.setText(sharePackage.getExtras().getString("benefit_sub_title_high"));
            textView2.setTextSize(12.0f);
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            textView2.getPaint().setStrokeWidth((RangesKt___RangesKt.coerceAtLeast(400, LivePhotoEditExperiments.DEFAULT) - 400) / 150);
            textView2.getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
            relativeLayout.addView(textView2);
            ImageView imageView = new ImageView(context);
            imageView.setId(View.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(imageView, "com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.sharepanel.service.GoodsShareBannerWidget.getView()");
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C047S.LIZ(16), C047S.LIZ(16));
            layoutParams3.rightMargin = C047S.LIZ(6);
            layoutParams3.addRule(11);
            layoutParams3.addRule(15);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams3);
            if (C550160Lb9.LIZ(sharePackage.getExtras().getString("benefit_land_page_dec")) != null) {
                imageView.setImageDrawable(imageView.getResources().getDrawable(R.drawable.__res_0x7f0810cd));
            } else {
                imageView.setImageDrawable(imageView.getResources().getDrawable(R.drawable.__res_0x7f0810cc));
            }
            relativeLayout.addView(imageView);
            String string = relativeLayout.getResources().getString(R.string.__res_0x7f1118cc);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextView textView3 = new TextView(context);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams4.addRule(0, imageView.getId());
            textView3.setGravity(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams4);
            textView3.setTextSize(12.0f);
            String strLIZ = C550160Lb9.LIZ(sharePackage.getExtras().getString("benefit_land_page_dec"));
            if (strLIZ != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
                string = strLIZ;
            } else {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
            }
            textView3.setText(string);
            relativeLayout.addView(textView3);
            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("page_name", "share_goods_panel"), TuplesKt.to("button_name", "redpacket_detail"), TuplesKt.to("button_type", string));
            C1027220cjF.LIZIZ().getShareService().LJIJJ("ecom_module_view", mapMapOf);
            C2236808ip.LIZ(relativeLayout, new ALambdaS247S0300000_24(sharePackage, (SharePackage) context, (Context) mapMapOf, (Map<String, String>) 28));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.anc.sha.sha3.se.goo45", "gv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C344170DUm.LIZJ(thM1869exceptionOrNullimpl.toString());
        }
        return relativeLayout;
    }
}

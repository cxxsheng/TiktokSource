package com.ss.android.ugc.aweme.commerce.sdk.share.qrcode;

import X.C047S;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C1027810ckC;
import X.C1028520clL;
import X.C1090390eN8;
import X.C20650815kd;
import X.C20652715kw;
import X.C20653215l1;
import X.C20653415l3;
import X.C20653615l5;
import X.C20662215mT;
import X.InterfaceC1094340eTV;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api.Tag;
import com.ss.android.ugc.aweme.commerce.service.models.BaseDetailPromotion;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ExplosiveSubsidyShareQrCodeParams extends ShareQrCodeParams {
    public static final ExplosiveSubsidyShareQrCodeParams INSTANCE = new ExplosiveSubsidyShareQrCodeParams();

    public final String LJJI(SharePackage sharePackage) {
        return C20653415l3.LIZ(sharePackage.getExtras().getString("user_id"), sharePackage.getExtras().getString("promotion_id"), sharePackage.getExtras().getString("product_id"), sharePackage.getExtras().getString("aweme_id"));
    }

    public final String LJJIFFI(long j) {
        long j2 = 100;
        if (j % j2 == 0) {
            return String.valueOf(j / j2);
        }
        if (j % 10 == 0) {
            String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(j / 100.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j / 100.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("product_img");
        String str = "";
        if (string == null) {
            string = "";
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(string);
        String string2 = sharePackage.getExtras().getString("background_url");
        if (string2 == null) {
            string2 = "";
        }
        List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(string2);
        String string3 = sharePackage.getExtras().getString("price_background_url");
        if (string3 == null) {
            string3 = "";
        }
        List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf(string3);
        String string4 = sharePackage.getExtras().getString("main_head_url");
        if (string4 == null) {
            string4 = "";
        }
        List listListOf4 = CollectionsKt__CollectionsJVMKt.listOf(string4);
        String string5 = sharePackage.getExtras().getString("badge_info_url");
        if (string5 != null) {
            str = string5;
        }
        List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf(str);
        if (sharePackage.getExtras().getBoolean("time_limit", false)) {
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)), TuplesKt.to(C20652715kw.LIZIZ(listListOf), Integer.valueOf(R.id.grx)), TuplesKt.to(C20652715kw.LIZIZ(listListOf2), 26), TuplesKt.to(C20652715kw.LIZIZ(listListOf3), Integer.valueOf(R.id.gr8)), TuplesKt.to(C20652715kw.LIZIZ(listListOf4), Integer.valueOf(R.id.gr5)), TuplesKt.to(C20652715kw.LIZIZ(listListOf5), Integer.valueOf(R.id.grz)));
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)), TuplesKt.to(C20652715kw.LIZIZ(listListOf), Integer.valueOf(R.id.grx)), TuplesKt.to(C20652715kw.LIZIZ(listListOf2), 26), TuplesKt.to(C20652715kw.LIZIZ(listListOf3), Integer.valueOf(R.id.gr8)), TuplesKt.to(C20652715kw.LIZIZ(listListOf4), Integer.valueOf(R.id.gr5)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) throws JSONException {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        HashMap mapLIZ = C1028520clL.LIZ(sharePackage);
        if (!mapLIZ.isEmpty()) {
            return new QrCodeMessageV2(20, LJJI(sharePackage), 0, mapLIZ, new HashMap(), null);
        }
        String strLJJI = LJJI(sharePackage);
        long j = sharePackage.getExtras().getLong("promotion_source", BaseDetailPromotion.SourceType.UNKNOWN.getType());
        HashMap map = new HashMap();
        map.put("ecom_share_secret_params", "page_detail");
        String string = sharePackage.getExtras().getString("sec_user_id");
        if (string == null) {
            string = "";
        }
        map.put("sec_uid", string);
        String string2 = sharePackage.getExtras().getString("meta_param");
        if (string2 == null) {
            string2 = "";
        }
        JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL(C1027810ckC.LIZ(string2, "scan_qr"));
        jSONObjectLIZLLL.put("promotion_source", j);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        map.put("goods_meta_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        String string3 = sharePackage.getExtras().getString("request_additions");
        if (string3 == null) {
            string3 = "";
        }
        map.put("request_additions", string3);
        String string4 = sharePackage.getExtras().getString("is_from_seckill_channel");
        if (string4 == null) {
            string4 = "";
        }
        map.put("is_from_seckill_channel", string4);
        String string5 = sharePackage.getExtras().getString("channel_id");
        if (string5 == null) {
            string5 = "";
        }
        map.put("channel_id", string5);
        map.put("channel_type", String.valueOf(sharePackage.getExtras().getInt("channel_type", 0)));
        if (C1027220cjF.LIZIZ().getShareService().LJFF()) {
            String string6 = sharePackage.getExtras().getString("bcm");
            if (string6 == null) {
                string6 = "";
            }
            map.put("bcm", string6);
        }
        map.put("campaign_type", String.valueOf(sharePackage.getExtras().getInt("campaign_type", 0)));
        Map<String, String> mapLIZ2 = C1027220cjF.LIZIZ().getShareService().LIZ(sharePackage.getExtras().getString("ecom_share_track_params", ""), sharePackage.getItemType());
        if (mapLIZ2 != null) {
            map.putAll(mapLIZ2);
        }
        return new QrCodeMessageV2(20, strLJJI, 0, map, new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new QrShowInfo(0, null, false, sharePackage.getTitle(), C20653415l3.LIZIZ(sharePackage.getExtras().getLong("price")).toString(), null, null, 415);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), channelKey, "qr_code", null, null);
    }

    public static SpannableString LJJII(String str, String str2) {
        String strSubstringAfter$default;
        String str3 = str;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str3, ".", 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            String strSubstring = str3.substring(0, iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(str3, ".", (String) null, 2, (Object) null);
            str3 = strSubstring;
        } else {
            strSubstringAfter$default = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("¥");
        sb.append(str3);
        sb.append(strSubstringAfter$default);
        sb.append(str2);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 11.0f)), 0, 1, 17);
        int length = str3.length() + 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 17.0f)), 1, length, 17);
        int length2 = strSubstringAfter$default.length() + length;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 11.0f)), length, length2, 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 11.0f)), length2, str2.length() + length2, 17);
        return spannableString;
    }

    public static void LJJIIJ(ArrayList arrayList, LinearLayout linearLayout) {
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Tag tag = (Tag) next;
            Integer numLIZIZ = tag.LIZIZ();
            if (numLIZIZ != null && numLIZIZ.intValue() == 2) {
                DuxTextView duxTextView = new DuxTextView(UGFileUtilsKt.getContext(), null, 0);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                if (i != 0) {
                    layoutParams.leftMargin = C047S.LIZ(4);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                duxTextView.setText(tag.LIZ());
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTextView.getResources(), R.color.__res_0x7f060753));
                duxTextView.setBackgroundResource(R.drawable.__res_0x7f081150);
                duxTextView.setLineHeight(C047S.LIZ(14));
                duxTextView.setTextSize(1, 10.0f);
                duxTextView.setPadding(C047S.LIZ(4), C047S.LIZ(2), C047S.LIZ(4), C047S.LIZ(2));
                linearLayout.addView(duxTextView);
            }
            i = i2;
        }
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(sharePackage.getExtras().getString("btm_page_id"));
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c26271.d28462", pageFinderVia);
            Intrinsics.checkNotNull(mapCreateReportParams, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            C20653215l1 c20653215l1 = new C20653215l1();
            c20653215l1.LJI = sharePackage.getExtras().getString("author_id");
            c20653215l1.LJFF = sharePackage.getExtras().getString("promotion_id");
            c20653215l1.LJIIIIZZ = String.valueOf(sharePackage.getExtras().getLong("promotion_source", -1L));
            c20653215l1.LJIILIIL = "2";
            c20653215l1.LJIILL = sharePackage.getExtras().getString("carrier_source");
            if (!mapCreateReportParams.isEmpty()) {
                c20653215l1.LIZ(mapCreateReportParams);
            }
            c20653215l1.LJI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.qr.exp35", "oclm", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        int i;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d073a, new FrameLayout(context));
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        long j = sharePackage.getExtras().getLong("channel_share_price");
        long j2 = sharePackage.getExtras().getLong("channel_origin_price");
        String string = sharePackage.getExtras().getString("share_price_desc");
        boolean z = sharePackage.getExtras().getBoolean("time_limit", false);
        ArrayList parcelableArrayList = sharePackage.getExtras().getParcelableArrayList("tags");
        String string2 = sharePackage.getExtras().getString("benefit_desc");
        FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr0), sharePackage.getExtras().getString("background_url"));
        FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr8), sharePackage.getExtras().getString("price_background_url"));
        FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr5), sharePackage.getExtras().getString("main_head_url"));
        FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.grx), sharePackage.getExtras().getString("product_img"));
        FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.grz), sharePackage.getExtras().getString("badge_info_url"));
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gsa);
        if (viewGroup2 != null) {
            INSTANCE.LJJIII(viewGroup2, config, sharePackage);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gsc);
        if (textView != null) {
            textView.setText(sharePackage.getExtras().getString("product_title"));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr7);
        if (textView2 != null) {
            String strLJJIFFI = INSTANCE.LJJIFFI(j);
            if (string == null) {
                string = "";
            }
            textView2.setText(LJJII(strLJJIFFI, string));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr6);
        if (textView3 != null) {
            textView3.setText(context.getString(R.string.__res_0x7f1118cf, INSTANCE.LJJIFFI(j2)));
            if (j2 > j) {
                i = 0;
            } else {
                i = 4;
            }
            textView3.setVisibility(i);
            TextPaint paint = textView3.getPaint();
            if (paint != null) {
                paint.setFlags(16);
            }
            TextPaint paint2 = textView3.getPaint();
            if (paint2 != null) {
                paint2.setAntiAlias(true);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.g_2_res_0x7f0a331b);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.g_1_res_0x7f0a331a);
        if (C1027390cjW.LIZ(string2)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            if (textView4 != null) {
                textView4.setText(string2);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.grz);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr3);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.g___res_0x7f0a334c);
        if (z) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        linearLayout.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            ExplosiveSubsidyShareQrCodeParams explosiveSubsidyShareQrCodeParams = INSTANCE;
            Intrinsics.checkNotNull(linearLayout);
            explosiveSubsidyShareQrCodeParams.getClass();
            LJJIIJ(parcelableArrayList, linearLayout);
        }
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ehf);
        if (textView5 != null) {
            textView5.setText(C20653615l5.LIZIZ());
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._00x_res_0x7f0aafb5) != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        return viewGroup;
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        QrCodeDynamicModel dymModel = config.getDymModel();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d073a, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        long j = sharePackage.getExtras().getLong("channel_share_price");
        String string = sharePackage.getExtras().getString("share_price_desc");
        long j2 = sharePackage.getExtras().getLong("channel_origin_price");
        boolean z = sharePackage.getExtras().getBoolean("time_limit", false);
        ArrayList parcelableArrayList = sharePackage.getExtras().getParcelableArrayList("tags");
        String string2 = sharePackage.getExtras().getString("benefit_desc");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ll8);
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.ll8)));
        }
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.grx);
        if (draweeView != null) {
            draweeView.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.grx)));
        }
        DraweeView draweeView2 = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr0);
        if (draweeView2 != null) {
            draweeView2.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(26));
        }
        DraweeView draweeView3 = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr8);
        if (draweeView3 != null) {
            draweeView3.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.gr8)));
        }
        DraweeView draweeView4 = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr5);
        if (draweeView4 != null) {
            draweeView4.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.gr5)));
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gsa);
        if (viewGroup2 != null) {
            INSTANCE.LJJIII(viewGroup2, config, sharePackage);
        }
        DraweeView draweeView5 = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.grz);
        if (draweeView5 != null) {
            draweeView5.setImageBitmap((Bitmap) ((LinkedHashMap) dymModel.LIZ).get(Integer.valueOf(R.id.grz)));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gsc);
        if (textView != null) {
            textView.setText(sharePackage.getExtras().getString("product_title"));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr7);
        if (textView2 != null) {
            String strLJJIFFI = INSTANCE.LJJIFFI(j);
            if (string == null) {
                string = "";
            }
            textView2.setText(LJJII(strLJJIFFI, string));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr6);
        if (textView3 != null) {
            if (j2 > j) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            textView3.setVisibility(i2);
            if (textView3 != null) {
                textView3.setText(context.getString(R.string.__res_0x7f1118cf, INSTANCE.LJJIFFI(j2)));
                TextPaint paint = textView3.getPaint();
                if (paint != null) {
                    paint.setFlags(16);
                }
                TextPaint paint2 = textView3.getPaint();
                if (paint2 != null) {
                    paint2.setAntiAlias(true);
                }
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bottom_space);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rmz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.color.white);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.g_2_res_0x7f0a331b);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.g_1_res_0x7f0a331a);
        if (C1027390cjW.LIZ(string2)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            if (textView4 != null) {
                textView4.setText(string2);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.grz);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gr3);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.g___res_0x7f0a334c);
        if (z) {
            i = 0;
            imageView2.setVisibility(0);
        } else {
            i = 0;
            imageView2.setVisibility(8);
        }
        linearLayout.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            ExplosiveSubsidyShareQrCodeParams explosiveSubsidyShareQrCodeParams = INSTANCE;
            Intrinsics.checkNotNull(linearLayout);
            explosiveSubsidyShareQrCodeParams.getClass();
            LJJIIJ(parcelableArrayList, linearLayout);
        }
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ehf);
        if (textView5 != null) {
            textView5.setText(C20653615l5.LIZIZ());
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._00x_res_0x7f0aafb5) != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(i, i), View.MeasureSpec.makeMeasureSpec(i, i));
        viewGroup.layout(i, i, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommonVerQrCodeDialog commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, 12, c1090390eN8);
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
    }

    public final void LJJIII(ViewGroup viewGroup, ShareQrcodeConfig shareQrcodeConfig, SharePackage sharePackage) {
        Activity context = shareQrcodeConfig.getContext();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(context, 0.5f), (int) UIUtils.dip2Px(context, 8.0f));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 4.0f);
        layoutParams.rightMargin = (int) UIUtils.dip2Px(context, 4.0f);
        layoutParams.topMargin = (int) UIUtils.dip2Px(context, 1.5f);
        ArrayList<String> stringArrayList = sharePackage.getExtras().getStringArrayList("channel_sub_titles");
        if (stringArrayList != null) {
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                TextView textView = new TextView(context);
                View view = new View(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                textView.setText(stringArrayList.get(i));
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                textView.setAlpha(0.6f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                view.setBackgroundColor(-1);
                view.setAlpha(0.6f);
                viewGroup.addView(textView);
                if (i < CollectionsKt__CollectionsKt.getLastIndex(stringArrayList)) {
                    viewGroup.addView(view);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (z) {
            if (!config.getQrShowInfo().k) {
                if (!NetworkUtils.isNetworkAvailable(config.getContext())) {
                    Toast toast = DuxToast.lastShownToast.get();
                    if (toast != null) {
                        toast.cancel();
                    }
                    DuxToast.showToast(UGFileUtilsKt.getContext(), "网络异常，请稍后再试", (Drawable) null);
                } else {
                    Toast toast2 = DuxToast.lastShownToast.get();
                    if (toast2 != null) {
                        toast2.cancel();
                    }
                    DuxToast.showToast(UGFileUtilsKt.getContext(), "分享异常，请稍后再试", (Drawable) null);
                }
            }
            config.getQrShowInfo().setQrDataLoadFinish(false);
            ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
            if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
                dmtStatusView.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!z) {
            return;
        }
        config.getQrShowInfo().setQrDataLoadFinish(true);
        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
        if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(8);
        }
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
    }
}

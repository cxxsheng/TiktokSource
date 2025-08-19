package com.ss.android.ugc.aweme.im.share.group;

import X.C0FQE;
import X.C20647315k4;
import X.C20650815kd;
import X.C20652715kw;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.exview.ImImageView;
import java.io.Serializable;
import java.text.Format;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class CreateGroupShareQrCodeParamsStyle2 extends CreateGroupShareQrCodeParamsBase {
    @Override // com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeParamsBase
    public int LJJI() {
        return 50;
    }

    public int LJJII() {
        return R.layout.__res_0x7f0d175b;
    }

    public int LJJIII() {
        return R.layout.__res_0x7f0d175e;
    }

    public static Aweme LJJIFFI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Serializable serializable = sharePackage.getExtras().getSerializable("aweme_id");
        if (serializable instanceof Aweme) {
            return (Aweme) serializable;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        List<String> urlList;
        Video video;
        UrlModel cover;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.u_a));
        Aweme awemeLJJIFFI = LJJIFFI(sharePackage);
        if (awemeLJJIFFI != null && (video = awemeLJJIFFI.getVideo()) != null && (cover = video.getCover()) != null) {
            urlList = cover.getUrlList();
        } else {
            urlList = null;
        }
        pairArr[1] = TuplesKt.to(C20652715kw.LIZIZ(urlList), Integer.valueOf(R.id.mik));
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        String nickname;
        int i;
        User author;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String desc = null;
        View viewInflate = LayoutInflater.from(config.getContext()).inflate(LJJIII(), (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1lb_res_0x7f0ab388);
        Context context = viewInflate.getContext();
        Object[] objArr = new Object[1];
        Aweme awemeLJJIFFI = LJJIFFI(sharePackage);
        if (awemeLJJIFFI != null && (author = awemeLJJIFFI.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        objArr[0] = nickname;
        textView.setText(context.getString(R.string.__res_0x7f11069a, objArr));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1k__res_0x7f0ab386);
        Aweme awemeLJJIFFI2 = LJJIFFI(sharePackage);
        if (awemeLJJIFFI2 != null) {
            desc = awemeLJJIFFI2.getDesc();
        }
        textView2.setText(desc);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1k__res_0x7f0ab386);
        CharSequence text = ((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1k__res_0x7f0ab386)).getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1j5_res_0x7f0ab355)).setText(viewInflate.getContext().getString(R.string.__res_0x7f11069a, C0FQE.LIZIZ().getNickname()));
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        QRCodeInfo qRCodeInfoLIZLLL;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String nickname = null;
        View viewInflate = LayoutInflater.from(config.getContext()).inflate(LJJII(), (ViewGroup) null);
        Aweme awemeLJJIFFI = LJJIFFI(sharePackage);
        if (awemeLJJIFFI == null || (qRCodeInfoLIZLLL = ShareQrCodeManager.LIZLLL(config.LIZJ)) == null || (bitmap = (Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(Integer.valueOf(R.id.mik))) == null) {
            return null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.pb8).setBackgroundColor(C20647315k4.LIZIZ(bitmap));
        ((ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mik)).setImageBitmap(bitmap);
        Drawable foreground = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mik).getForeground();
        if (foreground != null) {
            if (!(foreground instanceof LayerDrawable)) {
                foreground = null;
            }
            LayerDrawable layerDrawable = (LayerDrawable) foreground;
            if (layerDrawable != null) {
                layerDrawable.setLayerHeight(0, ReportExperiment.MASK_REPORT);
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1lb_res_0x7f0ab388);
        Context context = viewInflate.getContext();
        Object[] objArr = new Object[1];
        User author = awemeLJJIFFI.getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        }
        objArr[0] = nickname;
        textView.setText(context.getString(R.string.__res_0x7f11069a, objArr));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1k__res_0x7f0ab386)).setText(awemeLJJIFFI.getDesc());
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u_a)).setImageBitmap((Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(Integer.valueOf(R.id.u_a)));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1j5_res_0x7f0ab355)).setText(viewInflate.getContext().getString(R.string.__res_0x7f11069a, C0FQE.LIZIZ().getNickname()));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1jg_res_0x7f0ab33c);
        if (textView2 != null) {
            textView2.setText(((Format) this.LIZ.getValue()).format(Long.valueOf(qRCodeInfoLIZLLL.LJJLIIIJLLLLLLLZ() * 1000)));
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }
}

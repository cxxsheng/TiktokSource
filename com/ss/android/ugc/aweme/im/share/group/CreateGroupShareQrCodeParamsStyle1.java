package com.ss.android.ugc.aweme.im.share.group;

import X.C0FQE;
import X.C20650815kd;
import X.C20652715kw;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.text.Format;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CreateGroupShareQrCodeParamsStyle1 extends CreateGroupShareQrCodeParamsBase {
    @Override // com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeParamsBase
    public final int LJJI() {
        return 68;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.u_a)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        View viewInflate = LayoutInflater.from(config.getContext()).inflate(R.layout.__res_0x7f0d175d, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1j5_res_0x7f0ab355)).setText(viewInflate.getContext().getString(R.string.__res_0x7f11069a, C0FQE.LIZIZ().getNickname()));
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        View viewInflate = LayoutInflater.from(config.getContext()).inflate(R.layout.__res_0x7f0d175a, (ViewGroup) null);
        QRCodeInfo qRCodeInfoLIZLLL = ShareQrCodeManager.LIZLLL(config.LIZJ);
        if (qRCodeInfoLIZLLL == null) {
            return null;
        }
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u_a)).setImageBitmap((Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(Integer.valueOf(R.id.u_a)));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1j5_res_0x7f0ab355)).setText(viewInflate.getContext().getString(R.string.__res_0x7f11069a, C0FQE.LIZIZ().getNickname()));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1jg_res_0x7f0ab33c);
        if (textView != null) {
            textView.setText(((Format) this.LIZ.getValue()).format(Long.valueOf(qRCodeInfoLIZLLL.LJJLIIIJLLLLLLLZ() * 1000)));
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    @Override // com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeParamsBase, com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        QRCodeInfo qRCodeInfoLIZLLL = ShareQrCodeManager.LIZLLL(config.LIZJ);
        if (qRCodeInfoLIZLLL == null) {
            return;
        }
        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
        if (viewGroupLIZ != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id._1jg_res_0x7f0ab33c);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            textView.setText(((Format) this.LIZ.getValue()).format(Long.valueOf(qRCodeInfoLIZLLL.LJJLIIIJLLLLLLLZ() * 1000)));
        }
    }
}

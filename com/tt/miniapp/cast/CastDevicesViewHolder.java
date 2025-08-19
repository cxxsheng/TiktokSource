package com.tt.miniapp.cast;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CastDevicesViewHolder extends RecyclerView.ViewHolder {
    public TextView vCastDeviceName;
    public ImageView vIvCastDeviceSelectedIcon;

    public final TextView getVCastDeviceName() {
        return this.vCastDeviceName;
    }

    public final ImageView getVIvCastDeviceSelectedIcon() {
        return this.vIvCastDeviceSelectedIcon;
    }

    public final void setVCastDeviceName(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.vCastDeviceName = textView;
    }

    public final void setVIvCastDeviceSelectedIcon(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.vIvCastDeviceSelectedIcon = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastDevicesViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._337_res_0x7f0ac31c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById(R.id.vCastDeviceName)");
        this.vCastDeviceName = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._34n_res_0x7f0ac330);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "view.findViewById(R.id.vIvCastDeviceSelectedIcon)");
        this.vIvCastDeviceSelectedIcon = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}

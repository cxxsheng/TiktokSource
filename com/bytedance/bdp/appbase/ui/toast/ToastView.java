package com.bytedance.bdp.appbase.ui.toast;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IToastView;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes23.dex */
public class ToastView implements IToastView {
    public final View LIZ;
    public final TextView LIZIZ;
    public final ImageView LIZJ;
    public final View LIZLLL;

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IToastView
    public final View getView() {
        return this.LIZ;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IToastView
    public final String getText() {
        return String.valueOf(this.LIZIZ.getText());
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IToastView
    public final boolean getIconVisibility() {
        if (this.LIZJ.getVisibility() != 0 && this.LIZLLL.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IToastView
    public final void showLoading() {
        this.LIZJ.setVisibility(8);
        this.LIZLLL.setVisibility(0);
        this.LIZIZ.setMaxLines(1);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IToastView
    public final void setText(CharSequence charSequence) {
        this.LIZIZ.setText(charSequence);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IToastView
    public final void setIcon(Drawable drawable) {
        this.LIZJ.setImageDrawable(drawable);
        if (drawable == null) {
            this.LIZJ.setVisibility(8);
            this.LIZIZ.setMaxLines(2);
        } else {
            this.LIZJ.setVisibility(0);
            this.LIZIZ.setMaxLines(1);
        }
        this.LIZLLL.setVisibility(8);
    }

    public ToastView(Context context) {
        Context applicationContext = context.getApplicationContext();
        View viewInflate = View.inflate(applicationContext, R.layout.__res_0x7f0d0580, null);
        this.LIZ = viewInflate;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.btr);
        this.LIZIZ = textView;
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMinWidth((int) UIUtils.dip2Px(applicationContext, 108.0f));
        textView.setMaxWidth((int) UIUtils.dip2Px(applicationContext, 168.0f));
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bs_);
        this.LIZJ = imageView;
        imageView.setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.btc);
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
    }
}

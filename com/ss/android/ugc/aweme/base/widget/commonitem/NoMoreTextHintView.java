package com.ss.android.ugc.aweme.base.widget.commonitem;

import X.C07L7;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.mvvm.IView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;

/* loaded from: classes34.dex */
public class NoMoreTextHintView implements IView<C07L7> {
    public TextView mView;

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public void refresh() {
    }

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public View getAndroidView() {
        return this.mView;
    }

    public NoMoreTextHintView(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public void bind(C07L7 c07l7) {
        TextView textView = this.mView;
        c07l7.getClass();
        ViewUtils.LJIIJ(textView, null);
    }

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public IView create(Context context, ViewGroup viewGroup) {
        this.mView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d44f7, viewGroup, false);
        return this;
    }
}

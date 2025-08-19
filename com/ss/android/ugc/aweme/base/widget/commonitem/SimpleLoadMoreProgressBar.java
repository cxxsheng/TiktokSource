package com.ss.android.ugc.aweme.base.widget.commonitem;

import X.C07L6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.mvvm.IView;
import com.ss.android.ugc.aweme.base.mvvm.impl.IViewDefault;

/* loaded from: classes34.dex */
public class SimpleLoadMoreProgressBar extends IViewDefault<C07L6> {
    public Context mContext;

    @Override // com.ss.android.ugc.aweme.base.mvvm.impl.IViewDefault, com.ss.android.ugc.aweme.base.mvvm.IView
    public void bind(C07L6 c07l6) {
        c07l6.getClass();
    }

    public SimpleLoadMoreProgressBar(Context context) {
        super(context);
        this.mContext = context;
    }

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public IView create(Context context, ViewGroup viewGroup) {
        this.mView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.mContext), R.layout.__res_0x7f0d44f5, viewGroup, false);
        return this;
    }
}

package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.template;

import X.AbstractC1371610lgi;
import X.C03N4;
import X.InterfaceC1359850lNk;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class TextTemplateBanItemHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final InterfaceC1359850lNk b;
    public final EffectTextViewModel c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextTemplateBanItemHolder(View view, InterfaceC1359850lNk interfaceC1359850lNk, EffectTextViewModel effectTextViewModel) {
        MutableLiveData<AbstractC1371610lgi> mutableLiveData;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = interfaceC1359850lNk;
        this.c = effectTextViewModel;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bmw);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_b_res_0x7f0ac43e);
        if (effectTextViewModel != null && (mutableLiveData = effectTextViewModel.j) != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveData.observe((ComponentActivity) context, new C03N4(new ALambdaS252S0300000_29(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, imageView, 19)));
        }
    }
}

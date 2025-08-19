package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.lynx;

import X.AbstractC1078480e3v;
import X.C850203Dt;
import X.C931603dn;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2HunterBottomDividerPresenter extends AbstractC1078480e3v {
    public View n;
    public C931603dn o;

    @Override // X.AbstractC1078480e3v
    public final void V(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.V(fragment);
        this.o = (C931603dn) ViewModelProviders.of(fragment).get(C931603dn.class);
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C931603dn c931603dn = this.o;
        if (c931603dn != null && (mutableLiveData = c931603dn.b) != null) {
            mutableLiveData.observe(fragment, new C850203Dt(new ALambdaS885S0100000_1(this, 112)));
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewViewNullable = getQuery().find(R.id.y82).viewNullable();
        this.n = viewViewNullable;
        Context context = this.d;
        if (context != null) {
            if (viewViewNullable != null) {
                viewViewNullable.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2));
            }
            View view = this.n;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }
}

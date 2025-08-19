package com.ss.android.ugc.aweme.listen.v2.presenter.compilation;

import X.C03JA;
import X.C0YTX;
import X.C1699130uCy;
import X.C20139813kP;
import X.C20140813kZ;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.LADescriptionView;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LACompilationDescPresenter extends ListenAwemeBasePresenter {
    public Aweme i;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void b0() {
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null) {
            C20139813kP.LJIILL(listenAwemeFragmentVMU);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LACompilationDescPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        Aweme aweme;
        MutableLiveData<Long> mutableLiveData;
        ViewModel viewModel = null;
        if (c20140813kZ != null) {
            aweme = c20140813kZ.getAweme();
        } else {
            aweme = null;
        }
        d0(aweme);
        Fragment fragment = getFragment();
        if (fragment != null) {
            Fragment fragment2 = getFragment();
            if (fragment2 != null) {
                viewModel = new ViewModelProvider(fragment2).get((Class<ViewModel>) C0YTX.class);
            }
            C0YTX c0ytx = (C0YTX) viewModel;
            if (c0ytx != null && (mutableLiveData = c0ytx.a) != null) {
                mutableLiveData.observe(fragment, new C03JA(new ALambdaS494S0200000_21(this, c20140813kZ, 42)));
            }
        }
    }

    public final void d0(Aweme aweme) {
        String aid;
        LADescriptionView lADescriptionView;
        C20140813kZ c20140813kZ;
        Aweme aweme2;
        Aweme aweme3;
        if (aweme == null) {
            return;
        }
        Aweme aweme4 = this.i;
        String desc = null;
        if (aweme4 == null || (aid = aweme4.getAid()) == null) {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, aweme.getAid())) {
            return;
        }
        this.i = aweme;
        View viewViewNullable = getQuery().find(R.id.n4e).viewNullable();
        if (viewViewNullable instanceof LADescriptionView) {
            lADescriptionView = (LADescriptionView) viewViewNullable;
        } else {
            lADescriptionView = null;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060289);
        if (lADescriptionView != null) {
            Context context = lADescriptionView.getContext();
            C20140813kZ c20140813kZ2 = this.b;
            if (c20140813kZ2 != null && (aweme3 = c20140813kZ2.getAweme()) != null) {
                desc = aweme3.getDesc();
            }
            CharSequence charSequenceLJII = C1699130uCy.LIZ.LJII(aweme, context, desc, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
            if (charSequenceLJII == null && ((c20140813kZ = this.b) == null || (aweme2 = c20140813kZ.getAweme()) == null || (charSequenceLJII = aweme2.getDesc()) == null)) {
                charSequenceLJII = "";
            }
            lADescriptionView.setText(charSequenceLJII);
            lADescriptionView.setVisibility(0);
        }
    }
}

package com.ss.android.ugc.aweme.teen.commonfeed.quick.module;

import X.C1312890kA0;
import X.C1318760kJT;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenMultiSegmentMaskView;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenLongDescVM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenFeedDescModule extends QUIModule {
    public View a;
    public final C1312890kA0 b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TeenFeedDescModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    public final void LJIJ(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        C1312890kA0 c1312890kA0 = this.b;
        TeenLongDescVM teenLongDescVM = c1312890kA0.l.LJ;
        if (teenLongDescVM != null && (mutableLiveData = teenLongDescVM.b) != null) {
            mutableLiveData.postValue(Boolean.valueOf(z));
        }
        c1312890kA0.n = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenFeedDescModule(int i, TeenMultiSegmentMaskView maskView) {
        super(i);
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        this.b = new C1312890kA0(maskView);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3674, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJIIZILJ(Fragment fragment, Aweme aweme, MobParams mobParams, C1318760kJT c1318760kJT) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        C1312890kA0 c1312890kA0 = this.b;
        View view = this.a;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        c1312890kA0.U(fragment, aweme, view, mobParams, c1318760kJT);
    }
}

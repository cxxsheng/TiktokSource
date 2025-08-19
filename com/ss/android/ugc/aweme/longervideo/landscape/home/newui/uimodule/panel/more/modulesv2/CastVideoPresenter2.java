package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C09CR;
import X.C0HHR;
import X.C1671140tTp;
import X.C1D7C;
import X.C2264901De9;
import X.C2291508re;
import Y.ACListenerS6S0300000_4;
import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS122S0400000_48;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CastVideoPresenter2 extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;
    public final Lazy c;
    public C2264901De9 d;
    public final AObserverS238S0100000_4 e;
    public final ICastService f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        C2291508re c2291508re = (C2291508re) C09CR.LIZ(getQContext().getUiManager(), C2291508re.class);
        if (c2291508re != null && (mutableLiveData = c2291508re.a) != null) {
            mutableLiveData.removeObserver(this.e);
        }
    }

    public CastVideoPresenter2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 397));
        this.e = new AObserverS238S0100000_4(this, 59);
        this.f = ICastService.LIZ.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        MutableLiveData<Boolean> mutableLiveData;
        LandscapeFeedItem landscapeFeedItem2 = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.b = landscapeFeedItem;
            if (CastUtils.LJFF(qModel)) {
                if (C1D7C.LIZ()) {
                    ICastService iCastService = this.f;
                    LandscapeFeedItem landscapeFeedItem3 = this.b;
                    if (landscapeFeedItem3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    } else {
                        landscapeFeedItem2 = landscapeFeedItem3;
                    }
                    if (!iCastService.LJIIJ(landscapeFeedItem2.getAweme(), "castLongVideo", true)) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                ICastService iCastService2 = this.f;
                LandscapeFeedItem landscapeFeedItem4 = this.b;
                if (landscapeFeedItem4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                } else {
                    landscapeFeedItem2 = landscapeFeedItem4;
                }
                if (!iCastService2.LJIIJ(landscapeFeedItem2.getAweme(), ((LandscapeActivityVM) this.c.getValue()).y1, true)) {
                    return;
                }
            }
            FragmentActivity activity = this.a.getActivity();
            if (activity == null) {
                return;
            }
            C2264901De9 c2264901De9LIZ = C1671140tTp.LIZ(((LandscapeFeedItem) qModel).getAweme(), new ALambdaS122S0400000_48(this.a, activity, this, qModel, 8));
            this.d = c2264901De9LIZ;
            C2291508re c2291508re = (C2291508re) C09CR.LIZ(getQContext().getUiManager(), C2291508re.class);
            if (c2291508re != null && (mutableLiveData = c2291508re.a) != null) {
                mutableLiveData.observe(this.a, this.e);
            }
            this.f.LJIJJ(c2264901De9LIZ);
            View view = getView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS6S0300000_4(view, this, c2264901De9LIZ, 45));
            C0HHR.LIZ(getView(), "鲜时光");
        }
    }
}

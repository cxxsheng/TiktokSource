package com.ss.android.ugc.aweme.profile.videocover.presenter;

import X.C1049310dIs;
import X.C1345650l0q;
import X.C1354560lFD;
import X.C1355440lGd;
import X.C1683700to5;
import X.C2281808q5;
import Y.ACListenerS42S0100000_4;
import Y.AObserverS259S0100000_29;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.experiment.VideoBackgroundFix;
import com.ss.android.ugc.aweme.profile.presenter.ChangeCoverPresenter;
import com.ss.android.ugc.aweme.views.InterceptTouchConstraintLayout;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;

/* loaded from: classes24.dex */
public final class SelfVideoCoverPreviewPresenter extends QPresenter {
    public TextView a;
    public InterceptTouchConstraintLayout b;
    public C1683700to5 c;
    public ChangeCoverPresenter d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 673));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 632));

    public SelfVideoCoverPreviewPresenter(ChangeCoverPresenter changeCoverPresenter) {
        this.d = changeCoverPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1683700to5 c1683700to5;
        C1355440lGd c1355440lGd;
        C1354560lFD c1354560lFD;
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData<C1345650l0q> nextLiveData;
        QLiveData<Boolean> qLiveData;
        C1355440lGd c1355440lGd2;
        if (qModel instanceof C1683700to5) {
            c1683700to5 = (C1683700to5) qModel;
        } else {
            c1683700to5 = null;
        }
        this.c = c1683700to5;
        if (c1683700to5 != null && (c1355440lGd = c1683700to5.b) != null && c1355440lGd.LIZIZ == 2) {
            getQContext().setFragment(getQContext().getUiManager().getFragment());
            TextView textView = (TextView) getQuery().find(R.id.da6).viewNullable();
            this.a = textView;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.a;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS42S0100000_4(this, 486));
            }
            C1683700to5 c1683700to52 = this.c;
            if (c1683700to52 != null && (c1355440lGd2 = c1683700to52.b) != null && c1355440lGd2.LJI) {
                if (this.d == null) {
                    this.d = new ChangeCoverPresenter(getQContext().activity(), getQContext().getFragment(), true);
                }
                ChangeCoverPresenter changeCoverPresenter = this.d;
                if (changeCoverPresenter != null) {
                    changeCoverPresenter.LIZ();
                }
            }
            this.b = (InterceptTouchConstraintLayout) getQuery().find(R.id._0tt_res_0x7f0aae94).viewNullable();
            C1049310dIs c1049310dIs = (C1049310dIs) this.e.getValue();
            if (c1049310dIs != null && (qLiveData = c1049310dIs.b) != null) {
                qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS259S0100000_29(this, BuildConfig.VERSION_CODE));
            }
            C1049310dIs c1049310dIs2 = (C1049310dIs) this.e.getValue();
            if (c1049310dIs2 != null && (nextLiveData = c1049310dIs2.e) != null) {
                nextLiveData.observe(getQContext().lifecycleOwner(), new C2281808q5(new ALambdaS913S0100000_29(this, 478)));
            }
            if (((Number) VideoBackgroundFix.LIZ.getValue()).intValue() == 1 && (c1354560lFD = (C1354560lFD) this.f.getValue()) != null && (mutableLiveData = c1354560lFD.a) != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), new C2281808q5(new ALambdaS913S0100000_29(this, 479)));
            }
        }
    }
}

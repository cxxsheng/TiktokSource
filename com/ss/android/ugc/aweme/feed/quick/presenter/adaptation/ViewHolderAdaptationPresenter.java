package com.ss.android.ugc.aweme.feed.quick.presenter.adaptation;

import X.C14HE;
import X.C1658040t8h;
import X.C1659490tB2;
import X.C2248551Css;
import X.C818150VwQ;
import X.C920003bv;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ViewHolderAdaptationPresenter extends C818150VwQ {
    public final View a;
    public final Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> b;
    public Boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
    public final int U() {
        String str;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            str = awemeRawAdLIZIZ.adSceneMark;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "DRAW_REWARD_AD_V2_FULL") || this.videoItemParams.LLIIIILZ() || ((TextUtils.equals("playlet", this.videoItemParams.getEventType()) && PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIIIZ(this.videoItemParams.getAweme())) || Intrinsics.areEqual(this.c, Boolean.TRUE))) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = 0;
            }
            return ((Number) callScope.getCallResult().value).intValue();
        }
        Context context = getQContext().context();
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Context context2 = QPresenterKt.getContext(this);
        c14he.getClass();
        return (int) UIUtils.dip2Px(context, C14HE.LJIIJ(context2));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.ss.android.ugc.aweme.feed.quick.presenter.adaptation.ViewHolderAdaptationPresenter$observeVM$1] */
    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).r5.observe(fragment, new C1659490tB2(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.adaptation.ViewHolderAdaptationPresenter.observeVM.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                String aid;
                Aweme aweme;
                if (bool.booleanValue()) {
                    ViewHolderAdaptationPresenter viewHolderAdaptationPresenter = ViewHolderAdaptationPresenter.this;
                    int i = C14HE.LJIIL;
                    viewHolderAdaptationPresenter.V(Boolean.valueOf(C920003bv.LIZ.LJIIIIZZ));
                    ViewHolderAdaptationPresenter viewHolderAdaptationPresenter2 = ViewHolderAdaptationPresenter.this;
                    Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> function4 = viewHolderAdaptationPresenter2.b;
                    Boolean bool2 = viewHolderAdaptationPresenter2.c;
                    VideoItemParams videoItemParams = viewHolderAdaptationPresenter2.videoItemParams;
                    if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    final ViewHolderAdaptationPresenter viewHolderAdaptationPresenter3 = ViewHolderAdaptationPresenter.this;
                    function4.invoke(bool2, aid, viewHolderAdaptationPresenter3.videoItemParams, new Function4<String, Boolean, Boolean, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.adaptation.ViewHolderAdaptationPresenter.observeVM.1.1
                        {
                            super(4);
                        }

                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool3, Boolean bool4, Integer num) {
                            int iIntValue = num.intValue();
                            viewHolderAdaptationPresenter3.T(str, iIntValue);
                            return Unit.INSTANCE;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }));
    }

    public ViewHolderAdaptationPresenter(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        this.a = view != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jm) : null;
        this.b = C2248551Css.LIZIZ.LJIIL(1);
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_j_res_0x7f0a12b1)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        String aid;
        Aweme aweme;
        int i = C14HE.LJIIL;
        V(Boolean.valueOf(C920003bv.LIZ.LJIIIIZZ));
        Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> function4 = this.b;
        Boolean bool = this.c;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        function4.invoke(bool, aid, this.videoItemParams, new Function4<String, Boolean, Boolean, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.adaptation.ViewHolderAdaptationPresenter.onBindSafe.1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool2, Boolean bool3, Integer num) {
                int iIntValue = num.intValue();
                ViewHolderAdaptationPresenter.this.T(str, iIntValue);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    public final void V(Boolean bool) {
        Boolean bool2 = this.c;
        this.c = bool;
        if (!Intrinsics.areEqual(bool2, bool)) {
            EventBusWrapper.post(new C1658040t8h(Intrinsics.areEqual(this.c, Boolean.FALSE)));
            View view = this.a;
            if (view != null) {
                view.setPadding(0, 0, 0, U());
                return;
            }
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void T(String str, int i) {
        String aid;
        View view;
        Aweme aweme;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && (view = this.a) != null) {
            view.setPadding(0, 0, 0, U() + i);
        }
    }
}

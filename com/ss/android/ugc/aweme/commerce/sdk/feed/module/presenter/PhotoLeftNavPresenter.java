package com.ss.android.ugc.aweme.commerce.sdk.feed.module.presenter;

import X.C1027220cjF;
import X.C1655810t56;
import X.C818380Vwn;
import X.InterfaceC1354870lFi;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PhotoLeftNavPresenter extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f9063m;
    public InterfaceC1354870lFi n;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        InterfaceC1354870lFi interfaceC1354870lFi = this.n;
        if (interfaceC1354870lFi != null) {
            interfaceC1354870lFi.onUnBind();
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        Aweme aweme;
        String eventType;
        InterfaceC1354870lFi interfaceC1354870lFi = this.n;
        if (interfaceC1354870lFi != null) {
            if (videoItemParams != null) {
                aweme = videoItemParams.getAweme();
                eventType = videoItemParams.getEventType();
                if (eventType == null) {
                }
                interfaceC1354870lFi.LIZIZ(aweme, eventType);
            }
            aweme = null;
            eventType = "";
            interfaceC1354870lFi.LIZIZ(aweme, eventType);
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Integer> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData2 = c1655810t56.z) != null) {
            qLiveData2.observe(fragment, new AObjectS166S0100000_29(this, 93));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObjectS166S0100000_29(this, 94));
        }
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        View view;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f9063m = (FrameLayout) getQuery().find(R.id.uuk).viewNullable();
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC1354870lFi interfaceC1354870lFiGenerateProductNavView = iCommerceServiceLIZIZ.generateProductNavView(context);
        if (interfaceC1354870lFiGenerateProductNavView != null) {
            interfaceC1354870lFiGenerateProductNavView.setPositionManualSelectedListener(new ALambdaS913S0100000_29(this, 282));
        } else {
            interfaceC1354870lFiGenerateProductNavView = null;
        }
        this.n = interfaceC1354870lFiGenerateProductNavView;
        if (interfaceC1354870lFiGenerateProductNavView != null && (view = interfaceC1354870lFiGenerateProductNavView.getView()) != null && (frameLayout = this.f9063m) != null) {
            frameLayout.addView(view);
        }
    }
}

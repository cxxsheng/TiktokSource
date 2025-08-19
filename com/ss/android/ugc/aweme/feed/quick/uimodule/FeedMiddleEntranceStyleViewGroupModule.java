package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C2248551Css;
import X.InterfaceC816100Vt7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeVideoCalcOptExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.uimodule.FeedLandscapeEntranceModule;
import com.ss.android.ugc.aweme.feed.vr.VRDetailEntranceModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedMiddleEntranceStyleViewGroupModule extends QUIModule {
    public final InterfaceC816100Vt7 a;
    public final View b;
    public final View c;
    public final View d;
    public final View e;
    public final List<QUIModule> f;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedMiddleEntranceStyleViewGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final List<QUIModule> list = this.f;
        return new QPresenter(list) { // from class: X.0M35
            public final List<QUIModule> a;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                List<QUIModule> list2 = this.a;
                if (list2 != null) {
                    for (QUIModule qUIModule : list2) {
                        if (Intrinsics.areEqual(qUIModule.groupId(), "middle_entrance")) {
                            getQContext().getUiManager().setVisibility(qUIModule.getClass(), 8);
                        }
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = list;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        FragmentActivity activity;
        if (qModel instanceof VideoItemParams) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            Fragment fragment = videoItemParams.fragment;
            if (fragment != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            if (feedPinchService.isUnderPinchDependentActivity(activity, videoItemParams.getEventType())) {
                return 8;
            }
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedMiddleEntranceStyleViewGroupModule(InterfaceC816100Vt7 mFeedLandscapeCallBack, View mLandscapeEnterContainer, View mLandscapeEnterContainerV2, View mLeftAboveView, View mBarrageContainer) {
        super(R.id.q_0_res_0x7f0a7227);
        Intrinsics.checkNotNullParameter(mFeedLandscapeCallBack, "mFeedLandscapeCallBack");
        Intrinsics.checkNotNullParameter(mLandscapeEnterContainer, "mLandscapeEnterContainer");
        Intrinsics.checkNotNullParameter(mLandscapeEnterContainerV2, "mLandscapeEnterContainerV2");
        Intrinsics.checkNotNullParameter(mLeftAboveView, "mLeftAboveView");
        Intrinsics.checkNotNullParameter(mBarrageContainer, "mBarrageContainer");
        this.a = mFeedLandscapeCallBack;
        this.b = mLandscapeEnterContainer;
        this.c = mLandscapeEnterContainerV2;
        this.d = mLeftAboveView;
        this.e = mBarrageContainer;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            QUIModule qUIModuleLJIILLIIL = C2248551Css.LIZIZ.LJIILLIIL(mLandscapeEnterContainer, mLeftAboveView, mBarrageContainer);
            if (qUIModuleLJIILLIIL != null) {
                arrayList.add(qUIModuleLJIILLIIL);
            }
        } else if (!LandscapeVideoCalcOptExp.LIZ()) {
            arrayList.add(new FeedLandscapeEntranceModule(mFeedLandscapeCallBack, mLandscapeEnterContainer, mLandscapeEnterContainerV2, mLeftAboveView, -1));
        }
        arrayList.add(new VRDetailEntranceModule());
    }
}

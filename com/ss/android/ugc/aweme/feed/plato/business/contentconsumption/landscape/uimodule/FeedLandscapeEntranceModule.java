package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.uimodule;

import X.C1670630tT0;
import X.C2266401DgZ;
import X.C816700Vu5;
import X.InterfaceC792730UwW;
import X.InterfaceC816100Vt7;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeCalcParamExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeVideoCalcOptExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeEntranceBottomStylePresenterV2;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeEntrancePositionPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.presenter.FeedLandscapeVideoCalcPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedLandscapeEntranceModule extends QUIModule implements InterfaceC792730UwW {
    public final Lazy a;
    public final QGroupPresenter2 b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "middle_entrance";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedLandscapeEntranceModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 11;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return (List) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        FragmentActivity activity;
        if (!(qModel instanceof VideoItemParams)) {
            return 8;
        }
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
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        Aweme aweme = videoItemParams.getAweme();
        c1670630tT0.getClass();
        if (!C1670630tT0.LIZJ(aweme) && !C1670630tT0.LIZIZ(videoItemParams.getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d08c5, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        Iterator<QUIModule> it = conflictModule.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object obj = (QUIModule) it.next();
            if (obj instanceof InterfaceC792730UwW) {
                if (((InterfaceC792730UwW) obj).priority() >= 11) {
                    return QUIAction.HIDE;
                }
            } else {
                return QUIAction.HIDE;
            }
        }
        return QUIAction.REPLACE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLandscapeEntranceModule(InterfaceC816100Vt7 mFeedLandscapeCallBack, View mLandscapeEnterContainer, View mLandscapeEnterContainerV2, View mLeftAboveView, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(mFeedLandscapeCallBack, "mFeedLandscapeCallBack");
        Intrinsics.checkNotNullParameter(mLandscapeEnterContainer, "mLandscapeEnterContainer");
        Intrinsics.checkNotNullParameter(mLandscapeEnterContainerV2, "mLandscapeEnterContainerV2");
        Intrinsics.checkNotNullParameter(mLeftAboveView, "mLeftAboveView");
        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS300S0000000_4.get$arr$(412));
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        if (LandscapeVideoCalcOptExp.LIZ()) {
            qGroupPresenter2.add(new FeedLandscapeVideoCalcPresenter(mFeedLandscapeCallBack, mLandscapeEnterContainer));
            qGroupPresenter2.add(new FeedLandscapeEntrancePositionPresenter(mFeedLandscapeCallBack, mLandscapeEnterContainerV2));
        } else {
            qGroupPresenter2.add(new FeedLandscapeEntranceBottomStylePresenterV2(mFeedLandscapeCallBack, mLandscapeEnterContainer, mLeftAboveView));
        }
        C816700Vu5 c816700Vu5 = LandscapeCalcParamExp.LIZ;
        if (!IPadUIService.LIZ.getInstance().isPad() && ((C816700Vu5) LandscapeCalcParamExp.LIZIZ.getValue()).LIZIZ()) {
            qGroupPresenter2.add(new C2266401DgZ());
        }
        this.b = qGroupPresenter2;
    }
}

package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.service.INearbyFeedTypeConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyCommonCardViewHolderRootModule extends QUIModule {
    public final View a;
    public final VideoViewHolderProducerParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "NearbyCommonCardViewHolderRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.0cJ6
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        QUIModule qUIModuleLIZ;
        ArrayList arrayList = new ArrayList();
        int i = this.b.LIZIZ;
        if (i == 53) {
            arrayList.add(new NearbyMultiPoiDetailCardModule());
        } else if (i == 57) {
            arrayList.add(new FeedShopCardModule());
        } else if (i == 58) {
            arrayList.add(new PoiMallCardStyleNewModule());
        } else if (i == 66) {
            arrayList.add(new FeedShopSpuNativeCardModule());
        }
        ServiceManager.get();
        Set<INearbyFeedTypeConfig> setCom_ss_android_ugc_aweme_feed_service_INearbyFeedTypeConfig = MonsterSingleTon.com_ss_android_ugc_aweme_feed_service_INearbyFeedTypeConfig(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_ss_android_ugc_aweme_feed_service_INearbyFeedTypeConfig, "ServiceManager.get().getServices(T::class.java)");
        for (INearbyFeedTypeConfig iNearbyFeedTypeConfig : setCom_ss_android_ugc_aweme_feed_service_INearbyFeedTypeConfig) {
            if (this.b.LIZIZ == iNearbyFeedTypeConfig.getFeedType() && (qUIModuleLIZ = iNearbyFeedTypeConfig.LIZ()) != null) {
                arrayList.add(qUIModuleLIZ);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyCommonCardViewHolderRootModule(View rootView, VideoViewHolderProducerParams viewHolderParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(viewHolderParams, "viewHolderParams");
        this.a = rootView;
        this.b = viewHolderParams;
    }
}

package com.ss.android.ugc.aweme.inspire.detail.extension;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFinishType;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam;
import com.ss.android.ugc.aweme.inspire.event.AICreationRecreateRecordPage;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class RecordInspireDetailComponentExtension extends DetailFeedComponentExtension<RecordInspireDetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<RecordInspireDetailFeedParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<RecordInspireDetailFeedParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        final IDetailFeedContext<PARAM> detailFeedContext = detailFeedComponentGroup.getDetailFeedContext();
        detailFeedComponentGroup.addComponent(new AbsDetailFeedComponent<RecordInspireDetailFeedParam>(detailFeedContext) { // from class: X.0M1N
            public boolean b;

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityDestroy() {
                super.onActivityDestroy();
                C428370GkC.LIZJ(this);
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void afterCreateFeedPagerAdapter(PagerAdapter pagerAdapter) {
                super.afterCreateFeedPagerAdapter(pagerAdapter);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "context");
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityCreate(Bundle bundle) {
                super.onActivityCreate(bundle);
                int i = C14HE.LJIIL;
                this.b = C920003bv.LIZ.LJIIIIZZ;
                C428370GkC.LIZIZ(this);
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onDetailFinish(DetailFinishType finishType) {
                Intrinsics.checkNotNullParameter(finishType, "finishType");
                super.onDetailFinish(finishType);
                int i = C14HE.LJIIL;
                C920003bv.LIZ.LJIL(this.b);
            }

            @Subscribe
            public final void onRecordPageRecreate(AICreationRecreateRecordPage event) {
                Intrinsics.checkNotNullParameter(event, "event");
                getDetailFeedContext().getActivity().overridePendingTransition(0, 0);
                getDetailFeedContext().LIZIZ().LIZ(false);
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onConfigurationChanged(Configuration newConfig) {
                IFeedDataContext iFeedDataContextFeedDataContext;
                Aweme currentItem;
                InterfaceC1659530tB6 feedContextNullable;
                IFeedViewHolder currentViewHolderP;
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                super.onConfigurationChanged(newConfig);
                InterfaceC1659530tB6 feedContextNullable2 = getDetailFeedContext().getFeedContextNullable();
                if (feedContextNullable2 != null && (iFeedDataContextFeedDataContext = feedContextNullable2.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null && (feedContextNullable = getDetailFeedContext().getFeedContextNullable()) != null && (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) != null) {
                    currentViewHolderP.bind(currentItem);
                }
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void afterOnViewCreated(View view, Bundle bundle) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.afterOnViewCreated(view, bundle);
            }
        });
        return detailFeedComponentGroup;
    }
}

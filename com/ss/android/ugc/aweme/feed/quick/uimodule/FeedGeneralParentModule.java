package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C038B;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedModuleExt;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.PositionInViewHolder;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedGeneralParentModule extends QUIModule {
    public final PositionInViewHolder a;
    public final int b;
    public final View c;
    public final BaseFeedPageParams d;
    public final FeedRootModuleConfig e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedGeneralParentModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        C038B c038b = FeedModuleExt.f1;
        PositionInViewHolder position = this.a;
        c038b.getClass();
        Intrinsics.checkNotNullParameter(position, "position");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedModuleExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedModuleExt(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedModuleExt, "ServiceManager.get().getServices(T::class.java)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedModuleExt) {
            if (((FeedModuleExt) obj).getPosition() == position) {
                arrayList2.add(obj);
            }
        }
        for (FeedModuleExt feedModuleExt : CollectionsKt___CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: X.033f
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(((IFeedExt) t2).getId(), ((IFeedExt) t3).getId());
            }
        })) {
            if (feedModuleExt.LJIIZILJ(this.b, this.d, this.e)) {
                arrayList.add(feedModuleExt.LJIIIIZZ(this.c.getId()));
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedGeneralParentModule(PositionInViewHolder positionInViewHolder, int i, View root, BaseFeedPageParams baseFeedPageParam, FeedRootModuleConfig mFeedRootModuleConfig) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(positionInViewHolder, "positionInViewHolder");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(baseFeedPageParam, "baseFeedPageParam");
        Intrinsics.checkNotNullParameter(mFeedRootModuleConfig, "mFeedRootModuleConfig");
        this.a = positionInViewHolder;
        this.b = i;
        this.c = root;
        this.d = baseFeedPageParam;
        this.e = mFeedRootModuleConfig;
    }
}

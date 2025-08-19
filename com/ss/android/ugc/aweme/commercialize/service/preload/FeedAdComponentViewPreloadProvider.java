package com.ss.android.ugc.aweme.commercialize.service.preload;

import X.C19522411Jj;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadState;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider;
import com.ss.android.ugc.aweme.commercialize.service.IAdQuickModuleViewProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAdComponentViewPreloadProvider implements IFeedAdComponentPreloadProvider {
    public static volatile FeedAdComponentViewPreloadProvider LIZIZ;
    public FeedAdComponentPreloadState LIZ = FeedAdComponentPreloadState.IDLE;

    public static FeedAdComponentViewPreloadProvider LIZLLL() {
        if (LIZIZ == null) {
            synchronized (FeedAdComponentViewPreloadProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAdComponentViewPreloadProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final FeedAdComponentPreloadState state() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final long LIZJ() {
        return FeedAdComponentPreloadDelay.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final C19522411Jj condition() {
        return FeedAdComponentPreloadProviderAB.LIZ((((Number) FeedAdComponentPreloadProviderAB.LIZIZ.getValue()).intValue() >>> 4) & 15);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZIZ(FeedAdComponentPreloadState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void release(Context context) {
        AdViewPreloadServiceImpl.LJ().release(context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider
    public final void LIZ(Context context, Aweme aweme, boolean z) {
        Activity activity;
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || !z) {
            return;
        }
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_commercialize_service_IAdPreloadViewProvider = MonsterSingleTon.com_ss_android_ugc_aweme_commercialize_service_IAdPreloadViewProvider(false);
        if (setCom_ss_android_ugc_aweme_commercialize_service_IAdPreloadViewProvider != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setCom_ss_android_ugc_aweme_commercialize_service_IAdPreloadViewProvider) {
                if (((IAdPreloadViewProvider) obj).LIZ(aweme)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IAdPreloadViewProvider iAdPreloadViewProvider = (IAdPreloadViewProvider) it.next();
                AdViewPreloadServiceImpl.LJ().LIZIZ(activity, iAdPreloadViewProvider.LIZIZ(aweme), iAdPreloadViewProvider.tag(), 1);
            }
        }
        Set services = ServiceManager.get().getServices(IAdQuickModuleViewProvider.class);
        if (services != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : services) {
                if (((IAdQuickModuleViewProvider) obj2).LIZ(aweme)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Integer.valueOf(((IAdQuickModuleViewProvider) it2.next()).layoutId()));
            }
            AdViewPreloadServiceImpl.LJ().LIZ(activity, arrayList3);
        }
    }
}

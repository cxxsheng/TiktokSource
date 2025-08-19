package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload;

import X.C0Z4H;
import X.C0ZHL;
import X.C1528520pln;
import X.C883900YfB;
import X.C897930Z4i;
import X.C898510Z6o;
import Y.AObjectS159S0100000_21;
import Y.AObjectS77S0200000_21;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.PreloadConfig;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.ResourceConfig;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.preload.PreloadDynamicComponentAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.model.ISearchPrefetchResource;
import com.ss.android.ugc.aweme.search.model.SearchPrefetchResource;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PreloadDynamicComponentModule extends BaseModule {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 707));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(329));
    public C898510Z6o f;

    public final void I0(C898510Z6o c898510Z6o) {
        List<FeedStructModel> flatList;
        Object data;
        ISearchPrefetchResource iSearchPrefetchResource;
        SearchPrefetchResource prefetchResource;
        List<SearchPrefetchResource.DynamicComponentItem> dynamicComponent;
        boolean zBooleanValue;
        C1528520pln c1528520pln;
        if (c898510Z6o != null && (flatList = c898510Z6o.getFlatList()) != null) {
            ArrayList arrayList = new ArrayList(flatList.size());
            Iterator<FeedStructModel> it = flatList.iterator();
            while (it.hasNext()) {
                BusinessDataItem businessDataItem = it.next().getBusinessDataItem();
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if ((data instanceof ISearchPrefetchResource) && (iSearchPrefetchResource = (ISearchPrefetchResource) data) != null && (prefetchResource = iSearchPrefetchResource.getPrefetchResource()) != null && (dynamicComponent = prefetchResource.getDynamicComponent()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (SearchPrefetchResource.DynamicComponentItem dynamicComponentItem : dynamicComponent) {
                        String url = dynamicComponentItem.getUrl();
                        if (url != null) {
                            Boolean enableMemory = dynamicComponentItem.getEnableMemory();
                            int iIntValue = 0;
                            if (enableMemory != null) {
                                zBooleanValue = enableMemory.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            if (Intrinsics.areEqual(dynamicComponentItem.getProcessType(), "templateBundle")) {
                                c1528520pln = new C1528520pln(null, 3);
                            } else {
                                c1528520pln = null;
                            }
                            ResourceConfig resourceConfig = new ResourceConfig(url, zBooleanValue, (NetWorker) null, c1528520pln, 28);
                            Integer maxAge = dynamicComponentItem.getMaxAge();
                            if (maxAge != null) {
                                iIntValue = maxAge.intValue();
                            }
                            resourceConfig.setMaxAge(iIntValue);
                            arrayList2.add(resourceConfig);
                        }
                    }
                    arrayList.add(new PreloadConfig(PreloadType.LYNX, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("script", arrayList2))));
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                PreloadConfig preloadConfig = (PreloadConfig) it2.next();
                Forest forest = (Forest) this.e.getValue();
                if (forest != null) {
                    forest.preload(preloadConfig, (String) null, (String) null);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                strLJIIJ = C897930Z4i.LJIIJ(c0zhlB02);
            } else {
                strLJIIJ = null;
            }
            C883900YfB c883900YfBLIZ = PreloadDynamicComponentAB.LIZ(strLJIIJ);
            if (c883900YfBLIZ == null || this.e.getValue() == null) {
                return;
            }
            C0Z4H c0z4h = (C0Z4H) this.d.getValue();
            if (c0z4h != null) {
                c0z4h.LJJJJJ(fragment, new AObjectS77S0200000_21(c883900YfBLIZ, this, 22));
            }
            C0Z4H c0z4h2 = (C0Z4H) this.d.getValue();
            if (c0z4h2 != null) {
                c0z4h2.LJJIIZI(fragment, new AObjectS159S0100000_21(this, 295));
            }
        }
    }
}

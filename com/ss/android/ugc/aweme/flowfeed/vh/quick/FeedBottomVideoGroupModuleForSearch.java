package com.ss.android.ugc.aweme.flowfeed.vh.quick;

import X.C1221160hm3;
import X.C1331610keC;
import X.InterfaceC792730UwW;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class FeedBottomVideoGroupModuleForSearch extends QUIModule {
    public final List<QUIModule> a;
    public final List<QUIModule> b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomVideoGroupModuleForSearch";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.b;
    }

    public FeedBottomVideoGroupModuleForSearch() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1221160hm3(this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r2 = 0
            if (r0 == 0) goto L25
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r4 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r4
            if (r4 == 0) goto L26
            java.lang.String r1 = r4.getEventType()
        Ld:
            java.lang.String r0 = "dou_discount_video_page"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto L28
            if (r4 == 0) goto L1b
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.getAweme()
        L1b:
            java.lang.String r0 = "bottom_bar_search"
            boolean r0 = X.C19QB.LIZ(r2, r0)
            if (r0 != 0) goto L28
            r0 = 0
            return r0
        L25:
            r4 = r2
        L26:
            r1 = r2
            goto Ld
        L28:
            r0 = 8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flowfeed.vh.quick.FeedBottomVideoGroupModuleForSearch.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FeedBottomVideoGroupModuleForSearch(List<? extends QUIModule> list) {
        QUIModule qUIModuleCreateHotSpotListQModule;
        super(-1, null);
        this.a = list;
        Comparator comparator = a.a;
        ArrayList arrayList = new ArrayList();
        if (SearchBottomBarStyleAB.LIZJ()) {
            IHotSpotFeedService.Companion.getClass();
            qUIModuleCreateHotSpotListQModule = C1331610keC.LIZIZ.createSearchOuterHotspotModule();
        } else {
            IHotSpotFeedService.Companion.getClass();
            qUIModuleCreateHotSpotListQModule = C1331610keC.LIZIZ.createHotSpotListQModule();
        }
        arrayList.add(qUIModuleCreateHotSpotListQModule);
        QUIModule qUIModuleLJJIIZ = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIIZ(true);
        Intrinsics.checkNotNullExpressionValue(qUIModuleLJJIIZ, "createBottomModule(...)");
        arrayList.add(qUIModuleLJJIIZ);
        if (list != 0) {
            arrayList.addAll(list);
        }
        CollectionsKt___CollectionsKt.sortedWith(arrayList, comparator);
        this.b = CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }

    /* loaded from: classes13.dex */
    public static final class a<T> implements Comparator {
        public static final a<T> a = new a<>();

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Object obj3 = (QUIModule) obj;
            Object obj4 = (QUIModule) obj2;
            if (obj3 instanceof InterfaceC792730UwW) {
                if (obj4 instanceof InterfaceC792730UwW) {
                    return ((InterfaceC792730UwW) obj4).priority() - ((InterfaceC792730UwW) obj3).priority();
                }
                return -1;
            }
            if (obj4 instanceof InterfaceC792730UwW) {
                return 1;
            }
            return 0;
        }
    }
}

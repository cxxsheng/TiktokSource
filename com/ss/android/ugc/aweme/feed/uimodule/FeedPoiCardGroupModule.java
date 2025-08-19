package com.ss.android.ugc.aweme.feed.uimodule;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBasePoiCardModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedPoiCardGroupModule extends QUIModule {
    public final List<FeedBasePoiCardModule<? extends FeedKtAsyncPresenter>> a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedPoiCardGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.a;
    }

    public FeedPoiCardGroupModule() {
        super(R.id.t___res_0x7f0a84ed);
        this.a = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__CollectionsKt.listOf((Object[]) new FeedBasePoiCardModule[]{new FeedPoiCommentCardModule(), new FeedPoiKeyUserGuideCardModule()}), new Comparator() { // from class: X.0UwZ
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
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r5 = 0
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r7 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r7
            if (r7 == 0) goto L5b
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r7.getAweme()
            if (r4 == 0) goto L5b
            com.ss.android.ugc.aweme.poi.service.IPoiService r1 = com.ss.android.ugc.aweme.poi.PoiServiceImpl.LLJJJJLIIL()
            java.lang.String r0 = r7.getEventType()
            java.lang.String r3 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            r2 = 1
            boolean r0 = r1.LJLIIL(r4, r0, r2)
            if (r0 != 0) goto L45
            com.ss.android.ugc.aweme.poi.service.IPoiService r1 = com.ss.android.ugc.aweme.poi.PoiServiceImpl.LLJJJJLIIL()
            java.lang.String r0 = r7.getEventType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            boolean r0 = r1.LLIIJLIL(r4, r0, r2)
            if (r0 != 0) goto L45
            com.ss.android.ugc.aweme.poi.service.IPoiService r1 = com.ss.android.ugc.aweme.poi.PoiServiceImpl.LLJJJJLIIL()
            java.lang.String r0 = r7.getEventType()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            boolean r0 = r1.LJJJZ(r4, r0)
            if (r0 == 0) goto L53
        L45:
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r4.getPoiStruct()
            if (r0 == 0) goto L4d
            java.lang.String r5 = r0.poiId
        L4d:
            boolean r0 = X.C1036190cxi.LIZIZ(r5)
            if (r0 == 0) goto L59
        L53:
            boolean r0 = X.C1035740cwz.LIZ(r4)
            if (r0 == 0) goto L5b
        L59:
            r0 = 0
            return r0
        L5b:
            r0 = 8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.uimodule.FeedPoiCardGroupModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return frameLayout;
    }
}

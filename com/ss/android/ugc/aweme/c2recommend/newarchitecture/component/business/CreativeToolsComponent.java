package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CreativeToolsComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CreativeToolsComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        if (this.a instanceof BaseListFragmentPanel) {
            String uploadMiscInfoStructStr = null;
            IInfoService iInfoServiceInfoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService();
            Aweme currentAweme = getCurrentAweme();
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
            Intrinsics.checkNotNull(interfaceC1659530tB6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel");
            String enterFrom = ((BaseListFragmentPanel) interfaceC1659530tB6).getEnterFrom(true);
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                uploadMiscInfoStructStr = currentAweme2.getUploadMiscInfoStructStr();
            }
            iInfoServiceInfoService.setLastPlayVideoInfo(currentAweme, enterFrom, uploadMiscInfoStructStr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeToolsComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (this.a instanceof BaseListFragmentPanel) {
            String uploadMiscInfoStructStr = null;
            IInfoService iInfoServiceInfoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService();
            Aweme currentAweme = getCurrentAweme();
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
            Intrinsics.checkNotNull(interfaceC1659530tB6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel");
            String enterFrom = ((BaseListFragmentPanel) interfaceC1659530tB6).getEnterFrom(true);
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                uploadMiscInfoStructStr = currentAweme2.getUploadMiscInfoStructStr();
            }
            iInfoServiceInfoService.setLastPlayVideoInfo(currentAweme, enterFrom, uploadMiscInfoStructStr);
        }
    }
}

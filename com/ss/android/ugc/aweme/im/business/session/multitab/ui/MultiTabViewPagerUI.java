package com.ss.android.ugc.aweme.im.business.session.multitab.ui;

import X.C1863970yUq;
import X.InterfaceC1728110uxi;
import X.InterfaceC1863990yUs;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.FullPageMultiTabPagerUI;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MultiTabViewPagerUI extends FullPageMultiTabPagerUI implements InterfaceC1863990yUs {
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.FullPageMultiTabPagerUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI, com.ss.android.ugc.aweme.rips.RipsViewPagerUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.FullPageMultiTabPagerUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI
    public List<C1863970yUq> attachTabPages() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTabViewPagerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.FullPageMultiTabPagerUI, com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI, com.ss.android.ugc.aweme.rips.RipsViewPagerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        List<C1863970yUq> pages = getPages();
        if (pages != null) {
            pages.isEmpty();
        }
        super.onViewCreated(myView);
    }

    @Override // X.InterfaceC1863990yUs
    public void setupTabPageList(List<C1863970yUq> tagInfoList) {
        Intrinsics.checkNotNullParameter(tagInfoList, "tagInfoList");
        List<C1863970yUq> pages = getPages();
        if (pages != null) {
            pages.isEmpty();
        }
        setPages(tagInfoList);
    }
}

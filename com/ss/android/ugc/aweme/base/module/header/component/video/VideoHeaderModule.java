package com.ss.android.ugc.aweme.base.module.header.component.video;

import X.C863060Xmf;
import X.C864500Xoz;
import X.C864510Xp0;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import android.view.View;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.header_group.HeaderGroupComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class VideoHeaderModule extends HeaderGroupComponentModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VideoHeaderModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.header.header_group.HeaderGroupComponentModule, com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final InterfaceC864550Xp4<SearchCardParams, C863060Xmf> LJJII() {
        final InterfaceC864540Xp3<S, T> interfaceC864540Xp3 = this.i;
        return new C864510Xp0<SearchCardParams, C863060Xmf>(interfaceC864540Xp3) { // from class: X.0XoI
            public Aweme LIZLLL;

            @Override // X.C864510Xp0
            public final boolean LIZJ(SearchCardParams searchCardParams, SearchCardParams searchCardParams2) {
                SearchCardParams newModel = searchCardParams2;
                Intrinsics.checkNotNullParameter(newModel, "newModel");
                return Intrinsics.areEqual(this.LIZLLL, newModel.f8617m);
            }

            @Override // X.C864510Xp0
            public final void LIZLLL(SearchCardParams searchCardParams, C863060Xmf c863060Xmf) {
                Aweme aweme;
                SearchCardParams searchCardParams2 = searchCardParams;
                if (searchCardParams2 != null) {
                    aweme = searchCardParams2.f8617m;
                } else {
                    aweme = null;
                }
                this.LIZLLL = aweme;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoHeaderModule(C864500Xoz bizProcessor, View view) {
        super(bizProcessor, view);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }
}

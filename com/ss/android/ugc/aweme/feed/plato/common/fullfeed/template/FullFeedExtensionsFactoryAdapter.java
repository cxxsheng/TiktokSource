package com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template;

import X.C1009230cGE;
import X.InterfaceC1009080cFz;
import X.InterfaceC1009290cGK;
import X.InterfaceC1009300cGL;
import X.InterfaceC933910aIk;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FullFeedExtensionsFactoryAdapter implements FullFeedExtensionsFactory {
    public final FullFeedExtensionsFactory a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LIZLLL(InterfaceC933910aIk iTabRequest) {
        Intrinsics.checkNotNullParameter(iTabRequest, "iTabRequest");
        this.a.LIZLLL(iTabRequest);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009290cGK LJIJJ() {
        return this.a.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LJIJJLI(C1009230cGE c1009230cGE) {
        this.a.LJIJJLI(c1009230cGE);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return this.a.getId();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedErrorOrEmptyViewProvider LJIIJ() {
        return (FeedErrorOrEmptyViewProvider) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedDataPresenterProvider LJIIL() {
        return (FeedDataPresenterProvider) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final SkyViewProvider LJIJ() {
        return (SkyViewProvider) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedMobDataContributor LJIJI() {
        return (FeedMobDataContributor) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009300cGL LJJ() {
        return (InterfaceC1009300cGL) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009080cFz LJJIFFI() {
        return (InterfaceC1009080cFz) this.f.getValue();
    }

    public FullFeedExtensionsFactoryAdapter(FullFeedExtensionsFactory realFactory) {
        Intrinsics.checkNotNullParameter(realFactory, "realFactory");
        this.a = realFactory;
        this.b = LazyKt__LazyJVMKt.lazy(new Function0<FeedDataPresenterProvider>() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter$mDataFetcher$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FeedDataPresenterProvider invoke() {
                return this.this$0.a.LJIIL();
            }
        });
        this.c = LazyKt__LazyJVMKt.lazy(new Function0<FeedErrorOrEmptyViewProvider>() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter$mFeedErrorOrEmptyViewProvider$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FeedErrorOrEmptyViewProvider invoke() {
                return this.this$0.a.LJIIJ();
            }
        });
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<FeedMobDataContributor>() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter$mMobDataContributor$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FeedMobDataContributor invoke() {
                return this.this$0.a.LJIJI();
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<SkyViewProvider>() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter$mSkyViewProvider$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SkyViewProvider invoke() {
                return this.this$0.a.LJIJ();
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy(new Function0<InterfaceC1009080cFz>() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter$mFullScreenXTabConfig$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ InterfaceC1009080cFz invoke() {
                return this.this$0.a.LJJIFFI();
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 373));
    }
}

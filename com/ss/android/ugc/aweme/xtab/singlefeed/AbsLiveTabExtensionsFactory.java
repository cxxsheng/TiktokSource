package com.ss.android.ugc.aweme.xtab.singlefeed;

import X.C1009230cGE;
import X.C933830aIc;
import X.C933850aIe;
import X.C933940aIn;
import X.InterfaceC1009080cFz;
import X.InterfaceC1009290cGK;
import X.InterfaceC1009300cGL;
import X.InterfaceC279550Aqk;
import X.InterfaceC933910aIk;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import com.ss.android.ugc.aweme.ab.TabLiveDataLiveInitUnbindOpt;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedErrorOrEmptyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getSkyViewProvider$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.xtab.newtab.util.Scene;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class AbsLiveTabExtensionsFactory implements FullFeedExtensionsFactory {
    public int c;
    public long f;
    public FeedItemList g;
    public final C933830aIc h;
    public final String a = "homepage_tablive_live_cell";
    public String b = "undefine";
    public String d = "";
    public String e = "homepage_tablive_live_cell";

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009290cGK LJIJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public void LJIJJLI(C1009230cGE c1009230cGE) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009300cGL LJJ() {
        return null;
    }

    public abstract String LJJIIJ();

    public abstract String LJJIIJZLJL();

    public abstract String getEventType();

    public abstract int getPageType();

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedErrorOrEmptyViewProvider LJIIJ() {
        return new FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public SkyViewProvider LJIJ() {
        return new FullFeedExtensionsFactory$getSkyViewProvider$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedMobDataContributor LJIJI() {
        return new AbsLiveTabExtensionsFactory$getMobDataContributor$1(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public InterfaceC1009080cFz LJJIFFI() {
        return new C933940aIn();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return getEventType();
    }

    public AbsLiveTabExtensionsFactory() {
        GsonProvider.CC.get().getGson();
        this.h = C933850aIe.LIZ(Scene.FeedScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedDataPresenterProvider LJIIL() {
        InterfaceC279550Aqk xTabRoomCacheService;
        boolean zLJIILLIIL = XTabRoomCacheService.LJIILLIIL(this.b);
        if (zLJIILLIIL) {
            XTabRoomCacheService xTabRoomCacheService2 = XTabRoomCacheService.INSTANCE;
            String str = this.b;
            xTabRoomCacheService2.getClass();
            xTabRoomCacheService = XTabRoomCacheService.LJIILL(str);
        } else if (TabLiveDataLiveInitUnbindOpt.LIZ()) {
            xTabRoomCacheService = XTabRoomCacheService.INSTANCE;
        } else {
            ILiveService serviceWithoutInit = Live.getServiceWithoutInit();
            if (serviceWithoutInit != null) {
                xTabRoomCacheService = serviceWithoutInit.getXTabRoomCacheService();
            } else {
                xTabRoomCacheService = null;
            }
        }
        return new AbsLiveTabExtensionsFactory$getDataFetcher$1(this, xTabRoomCacheService, zLJIILLIIL);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LIZLLL(InterfaceC933910aIk iTabRequest) {
        Intrinsics.checkNotNullParameter(iTabRequest, "iTabRequest");
    }
}

package com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template;

import X.C1008830cFa;
import X.C1009230cGE;
import X.C787702vg;
import X.C933940aIn;
import X.InterfaceC1009080cFz;
import X.InterfaceC1009290cGK;
import X.InterfaceC1009300cGL;
import X.InterfaceC933910aIk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public interface FullFeedExtensionsFactory extends IFeedExt {
    public static final Companion w0 = Companion.LIZ;

    void LIZLLL(InterfaceC933910aIk interfaceC933910aIk);

    FeedErrorOrEmptyViewProvider LJIIJ();

    FeedDataPresenterProvider LJIIL();

    SkyViewProvider LJIJ();

    FeedMobDataContributor LJIJI();

    InterfaceC1009290cGK LJIJJ();

    void LJIJJLI(C1009230cGE c1009230cGE);

    InterfaceC1009300cGL LJJ();

    InterfaceC1009080cFz LJJIFFI();

    /* loaded from: classes12.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Map<String, FullFeedExtensionsFactory> LIZIZ;

        static {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ServiceManager.get();
            Set setCom_ss_android_ugc_aweme_feed_plato_common_fullfeed_template_IFullFeedExtensionsFactoryProvider = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_common_fullfeed_template_IFullFeedExtensionsFactoryProvider(true);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_common_fullfeed_template_IFullFeedExtensionsFactoryProvider, "getServices(...)");
            Iterator it = setCom_ss_android_ugc_aweme_feed_plato_common_fullfeed_template_IFullFeedExtensionsFactoryProvider.iterator();
            while (it.hasNext()) {
                FullFeedExtensionsFactory fullFeedExtensionsFactoryLIZ = ((IFullFeedExtensionsFactoryProvider) it.next()).LIZ();
                linkedHashMap.put(fullFeedExtensionsFactoryLIZ.getId(), fullFeedExtensionsFactoryLIZ);
            }
            LIZIZ = linkedHashMap;
            new FullFeedExtensionsFactory() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$Companion$DEFAULT$1
                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
                public final InterfaceC1009290cGK LJIJJ() {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
                public final void LJIJJLI(C1009230cGE c1009230cGE) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
                public final InterfaceC1009300cGL LJJ() {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
                public final FeedErrorOrEmptyViewProvider LJIIJ() {
                    return new FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
                public final FeedDataPresenterProvider LJIIL() {
                    return new FeedDataPresenterProvider() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getDataFetcher$1
                        @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
                        public final void LJ(FeedItemList feedItemList, int i) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
                        public final void LJFF(FeedItemList feedItemList) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
                        public final void LJIILJJIL(FeedItemList feedItemList) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
                        public final Observable<FeedItemList> LJIIIZ(C1008830cFa request) {
                            Intrinsics.checkNotNullParameter(request, "request");
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
                        public final void LJJIII(C1008830cFa request) {
                            Intrinsics.checkNotNullParameter(request, "request");
                        }
                    };
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
                public final SkyViewProvider LJIJ() {
                    return new FullFeedExtensionsFactory$getSkyViewProvider$1();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
                public final FeedMobDataContributor LJIJI() {
                    return new FeedMobDataContributor() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getMobDataContributor$1
                        @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
                        public final String getEventType() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("An operation is not implemented: ");
                            sb.append("Not yet implemented");
                            throw new NotImplementedError(StringBuilderCache.release(sb));
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
                        public final int getPageType() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("An operation is not implemented: ");
                            sb.append("Not yet implemented");
                            throw new NotImplementedError(StringBuilderCache.release(sb));
                        }
                    };
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
                public final InterfaceC1009080cFz LJJIFFI() {
                    return new C933940aIn();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
                public final String getId() {
                    return C787702vg.LIZ(this);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
                public final void LIZLLL(InterfaceC933910aIk iTabRequest) {
                    Intrinsics.checkNotNullParameter(iTabRequest, "iTabRequest");
                }
            };
        }

        public static FullFeedExtensionsFactoryAdapter LIZ(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            Object obj = ((LinkedHashMap) LIZIZ).get(key);
            Intrinsics.checkNotNull(obj);
            return new FullFeedExtensionsFactoryAdapter((FullFeedExtensionsFactory) obj);
        }
    }
}

package com.ss.android.ugc.aweme.share_fission.feed.full_feed;

import X.C1008830cFa;
import X.C1009230cGE;
import X.C1146990fqQ;
import X.C778630UZm;
import X.C933940aIn;
import X.C992203nZ;
import X.C992703ne;
import X.InterfaceC1009080cFz;
import X.InterfaceC1009290cGK;
import X.InterfaceC1009300cGL;
import X.InterfaceC933910aIk;
import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedErrorOrEmptyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getSkyViewProvider$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes33.dex */
public final class ShareFissionFullFeedExtensionsFactory implements FullFeedExtensionsFactory {
    public final C1146990fqQ a = new Object() { // from class: X.0fqQ
    };

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LJIJJLI(C1009230cGE c1009230cGE) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "share_fission_inner_feed";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedErrorOrEmptyViewProvider LJIIJ() {
        return new FullFeedExtensionsFactory$getErrorOrEmptyViewProvider$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedDataPresenterProvider LJIIL() {
        return new FeedDataPresenterProvider() { // from class: com.ss.android.ugc.aweme.share_fission.feed.full_feed.ShareFissionFullFeedExtensionsFactory$getDataFetcher$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJFF(FeedItemList feedItemList) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJJIII(C1008830cFa request) {
                Intrinsics.checkNotNullParameter(request, "request");
                ALog.i("ShareFissionFeedFactory", "appendRequestParam");
                request.LIZJ = "/aweme/v2/taskpage/share_fission/inner_feed";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJIILJJIL(FeedItemList feedItemList) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processData, listSize=");
                Integer numValueOf2 = null;
                if (feedItemList != null) {
                    numValueOf = Integer.valueOf(feedItemList.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", hasMore=");
                if (feedItemList != null) {
                    numValueOf2 = Integer.valueOf(feedItemList.getHasMore());
                }
                sb.append(numValueOf2);
                ALog.i("ShareFissionFeedFactory", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final Observable<FeedItemList> LJIIIZ(C1008830cFa request) {
                C778630UZm c778630UZm;
                final String str;
                Intrinsics.checkNotNullParameter(request, "request");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getFeedListObservable, request=");
                sb.append(request);
                ALog.i("ShareFissionFeedFactory", StringBuilderCache.release(sb));
                C992703ne c992703ne = ShareFissionFeedVM.s;
                C1146990fqQ c1146990fqQ = this.a.a;
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = ActivityStack.getTopActivity();
                }
                final String str2 = null;
                if (!(currentActivity instanceof FragmentActivity)) {
                    currentActivity = null;
                }
                ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(currentActivity);
                if (shareFissionFeedVMLIZ != null) {
                    c778630UZm = new C778630UZm(shareFissionFeedVMLIZ.o, null);
                } else {
                    c778630UZm = null;
                }
                c1146990fqQ.getClass();
                if (c778630UZm != null) {
                    str = c778630UZm.LIZ;
                    str2 = c778630UZm.LIZIZ;
                } else {
                    str = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestDetailFeed, aid=");
                sb2.append(str);
                sb2.append(", uid=");
                sb2.append(str2);
                ALog.i("ShareFissionFullFeedFetcher", StringBuilderCache.release(sb2));
                Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = System.currentTimeMillis();
                Observable<FeedItemList> observableDoOnError = Observable.fromCallable(new Callable() { // from class: X.0tzh
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String str3 = str;
                        String str4 = str2;
                        DetailFeedManager.LIZ.getClass();
                        return DetailFeedManager.LIZ().queryAwemeWithGroupId(str3, "share_reflow_rec", str4);
                    }
                }).subscribeOn(Schedulers.io()).map(new AFunctionS458S0100000_25(AFLambdaS362S0000000_9.get$arr$(334), 13)).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS888S0100000_4(longRef, 687), 107)).doOnNext(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(longRef, 183), 107)).doOnError(new AConsumerS112S0100000_25((Function1) new ALambdaS888S0100000_4(longRef, 688), 107));
                Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
                return observableDoOnError;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
            public final void LJ(FeedItemList feedItemList, int i) {
                LJIILJJIL(feedItemList);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final SkyViewProvider LJIJ() {
        return new FullFeedExtensionsFactory$getSkyViewProvider$1();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final FeedMobDataContributor LJIJI() {
        return new FeedMobDataContributor() { // from class: com.ss.android.ugc.aweme.share_fission.feed.full_feed.ShareFissionFullFeedExtensionsFactory$getMobDataContributor$1
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final String getEventType() {
                return "share_fission_inner_feed";
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor
            public final int getPageType() {
                return 81;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009290cGK LJIJJ() {
        return new InterfaceC1009290cGK() { // from class: X.10Dl
            @Override // X.InterfaceC1009290cGK
            public final void LIZ() {
            }

            @Override // X.InterfaceC1009290cGK
            public final boolean isUnderMainTab(Activity activity) {
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009300cGL LJJ() {
        return new InterfaceC1009300cGL() { // from class: X.10Dk
            public boolean LIZ;

            @Override // X.InterfaceC1009300cGL
            public final void LIZIZ() {
                System.currentTimeMillis();
            }

            @Override // X.InterfaceC1009300cGL
            public final void LIZ() {
                if (!this.LIZ) {
                    this.LIZ = true;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009080cFz LJJIFFI() {
        return new C933940aIn();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LIZLLL(InterfaceC933910aIk iTabRequest) {
        Intrinsics.checkNotNullParameter(iTabRequest, "iTabRequest");
    }
}

package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload;

import X.C0YQR;
import X.C0Z4H;
import X.C0ZHL;
import X.C1181120gjT;
import X.C2389131IXs;
import X.C888250YmC;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC887870Yla;
import X.InterfaceC891850Ys0;
import Y.AObjectS77S0200000_21;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.datasource.DataSource;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload.PreloadResourceModule;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchPrefetchImageOptExperiment;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes15.dex */
public final class PreloadResourceModule extends BaseModule {
    public volatile int d;
    public volatile int e;
    public volatile boolean f;
    public C0Z4H<C898510Z6o> g;
    public InterfaceC891850Ys0<C898510Z6o> h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 708));

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        this.d = 0;
        this.e = 0;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        C0Z4H<C898510Z6o> c0z4h;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        IModule iModuleLIZ = moduleContext.LIZLLL.LIZ("network");
        if (iModuleLIZ instanceof C0Z4H) {
            c0z4h = (C0Z4H) iModuleLIZ;
        } else {
            c0z4h = null;
        }
        this.g = c0z4h;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object next;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0;
        final RecyclerViewAbstract recyclerViewAbstractE;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        this.h = (InterfaceC891850Ys0) next;
        if (((Boolean) SearchPrefetchImageOptExperiment.LIZLLL.getValue()).booleanValue() && (interfaceC891850Ys0 = this.h) != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
            recyclerViewAbstractE.LJIILLIIL(new w() { // from class: X.0Yg9
                @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
                public final void LIZ(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onScrollStateChanged, newState: ");
                    sb.append(i);
                    C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb));
                    if (i != 0) {
                        return;
                    }
                    if (((Boolean) SearchPrefetchImageOptExperiment.LJIIIIZZ.getValue()).booleanValue()) {
                        ExecutorService iOThreadPool = TTExecutors.getIOThreadPool();
                        final PreloadResourceModule preloadResourceModule = this.LIZ;
                        final RecyclerViewAbstract recyclerViewAbstract = recyclerViewAbstractE;
                        iOThreadPool.submit(new Runnable() { // from class: X.0YgB
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                preloadResourceModule.K0(recyclerViewAbstract.LIZLLL(), true);
                            }
                        });
                        return;
                    }
                    this.LIZ.K0(recyclerViewAbstractE.LIZLLL(), false);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String J0(java.lang.Object r4) {
        /*
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData
            r2 = 0
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData r4 = (com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData) r4
            java.util.List r0 = r4.getAwemeList()
            if (r0 == 0) goto L5e
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
        L13:
            int r1 = r4.getDocType()
            r0 = 156(0x9c, float:2.19E-43)
            if (r1 != r0) goto L35
            if (r3 == 0) goto L34
            com.ss.android.ugc.aweme.profile.model.User r0 = r3.getAuthor()
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.roomCover
        L25:
            if (r0 == 0) goto L34
        L27:
            java.util.List r1 = r0.getUrlList()
            if (r1 == 0) goto L34
            r0 = 0
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            java.lang.String r2 = (java.lang.String) r2
        L34:
            return r2
        L35:
            int r1 = r4.getDocType()
            r0 = 150(0x96, float:2.1E-43)
            if (r1 == r0) goto L45
            int r1 = r4.getDocType()
            r0 = 105(0x69, float:1.47E-43)
            if (r1 != r0) goto L34
        L45:
            if (r3 == 0) goto L34
            com.ss.android.ugc.aweme.feed.model.Video r0 = r3.getVideo()
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getResetCover()
            if (r0 != 0) goto L27
        L53:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r3.getVideo()
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getOriginCover()
            goto L25
        L5e:
            r3 = r2
            goto L13
        L60:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed r4 = (com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed) r4
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.getAweme()
            com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo r0 = r4.getUIInfo()
            boolean r0 = X.C0YQR.LIZIZ(r0, r2)
            if (r0 == 0) goto Laa
            if (r1 == 0) goto L34
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getIntelligentCover()
            if (r0 != 0) goto L27
        L82:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getResetCover()
            if (r0 != 0) goto L27
            if (r1 == 0) goto L34
        L90:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 != 0) goto L27
            if (r1 == 0) goto L34
        L9e:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getOriginCover()
            goto L25
        Laa:
            if (r1 == 0) goto L34
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            if (r0 == 0) goto Lb8
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getResetCover()
            if (r0 != 0) goto L27
        Lb8:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getOriginCover()
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload.PreloadResourceModule.J0(java.lang.Object):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        Ref.IntRef intRef = new Ref.IntRef();
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            C0Z4H<C898510Z6o> c0z4h = this.g;
            if (c0z4h != null) {
                c0z4h.LJJJJJ(fragment, new AObjectS77S0200000_21(this, intRef, 23));
            }
            C0Z4H<C898510Z6o> c0z4h2 = this.g;
            if (c0z4h2 != null) {
                c0z4h2.LJJIIZI(fragment, new AObjectS77S0200000_21(this, intRef, 24));
            }
        }
    }

    public final void I0(String str, List list) {
        String strLJIIJ;
        for (Object obj : list) {
            String strJ0 = J0(obj);
            if (strJ0 != null) {
                String strLIZLLL = C888250YmC.LIZLLL(obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doPreloadImage url: ");
                sb.append(strJ0);
                sb.append(", modelStr: ");
                sb.append(strLIZLLL);
                sb.append(", preloadType: ");
                sb.append(str);
                C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb));
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null) {
                    strLJIIJ = C897930Z4i.LJIIJ(c0zhlB0);
                } else {
                    strLJIIJ = null;
                }
                C888250YmC.LIZJ(strJ0, strLIZLLL, strLJIIJ, str);
            }
        }
    }

    public final void K0(int i, boolean z) {
        List listLJJIIZ;
        Object obj;
        SearchCardUiInfo uIInfo;
        List listLJJIIZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStateChanged, recycler view idle, position: ");
        sb.append(i);
        C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb));
        int iIntValue = ((Number) SearchPrefetchImageOptExperiment.LJI.getValue()).intValue();
        InterfaceC887870Yla interfaceC887870Yla = (InterfaceC887870Yla) this.i.getValue();
        if (interfaceC887870Yla != null && (listLJJIIZ = interfaceC887870Yla.LJJIIZ()) != null && i < listLJJIIZ.size() && i >= 0) {
            InterfaceC887870Yla interfaceC887870Yla2 = (InterfaceC887870Yla) this.i.getValue();
            if (interfaceC887870Yla2 != null && (listLJJIIZ2 = interfaceC887870Yla2.LJJIIZ()) != null) {
                obj = listLJJIIZ2.get(i);
            } else {
                obj = null;
            }
            if (obj instanceof SearchMixFeed) {
                uIInfo = ((SearchMixFeed) obj).getUIInfo();
            } else if (obj instanceof DynamicCardData) {
                uIInfo = ((DynamicCardData) obj).getUIInfo();
            } else {
                uIInfo = null;
            }
            if (C0YQR.LIZIZ(uIInfo, null)) {
                iIntValue = ((Number) SearchPrefetchImageOptExperiment.LJII.getValue()).intValue();
            }
        }
        L0(i, iIntValue, "idle", z);
    }

    public static void M0(PreloadResourceModule preloadResourceModule, int i, String str, int i2) {
        int iIntValue;
        if ((i2 & 2) != 0) {
            str = "card_show";
        }
        if ((i2 & 4) != 0) {
            iIntValue = ((Number) SearchPrefetchImageOptExperiment.LJFF.getValue()).intValue();
        } else {
            iIntValue = 0;
        }
        preloadResourceModule.L0(i, iIntValue, str, false);
    }

    public final void L0(final int i, final int i2, final String str, boolean z) {
        if (!z) {
            C2389131IXs c2389131IXs = SearchPrefetchImageOptExperiment.LIZ;
            if (((Boolean) SearchPrefetchImageOptExperiment.LJIIIZ.getValue()).booleanValue()) {
                TTExecutors.getIOThreadPool().submit(new Runnable() { // from class: X.0YgC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.N0(i, i2, str, true);
                    }
                });
                return;
            }
        }
        N0(i, i2, str, false);
    }

    public final void N0(int i, int i2, final String str, boolean z) {
        List listLJJIIZ;
        if (this.f) {
            C1181120gjT.LIZ("PreloadResourceModule", "search isRefreshing, return");
            return;
        }
        Lazy lazy = SearchPrefetchImageOptExperiment.LJ;
        if (((Boolean) lazy.getValue()).booleanValue() && i > this.d && i < this.d + this.e && i2 <= this.e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadImage down,position: ");
            sb.append(i);
            sb.append(", lastPosition: ");
            sb.append(this.d);
            sb.append(", lastSize: ");
            sb.append(this.e);
            sb.append(", maxPreloadSize :");
            sb.append(i2);
            sb.append(",return");
            C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb));
            return;
        }
        if (((Boolean) lazy.getValue()).booleanValue() && i < this.d) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preloadImage up, position: ");
            sb2.append(i);
            sb2.append(", lastPosition: ");
            sb2.append(this.d);
            sb2.append(", return");
            C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb2));
            return;
        }
        if (this.e > 0 && C888250YmC.LIZIZ.size() >= this.e) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preloadImage preloadList > ");
            sb3.append(this.e);
            sb3.append(", clear preloadList");
            C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb3));
            for (WeakReference<DataSource<?>> weakReference : C888250YmC.LIZ.values()) {
                Intrinsics.checkNotNullExpressionValue(weakReference, "next(...)");
                DataSource<?> dataSource = weakReference.get();
                if (dataSource != null) {
                    dataSource.close();
                }
            }
            C888250YmC.LIZIZ.clear();
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("preloadImage position: ");
        sb4.append(i);
        sb4.append(", lastPosition: ");
        sb4.append(this.d);
        sb4.append(", maxPreloadSize :");
        sb4.append(i2);
        C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb4));
        InterfaceC887870Yla interfaceC887870Yla = (InterfaceC887870Yla) this.i.getValue();
        if (interfaceC887870Yla != null && (listLJJIIZ = interfaceC887870Yla.LJJIIZ()) != null) {
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i + 1, this.d + this.e), listLJJIIZ.size() - 1);
            int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(i2 + iCoerceAtMost, listLJJIIZ.size() - 1);
            if (iCoerceAtMost >= 0 && iCoerceAtMost2 >= 0 && iCoerceAtMost <= iCoerceAtMost2) {
                final List listSubList = listLJJIIZ.subList(iCoerceAtMost, iCoerceAtMost2);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("preloadImage, size: ");
                sb5.append(listSubList.size());
                sb5.append(", startPosition: ");
                sb5.append(iCoerceAtMost);
                sb5.append(", endPosition: ");
                sb5.append(iCoerceAtMost2);
                C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb5));
                if (z) {
                    I0(str, listSubList);
                    this.d = i;
                    this.e = listSubList.size();
                    return;
                } else {
                    TTExecutors.getIOThreadPool().submit(new Runnable() { // from class: X.0YgA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.I0(str, listSubList);
                        }
                    });
                    this.d = i;
                    this.e = listSubList.size();
                    return;
                }
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("preloadImage startPosition: ");
            sb6.append(iCoerceAtMost);
            sb6.append(", endPosition: ");
            sb6.append(iCoerceAtMost2);
            sb6.append(", allData.size: ");
            sb6.append(listLJJIIZ.size());
            sb6.append(", return");
            C1181120gjT.LIZ("PreloadResourceModule", StringBuilderCache.release(sb6));
        }
    }
}

package com.ss.android.ugc.aweme.openplatform.cardmanagement.model;

import X.AbstractC1023460cdB;
import X.C0BOG;
import X.C1008460cEz;
import X.C1EJL;
import X.C1EJQ;
import X.C535900KtF;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class OpenVideoListModel extends AbstractC1023460cdB<C0BOG, C1EJL> {
    public final String a;
    public final String b;
    public final Integer c;
    public final ProductionViewModel d;
    public final C1EJQ e;
    public final List<C0BOG> f;
    public long g;
    public boolean h;
    public final AtomicBoolean i;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final List<C0BOG> getItems() {
        return this.f;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.h;
    }

    @Override // X.C0G80
    public final void handleData(Object obj) {
        C1EJL c1ejl = (C1EJL) obj;
        if (c1ejl != null) {
            this.h = c1ejl.LJ();
            this.g = c1ejl.LJFF();
            C1EJQ c1ejq = this.e;
            if (c1ejq != null) {
                c1ejq.ia1(c1ejl);
            }
            List<C0BOG> list = this.f;
            List<C0BOG> listLJII = c1ejl.LJII();
            if (listLJII == null) {
                listLJII = new ArrayList<>();
            }
            ((ArrayList) list).addAll(listLJII);
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(final Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.i.get()) {
            C535900KtF.LJ("OpenVideoListModel", "loadMoreList isRequesting");
        } else {
            this.i.set(true);
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel.loadMoreList.1
                /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() throws java.lang.Exception {
                    /*
                        r14 = this;
                        java.lang.String r2 = "OpenVideoListModel"
                        java.lang.Object[] r3 = r1
                        int r1 = r3.length
                        r10 = 0
                        r0 = 1
                        if (r1 <= r0) goto L18
                        r4 = r3[r0]
                        boolean r0 = r4 instanceof X.C19517211Hj
                        if (r0 == 0) goto L18
                        java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel.OpenVideoRequestParam"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
                        X.11Hj r4 = (X.C19517211Hj) r4
                    L16:
                        r3 = 0
                        goto L1a
                    L18:
                        r4 = r10
                        goto L16
                    L1a:
                        X.1EJP r0 = com.ss.android.ugc.aweme.openplatform.network.OpenUserApi.LIZ     // Catch: java.lang.Exception -> Lba
                        r0.getClass()     // Catch: java.lang.Exception -> Lba
                        com.ss.android.ugc.aweme.openplatform.network.OpenPlatformApi r1 = com.ss.android.ugc.aweme.openplatform.network.OpenPlatformApi.LIZIZ     // Catch: java.lang.Exception -> Lba
                        java.lang.Class<com.ss.android.ugc.aweme.openplatform.network.OpenUserApi> r0 = com.ss.android.ugc.aweme.openplatform.network.OpenUserApi.class
                        java.lang.Object r5 = r1.create(r0)     // Catch: java.lang.Exception -> Lba
                        java.lang.String r0 = "create(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: java.lang.Exception -> Lba
                        com.ss.android.ugc.aweme.openplatform.network.OpenUserApi r5 = (com.ss.android.ugc.aweme.openplatform.network.OpenUserApi) r5     // Catch: java.lang.Exception -> Lba
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel r0 = r2     // Catch: java.lang.Exception -> Lba
                        java.lang.String r6 = r0.a     // Catch: java.lang.Exception -> Lba
                        java.lang.String r7 = r0.b     // Catch: java.lang.Exception -> Lba
                        long r8 = r0.g     // Catch: java.lang.Exception -> Lba
                        r11 = 15
                        java.lang.Integer r12 = r0.c     // Catch: java.lang.Exception -> Lba
                        if (r4 == 0) goto L49
                        java.lang.String r13 = r4.LIZ     // Catch: java.lang.Exception -> Lba
                    L3e:
                        com.google.common.util.concurrent.ListenableFuture r0 = r5.getOpenUserVideoList(r6, r7, r8, r10, r11, r12, r13)     // Catch: java.lang.Exception -> Lba
                        java.lang.Object r5 = r0.get()     // Catch: java.lang.Exception -> Lba
                        X.1EJL r5 = (X.C1EJL) r5     // Catch: java.lang.Exception -> Lba
                        goto L4b
                    L49:
                        r13 = r10
                        goto L3e
                    L4b:
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel r0 = r2
                        java.util.concurrent.atomic.AtomicBoolean r0 = r0.i
                        r0.set(r3)
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel r0 = r2
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel r3 = r0.d
                        kotlin.jvm.internal.ALambdaS933S0100000_49 r1 = new kotlin.jvm.internal.ALambdaS933S0100000_49
                        r0 = 218(0xda, float:3.05E-43)
                        r1.<init>(r5, r0)
                        java.lang.String r0 = "dysdk_video_manage_request_result"
                        r3.bl1(r0, r1)
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel r0 = r2
                        X.1EJQ r0 = r0.e
                        if (r0 == 0) goto L6e
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                        r0.zL(r5)
                    L6e:
                        int r0 = r5.LIZJ()
                        if (r0 != 0) goto L75
                        return r5
                    L75:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r4 = "refreshList errNo="
                        r1.append(r4)
                        int r0 = r5.LIZJ()
                        r1.append(r0)
                        java.lang.String r3 = " errMsg="
                        r1.append(r3)
                        java.lang.String r0 = r5.LIZIZ()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C535900KtF.LIZJ(r2, r0, r10)
                        java.lang.Exception r2 = new java.lang.Exception
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        r1.append(r4)
                        int r0 = r5.LIZJ()
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = r5.LIZIZ()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r2.<init>(r0)
                        throw r2
                    Lba:
                        r6 = move-exception
                        java.lang.String r5 = "c.s.a.u.aw.o.car30.mo.OpenVideoListModel$loadMoreList$1"
                        java.lang.String r4 = "cal"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r4, r1, r0)
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel r0 = r2
                        java.util.concurrent.atomic.AtomicBoolean r0 = r0.i
                        r0.set(r3)
                        java.lang.String r0 = "loadMoreList"
                        X.C535900KtF.LIZJ(r2, r0, r6)
                        throw r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel.AnonymousClass1.call():java.lang.Object");
                }
            }, 0);
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(final Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.i.get()) {
            C535900KtF.LJ("OpenVideoListModel", "refreshList isRequesting");
        } else {
            this.i.set(true);
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel.refreshList.1
                /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() throws java.lang.Exception {
                    /*
                        r14 = this;
                        java.lang.String r2 = "OpenVideoListModel"
                        java.lang.Object[] r3 = r1
                        int r1 = r3.length
                        r13 = 0
                        r0 = 1
                        if (r1 <= r0) goto L18
                        r4 = r3[r0]
                        boolean r0 = r4 instanceof X.C19517211Hj
                        if (r0 == 0) goto L18
                        java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel.OpenVideoRequestParam"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
                        X.11Hj r4 = (X.C19517211Hj) r4
                    L16:
                        r3 = 0
                        goto L1a
                    L18:
                        r4 = r13
                        goto L16
                    L1a:
                        X.1EJP r0 = com.ss.android.ugc.aweme.openplatform.network.OpenUserApi.LIZ     // Catch: java.lang.Exception -> Ldf
                        r0.getClass()     // Catch: java.lang.Exception -> Ldf
                        com.ss.android.ugc.aweme.openplatform.network.OpenPlatformApi r1 = com.ss.android.ugc.aweme.openplatform.network.OpenPlatformApi.LIZIZ     // Catch: java.lang.Exception -> Ldf
                        java.lang.Class<com.ss.android.ugc.aweme.openplatform.network.OpenUserApi> r0 = com.ss.android.ugc.aweme.openplatform.network.OpenUserApi.class
                        java.lang.Object r5 = r1.create(r0)     // Catch: java.lang.Exception -> Ldf
                        java.lang.String r0 = "create(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: java.lang.Exception -> Ldf
                        com.ss.android.ugc.aweme.openplatform.network.OpenUserApi r5 = (com.ss.android.ugc.aweme.openplatform.network.OpenUserApi) r5     // Catch: java.lang.Exception -> Ldf
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel r0 = r2     // Catch: java.lang.Exception -> Ldf
                        java.lang.String r6 = r0.a     // Catch: java.lang.Exception -> Ldf
                        java.lang.String r7 = r0.b     // Catch: java.lang.Exception -> Ldf
                        long r8 = r0.g     // Catch: java.lang.Exception -> Ldf
                        r0 = 0
                        java.lang.Long r10 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> Ldf
                        r11 = 15
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel r0 = r2     // Catch: java.lang.Exception -> Ldf
                        java.lang.Integer r12 = r0.c     // Catch: java.lang.Exception -> Ldf
                        if (r4 == 0) goto L46
                        java.lang.String r13 = r4.LIZ     // Catch: java.lang.Exception -> Ldf
                    L46:
                        com.google.common.util.concurrent.ListenableFuture r0 = r5.getOpenUserVideoList(r6, r7, r8, r10, r11, r12, r13)     // Catch: java.lang.Exception -> Ldf
                        java.lang.Object r4 = r0.get()     // Catch: java.lang.Exception -> Ldf
                        X.1EJL r4 = (X.C1EJL) r4     // Catch: java.lang.Exception -> Ldf
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel r0 = r2
                        java.util.concurrent.atomic.AtomicBoolean r0 = r0.i
                        r0.set(r3)
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel r0 = r2
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel r3 = r0.d
                        kotlin.jvm.internal.ALambdaS933S0100000_49 r1 = new kotlin.jvm.internal.ALambdaS933S0100000_49
                        r0 = 219(0xdb, float:3.07E-43)
                        r1.<init>(r4, r0)
                        java.lang.String r0 = "dysdk_video_manage_request_result"
                        r3.bl1(r0, r1)
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel r0 = r2
                        X.1EJQ r0 = r0.e
                        if (r0 == 0) goto L73
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                        r0.xV0(r4)
                    L73:
                        boolean r0 = r4.LJIIJJI()
                        if (r0 != 0) goto Lc5
                        int r0 = r4.LIZJ()
                        if (r0 != 0) goto L80
                        return r4
                    L80:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r5 = "refreshList errNo="
                        r1.append(r5)
                        int r0 = r4.LIZJ()
                        r1.append(r0)
                        java.lang.String r3 = " errMsg="
                        r1.append(r3)
                        java.lang.String r0 = r4.LIZIZ()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.ss.android.agilelogger.ALog.e(r2, r0)
                        java.lang.Exception r2 = new java.lang.Exception
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        r1.append(r5)
                        int r0 = r4.LIZJ()
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = r4.LIZIZ()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r2.<init>(r0)
                        throw r2
                    Lc5:
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.OpenVideoException r5 = new com.ss.android.ugc.aweme.openplatform.cardmanagement.OpenVideoException
                        int r6 = r4.LIZJ()
                        java.lang.String r7 = r4.LIZIZ()
                        java.lang.String r8 = r4.LJIIIZ()
                        java.lang.String r9 = r4.LJIIIIZZ()
                        boolean r10 = r4.LJIIJ()
                        r5.<init>(r6, r7, r8, r9, r10)
                        throw r5
                    Ldf:
                        r6 = move-exception
                        java.lang.String r5 = "c.s.a.u.aw.o.car30.mo.OpenVideoListModel$refreshList$1"
                        java.lang.String r4 = "cal"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r4, r1, r0)
                        com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel r0 = r2
                        java.util.concurrent.atomic.AtomicBoolean r0 = r0.i
                        r0.set(r3)
                        java.lang.String r0 = "refreshList"
                        X.C535900KtF.LIZJ(r2, r0, r6)
                        throw r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel.CallableC2432851.call():java.lang.Object");
                }
            }, 0);
        }
    }

    public OpenVideoListModel(String clientKey, String str, Integer num, ProductionViewModel viewModel, ProductionViewModel productionViewModel) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = clientKey;
        this.b = str;
        this.c = num;
        this.d = viewModel;
        this.e = productionViewModel;
        this.f = new ArrayList();
        this.h = true;
        this.i = new AtomicBoolean(false);
    }
}

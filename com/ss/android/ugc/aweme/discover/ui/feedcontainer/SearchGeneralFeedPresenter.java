package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC888670Yms;
import X.C0Z50;
import X.C0Z51;
import X.C0Z53;
import X.C1170960gT5;
import X.C1182980gmT;
import X.C1184950gpe;
import X.C1184960gpf;
import X.C1185000gpj;
import X.InterfaceC1167540gNZ;
import X.InterfaceC897260Z1t;
import X.InterfaceC898100Z4z;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchGeneralFeedPresenter<FeedModel extends SearchGeneralFeedModel> extends C0Z50<FeedModel> {
    public final CachalotContext b;
    public InterfaceC898100Z4z c;
    public C0Z53 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0230  */
    @Override // X.C0Z50, X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSuccess() {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedPresenter.onSuccess():void");
    }

    public SearchGeneralFeedPresenter(CachalotContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    public final void LJJJJZ(int i) {
        T t2 = this.mModel;
        if (t2 == 0) {
            return;
        }
        Intrinsics.checkNotNull(t2);
        t2.getClass();
    }

    @Override // X.C2244551CmQ
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void bindModel(FeedModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.bindModel(model);
        T t2 = this.mModel;
        if (t2 != 0 && this.c != null) {
            Intrinsics.checkNotNull(t2);
            InterfaceC898100Z4z interfaceC898100Z4z = this.c;
            Intrinsics.checkNotNull(interfaceC898100Z4z);
            ((SearchGeneralFeedModel) t2).g = interfaceC898100Z4z.p();
        }
    }

    @Override // X.C2244551CmQ
    /* renamed from: LJJJJLI, reason: merged with bridge method [inline-methods] */
    public final void LJJ(C0Z51 view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJ(view);
        if (view instanceof InterfaceC898100Z4z) {
            InterfaceC898100Z4z interfaceC898100Z4z = (InterfaceC898100Z4z) view;
            this.c = interfaceC898100Z4z;
            T t2 = this.mModel;
            if (t2 != 0 && interfaceC898100Z4z != null) {
                Intrinsics.checkNotNull(t2);
                InterfaceC898100Z4z interfaceC898100Z4z2 = this.c;
                Intrinsics.checkNotNull(interfaceC898100Z4z2);
                ((SearchGeneralFeedModel) t2).g = interfaceC898100Z4z2.p();
            }
        }
    }

    public final void LJJJJLL(InterfaceC898100Z4z interfaceC898100Z4z) {
        T t2 = this.mModel;
        if (t2 != 0) {
            Intrinsics.checkNotNull(t2);
            if (((AbstractC888670Yms) t2).getItems() != null) {
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(interfaceC898100Z4z.LJJ());
                T t3 = this.mModel;
                Intrinsics.checkNotNull(t3);
                searchResultShowEventLJIIIIZZ.LIZLLL(((AbstractC888670Yms) t3).getItems().size());
                searchResultShowEventLJIIIIZZ.LJIJ();
                T t4 = this.mModel;
                Intrinsics.checkNotNull(t4);
                searchResultShowEventLJIIIIZZ.LJIIJJI(((SearchGeneralFeedModel) t4).h);
                searchResultShowEventLJIIIIZZ.LJJIJIL((InterfaceC1167540gNZ) this.mModel.getData());
                searchResultShowEventLJIIIIZZ.LJJJ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031 A[PHI: r3
      0x0031: PHI (r3v1 X.0Z4z) = (r3v0 X.0Z4z), (r3v4 X.0Z4z) binds: [B:12:0x001f, B:16:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0Z50, X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFailed(java.lang.Exception r5) {
        /*
            r4 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)
            boolean r0 = r5 instanceof java.util.concurrent.CancellationException
            if (r0 == 0) goto Ld
            return
        Ld:
            T extends X.0G80 r0 = r4.mModel
            if (r0 != 0) goto L12
            return
        L12:
            X.0Yms r0 = (X.AbstractC888670Yms) r0
            int r0 = r0.a
            r2 = 1
            if (r0 != r2) goto L1d
            java.lang.String r0 = ""
            X.C1176270gbe.LJIILL = r0
        L1d:
            X.0Z4z r3 = r4.c
            if (r3 != 0) goto L31
            K extends X.08jI r1 = r4.mView
            boolean r0 = r1 instanceof X.InterfaceC898100Z4z
            if (r0 == 0) goto L4e
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.ISearchGeneralFeedView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r3 = r1
            X.0Z4z r3 = (X.InterfaceC898100Z4z) r3
            if (r3 == 0) goto L4e
        L31:
            T extends X.0G80 r0 = r4.mModel
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0Yms r0 = (X.AbstractC888670Yms) r0
            int r0 = r0.a
            if (r0 != r2) goto L4e
            com.ss.ugc.android.cachalot.core.CachalotContext r2 = r4.b
            java.lang.Class<com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam> r1 = com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam.class
            r0 = 288(0x120, float:4.04E-43)
            kotlin.jvm.internal.AFLambdaS319S0000000_21 r0 = kotlin.jvm.internal.AFLambdaS319S0000000_21.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS319S0000000_21 r0 = (kotlin.jvm.internal.AFLambdaS319S0000000_21) r0
            r2.LIZIZ(r1, r0)
            r3.yq()
        L4e:
            super.onFailed(r5)
            java.util.Map<java.lang.String, java.lang.Object> r0 = X.C442830HHy.LIZ
            if (r3 == 0) goto L91
            X.0gmT r0 = X.C1182980gmT.LIZ
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r3.LJJ()
            com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent r0 = X.C1182980gmT.LJIIIIZZ(r0)
            r0.LJIJ()
            r0.LJIILLIIL(r5)
            r0.LJI()
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r3.LJJ()
            X.0gpf r0 = X.C1184950gpe.LIZIZ(r0)
            r0.LIZLLL()
            r0.LIZ()
            com.ss.ugc.android.cachalot.core.CachalotContext r0 = r4.b
            java.lang.String r2 = r0.LIZLLL
            java.lang.String r1 = "cachalot_data_obtain"
            r0 = 4
            com.ss.ugc.android.cachalot.core.monitor.CachalotEvent r0 = X.C0Z4Q.LIZJ(r1, r2, r0)
            X.C0Z4Q.LJ(r0, r5)
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r3.LJJ()
            java.lang.String r1 = r0.getSearchFrom()
            java.lang.String r0 = "result"
            X.C1170960gT5.LIZIZ(r0, r1, r5)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedPresenter.onFailed(java.lang.Exception):void");
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        C0Z53 c0z53;
        Intrinsics.checkNotNullParameter(params, "params");
        T t2 = this.mModel;
        if (t2 != 0) {
            if (this.c != null) {
                Intrinsics.checkNotNull(t2);
                InterfaceC898100Z4z interfaceC898100Z4z = this.c;
                Intrinsics.checkNotNull(interfaceC898100Z4z);
                ((SearchGeneralFeedModel) t2).e = interfaceC898100Z4z.LJJ();
            }
            T t3 = this.mModel;
            Intrinsics.checkNotNull(t3);
            SearchGeneralFeedModel searchGeneralFeedModel = (SearchGeneralFeedModel) t3;
            InterfaceC897260Z1t interfaceC897260Z1t = searchGeneralFeedModel.f;
            if (interfaceC897260Z1t != null) {
                Intrinsics.checkNotNull(interfaceC897260Z1t);
                interfaceC897260Z1t.cancel();
                if (searchGeneralFeedModel.isLoading()) {
                    searchGeneralFeedModel.mIsLoading = false;
                }
            }
        }
        InterfaceC898100Z4z interfaceC898100Z4z2 = this.c;
        if (interfaceC898100Z4z2 != null) {
            Intrinsics.checkNotNull(interfaceC898100Z4z2);
            C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(interfaceC898100Z4z2.LJJ());
            c1184960gpfLIZIZ.getClass();
            if (!Intrinsics.areEqual(c1184960gpfLIZIZ, C1185000gpj.LIZ) && c1184960gpfLIZIZ.LIZJ == 0) {
                c1184960gpfLIZIZ.LIZJ = System.currentTimeMillis();
            }
            Object obj = params[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            C1170960gT5.LJ(((Integer) obj).intValue(), "result");
        }
        if (!super.sendRequest(Arrays.copyOf(params, params.length))) {
            return false;
        }
        if (((AbstractC888670Yms) this.mModel).a == 1) {
            InterfaceC898100Z4z interfaceC898100Z4z3 = this.c;
            if ((interfaceC898100Z4z3 instanceof C0Z53) && (c0z53 = (C0Z53) interfaceC898100Z4z3) != null) {
                c0z53.lt();
            }
        }
        return true;
    }
}
